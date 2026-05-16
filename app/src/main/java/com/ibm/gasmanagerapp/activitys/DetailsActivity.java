package com.ibm.gasmanagerapp.activitys;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MapStyleOptions;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.ibm.gasmanagerapp.R;
import com.ibm.gasmanagerapp.modules.Request;
import com.ibm.gasmanagerapp.modules.User;

public class DetailsActivity extends FragmentActivity implements OnMapReadyCallback {

    private GoogleMap map;

    String requestCase;
    private DatabaseReference mDatabase;
    private Request request;

    private TextView tvName, tvMobile, tvGender, tvDate, tvTime;
    RadioGroup rgRequestCase;
    RadioButton rbDelivered, rbUnderway;
    Button btnWhatsApp;

    private static final String TAG = "DetailsActivity";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details);
        // Obtain the SupportMapFragment and get notified when the map is ready to be used.
        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map);
        mapFragment.getMapAsync(this);

        Bundle bundle = getIntent().getExtras();
        request = (Request) bundle.get("request");


        tvName = findViewById(R.id.tv_name);
        tvMobile = findViewById(R.id.tv_mobile_number);
        tvGender = findViewById(R.id.tv_gender);
        tvDate = findViewById(R.id.tv_date);
        tvTime = findViewById(R.id.tv_time);
        rgRequestCase = findViewById(R.id.rg_request_case);
        rbDelivered = findViewById(R.id.rb_delivered);
        rbUnderway = findViewById(R.id.rb_underway);
        btnWhatsApp = findViewById(R.id.btn_whatsApp);
        mDatabase = FirebaseDatabase.getInstance().getReference();

        getUser(request.getMobileNumber());

        tvDate.setText(request.getDate());
        tvTime.setText(request.getTime());

        rgRequestCase.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {


                if (rbDelivered.getId() == checkedId) {
                    requestCase = getString(R.string.rb_delivered);
                    Log.d(TAG, "onCheckedChanged: " + getString(R.string.rb_delivered));
                } else {
                    requestCase = getString(R.string.rb_underway);
                    Log.d(TAG, "onCheckedChanged: " + getString(R.string.rb_underway));

                }

                request.setRequestCase(requestCase);

                upDataRequest(request);
            }
        });

        btnWhatsApp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onClickWhatsApp(request.getMobileNumber());
            }
        });

    }

    @Override
    public void onMapReady(GoogleMap googleMap) {
        map = googleMap;

        map.setMapStyle(MapStyleOptions.loadRawResourceStyle(getApplicationContext(), R.raw.map_style));

        // Add a marker in Sydney and move the camera
        LatLng requestMap = new LatLng(request.getLatitude(), request.getLongitude());
        map.addMarker(new MarkerOptions().position(requestMap).title(request.getMobileNumber()));
        map.moveCamera(CameraUpdateFactory.newLatLng(requestMap));
        map.animateCamera(CameraUpdateFactory.newLatLngZoom(requestMap, 15.0f));
    }

    public void upDataRequest(Request request) {

        mDatabase.child("request").child(request.getRequestId()).setValue(request);
    }

    private void getUser(String userPhone) {
        DatabaseReference databaseReference = FirebaseDatabase.getInstance().getReference().child("users");

        databaseReference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                for (DataSnapshot dataSnapshot : snapshot.getChildren()) {

                    User user = dataSnapshot.getValue(User.class);

                    if (user.getPhone().equals(userPhone)) {

                        tvName.setText(user.getFullName());
                        tvMobile.setText(user.getPhone());
                        tvGender.setText(user.getGender());
                    }

                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Log.w(TAG, "Error: ", error.toException());

            }
        });
    }

    public void onClickWhatsApp(String moble) {


        String phoneNumberWithCountryCode = moble;
        String message = "مرحبا عزيزي المستخدم معك خدمة العملاء تطبيق Gas Delivery";

        startActivity(
                new Intent(Intent.ACTION_VIEW,
                        Uri.parse(
                                String.format("https://api.whatsapp.com/send?phone=%s&text=%s", phoneNumberWithCountryCode, message)
                        )
                )
        );

    }
}