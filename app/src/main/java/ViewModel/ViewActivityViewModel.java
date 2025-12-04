package ViewModel;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import com.example.model.Restaurant;
import com.example.model.RestaurantRepository;
import com.example.mrestaurantv1.R;

import java.util.List;


public class ViewActivityViewModel extends ViewModel {
    private RestaurantRepository rest;
    public ViewActivityViewModel(){
        rest= RestaurantRepository.getInstance();
    }
    public LiveData<List<Restaurant>> shoeRestaurantsList(){
        return rest.getRestaurantsList();
}

}