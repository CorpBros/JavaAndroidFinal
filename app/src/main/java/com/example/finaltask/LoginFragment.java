package com.example.finaltask;

import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class LoginFragment extends Fragment {
    DatabaseAdapter dbAdapter;
    SessionManager sessionManager;
    EditText editTextEmail, editTextPassword;
    Button buttonLogin;

    public LoginFragment() {
    }

    public static LoginFragment newInstance() {
        LoginFragment fragment = new LoginFragment();
        Bundle args = new Bundle();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_login, container, false);

        dbAdapter = new DatabaseAdapter(getContext()).open();
        editTextEmail = view.findViewById(R.id.editTextLoginEmail);
        editTextPassword = view.findViewById(R.id.editTextLoginPassword);
        buttonLogin = view.findViewById(R.id.buttonLogin);

        buttonLogin.setOnClickListener(v -> onClickLogin());
        return view;
    }

    private void onClickLogin() {
        String email = editTextEmail.getText().toString().trim();
        String password = editTextPassword.getText().toString().trim();

        sessionManager = new SessionManager(getContext());

        User user = dbAdapter.login(email,password);
        if (user != null) {
            LoginActivity activity = (LoginActivity) getActivity();
            activity.moveToMainActivity(user.getId(),user.getEmail());
        } else {
            Toast.makeText(getContext(), "Неверный email или пароль", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (dbAdapter != null) {
            dbAdapter.close();
        }
    }
}