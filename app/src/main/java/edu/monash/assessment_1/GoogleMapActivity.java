package edu.monash.assessment_1;

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;

import android.location.Address;
import android.location.Geocoder;
import android.os.Build;
import android.os.Bundle;
import android.widget.Toast;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.material.snackbar.Snackbar;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import edu.monash.assessment_1.databinding.ActivityGoogleMapBinding;

public class GoogleMapActivity extends FragmentActivity implements OnMapReadyCallback {
    private GoogleMap mMap;
    private ActivityGoogleMapBinding binding;
    private String countryToFocus;
    private SupportMapFragment mapFragment;
    private Geocoder geocoder;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityGoogleMapBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        countryToFocus = getIntent().getExtras().getString("eventLocation", "defaultValue");

        mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map);
        mapFragment.getMapAsync(this);
    }

    /**
     * Manipulates the map once available.
     * This callback is triggered when the map is ready to be used.
     * This is where we can add markers or lines, add listeners or move the camera. In this case,
     * we just add a marker near Sydney, Australia.
     * If Google Play services is not installed on the device, the user will be prompted to install
     * it inside the SupportMapFragment. This method will only be triggered once the user has
     * installed Google Play services and returned to the app.
     */

    @Override
    public void onMapReady(GoogleMap googleMap) {
        mMap = googleMap;
        mMap.setMapType(GoogleMap.MAP_TYPE_HYBRID);

        findCountryMoveCamera();

        mMap.setOnMapClickListener(new GoogleMap.OnMapClickListener(){
            @Override
            public void onMapClick(@NonNull LatLng latLng) {
                String msg;
                List<Address> latlongToAddressList = new ArrayList<>();

                try {
                    latlongToAddressList = geocoder.getFromLocation(latLng.latitude, latLng.longitude, 1);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }

                if (latlongToAddressList.isEmpty()) {
                    msg = "Sorry! No country is found at this location!";
                } else {
                    android.location.Address address = latlongToAddressList.get(0);
                    String selectedCountryName = address.getCountryName();
                    if (selectedCountryName != null) {
                        msg = "The selected country is " + address.getCountryName();
                    } else {
                        msg = "Sorry! No country is found at this location!";
                    }
                }
                Toast.makeText(GoogleMapActivity.this, msg, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void findCountryMoveCamera() {
        geocoder = new Geocoder(this, Locale.getDefault());
        List<Address> nameToAddressList;
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                nameToAddressList = geocoder.getFromLocationName(countryToFocus, 1);
                if (!nameToAddressList.isEmpty()) {
                    LatLng newAddressLocation = new LatLng(nameToAddressList.get(0).getLatitude(), nameToAddressList.get(0).getLongitude());

                    String categoryName = getIntent().getExtras().getString("categoryName", "defaultValue");
                    mMap.addMarker(new MarkerOptions().position(newAddressLocation).title(categoryName));

                    mMap.moveCamera(CameraUpdateFactory.newLatLng(newAddressLocation));

                    mMap.animateCamera(CameraUpdateFactory.zoomTo(10));
                } else {
                    // If category's location is not found, move the camera to Australia (default location)
                    LatLng defaultLocation = new LatLng(-25.375160042224046, 133.81148236757613);
                    mMap.moveCamera(CameraUpdateFactory.newLatLng(defaultLocation));
                    Toast.makeText(this, "Category address not found", Toast.LENGTH_SHORT).show();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}