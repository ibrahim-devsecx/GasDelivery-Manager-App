package com.ibm.gasmanagerapp.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.ibm.gasmanagerapp.R;
import com.ibm.gasmanagerapp.modules.Request;
import com.ibm.gasmanagerapp.setOnClickListenerMap;

import java.util.ArrayList;


public class RequestsAdapter extends RecyclerView.Adapter<RequestsAdapter.RequestsViewHolder> {

    ArrayList<Request> requestList;
    private setOnClickListenerMap listenerMap;

    public RequestsAdapter(ArrayList<Request> requestList, setOnClickListenerMap listenerMap) {
        this.requestList = requestList;
        this.listenerMap = listenerMap;
    }

    @NonNull
    @Override
    public RequestsViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.custom_item_request, parent, false);
        RequestsViewHolder requestsViewHolder = new RequestsViewHolder(view);
        return requestsViewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull RequestsViewHolder holder, int position) {

        Request request = requestList.get(position);

        holder.tvMobile.setText(request.getMobileNumber());
        holder.tvDate.setText(request.getDate());
        holder.tvTime.setText(request.getTime());

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                listenerMap.onClickMap(request);
            }
        });

    }

    @Override
    public int getItemCount() {
        return requestList.size();
    }

    class RequestsViewHolder extends RecyclerView.ViewHolder {

        TextView tvName,tvMobile, tvDate, tvTime;
        ImageButton btnMap;

        public RequestsViewHolder(@NonNull View itemView) {
            super(itemView);

            tvMobile = itemView.findViewById(R.id.item_tv_mobile_number);
            tvDate = itemView.findViewById(R.id.item_tv_date);
            tvTime = itemView.findViewById(R.id.item_tv_time);
        }
    }
}
