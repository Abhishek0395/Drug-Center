package com.example.minhaz.drugcenter;

import android.content.Intent;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import com.firebase.client.DataSnapshot;
import com.firebase.client.Firebase;
import com.firebase.client.FirebaseError;
import com.firebase.client.ValueEventListener;

public class singupactivity extends AppCompatActivity {
    private static Button button1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_singupactivity);
        OnClickButtonListener();
    }
    public void OnClickButtonListener() {
        button1 = (Button)findViewById(R.id.button2);
        button1.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent intent = new Intent("com.example.minhaz.drugcenter.homeactivity");
                        startActivity(intent);
                    }
                }
        );

    }
}
