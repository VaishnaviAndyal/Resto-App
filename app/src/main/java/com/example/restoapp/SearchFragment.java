package com.example.restoapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.AutoCompleteTextView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class SearchFragment extends Fragment {

    private RecyclerView recyclerView;
    private FoodAdapter foodAdapter;
    private AutoCompleteTextView searchInput;
    private ImageView sreachIcon;

    private List<FoodItem> foodItemList;
    private ArrayAdapter<String> searchAdapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_search, container, false);

        recyclerView = view.findViewById(R.id.recycler_view);
        searchInput = view.findViewById(R.id.search_input);
        sreachIcon = view.findViewById(R.id.search_icon);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        String[] foodItems = {"Burger","Pizza","Pasta","Tacos","Sushi","Salad","Sandwich","Fries","Smoothie","Ice Cream"};
        float[] foodRate={299.59F,399.49F,199.99F,499.59F,299.58F,669.59F,259.25F,80.59F,199.26F,159.25F,59.52F};
        String[] foodDis = {"Delicious grilled chicken burger with fresh lettuce","Cheesy pepperoni pizza with a crispy crust","Creamy Alfredo pasta with mushrooms","Spicy beef tacos with salsa and cheese","Fresh salmon sushi with soy sauce","Healthy Caesar salad with croutons","Grilled cheese sandwich with tomato soup","Crispy french fries with ketchup","Mixed berry smoothie with yogurt","Chocolate fudge ice cream with nuts"};
        String[] foodTime = {"30-35 min","30-35 min","30-35 min","30-35 min","30-35 min","30-35 min","30-35 min","30-35 min","30-35 min","30-35 min",};
        int[] foodImageRes ={R.drawable.burger,R.drawable.pizza,R.drawable.pasta,R.drawable.tacos,R.drawable.sushi,R.drawable.salad,R.drawable.sandwich,R.drawable.fries,R.drawable.smoothie,R.drawable.ice_cream};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                requireContext(),
                android.R.layout.simple_dropdown_item_1line,
                foodItems
        );

        searchInput.setAdapter(adapter);
        searchInput.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                String selectedItem = (String) adapterView.getItemAtPosition(i);
                // Sample Food Data
                foodItemList = new ArrayList<>();
                for (int k=0;k<foodItems.length;k++) {
                    if (foodItems[k]==selectedItem){
                        foodItemList.add(new FoodItem(foodItems[k],foodDis[k],foodTime[k],foodImageRes[k],foodRate[k]));
                    }
                }

                foodAdapter = new FoodAdapter(foodItemList);
                recyclerView.setAdapter(foodAdapter);
            }
        });




        return view;
    }


}
