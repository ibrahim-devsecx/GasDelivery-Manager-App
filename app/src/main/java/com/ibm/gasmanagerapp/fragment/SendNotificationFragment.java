package com.ibm.gasmanagerapp.fragment;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;


import com.ibm.gasmanagerapp.databinding.FragmentSendNotificationBinding;
import com.ibm.gasmanagerapp.modules.NotificationModel;
import com.ibm.gasmanagerapp.modules.Request;
import com.ibm.gasmanagerapp.modules.RootModel;
import com.ibm.gasmanagerapp.retrofit.RetrofitApiFCM;
import com.ibm.gasmanagerapp.retrofit.RetrofitClientFCM;
import com.squareup.okhttp.ResponseBody;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class SendNotificationFragment extends Fragment {

    FragmentSendNotificationBinding binding;
    private static final String TAG = "SendNotificationFragmen";
    private ConfirmRequestDialogFragment confirmRequestDialogFragment;

    public SendNotificationFragment() {
        // Required empty public constructor
    }

    public static SendNotificationFragment newInstance() {
        SendNotificationFragment fragment = new SendNotificationFragment();
        return fragment;
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        binding = FragmentSendNotificationBinding.inflate(getLayoutInflater(), container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.btnSendNotification.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String title = binding.etTitleNotificthion.getText().toString();
                String msg = binding.etMsgNotificthion.getText().toString();

                confirmRequestDialogFragment = ConfirmRequestDialogFragment.newInstance(new ConfirmRequestDialogFragment.SetOnClickListenerDialod() {
                    @Override
                    public void onClickConfirmation() {

                        String topc = "users";
                        pushNotification(topc, title, msg);
                        Toast.makeText(getActivity(), "تم الارسال", Toast.LENGTH_SHORT).show();

                        confirmRequestDialogFragment.dismiss();

                    }

                    @Override
                    public void onClickCancel() {

                        confirmRequestDialogFragment.dismiss();

                    }
                });

                confirmRequestDialogFragment.show(getFragmentManager(), null);
            }
        });
    }

    private void pushNotification(String topic, String title, String msg) {


        RootModel rootModel = new RootModel("/topics/" + topic, new NotificationModel(title, msg),new Request());

        RetrofitApiFCM retrofitApiFCM = RetrofitClientFCM.getInstanceRetrofit().create(RetrofitApiFCM.class);
        retrofitApiFCM.sendNotification(rootModel).enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                Log.d(TAG, "onResponse: ");

            }

            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {

            }
        });
    }

}