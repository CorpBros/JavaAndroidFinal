package com.example.finaltask;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ProductsRecyclerAdapter extends RecyclerView.Adapter<ProductsRecyclerAdapter.ProductsViewHolder> {
    LayoutInflater inflater;
    private List<Product> productsList;
    OnFragmentSendDataListener onFragmentSendDataListener;
    OnFragmentMakeFavouriteListener onFragmentMakeFavouriteListener;
    public ProductsRecyclerAdapter(Context context, List<Product> productsList,
                                   OnFragmentSendDataListener onFragmentSendDataListener,
                                   OnFragmentMakeFavouriteListener onFragmentMakeFavouriteListener) {
        this.inflater = LayoutInflater.from(context);
        this.productsList = productsList;
        this.onFragmentSendDataListener = onFragmentSendDataListener;
        this.onFragmentMakeFavouriteListener = onFragmentMakeFavouriteListener;
    }

    @NonNull
    @Override
    public ProductsRecyclerAdapter.ProductsViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType){
        View view;
        view = inflater.inflate(R.layout.recyclerview_item,parent,false);
        return new ProductsRecyclerAdapter.ProductsViewHolder(view);
    }
    @Override
    public void onBindViewHolder(@NonNull ProductsRecyclerAdapter.ProductsViewHolder holder, int position) {
        ProductsRecyclerAdapter.ProductsViewHolder productsViewHolder = (ProductsRecyclerAdapter.ProductsViewHolder) holder;
        Product product = productsList.get(position);
        productsViewHolder.textViewProductTitle.setText(product.getTitle());
        productsViewHolder.textViewProductDescription.setText(product.getDescription());
        productsViewHolder.textViewProductPrice.setText(String.valueOf(product.getPrice()));
        productsViewHolder.buttonFavourite.setOnClickListener(v -> {
            onFragmentMakeFavouriteListener.onMakeFavourite(product);
        });
        if(product.getIsFavourite() == 1) {
            productsViewHolder.buttonFavourite.setImageResource(R.drawable.ic_favourite_filled);
        }
        if(product.getIsFavourite() == 0) {
            productsViewHolder.buttonFavourite.setImageResource(R.drawable.ic_favourite);
        }
        productsViewHolder.itemView.setOnClickListener(v -> {
            onFragmentSendDataListener.onSendData(product);
        });
    }
    @Override
    public int getItemCount() {
        return productsList.size();
    }
    public static class ProductsViewHolder extends RecyclerView.ViewHolder {
        public TextView textViewProductTitle, textViewProductDescription, textViewProductPrice;
        ImageButton buttonFavourite;
        ProductsViewHolder(View view) {
            super(view);
            textViewProductTitle = view.findViewById(R.id.textViewProductTitle);
            textViewProductDescription = view.findViewById(R.id.textViewProductDescription);
            textViewProductPrice = view.findViewById(R.id.textViewProductPrice);
            buttonFavourite = view.findViewById(R.id.buttonFavourite);
        }
    }
    public void updateProducts(List<Product> products) {
        this.productsList = products;
        notifyDataSetChanged();
    }

    interface OnFragmentSendDataListener {
        void onSendData(Product product);
    }
    interface OnFragmentMakeFavouriteListener {
        void onMakeFavourite(Product product);
    }
}
