package com.allievo.rideshare;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.location.Address;
import android.location.Geocoder;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentActivity;

import com.allievo.rideshare.Utils.GlobalPreference;
import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.Polyline;
import com.google.android.gms.maps.model.PolylineOptions;
import com.google.maps.android.PolyUtil;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class MainActivity extends FragmentActivity implements OnMapReadyCallback {

    private static final int LOCATION_PERMISSION_CODE = 100;

    private GoogleMap mMap;
    private LatLng startLatLng, endLatLng;
    private Polyline routePolyline;
    private String routerpolyline = "", totDistance = "";

    private FusedLocationProviderClient fusedLocationClient;
    List<LatLng> map_points;
    List<LatLng> main_points;

    String slat, slon, elat, elon;

    final double TOLERANCE = 50;
    private String ip;
    private String user;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        if(getIntent().hasExtra("user")){
            user = getIntent().getStringExtra("user");
        }

        checkLocationPermission();

        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);

        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map);
        mapFragment.getMapAsync(this);

        GlobalPreference preference = new GlobalPreference(this);
        ip = preference.RetriveIP();
    }

    private void checkLocationPermission() {
        if (ContextCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{android.Manifest.permission.ACCESS_FINE_LOCATION},
                    LOCATION_PERMISSION_CODE);
        } else {
            // Permission already granted
//            getUserLocation();
        }
    }

    @Override
    public void onMapReady(@NonNull GoogleMap googleMap) {
        mMap = googleMap;

        getDeviceLocation();

        if (ActivityCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            return;
        }
        mMap.setMyLocationEnabled(true);


        mMap.setOnMapClickListener(latLng -> {
            if (startLatLng == null) {
                startLatLng = latLng;
                mMap.addMarker(new MarkerOptions().position(startLatLng).title("Start Point"));
                slat = String.valueOf(startLatLng.latitude);
                slon = String.valueOf(startLatLng.longitude);
            } else if (endLatLng == null) {
                endLatLng = latLng;
                mMap.addMarker(new MarkerOptions().position(endLatLng).title("End Point"));
                drawRoute(startLatLng, endLatLng);
                elat = String.valueOf(endLatLng.latitude);
                elon = String.valueOf(endLatLng.longitude);
            } else {
                Toast.makeText(this, "Start & End already set!", Toast.LENGTH_SHORT).show();
            }

        });

        loadRoute();
    }

    private void loadRoute() {

        StringRequest stringRequest = new StringRequest(Request.Method.POST, "http://"+ip+"/rideshare/get_route.php", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                Log.d("****", "onResponse: "+response);
                try {
                    JSONObject jsonObject = new JSONObject(response);
                    JSONArray routesArray = jsonObject.getJSONArray("routes");

                    int colorIndex = 0;
                    int[] colors = {Color.BLUE, Color.RED, Color.GREEN, Color.MAGENTA};


                    for (int i = 0; i < routesArray.length(); i++) {
                        JSONArray routeGroup = routesArray.getJSONArray(i);  // first level
                        for (int k = 0; k < routeGroup.length(); k++) {
                            JSONArray routePoints = routeGroup.getJSONArray(k);  // second level

                            List<LatLng> latLngList = new ArrayList<>();

                            for (int j = 0; j < routePoints.length(); j++) {
                                JSONObject point = routePoints.getJSONObject(j);
                                double lat = point.getDouble("lat");
                                double lng = point.getDouble("lng");
                                latLngList.add(new LatLng(lat, lng));
                            }

                            // Draw polyline
                            mMap.addPolyline(new PolylineOptions()
                                    .addAll(latLngList)
                                    .color(colors[colorIndex % colors.length])
                                    .width(6f));
                        }
                    }

                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Log.d("****", "onErrorResponse: "+error);
            }
        });

        RequestQueue queue = Volley.newRequestQueue(this);
        queue.add(stringRequest);

    }

    public void isSeekerRouteOnMainRoute(List<LatLng> seekerRoute, List<LatLng> mainRoutePolyline) {
        /*int matchCount = 0;
        for (LatLng seekerPoint : seekerRoute) {
            if (PolyUtil.isLocationOnPath(seekerPoint, mainRoutePolyline, true, TOLERANCE)) {
                matchCount++;
            }
        }
        double matchRatio = (double) matchCount / seekerRoute.size();
        // Consider match if 80% points lie on the main route
        boolean val = matchRatio >= 0.4;
        Log.d("Route", "isSeekerRouteOnMainRoute: " + val );*/

        StringRequest stringRequest = new StringRequest(Request.Method.POST, "http://192.168.1.6/rideshare/near_routes.php", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                Log.d("****", "onResponse: "+response);
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Log.d("****", "onErrorResponse: "+error);
            }
        }){
            @Nullable
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String, String> params = new HashMap<>();
                params.put("route", routerpolyline);
                return params;
            }
        };

        RequestQueue queue = Volley.newRequestQueue(this);
        queue.add(stringRequest);
    }

    private void getDeviceLocation() {
        try {
            fusedLocationClient.getLastLocation().addOnSuccessListener(this, location -> {
                if (location != null) {
                    LatLng currentLatLng = new LatLng(location.getLatitude(), location.getLongitude());
                    mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(currentLatLng, 15f));
                }
            });
        } catch (SecurityException e) {
            e.printStackTrace();
        }
    }

    private void drawRoute(LatLng origin, LatLng destination) {
        String url = getDirectionsUrl(origin, destination);
        Log.d("drawRoute", "drawRoute: " + url);

        RequestQueue queue = Volley.newRequestQueue(this);
        StringRequest stringRequest = new StringRequest(Request.Method.GET, url,
                response -> {

                    Log.d("drawRoute", "drawRoute: "+response);
                    try {
                        JSONObject jsonResponse = new JSONObject(response);
                        JSONArray routes = jsonResponse.getJSONArray("routes");

                        if (routes.length() > 0) {
                            String encodedPolyline = routes.getJSONObject(0)
                                    .getJSONObject("overview_polyline").getString("points");

                            String distance = routes.getJSONObject(0)
                                    .getJSONArray("legs").getJSONObject(0).getJSONObject("distance").getString("value");

                            List<LatLng> points = decodePolyline(encodedPolyline);
                            map_points = points;

                            if (routePolyline != null) routePolyline.remove();

                            routePolyline = mMap.addPolyline(new PolylineOptions()
                                    .addAll(points)
                                    .width(10)
                                    .color(Color.BLUE));

                            // 🔥 Save this polyline string to your DB!
                            Log.d("POLYLINE", "Encoded Polyline: " + encodedPolyline);
                            routerpolyline = encodedPolyline;
                            totDistance = distance;
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                },
                error -> Log.e("VOLLEY", "Error: " + error.getMessage())
        );

        queue.add(stringRequest);
    }

    private String getDirectionsUrl(LatLng origin, LatLng dest) {
        String str_origin = "origin=" + origin.latitude + "," + origin.longitude;
        String str_dest = "destination=" + dest.latitude + "," + dest.longitude;
        String key = "key=AIzaSyBU_i3PweiP7UreV1i8B7bV_MEC7yRp2jk";

        String url = "https://maps.googleapis.com/maps/api/directions/json?" +
                str_origin + "&" + str_dest + "&" + key;

        Log.d("POLYLINE", "getDirectionsUrl: "+url);
        return url;
    }

    private List<LatLng> decodePolyline(String encoded) {
        List<LatLng> poly = new ArrayList<>();
        int index = 0, len = encoded.length();
        int lat = 0, lng = 0;

        while (index < len) {
            int b, shift = 0, result = 0;

            do {
                b = encoded.charAt(index++) - 63;
                result |= (b & 0x1f) << shift;
                shift += 5;
            } while (b >= 0x20);

            int dlat = ((result & 1) != 0 ? ~(result >> 1) : (result >> 1));
            lat += dlat;

            shift = 0;
            result = 0;

            do {
                b = encoded.charAt(index++) - 63;
                result |= (b & 0x1f) << shift;
                shift += 5;
            } while (b >= 0x20);

            int dlng = ((result & 1) != 0 ? ~(result >> 1) : (result >> 1));
            lng += dlng;

            poly.add(new LatLng((lat / 1E5), (lng / 1E5)));
        }

        return poly;
    }

    public void submitRoute(View view) {

        StringRequest stringRequest = new StringRequest(Request.Method.POST, "http://192.168.1.6/rideshare/add_route.php", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                Toast.makeText(MainActivity.this, ""+response, Toast.LENGTH_SHORT).show();

            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Toast.makeText(MainActivity.this, ""+error, Toast.LENGTH_SHORT).show();
            }
        }){
            @Nullable
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String, String> params = new HashMap<>();
                params.put("route", routerpolyline);
                return params;
            }
        };

        RequestQueue queue = Volley.newRequestQueue(this);
        queue.add(stringRequest);

    }

    public void submit(View view) {

        Intent resultIntent = new Intent();
        resultIntent.putExtra("slat", slat);
        resultIntent.putExtra("slon", slon);
        resultIntent.putExtra("elat", elat);
        resultIntent.putExtra("elon", elon);
        resultIntent.putExtra("from_location", getLocationNameFromLatLng(startLatLng));
        resultIntent.putExtra("to_location", getLocationNameFromLatLng(endLatLng));
        resultIntent.putExtra("routerpolyline", routerpolyline);
        resultIntent.putExtra("totalDistance", totDistance);
        setResult(RESULT_OK, resultIntent);
        finish();

//        isSeekerRouteOnMainRoute(map_points, main_points);

    }

    public String getLocationNameFromLatLng(LatLng latLng) {
        Geocoder geocoder = new Geocoder(MainActivity.this, Locale.getDefault());
        try {
            List<Address> addresses = geocoder.getFromLocation(latLng.latitude, latLng.longitude, 1);
            if (addresses != null && !addresses.isEmpty()) {
                Address address = addresses.get(0);
                return address.getAddressLine(0); // Full address
//                return address.getSubLocality(); // Full address
                // You can also get:
                // address.getLocality() for city
                // address.getAdminArea() for state
                // address.getCountryName() for country
            } else {
                return "Unknown location";
            }
        } catch (Exception e) {
            Log.e("GeocoderError", "Error getting location name", e);
            return "Error getting location";
        }
    }
}