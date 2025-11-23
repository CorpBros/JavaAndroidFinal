package com.example.finaltask;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class FavouriteProductsRecyclerAdapter extends RecyclerView.Adapter<FavouriteProductsRecyclerAdapter.ProductsViewHolder> {
    LayoutInflater inflater;
    private List<Product> productsList;
    OnFragmentSendDataListener onFragmentSendDataListener;
    OnFragmentMakeFavouriteListener onFragmentMakeFavouriteListener;
    public FavouriteProductsRecyclerAdapter(Context context, List<Product> productsList,
                                            OnFragmentSendDataListener onFragmentSendDataListener,
                                            OnFragmentMakeFavouriteListener onFragmentMakeFavouriteListener) {
        this.inflater = LayoutInflater.from(context);
        this.productsList = productsList;
        this.onFragmentSendDataListener = onFragmentSendDataListener;
        this.onFragmentMakeFavouriteListener = onFragmentMakeFavouriteListener;
    }

    @NonNull
    @Override
    public FavouriteProductsRecyclerAdapter.ProductsViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType){
        View view;
        view = inflater.inflate(R.layout.recyclerview_item_favourite,parent,false);
        return new FavouriteProductsRecyclerAdapter.ProductsViewHolder(view);
    }
    @Override
    public void onBindViewHolder(@NonNull FavouriteProductsRecyclerAdapter.ProductsViewHolder holder, int position) {
        FavouriteProductsRecyclerAdapter.ProductsViewHolder productsViewHolder = (FavouriteProductsRecyclerAdapter.ProductsViewHolder) holder;
        Product product = productsList.get(position);
        productsViewHolder.textViewProductTitle.setText(product.getTitle());
        productsViewHolder.textViewProductDescription.setText(product.getDescription());
        productsViewHolder.textViewProductDate.setText(String.valueOf(product.getCreatedAt()));
        productsViewHolder.buttonFavourite.setOnClickListener(v -> {
            onFragmentMakeFavouriteListener.onMakeFavourite(product);
        });
        productsViewHolder.itemView.setOnClickListener(v -> {
            onFragmentSendDataListener.onSendData(product);
        });
    }
    @Override
    public int getItemCount() {
        return productsList.size();
    }
    public static class ProductsViewHolder extends RecyclerView.ViewHolder {
        public TextView textViewProductTitle, textViewProductDescription, textViewProductDate;
        ImageButton buttonFavourite;
        ProductsViewHolder(View view) {
            super(view);
            textViewProductTitle = view.findViewById(R.id.textViewFavouriteProductTitle);
            textViewProductDescription = view.findViewById(R.id.textViewFavouriteProductDescription);
            textViewProductDate = view.findViewById(R.id.textViewFavouriteProductDate);
            buttonFavourite = view.findViewById(R.id.buttonFavourite2);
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
