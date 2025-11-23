package com.example.finaltask;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import java.time.LocalDate;

public class ProductFormFragment extends Fragment {

    private EditText editTextFormTitle, editTextFormDescription, editTextFormPrice;
    private Button buttonSave, buttonDelete;
    private DatabaseAdapter dbAdapter;
    private Product currentProduct = new Product();
    private boolean isEditMode = false;
    TextView textViewDate;

    public ProductFormFragment() {}

    public static ProductFormFragment newInstance(String param1, String param2) {
        ProductFormFragment fragment = new ProductFormFragment();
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
        View view = inflater.inflate(R.layout.fragment_product_form, container, false);
        editTextFormTitle = view.findViewById(R.id.editTextFormTitle);
        editTextFormDescription = view.findViewById(R.id.editTextFormDescription);
        editTextFormPrice = view.findViewById(R.id.editTextFormPrice);
        buttonSave = view.findViewById(R.id.buttonSave);
        buttonDelete = view.findViewById(R.id.buttonDelete);
        textViewDate = view.findViewById(R.id.textViewDate);

        dbAdapter = new DatabaseAdapter(getContext()).open();

        if (getArguments() != null && getArguments().containsKey("productId")) {
            long productId = getArguments().getLong("productId");
            currentProduct = dbAdapter.getProduct(productId);
            if (currentProduct != null) {
                isEditMode = true;
                editTextFormTitle.setText(currentProduct.getTitle());
                editTextFormDescription.setText(currentProduct.getDescription());
                editTextFormPrice.setText(String.valueOf(currentProduct.getPrice()));
                buttonDelete.setVisibility(View.VISIBLE);
                textViewDate.setVisibility(View.VISIBLE);
                textViewDate.setText("Created at: " + currentProduct.getCreatedAt());
            }
        }

        buttonDelete.setOnClickListener(v -> onClickDelete());
        buttonSave.setOnClickListener(v -> onClickSave());

        return view;
    }

    public void onClickDelete() {
        dbAdapter.deleteProduct(currentProduct.getId());

        dbAdapter.close();

        NavController navController = NavHostFragment.findNavController(this);
        navController.popBackStack();
    }

    public void onClickSave() {
        String title = editTextFormTitle.getText().toString().trim();
        String description = editTextFormDescription.getText().toString().trim();
        String priceStr = editTextFormPrice.getText().toString().trim();

        int price;
        try {
            price = Integer.parseInt(priceStr);
        } catch (NumberFormatException e) {
            Toast.makeText(getContext(), "Введите корректную цену", Toast.LENGTH_SHORT).show();
            return;
        }

        currentProduct.setTitle(title);
        currentProduct.setDescription(description);
        currentProduct.setPrice(price);
        if (isEditMode) {
            dbAdapter.updateProduct(currentProduct);
        } else {
            MainActivity activity = (MainActivity) getActivity();
            currentProduct.setUserId(activity.sessionManager.getUserId());

            String today = LocalDate.now().toString();
            currentProduct.setCreatedAt(today);

            currentProduct.setIsFavourite(0);

            dbAdapter.insertProduct(currentProduct);
        }

        dbAdapter.close();

        NavController navController = NavHostFragment.findNavController(this);
        navController.popBackStack();
    }
}