package com.example.restoapp;

import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

public class ProductsItemsAdapter extends BaseAdapter {

    private int quantity;
    SQLiteDatabase sq;
    DBhelper db;

    Context context;
    String[] proName;
    int[] proQty;
    float[] proRate;
    LayoutInflater inflater;
    TextView itemTotal,GSTtotal,toPay;

    public ProductsItemsAdapter(Context context,String[] name,int[] qty,float[] rate){
        this.context=context;
        this.proName=name;
        this.proQty=qty;
        this.proRate=rate;
        inflater=LayoutInflater.from(context);


        db= new DBhelper(context);
        sq=db.getWritableDatabase();
    }

    @Override
    public int getCount() {
        return proName.length;
    }

    @Override
    public Object getItem(int i) {
        return null;
    }

    @Override
    public long getItemId(int i) {
        return 0;
    }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        view=inflater.inflate(R.layout.activity_product_items,null);

        TextView tvName=(TextView) view.findViewById(R.id.proName);
        TextView tvQty=(TextView) view.findViewById(R.id.tvQuantity);
        TextView tvRate=(TextView) view.findViewById(R.id.proAmo);

        tvName.setText(proName[i]);
        tvQty.setText(proQty[i]+"");
        tvRate.setText("₹"+proRate[i]);

        if (Integer.parseInt(tvQty.getText().toString())==0){
         viewGroup.removeView(view);
        }
        view.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(view.getContext(), ProductDetailsActivity.class);
                intent.putExtra("name",tvName.getText().toString());
                intent.putExtra("price", tvRate.getText());
                view.getContext().startActivity(intent);
            }
        });

        return view ;
    }

}