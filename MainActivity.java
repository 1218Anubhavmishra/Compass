package com.example.compass;

import android.Manifest;
import android.content.Context;
import android.content.pm.PackageManager;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;  // 1
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

public class MainActivity extends AppCompatActivity implements SensorEventListener, LocationListener {

    private SensorManager sensorManager;
    private Sensor accelerometer;
    private LocationManager locationManager;
    private TextView gpsText, accelText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);
        gpsText = findViewById(R.id.gps_text);
        accelText = findViewById(R.id.accel_text);

        // --- Accelerometer Setup ---
        sensorManager = (SensorManager) getSystemService(Context.SENSOR_SERVICE);
        accelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
        if (accelerometer != null) {
            sensorManager.registerListener(this, accelerometer, SensorManager.SENSOR_DELAY_NORMAL);
        }
        // --- GPS Setup ---
        locationManager = (LocationManager) getSystemService(Context.LOCATION_SERVICE);
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, 1);
           }
        else {  locationManager.requestLocationUpdates(LocationManager.GPS_PROVIDER, 1000, 1, this);
             }
    } //onCreate ends

    // Accelerometer Data
    @Override
    public void onSensorChanged(SensorEvent event) {
        float x = event.values[0];
        float y = event.values[1];
        float z = event.values[2];
        accelText.setText(String.format("Accel:\nX: %.2f\nY: %.2f\nZ: %.2f", x, y, z));
        }

    // GPS Data
    @Override
    public void onLocationChanged(Location location) {
        gpsText.setText(String.format("GPS:\nLat: %.4f\nLon: %.4f", location.getLatitude(), location.getLongitude()));
        }

    @Override public void onAccuracyChanged(Sensor sensor, int accuracy) {}
    @Override public void onStatusChanged(String provider, int status, Bundle extras) {}

}  // main ends


//    }
//    @Override
//    public void onSensorChanged(SensorEvent sensorEvent) {
//    }
//
//    public void onAccuracyChanged(SensorEvent sensorEvent) {
//    }
