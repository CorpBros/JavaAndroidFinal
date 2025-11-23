package com.example.finaltask;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import androidx.recyclerview.widget.RecyclerView;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment implements ProductsRecyclerAdapter.OnFragmentSendDataListener, ProductsRecyclerAdapter.OnFragmentMakeFavouriteListener {
    RecyclerView recyclerView;
    List<Product> productList = new ArrayList<>();
    ProductsRecyclerAdapter adapter;
    DatabaseAdapter dbAdapter;

    TextView textViewNothing;

    public HomeFragment() {
        // Required empty public constructor
    }
    public static HomeFragment newInstance() {
        HomeFragment fragment = new HomeFragment();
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
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        recyclerView = view.findViewById(R.id.recyclerViewProducts);
        adapter = new ProductsRecyclerAdapter(getContext(), productList, this::onSendData, this::onMakeFavourite);

        recyclerView.setAdapter(adapter);

        Button buttonCreate = view.findViewById(R.id.buttonCreate);
        buttonCreate.setOnClickListener(v -> onSendData(null));

        textViewNothing = view.findViewById(R.id.textViewNothing);

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        loadProducts();
        if(!productList.isEmpty()) textViewNothing.setVisibility(View.GONE);
        else textViewNothing.setVisibility(View.VISIBLE);
    }

    private void loadProducts() {
        dbAdapter = new DatabaseAdapter(getContext()).open();
        MainActivity activity = (MainActivity) getActivity();
        productList = dbAdapter.getProducts(activity.sessionManager.getUserId());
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

        if(product.getIsFavourite() == 0) product.setIsFavourite(1);
        else product.setIsFavourite(0);
        dbAdapter.updateProduct(product);

        dbAdapter.close();

        loadProducts();
    }
}