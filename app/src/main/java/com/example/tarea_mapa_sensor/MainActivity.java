package com.example.tarea_mapa_sensor;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements AccelerometerFragment.MotionEventsHandler {

	private MapHostFragment mapHostFragment;

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		EdgeToEdge.enable(this);
		setContentView(R.layout.activity_main);
		ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
			Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
			v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
			return insets;
		});

		if (savedInstanceState == null) {
			AccelerometerFragment accelerometerFragment = new AccelerometerFragment();
			mapHostFragment = new MapHostFragment();
			getSupportFragmentManager().beginTransaction()
					.replace(R.id.container_accelerometer, accelerometerFragment, "accelerometer")
					.replace(R.id.container_map, mapHostFragment, "map_host")
					.commit();
		} else {
			mapHostFragment = (MapHostFragment) getSupportFragmentManager().findFragmentByTag("map_host");
		}
	}

	@Override
	public void onMotionStateChanged(boolean isMoving) {
		if (mapHostFragment == null) return;
		mapHostFragment.updateMarkerMoving(isMoving);
	}
}