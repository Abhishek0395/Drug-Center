package com.example.minhaz.drugcenter;

/**
 * Created by minhaz on 1/2/18.
 */
import com.firebase.client.Firebase;

public class Database extends android.app.Application {

    @Override
    public void onCreate() {
        super.onCreate();
        Firebase.setAndroidContext(this);
    }
}
