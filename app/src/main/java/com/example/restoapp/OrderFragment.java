package com.example.restoapp;

import android.content.ContentValues;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.text.DecimalFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;

public class OrderFragment extends Fragment {

    ListView foodItems;
    String[] productNames;
    int[] productQty;
    float[] productRates;

    SQLiteDatabase sq;
    DBhelper db;

    TextView tvq,tva;

    TextView itemTotal,GSTtotal,toPay,totalAmount,tableNum;
    Button placeOrder;
    private DatabaseReference mDatabase;
    FirebaseAuth auth;


    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_order, container, false);

        db= new DBhelper(getActivity());
        sq=db.getWritableDatabase();
        foodItems=view.findViewById(R.id.foodItems);
        itemTotal = view.findViewById(R.id.itemTotal);
        GSTtotal = view.findViewById(R.id.GSTTotal);
        toPay = view.findViewById(R.id.toPay);
        totalAmount = view.findViewById(R.id.totalAmount);
        tableNum = view.findViewById(R.id.tableNum);
        placeOrder = view.findViewById(R.id.placeOrderBtn);
        mDatabase = FirebaseDatabase.getInstance().getReference("orderHistory");
        auth = FirebaseAuth.getInstance();



        String col1[]={db.TAB_NUM};
        Cursor c1=sq.query(db.TABLE_NAME1,col1,null,null,null,null,null);
        while (c1.moveToNext()){
            tableNum.setText(c1.getInt(0)+"");
//            Toast.makeText(getContext(), c1.getInt(0)+"", Toast.LENGTH_SHORT).show();
        }



        String col[]={db.SR_NO,db.PRO_NAME,db.PRO_QTY,db.PRO_RATE};
        Cursor c=sq.query(db.TABLE_NAME,col,null,null,null,null,null);

        int i=0;
        while (c.moveToNext()){
            if (c.getInt(2)>0){
                i++;
            }
        }
        productNames=new String[i];
        productQty=new int[i];
        productRates=new float[i];
//        c.moveToFirst();
        c=sq.query(db.TABLE_NAME,col,null,null,null,null,null);
        int j=0;
        while (c.moveToNext()){
            if (c.getInt(2)>0){
                productNames[j]=c.getString(1);
                productQty[j]=c.getInt(2);
                productRates[j]=c.getFloat(3);
                j++;
            }
        }

        if (i>0) {
            ProductsItemsAdapter productsItemsAdapter = new ProductsItemsAdapter(getContext(), productNames, productQty, productRates);
            foodItems.setAdapter(productsItemsAdapter);
            getTotal(productQty,productRates,i);
        }

        placeOrder.setOnClickListener(new View.OnClickListener() {
            @RequiresApi(api = Build.VERSION_CODES.O)
            @Override
            public void onClick(View view) {

                LocalDateTime now = LocalDateTime.now();
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM, dd, yyyy - hh:mm a");
                String date = now.format(formatter);

                FirebaseUser user = auth.getCurrentUser();
                String userId = user.getUid();


                HashMap<String, Object> details = new HashMap<>();
                details.put("status","Pending");
                details.put("Table no",tableNum.getText().toString());
                for (int m=0;m<productNames.length;m++){
                    HashMap<String, Object> prod = new HashMap<>();
                    String rate = String.format("%.2f", productRates[m]);
                    prod.put("rate",rate);
                    prod.put("qty",productQty[m]);
                    details.put(productNames[m],prod);
                }

                mDatabase.child(userId).child(date).setValue(details)
                        .addOnCompleteListener(task -> {
                            if (task.isSuccessful()) {
                                Toast.makeText(getContext(), "Order Placed", Toast.LENGTH_SHORT).show();
                                ContentValues cv=new ContentValues();
                                cv.put(db.PRO_QTY,0);
                                long l=sq.update(db.TABLE_NAME,cv,null,null);
                                startActivity(new Intent(getContext(),OrderHistory.class));
                            } else {
                                Toast.makeText(getContext(), "Order Failed", Toast.LENGTH_SHORT).show();
                            }
                        });

            }
        });

        return view;
    }

    public void getTotal(int[] qty,float[] rate,int size){
        float totalAmo=0;
            for (int k=0;k<size;k++){
                try {
                    totalAmo=totalAmo+(qty[k]*rate[k]);
                }
                catch (Exception e){
                    Toast.makeText(getContext(), e.getMessage(), Toast.LENGTH_SHORT).show();
                }
            }
            DecimalFormat df = new DecimalFormat("#.##");
            itemTotal.setText(df.format(totalAmo)+"");
            float gst=(totalAmo*18)/100;
            GSTtotal.setText(df.format(gst)+"");
            toPay.setText(df.format(totalAmo+gst)+"");
            totalAmount.setText(df.format(totalAmo+gst)+"");
    }
}
