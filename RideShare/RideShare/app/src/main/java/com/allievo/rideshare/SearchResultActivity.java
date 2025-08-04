package com.allievo.rideshare;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.allievo.rideshare.ModelClass.RideSearch;
import com.allievo.rideshare.Utils.GlobalPreference;
import com.allievo.rideshare.adapter.RideSearchAdapter;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class SearchResultActivity extends AppCompatActivity {

    private RecyclerView searchResultRV;
    private ArrayList<RideSearch> rideSearchArrayList;
    private String ip;
    private TextView textStart, textEnd, textPrice;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search_result);

        GlobalPreference preference = new GlobalPreference(this);
        ip = preference.RetriveIP();

        initViews();

        Bundle bundle = getIntent().getExtras();
        if (bundle != null) {
            String from_location = bundle.getString("from_location");
            String to_location = bundle.getString("to_location");
            String slat = bundle.getString("slat");
            String slon = bundle.getString("slon");
            String elat = bundle.getString("elat");
            String elon = bundle.getString("elon");
            String distance = bundle.getString("distance");
            String routerpolyline = bundle.getString("routerpolyline");
            String response = bundle.getString("response");

            float petrolPrice = 106f;
            float mileage = 14f;
            float distanceInMeters = Float.parseFloat(distance); // distance as String
            float distanceInKm = distanceInMeters / 1000f;

            float fuelNeeded = distanceInKm / mileage;
            float price = fuelNeeded * petrolPrice;
            float profitMargin = 0.20f; // 20%
            float finalPrice = price * (1 + profitMargin);

            String Price = String.format("%.2f", finalPrice);

            textStart.setText(String.format("From : %s", from_location));
            textEnd.setText(String.format("To : %s", to_location));
            textPrice.setText(String.format("To : %s rs", Price));

            loadSearchResults(response, from_location, to_location, slat, slon, elat, elon, routerpolyline, distance, Price);
        }

    }

    private void loadSearchResults(String response, String from_location, String to_location, String slat, String slon, String elat, String elon, String routerpolyline, String distance, String price) {

        rideSearchArrayList = new ArrayList<>();

        try {
            JSONObject jsonObject = new JSONObject(response);
            JSONArray jsonArray = jsonObject.getJSONArray("matches");
            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject object = jsonArray.getJSONObject(i);
                String id = object.getString("id");
                String from_loc = object.getString("start");
                String to_loc = object.getString("end");
                String date_time = object.getString("date_time");
                String seats = object.getString("seats");

                rideSearchArrayList.add(new RideSearch(id, from_loc, to_loc, date_time, seats));
            }

            RideSearchAdapter adapter = new RideSearchAdapter(this,
                    rideSearchArrayList,
                    from_location, to_location, slat, slon, elat, elon, routerpolyline, distance, price);
            searchResultRV.setAdapter(adapter);

        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    private void initViews() {

        searchResultRV = findViewById(R.id.searchResultRecyclerView);
        LinearLayoutManager layoutManager = new LinearLayoutManager(this);
        searchResultRV.setLayoutManager(layoutManager);

        textStart = findViewById(R.id.textStart);
        textEnd = findViewById(R.id.textEnd);
        textPrice = findViewById(R.id.textPrice);

    }
}