package com.example.minhaz.drugcenter;

import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.view.View;
import android.content.Intent;

public class MainActivity extends AppCompatActivity {
    private static Button button_sbm;
    private static Button login;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        OnClickButtonListener();
        OnClickButtonListener1();
    }

    private void OnClickButtonListener1() {
        login = (Button)findViewById(R.id.button_login);
        login.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent intent = new Intent("com.example.minhaz.drugcenter.homeactivity");
                        startActivity(intent);
                    }
                }
        );
    }

    public void OnClickButtonListener() {
        button_sbm = (Button)findViewById(R.id.button);
        button_sbm.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent intent = new Intent("com.example.minhaz.drugcenter.singupactivity");
                        startActivity(intent);
                    }
                }
        );

    }
}
