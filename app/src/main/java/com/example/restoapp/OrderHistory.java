package com.example.restoapp;

import android.os.Bundle;
import android.util.Log;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.Map;

public class OrderHistory extends AppCompatActivity {

    ListView orderHis;
    private DatabaseReference databaseReference;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_history);

        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        String userId = user.getUid();

        databaseReference = FirebaseDatabase.getInstance().getReference("orderHistory").child(userId);
        orderHis = findViewById(R.id.orderHis);

        databaseReference.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()){
                    String[] dates,statuses,proNames;
                    int[] tabNos,proQtys;
                    float[] proRates,totalAmos;


                    Map<String, Object> orderData = (Map<String, Object>) snapshot.getValue();
                    dates = new String[orderData.size()];
                    statuses =new String[orderData.size()];
                    tabNos = new int[orderData.size()];
                    totalAmos = new float[orderData.size()];

                    int forStatusDatesTabNoCount=0;

                    for (String date : orderData.keySet()) {
                        int toInitProdutsCount=0;

                        dates[forStatusDatesTabNoCount]=date; //for dates

                        Map<String, Object> orderDetails = (Map<String, Object>) orderData.get(date);

                        int tableNo = Integer.parseInt(orderDetails.get("Table no").toString());
                        tabNos[forStatusDatesTabNoCount]=tableNo;//for table no

                        String status = orderDetails.get("status").toString();
                        statuses[forStatusDatesTabNoCount]=status; // for status


                        for (Map.Entry<String, Object> entry : orderDetails.entrySet()) {
                            String productName = entry.getKey();
                            if (productName.equals("Table no") || productName.equals("status")) {
                                continue;
                            }
                           toInitProdutsCount++;
                        }

                        proNames = new String[toInitProdutsCount];
                        proQtys = new int[toInitProdutsCount];
                        proRates = new float[toInitProdutsCount];

                        int forProductsCount=0;
                        for (Map.Entry<String, Object> entry : orderDetails.entrySet()) {

                            String productName = entry.getKey();  //product names
                            if (productName.equals("Table no") || productName.equals("status")) {
                                continue;
                            }
                            proNames[forProductsCount]=productName;
                            Map<String, Object> productDetails = (Map<String, Object>) entry.getValue();
                            float rate = Float.parseFloat(productDetails.get("rate").toString());  //product rates
                            int quantity = Integer.parseInt(productDetails.get("qty").toString());    //product qtys

                            proRates[forProductsCount]=rate;
                            proQtys[forProductsCount]=quantity;
                            forProductsCount++;
                        }
                        float amo=0;
                        for (int d=0;d<proRates.length;d++) {
                            amo=amo+(proRates[d]*proQtys[d]);
                        }
                        totalAmos[forStatusDatesTabNoCount]=amo;

                        OrderHistoryAdapter orderHistoryAdapter = new OrderHistoryAdapter(getApplicationContext(),dates,tabNos,statuses,totalAmos,proNames,proQtys,proRates);
                        orderHis.setAdapter(orderHistoryAdapter);
                        forStatusDatesTabNoCount++;
                    }
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(OrderHistory.this, "No orders Found....", Toast.LENGTH_SHORT).show();
            }
        });


    }
}