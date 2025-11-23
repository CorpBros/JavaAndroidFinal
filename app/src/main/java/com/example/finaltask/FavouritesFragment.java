package com.example.finaltask;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import java.util.ArrayList;
import java.util.List;

public class FavouritesFragment extends Fragment implements FavouriteProductsRecyclerAdapter.OnFragmentSendDataListener,
                                                            FavouriteProductsRecyclerAdapter.OnFragmentMakeFavouriteListener {

    RecyclerView recyclerView;
    List<Product> productList = new ArrayList<>();
    FavouriteProductsRecyclerAdapter adapter;
    DatabaseAdapter dbAdapter;

    public FavouritesFragment() {
        // Required empty public constructor
    }
    public static FavouritesFragment newInstance() {
        FavouritesFragment fragment = new FavouritesFragment();
        Bundle args = new Bundle();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_favourites, container, false);

        recyclerView = view.findViewById(R.id.recyclerViewProductsFavourite);
        adapter = new FavouriteProductsRecyclerAdapter(getContext(), productList, this::onSendData, this::onMakeFavourite);

        recyclerView.setAdapter(adapter);

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        loadProducts();
    }

    private void loadProducts() {
        dbAdapter = new DatabaseAdapter(getContext()).open();
        MainActivity activity = (MainActivity) getActivity();
        productList = dbAdapter.getFavouriteProducts(activity.sessionManager.getUserId());
        dbAdapter.close();
        adapter.updateProducts(productList);
    }
    @Override
    public void onSendData(Product product) {
        Bundle args = new Bundle();
        if(product != null) {
            args.putLong("productId", product.getId());
        }
        NavController navController = NavHostFragment.findNavController(this);
        navController.navigate(R.id.productFormFragment, args);
    }

    @Override
    public void onMakeFavourite(Product product) {
        dbAdapter = new DatabaseAdapter(getContext()).open();

        product.setIsFavourite(0);
        dbAdapter.updateProduct(product);

        dbAdapter.close();

        loadProducts();
    }
}