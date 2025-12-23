package com.example.restoapp;

import android.content.ContentValues;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class ProductDetailsActivity extends AppCompatActivity {
    private ImageView productImage;
    private TextView productName, productDescription, productPrice;
    private TextView tvQuantity;
    private int quantity;
    SQLiteDatabase sq;
    DBhelper db;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_details);
        Intent intent = getIntent();
        String name = intent.getStringExtra("name");

        // Initialize views
        productImage = findViewById(R.id.product_image);
        productName = findViewById(R.id.product_name);
        productDescription = findViewById(R.id.product_description);
        productPrice = findViewById(R.id.product_price);

        db= new DBhelper(this);
        sq=db.getWritableDatabase();

        tvQuantity = findViewById(R.id.tvQuantity);
        TextView btnMinus = findViewById(R.id.btnMinus);
        TextView btnPlus = findViewById(R.id.btnPlus);

        btnMinus.setOnClickListener(v -> {
        quantity=Integer.parseInt(tvQuantity.getText().toString());
            if (quantity > 0) {
                quantity--;
                updateQty(quantity,name);
                showQty(name);
//                tvQuantity.setText(String.valueOf(quantity));
            }
        });

        btnPlus.setOnClickListener(v -> {
        quantity=Integer.parseInt(tvQuantity.getText().toString());
            quantity++;
            updateQty(quantity,name);
            showQty(name);
//            tvQuantity.setText(String.valueOf(quantity));
        });

        // Get Data from Intent
        if (intent != null) {
//            String name = intent.getStringExtra("name");
            String description = intent.getStringExtra("description");
            String price = intent.getStringExtra("price");
            int imageResId = intent.getIntExtra("image",R.drawable.food1);
            showQty(name);

            // Set Data to Views
            productName.setText(name);
            productDescription.setText(description);
//            productPrice.setText("₹" + price);
            productImage.setImageResource(imageResId);
        }
    }

    private void updateQty(int qty,String name){
        ContentValues cv=new ContentValues();
        cv.put(db.PRO_QTY,qty);
        long l=sq.update(db.TABLE_NAME,cv,db.PRO_NAME + "=?", new String[]{name});
    }

    private void showQty(String name){
        String col[]={db.PRO_QTY,db.PRO_RATE};
        Cursor c=sq.query(db.TABLE_NAME,col,db.PRO_NAME+"=?", new String[]{name},null,null,null);
        while (c.moveToNext()){
            tvQuantity.setText(c.getInt(0)+"");
            productPrice.setText("₹" +c.getFloat(1));
        }
    }
}
