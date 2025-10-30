package com.example.tarea_mapa_sensor;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;

public class MapHostFragment extends Fragment implements OnMapReadyCallback {

	private GoogleMap googleMap;
	private Marker baseMarker;
	private boolean isMapReady = false;

	@Nullable
	@Override
	public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
		return inflater.inflate(R.layout.fragment_map_host, container, false);
	}

	@Override
	public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
		super.onViewCreated(view, savedInstanceState);
		SupportMapFragment mapFragment = (SupportMapFragment) getChildFragmentManager().findFragmentByTag("support_map");
		if (mapFragment == null) {
			mapFragment = SupportMapFragment.newInstance();
			FragmentTransaction ft = getChildFragmentManager().beginTransaction();
			ft.replace(R.id.map_container, mapFragment, "support_map").commit();
		}
		mapFragment.getMapAsync(this);
	}

	@Override
	public void onMapReady(@NonNull GoogleMap map) {
		this.googleMap = map;
		isMapReady = true;
		googleMap.getUiSettings().setZoomControlsEnabled(true);
		LatLng santaCruz = new LatLng(-17.7833, -63.1821);
		baseMarker = googleMap.addMarker(new MarkerOptions()
				.position(santaCruz)
				.title(getString(R.string.marker_title_static))
				.icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_RED))
		);
		googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(santaCruz, 13f));
	}

	public void updateMarkerMoving(boolean isMoving) {
		if (!isMapReady || baseMarker == null) return;
		if (isMoving) {
			baseMarker.setTitle(getString(R.string.marker_title_moving));
			baseMarker.setIcon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_BLUE));
		} else {
			baseMarker.setTitle(getString(R.string.marker_title_static));
			baseMarker.setIcon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_RED));
		}
		baseMarker.showInfoWindow();
	}
}


