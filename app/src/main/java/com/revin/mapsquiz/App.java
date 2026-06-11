package com.revin.mapsquiz;

import android.app.Application;
import com.yandex.mapkit.MapKitFactory;

public class App extends Application {

    @Override
    public void onCreate() {
        super.onCreate();
        MapKitFactory.setApiKey("6eef4d0b-1824-4fe2-a7ce-b77763d21f54");
        MapKitFactory.initialize(this);
    }
}