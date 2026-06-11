package com.revin.mapsquiz;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.yandex.mapkit.MapKitFactory;
import com.yandex.mapkit.geometry.Point;
import com.yandex.mapkit.map.CameraPosition;
import com.yandex.mapkit.map.IconStyle;
import com.yandex.mapkit.map.MapObject;
import com.yandex.mapkit.map.MapObjectCollection;
import com.yandex.mapkit.map.MapObjectTapListener;
import com.yandex.mapkit.map.PlacemarkMapObject;
import com.yandex.mapkit.mapview.MapView;
import com.yandex.runtime.image.ImageProvider;
import java.util.HashMap;

public class MapsActivity extends AppCompatActivity {

    private MapView mapView;
    private TextView tvScore;

    private final HashMap<String, Boolean> answers = new HashMap<>();
    private final HashMap<String, PlacemarkMapObject> markers = new HashMap<>();

    // Храним ссылки на слушатели — иначе GC удалит их!
    private final HashMap<String, MapObjectTapListener> tapListeners = new HashMap<>();

    private static final Point MOSCOW   = new Point(55.753688, 37.622037);
    private static final Point PARIS    = new Point(48.856651, 2.351691);
    private static final Point TOKYO    = new Point(35.689487, 139.691711);
    private static final Point NEW_YORK = new Point(40.712776, -74.005974);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        mapView = findViewById(R.id.mapView);
        tvScore = findViewById(R.id.tvScore);

        // Получаем все накопленные ответы из Intent
        answers.put("Москва",   getIntent().getBooleanExtra("Москва",   false));
        answers.put("Париж",    getIntent().getBooleanExtra("Париж",    false));
        answers.put("Токио",    getIntent().getBooleanExtra("Токио",    false));
        answers.put("Нью-Йорк", getIntent().getBooleanExtra("Нью-Йорк", false));

        // Обновляем ответ на последний вопрос
        String answeredCity = getIntent().getStringExtra("answeredCity");
        boolean correct = getIntent().getBooleanExtra("correct", false);
        if (answeredCity != null && correct) {
            answers.put(answeredCity, true);
        }

        mapView.getMap().move(new CameraPosition(
                new Point(30.0, 20.0), 2.0f, 0.0f, 0.0f));

        MapObjectCollection mapObjects = mapView.getMap().getMapObjects();
        addMarker(mapObjects, "Москва",   MOSCOW);
        addMarker(mapObjects, "Париж",    PARIS);
        addMarker(mapObjects, "Токио",    TOKYO);
        addMarker(mapObjects, "Нью-Йорк", NEW_YORK);

        updateScore();
    }

    private void addMarker(MapObjectCollection mapObjects, String city, Point point) {
        PlacemarkMapObject mark = mapObjects.addPlacemark(point);

        boolean answered = Boolean.TRUE.equals(answers.get(city));
        mark.setIcon(ImageProvider.fromResource(this,
                answered ? R.drawable.ic_marker_green : R.drawable.ic_marker_red));
        mark.setIconStyle(new IconStyle().setScale(3.0f));

        // Создаём слушатель и сохраняем ссылку в HashMap!
        MapObjectTapListener listener = new MapObjectTapListener() {
            @Override
            public boolean onMapObjectTap(MapObject mapObject, Point p) {
                openQuiz(city);
                return true;
            }
        };

        tapListeners.put(city, listener);
        mark.addTapListener(listener);
        markers.put(city, mark);
    }

    private void openQuiz(String city) {
        Intent intent = new Intent(MapsActivity.this, QuizActivity.class);
        intent.putExtra("city", city);
        startActivity(intent);
    }

    private void updateScore() {
        int count = 0;
        for (Boolean val : answers.values()) {
            if (Boolean.TRUE.equals(val)) count++;
        }
        tvScore.setText("Правильных ответов: " + count + " / 4");
    }

    @Override
    protected void onStart() {
        super.onStart();
        MapKitFactory.getInstance().onStart();
        mapView.onStart();
    }

    @Override
    protected void onStop() {
        mapView.onStop();
        MapKitFactory.getInstance().onStop();
        super.onStop();
    }
}