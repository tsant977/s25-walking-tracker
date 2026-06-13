package com.example.walkingtrackerapp;

import android.Manifest;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {
    
    private static final int PERMISSION_REQUEST_CODE = 100;
    private Button startButton;
    private Button stopButton;
    private TextView statusTextView;
    private GPSTrackerService gpsTrackerService;
    private boolean isServiceBound = false;
    private boolean isTracking = false;

    private ServiceConnection serviceConnection = new ServiceConnection() {
        @Override
        public void onServiceConnected(ComponentName name, IBinder service) {
            GPSTrackerService.LocalBinder binder = (GPSTrackerService.LocalBinder) service;
            gpsTrackerService = binder.getService();
            isServiceBound = true;
        }

        @Override
        public void onServiceDisconnected(ComponentName name) {
            isServiceBound = false;
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        startButton = findViewById(R.id.startButton);
        stopButton = findViewById(R.id.stopButton);
        statusTextView = findViewById(R.id.statusTextView);

        startButton.setOnClickListener(v -> startWalkingTracking());
        stopButton.setOnClickListener(v -> stopWalkingTracking());
        
        stopButton.setEnabled(false);
        
        // Check and request permissions
        checkAndRequestPermissions();
    }

    private void checkAndRequestPermissions() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                    != PackageManager.PERMISSION_GRANTED
                    || ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION)
                    != PackageManager.PERMISSION_GRANTED) {
                
                ActivityCompat.requestPermissions(this,
                        new String[]{
                                Manifest.permission.ACCESS_FINE_LOCATION,
                                Manifest.permission.ACCESS_COARSE_LOCATION,
                                Manifest.permission.INTERNET
                        },
                        PERMISSION_REQUEST_CODE);
            }
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == PERMISSION_REQUEST_CODE) {
            boolean allPermissionsGranted = true;
            for (int grantResult : grantResults) {
                if (grantResult != PackageManager.PERMISSION_GRANTED) {
                    allPermissionsGranted = false;
                    break;
                }
            }
            
            if (allPermissionsGranted) {
                Toast.makeText(this, "Permissions granted", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Permissions denied. App needs location permissions to work.", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private void startWalkingTracking() {
        if (!arePermissionsGranted()) {
            Toast.makeText(this, "Permissions not granted", Toast.LENGTH_SHORT).show();
            return;
        }

        // Enable GPS
        enableGPS();
        
        // Start GPS tracking service
        Intent serviceIntent = new Intent(this, GPSTrackerService.class);
        startService(serviceIntent);
        bindService(serviceIntent, serviceConnection, Context.BIND_AUTO_CREATE);

        // Open Samsung Health App with Walking Exercise
        openSamsungHealthWalkingExercise();

        isTracking = true;
        updateUI();
        statusTextView.setText("Tracking Started - Walking Exercise Active");
        Toast.makeText(this, "Walking tracking started!", Toast.LENGTH_SHORT).show();
    }

    private void stopWalkingTracking() {
        // Stop GPS tracking service
        if (isServiceBound) {
            unbindService(serviceConnection);
            isServiceBound = false;
        }
        Intent serviceIntent = new Intent(this, GPSTrackerService.class);
        stopService(serviceIntent);

        // Disable GPS
        disableGPS();

        isTracking = false;
        updateUI();
        statusTextView.setText("Tracking Stopped - GPS Disabled");
        Toast.makeText(this, "Walking tracking stopped!", Toast.LENGTH_SHORT).show();
    }

    private void enableGPS() {
        LocationManager locationManager = (LocationManager) getSystemService(Context.LOCATION_SERVICE);
        if (locationManager != null && !locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER)) {
            // Open location settings
            Intent intent = new Intent(android.provider.Settings.ACTION_LOCATION_SOURCE_SETTINGS);
            startActivity(intent);
            Toast.makeText(this, "Please enable GPS", Toast.LENGTH_SHORT).show();
        }
    }

    private void disableGPS() {
        // Note: Modern Android doesn't allow apps to disable GPS directly for security reasons
        // Users must do this manually through settings
        Toast.makeText(this, "GPS will remain enabled for other apps. Disable manually if needed.", Toast.LENGTH_SHORT).show();
    }

    private void openSamsungHealthWalkingExercise() {
        try {
            // Try to open Samsung Health app with walking exercise
            Intent intent = new Intent();
            intent.setComponent(new ComponentName("com.samsung.android.app.shealth", 
                    "com.samsung.android.app.shealth.MainActivity"));
            intent.setAction("com.samsung.android.app.shealth.EXERCISE_DETAIL");
            intent.putExtra("exercise_type", "WALKING");
            intent.putExtra("start_exercise", true);
            startActivity(intent);
        } catch (Exception e) {
            // If specific intent fails, try opening Samsung Health app normally
            try {
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setComponent(new ComponentName("com.samsung.android.app.shealth", 
                        "com.samsung.android.app.shealth.MainActivity"));
                startActivity(intent);
                Toast.makeText(this, "Samsung Health opened. Please select Walking Exercise.", Toast.LENGTH_LONG).show();
            } catch (Exception ex) {
                Toast.makeText(this, "Samsung Health app not found. Please install it.", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private boolean arePermissionsGranted() {
        return ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                == PackageManager.PERMISSION_GRANTED
                && ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION)
                == PackageManager.PERMISSION_GRANTED;
    }

    private void updateUI() {
        startButton.setEnabled(!isTracking);
        stopButton.setEnabled(isTracking);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (isServiceBound) {
            unbindService(serviceConnection);
            isServiceBound = false;
        }
    }
}
