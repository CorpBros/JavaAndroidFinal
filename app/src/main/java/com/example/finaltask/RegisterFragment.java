package com.example.finaltask;

import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.util.Patterns;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class RegisterFragment extends Fragment {
    DatabaseAdapter dbAdapter;
    EditText editTextEmail, editTextPassword, editTextPasswordConfirm;
    Button buttonRegister;


    public RegisterFragment() {
    }

    public static RegisterFragment newInstance() {
        RegisterFragment fragment = new RegisterFragment();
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
        View view = inflater.inflate(R.layout.fragment_register, container, false);

        dbAdapter = new DatabaseAdapter(getContext()).open();
        editTextEmail = view.findViewById(R.id.editTextRegisterEmail);
        editTextPassword = view.findViewById(R.id.editTextRegisterPassword);
        editTextPasswordConfirm = view.findViewById(R.id.editTextRegisterPasswordConfirm);
        buttonRegister = view.findViewById(R.id.buttonRegister);

        buttonRegister.setOnClickListener(v -> onClickRegister());

        return view;
    }

    public void onClickRegister() {
        String email = editTextEmail.getText().toString().trim();
        String password = editTextPassword.getText().toString().trim();
        String passwordConfirm = editTextPasswordConfirm.getText().toString().trim();

        if(email.isEmpty() || password.isEmpty() || passwordConfirm.isEmpty()) {
            Toast.makeText(getContext(), "Поля не должны быть пустыми", Toast.LENGTH_SHORT).show();
            return;
        }
        if(!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            Toast.makeText(getContext(), "Email некорректен", Toast.LENGTH_SHORT).show();
            return;
        }
        if(password.length() < 6) {
            Toast.makeText(getContext(), "Пароль должен быть не меньше 6 символов", Toast.LENGTH_SHORT).show();
            return;
        }
        if(!password.equals(passwordConfirm)) {
            Toast.makeText(getContext(), "Пароли не совпадают", Toast.LENGTH_SHORT).show();
            return;
        }
        User existingUser = dbAdapter.getUserByEmail(email);
        if(existingUser != null) {
            Toast.makeText(getContext(), "Пользователь с таким email уже существует", Toast.LENGTH_SHORT).show();
            return;
        }

        User user = new User(email, password);

        long id = dbAdapter.insertUser(user);

        LoginActivity activity = (LoginActivity) getActivity();
        activity.moveToMainActivity(id,user.getEmail());
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (dbAdapter != null) {
            dbAdapter.close();
        }
    }
}