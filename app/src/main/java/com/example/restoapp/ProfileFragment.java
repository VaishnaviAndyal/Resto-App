package com.example.restoapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class ProfileFragment extends Fragment {

    private TextView tvUserName, tvUserEmail, orderHistory, myFavorites, signOut;
    private ImageView imgEditProfile;
    private DatabaseReference databaseReference;
    private FirebaseUser currentUser;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        // Initialize UI elements
        tvUserName = view.findViewById(R.id.tvUserName);
        tvUserEmail = view.findViewById(R.id.tvUserEmail);
        imgEditProfile = view.findViewById(R.id.imgEditProfile);
        orderHistory = view.findViewById(R.id.orderHistory);
        myFavorites = view.findViewById(R.id.myFavorites);
        signOut = view.findViewById(R.id.signOut);


        // Firebase Initialization
        currentUser = FirebaseAuth.getInstance().getCurrentUser();
        databaseReference = FirebaseDatabase.getInstance().getReference("Users").child(currentUser.getUid());
        loadUserData();



//         Click Listeners
        imgEditProfile.setOnClickListener(v -> {
           startActivity(new Intent(getActivity(), EditProfileActivity.class));
        });

        orderHistory.setOnClickListener(v ->{
            startActivity(new Intent(getActivity(),OrderHistory.class));
        });

        myFavorites.setOnClickListener(v ->
                Toast.makeText(getContext(), "My Favorite Clicked", Toast.LENGTH_SHORT).show());

        signOut.setOnClickListener(v -> {
            Toast.makeText(getContext(), "Signed Out Successfully", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(getActivity(), SignInActivity.class);
            startActivity(intent);
            getActivity().finish();
            FirebaseAuth.getInstance().signOut();
        });
        return view;
    }

    private void loadUserData() {
        databaseReference.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()) {
                    tvUserName.setText(snapshot.child("name").getValue(String.class));
                    tvUserEmail.setText(snapshot.child("email").getValue(String.class));
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(getActivity(), "Failed to load data", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
