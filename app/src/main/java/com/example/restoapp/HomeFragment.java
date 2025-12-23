package com.example.restoapp;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {

    private RecyclerView recyclerView;
    private FoodAdapter foodAdapter;
    private ViewPager2 viewPager;



    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        // Initialize Views
        recyclerView = view.findViewById(R.id.recyclerView);
        viewPager = view.findViewById(R.id.viewPager);
        String[] foodItems = {"Burger","Pizza","Pasta","Tacos","Sushi","Salad","Sandwich","Fries","Smoothie","Ice Cream"};
        float[] foodRate={299.59F,399.49F,199.99F,499.59F,299.58F,669.59F,259.25F,80.59F,199.26F,159.25F,59.52F};
        String[] foodDis = {"Delicious grilled chicken burger with fresh lettuce","Cheesy pepperoni pizza with a crispy crust","Creamy Alfredo pasta with mushrooms","Spicy beef tacos with salsa and cheese","Fresh salmon sushi with soy sauce","Healthy Caesar salad with croutons","Grilled cheese sandwich with tomato soup","Crispy french fries with ketchup","Mixed berry smoothie with yogurt","Chocolate fudge ice cream with nuts"};
        String[] foodTime = {"30-35 min","30-35 min","30-35 min","30-35 min","30-35 min","30-35 min","30-35 min","30-35 min","30-35 min","30-35 min",};
        int[] foodImageRes ={R.drawable.burger,R.drawable.pizza,R.drawable.pasta,R.drawable.tacos,R.drawable.sushi,R.drawable.salad,R.drawable.sandwich,R.drawable.fries,R.drawable.smoothie,R.drawable.ice_cream};

        // Setup RecyclerView with Sample Data
        List<FoodItem> foodList = new ArrayList<>();

        for(int c=0;c<foodItems.length;c++){
            foodList.add(new FoodItem(foodItems[c],foodDis[c],foodTime[c],foodImageRes[c],foodRate[c]));
        }

//        foodList.add(new FoodItem("Chowringhee", "North Indian", "30-35 min", R.drawable.food1));
//        foodList.add(new FoodItem("LunchBox", "Meals and Thalis", "30-35 min", R.drawable.food2));
//        foodList.add(new FoodItem("Burger", "Delicious grilled chicken burger with fresh lettuce", "30-35 min", R.drawable.burger,foodRate[0]));
//        foodList.add(new FoodItem("Pizza", "Cheesy pepperoni pizza with a crispy crust", "30-35 min", R.drawable.pizza,foodRate[1]));
//        foodList.add(new FoodItem("Pasta", "Creamy Alfredo pasta with mushrooms", "30-35 min", R.drawable.pasta,foodRate[2]));
//        foodList.add(new FoodItem("Tacos", "Spicy beef tacos with salsa and cheese", "30-35 min", R.drawable.tacos,foodRate[3]));
//        foodList.add(new FoodItem("Sushi", "Fresh salmon sushi with soy sauce", "30-35 min", R.drawable.sushi,foodRate[4]));
//        foodList.add(new FoodItem("Salad", "Healthy Caesar salad with croutons", "30-35 min", R.drawable.salad,foodRate[5]));
//        foodList.add(new FoodItem("Sandwich", "Grilled cheese sandwich with tomato soup", "30-35 min", R.drawable.sandwich,foodRate[6]));
//        foodList.add(new FoodItem("Fries", "Crispy french fries with ketchup", "30-35 min", R.drawable.fries,foodRate[7]));
//        foodList.add(new FoodItem("Smoothie", "Mixed berry smoothie with yogurt", "30-35 min", R.drawable.smoothie,foodRate[8]));
//        foodList.add(new FoodItem("Ice Cream", "Chocolate fudge ice cream with nuts", "30-35 min", R.drawable.ice_cream,foodRate[9]));



        foodAdapter = new FoodAdapter(foodList);
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 2));
        recyclerView.setAdapter(foodAdapter);

        // Setup ViewPager Banners
        List<Integer> bannerImages = new ArrayList<>();
        bannerImages.add(R.drawable.banner1);
        bannerImages.add(R.drawable.banner2);
        bannerImages.add(R.drawable.banner3);

        BannerAdapter bannerAdapter = new BannerAdapter(bannerImages);
        viewPager.setAdapter(bannerAdapter);

        return view;
    }
}
