package ViewModel;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.model.RestaurantRepository;
import com.example.mrestaurantv1.R;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;

public class MainActivityViewModel extends ViewModel {
    private RestaurantRepository rest;
    public MainActivityViewModel() {
        rest = RestaurantRepository.getInstance();
    }

    public LiveData<Integer> getRestaurantCounter() {
        return rest.getLiveRestaurantsCounter();
    }

}