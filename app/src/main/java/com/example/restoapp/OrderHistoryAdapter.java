package com.example.restoapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import java.text.DecimalFormat;

public class OrderHistoryAdapter extends BaseAdapter {
    Context context;
    String[] status,proNames,dates;
    float[] totalAmo,proRates;
    int[] proQty,tabNo;
    LayoutInflater inflater;

    public OrderHistoryAdapter (Context context,String[] dates,int[] tabNo,String[] status,float[] totalAmo,String[] proName,int[] proQty,float[] proRates){

        this.context=context;
        this.dates=dates;
        this.tabNo=tabNo;
        this.status=status;
        this.totalAmo=totalAmo;
        this.proNames=proName;
        this.proQty=proQty;
        this.proRates=proRates;
        inflater = LayoutInflater.from(context);

    }

    @Override
    public int getCount() {
        return dates.length;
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
        view = inflater.inflate(R.layout.activity_order_history_items,null);

        TextView tvDate = (TextView) view.findViewById(R.id.orderDate);
        TextView tvStatus = (TextView) view.findViewById(R.id.orderStatus);
        TextView tvTotalAmo = (TextView) view.findViewById(R.id.orderTotalAmo);
        TextView tvTableNo =(TextView) view.findViewById(R.id.tableNo);
        DecimalFormat df = new DecimalFormat("#.##");
        LinearLayout layout = (LinearLayout) view.findViewById(R.id.orderListItems);

        tvDate.setText(dates[i]);
        tvTableNo.setText("Table No. - "+tabNo[i]);
        tvStatus.setText(status[i]);
        tvTotalAmo.setText( "₹"+df.format(totalAmo[i]+(totalAmo[i]*18)/100));

        TextView temp=(TextView) view.findViewById(R.id.temp);

        for (String s: proNames){
            temp.setText(temp.getText().toString()+"-"+s);
        }
        temp.setText(temp.getText().toString()+"\n");


        for (int k=0;k<proNames.length;k++) {

//            RelativeLayout relativeLayout = new RelativeLayout(context);
//            relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(
//                    RelativeLayout.LayoutParams.MATCH_PARENT,
//                    RelativeLayout.LayoutParams.MATCH_PARENT
//            ));
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setLayoutParams(new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.MATCH_PARENT
            ));

            TextView pName = new TextView(context);
            pName.setText(proNames[k] + "  *  " + proQty[k]);
            pName.setPadding(0,0,200,0);
//            pName.setBackgroundColor(R.color.red);

            TextView pAmo = new TextView(context);
            pAmo.setText("₹"+df.format(((proRates[k]+(proRates[k] * 18) / 100)*proQty[k])));
//            pAmo.setBackgroundColor(R.color.black);

//            RelativeLayout.LayoutParams pNameParams = new RelativeLayout.LayoutParams(
//                    RelativeLayout.LayoutParams.WRAP_CONTENT,
//                    RelativeLayout.LayoutParams.WRAP_CONTENT
//            );
//            pNameParams.addRule(RelativeLayout.ALIGN_PARENT_LEFT);
//
//            RelativeLayout.LayoutParams pAmoParams = new RelativeLayout.LayoutParams(
//                    RelativeLayout.LayoutParams.WRAP_CONTENT,
//                    RelativeLayout.LayoutParams.WRAP_CONTENT
//            );
//            pNameParams.addRule(RelativeLayout.ALIGN_PARENT_RIGHT);
//
//            relativeLayout.addView(pName, pNameParams);
//            relativeLayout.addView(pAmo, pAmoParams);
            linearLayout.addView(pName);
            linearLayout.addView(pAmo);

            layout.addView(linearLayout);
        }

        return view;
    }
}
