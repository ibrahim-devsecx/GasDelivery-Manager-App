package com.ibm.gasmanagerapp.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.ibm.gasmanagerapp.activitys.DetailsActivity;
import com.ibm.gasmanagerapp.adapters.RequestsAdapter;
import com.ibm.gasmanagerapp.databinding.FragmentRequestsBinding;
import com.ibm.gasmanagerapp.modules.Request;
import com.ibm.gasmanagerapp.setOnClickListenerMap;


import java.util.ArrayList;

public class RequestsFragment extends Fragment {

    private FragmentRequestsBinding binding;
    private static final String TAG = "RequestsFragment";
    RequestsAdapter requestsAdapter;

    public RequestsFragment() {
        // Required empty public constructor
    }

    public static RequestsFragment newInstance() {
        RequestsFragment fragment = new RequestsFragment();
        return fragment;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        binding = FragmentRequestsBinding.inflate(getLayoutInflater(), container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        getRequestsLlist();


        binding.swiperefreshRequests.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                getRequestsLlist();

//                requestsAdapter.notifyDataSetChanged();
                binding.swiperefreshRequests.setRefreshing(false);
            }
        });
    }

    private void getRequestsLlist() {

        DatabaseReference databaseReference = FirebaseDatabase.getInstance().getReference().child("request");

        databaseReference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                ArrayList<Request> requestArrayList = new ArrayList<>();

                for (DataSnapshot dataSnapshot : snapshot.getChildren()) {

                    Request request = dataSnapshot.getValue(Request.class);

                    requestArrayList.add(request);

                }
                binding.progressBar.setVisibility(View.GONE);
                setRequestRecyclerAabter(requestArrayList);

            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Log.w(TAG, "Error: ", error.toException());

            }
        });
    }

    private void setRequestRecyclerAabter(ArrayList<Request> arrayList) {
        RequestsAdapter requestsAdapter = new RequestsAdapter(arrayList, new setOnClickListenerMap() {
            @Override
            public void onClickMap(Request req) {

                Intent intentMap = new Intent(getActivity(), DetailsActivity.class);
                intentMap.putExtra("request", req);
                startActivity(intentMap);
            }
        });
        RecyclerView.LayoutManager layoutManager = new GridLayoutManager(getActivity(), 2);

        binding.rvRequests.setLayoutManager(layoutManager);
        binding.rvRequests.setAdapter(requestsAdapter);
    }
}