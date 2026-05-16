package com.ibm.gasmanagerapp.activitys;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.ibm.gasmanagerapp.R;
import com.ibm.gasmanagerapp.modules.Manager;


public class SignInActivity extends AppCompatActivity {

    TextInputEditText etPhone;
    AppCompatButton btnSignIn;

    private static final String TAG = "SignInActivity";

    @Override
    protected void onStart() {
        super.onStart();

        if (FirebaseAuth.getInstance().getCurrentUser() != null) {
            Intent intent = new Intent(this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_in);


        etPhone = findViewById(R.id.signIn_et_phone);
        btnSignIn = findViewById(R.id.signIn_btn_signIn);

        btnSignIn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String code = "+97";
                String number = etPhone.getText().toString().trim();

                if (number.isEmpty() || number.length() < 10) {
                    etPhone.setError("Valid number is required");
                    etPhone.requestFocus();
                    return;
                }

                String phoneNumber = code + number;
                isRegistered(phoneNumber);


            }
        });


    }

    private void isRegistered(String managerPhone) {

        DatabaseReference databaseReference = FirebaseDatabase.getInstance().getReference().child("manager");

        databaseReference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                boolean cheak = false;
                for (DataSnapshot dataSnapshot : snapshot.getChildren()) {

                    Manager manager = dataSnapshot.getValue(Manager.class);

                    if (manager.getPhone().equals(managerPhone)) {


                        Intent intent = new Intent(SignInActivity.this, VerifyPhoneActivity.class);
                        intent.putExtra("phoneNumber", managerPhone);
                        startActivity(intent);
                    } else {
                        etPhone.setError("Un Registered");
                        Toast.makeText(getApplicationContext(), "Un manager", Toast.LENGTH_LONG).show();
                    }

                }

            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Log.w(TAG, "Error: ", error.toException());

            }
        });
    }

}