package com.example.restoapp;
import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.*;
import android.widget.Toast;

public class DBhelper extends SQLiteOpenHelper {
    static final String DB_NAME="custdb";
    //table 1
    static final String TABLE_NAME="product";
    static final String PRO_NAME="pro_name";
    static final String PRO_RATE="pro_rate";
    static final String PRO_QTY="pro_qty";

    //table 2
    static final String TABLE_NAME1="table_no";
    static final String SR_NO="sr_no";
    static final String TAB_NUM="tab_num";
    Context con;
    public DBhelper(Context c){
        super(c,DB_NAME,null,1);
        this.con=c;
    }
    @Override
    public void onCreate(SQLiteDatabase sq) {
        //table 1
        String tab1="create table IF NOT EXISTS "+TABLE_NAME+"("+SR_NO+" int PRIMARY KEY,"+PRO_NAME+" text,"+PRO_QTY+" int,"+PRO_RATE+" float)";
        sq.execSQL(tab1);
        Toast.makeText(con, "Table Created-1", Toast.LENGTH_SHORT).show();
        String[] foodItems = {"Burger","Pizza","Pasta","Tacos","Sushi","Salad","Sandwich","Fries","Smoothie","Ice Cream"};
        float[] foodRate={299.59F,399.49F,199.99F,499.59F,299.58F,669.59F,259.25F,80.59F,199.26F,159.25F,59.52F};
        for (int i=0;i<10;i++){
            ContentValues cv=new ContentValues();
            cv.put(SR_NO,i);
            cv.put(PRO_NAME,foodItems[i]);
            cv.put(PRO_QTY,0);
            cv.put(PRO_RATE,foodRate[i]);
            long l=sq.insert(TABLE_NAME,null,cv);
//            if (l>0)
//                Toast.makeText(con, "inserted "+i, Toast.LENGTH_SHORT).show();
        }

        //table 2
        String tab2="create table IF NOT EXISTS "+TABLE_NAME1+"("+SR_NO+" int PRIMARY KEY,"+TAB_NUM+" int)";
        sq.execSQL(tab2);
//        Toast.makeText(con, "Table Created-2", Toast.LENGTH_SHORT).show();
//
        ContentValues cv=new ContentValues();
        cv.put(SR_NO,1);
        cv.put(TAB_NUM,1);
        long l=sq.insert(TABLE_NAME1,null,cv);
//        if (l>0)
//            Toast.makeText(con, "instred in table 2", Toast.LENGTH_SHORT).show();

    }
    @Override
    public void onUpgrade(SQLiteDatabase sq, int i, int i1) {
    }
}