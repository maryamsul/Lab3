package ViewModel;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.mrestaurantv1.R;
import com.example.model.RestaurantRepository;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.example.model.Restaurant;

public class AddActivityViewModel extends ViewModel {
    private RestaurantRepository rest;
    public AddActivityViewModel(){
        rest= RestaurantRepository.getInstance();
    }
    public LiveData <Boolean> addRestaurant(Restaurant restaurant){
        MutableLiveData<Boolean> result = new MutableLiveData<>();
        try{
            rest.addRestaurant(restaurant);
            result.setValue(true);
        }catch(Exception e){
            e.printStackTrace();
            result.setValue(false);
        }
    return result;
    }

}
