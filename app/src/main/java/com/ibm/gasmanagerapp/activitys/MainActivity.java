package com.ibm.gasmanagerapp.activitys;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.messaging.FirebaseMessaging;
import com.ibm.gasmanagerapp.R;
import com.ibm.gasmanagerapp.fragment.MapsManagerFragment;
import com.ibm.gasmanagerapp.fragment.RequestsFragment;
import com.ibm.gasmanagerapp.fragment.SendNotificationFragment;


public class MainActivity extends AppCompatActivity {

    FloatingActionButton fabMap;
    BottomNavigationView bottomNavigationBar;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        String topc = "manager";
        subscribeToTopic(topc);

        fabMap = findViewById(R.id.main_fab_map);
        bottomNavigationBar = findViewById(R.id.main_bottom_navigation_bar);

        openFragment(R.id.main_layout_container, new MapsManagerFragment());

        fabMap.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openFragment(R.id.main_layout_container, new MapsManagerFragment());

            }
        });

        bottomNavigationBar.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                switch (item.getItemId()) {
                    case R.id.menu_notifications:
                        openFragment(R.id.main_layout_container, SendNotificationFragment.newInstance());
                        return true;
                    case R.id.menu_request:
                        openFragment(R.id.main_layout_container, RequestsFragment.newInstance());
                        return true;
                }

                return false;
            }
        });
    }

    private void openFragment(int container, Fragment fragment) {
        FragmentManager fm = getSupportFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.replace(container, fragment);
        ft.addToBackStack(null);
        ft.commit();
    }

    private void subscribeToTopic(String topic){
        FirebaseMessaging.getInstance().subscribeToTopic(topic);
    }
}