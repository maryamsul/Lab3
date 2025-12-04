package com.example.model;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import java.util.ArrayList;
import java.util.List;

public class RestaurantRepository {
    //two MutableLive
    private MutableLiveData<List<Restaurant>> restaurantsList;
    private MutableLiveData<Integer> counter;
    private ArrayList<Restaurant> restaurants;
    public LiveData<List<Restaurant>> getRestaurantsList(){
        return restaurantsList;
    }
    public LiveData<Integer> getLiveRestaurantsCounter(){
        return counter;
    }

    public void addRestaurant(Restaurant restaurant) {
        //add method
        //liovedata.setValue
/// ///set method .getsize from list
        restaurantsList.setValue(restaurants);
        counter.setValue(restaurants.size());
    }


    private static RestaurantRepository Rest ; // for the instrance
    private RestaurantRepository(){

        restaurants= new ArrayList<>();

        restaurantsList= new MutableLiveData<>();
        restaurantsList.setValue(restaurants);

        counter= new MutableLiveData<>();
        counter.setValue(0);


        //we do private to not make 2 instances,m i need all activities tosare one isntance on Repostiro
    }
    // we do statuc to get from
    //here we did public instnae to make it sharable, static to be same method to call, should be static too
    public static RestaurantRepository getInstance(){
        if (Rest == null) Rest= new RestaurantRepository();
        return Rest;
    }





}
