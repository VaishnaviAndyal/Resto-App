package com.example.restoapp;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import android.widget.TextView;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.Map;

public class OrdersPageAdmin extends Fragment {

    ListView OrdersPageLV;
    private DatabaseReference databaseReference;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_orders_page_admin , container , false);


        databaseReference = FirebaseDatabase.getInstance().getReference("orderHistory");
        OrdersPageLV = view.findViewById(R.id.ordersHistoryAdmin);

        databaseReference.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()){
                    String[] ordersNames,ordersUID,ordersDates,ordersStatus,orderProNames;
                    int[] orderTabNos,orderProQtys;
                    float[] orderProRates,ordertotalAmos;

                    Map<String, Object> orderHistory = (Map<String, Object>) snapshot.getValue();
                    ordersUID = new String[orderHistory.size()];
                    ordersNames = new String[orderHistory.size()];
                    int d=0;
                    for (String uid : orderHistory.keySet()) {
                        ordersUID[d]=uid;
                        d++;
                    }
                    for (int f=0;f<ordersUID.length;f++){
                        DatabaseReference df= FirebaseDatabase.getInstance().getReference("users").child(ordersUID[f]);
                        int finalF = f;
                        df.addListenerForSingleValueEvent(new ValueEventListener() {
                            @Override
                            public void onDataChange(@NonNull DataSnapshot snap) {
                                if (snap.exists()){
                                    ordersNames[finalF]=snap.child("name").toString();
                                }
                            }
                            @Override
                            public void onCancelled(@NonNull DatabaseError error) {

                            }
                        });
                    }

                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });




        return view;
    }
}