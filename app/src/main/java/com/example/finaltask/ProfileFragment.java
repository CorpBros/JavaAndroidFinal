package com.example.finaltask;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

public class ProfileFragment extends Fragment {

    public ProfileFragment() {
    }

    public static ProfileFragment newInstance() {
        ProfileFragment fragment = new ProfileFragment();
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
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        Button buttonLogout = view.findViewById(R.id.buttonLogout);
        buttonLogout.setOnClickListener(v -> onClickLogout());

        TextView textViewProfileEmail = view.findViewById(R.id.textViewProfileEmail);
        TextView textViewProfileId = view.findViewById(R.id.textViewProfileId);

        MainActivity activity = (MainActivity) getActivity();
        textViewProfileEmail.setText("Email: " + activity.sessionManager.getUserEmail());
        textViewProfileId.setText("ID: " + String.valueOf(activity.sessionManager.getUserId()));

        return view;
    }

    private void onClickLogout() {
        MainActivity activity = (MainActivity) getActivity();
        activity.logout();
    }
}