package com.example.walkingtrackerapp;

import android.Manifest;
import android.app.Service;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import androidx.core.app.ActivityCompat;

public class GPSTrackerService extends Service implements LocationListener {
    
    private static final String TAG = "GPSTrackerService";
    private LocationManager locationManager;
    private static final long MIN_TIME_BETWEEN_UPDATES = 1000; // 1 second
    private static final float MIN_DISTANCE_CHANGE = 0; // 0 meters
    
    private double totalDistance = 0;
    private Location previousLocation = null;
    private long startTime = 0;
    
    private final IBinder binder = new LocalBinder();

    public class LocalBinder extends Binder {
        GPSTrackerService getService() {
            return GPSTrackerService.this;
        }
    }

    @Override
    public void onCreate() {
        super.onCreate();
        locationManager = (LocationManager) getSystemService(LOCATION_SERVICE);
        startTime = System.currentTimeMillis();
        Log.d(TAG, "GPS Tracker Service Created");
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        startGPSTracking();
        return START_STICKY;
    }

    private void startGPSTracking() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED
                && ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {
            Log.e(TAG, "Permissions not granted");
            return;
        }

        try {
            // Request location updates from GPS provider
            locationManager.requestLocationUpdates(
                    LocationManager.GPS_PROVIDER,
                    MIN_TIME_BETWEEN_UPDATES,
                    MIN_DISTANCE_CHANGE,
                    this
            );
            
            // Also request from network provider for better accuracy
            locationManager.requestLocationUpdates(
                    LocationManager.NETWORK_PROVIDER,
                    MIN_TIME_BETWEEN_UPDATES,
                    MIN_DISTANCE_CHANGE,
                    this
            );
            
            Log.d(TAG, "GPS Tracking Started");
        } catch (Exception e) {
            Log.e(TAG, "Error starting GPS tracking: " + e.getMessage());
        }
    }

    @Override
    public void onLocationChanged(Location location) {
        if (location != null) {
            Log.d(TAG, "Location updated: Latitude = " + location.getLatitude() 
                    + ", Longitude = " + location.getLongitude()
                    + ", Accuracy = " + location.getAccuracy());

            // Calculate distance traveled
            if (previousLocation != null) {
                float distance = previousLocation.distanceTo(location);
                if (distance > 0 && distance < 100) { // Ignore anomalies
                    totalDistance += distance;
                    Log.d(TAG, "Distance traveled: " + distance + "m, Total: " + totalDistance + "m");
                }
            }
            previousLocation = location;
        }
    }

    @Override
    public void onStatusChanged(String provider, int status, Bundle extras) {
        Log.d(TAG, "Status changed: " + provider + " - Status: " + status);
    }

    @Override
    public void onProviderEnabled(String provider) {
        Log.d(TAG, "Provider enabled: " + provider);
    }

    @Override
    public void onProviderDisabled(String provider) {
        Log.d(TAG, "Provider disabled: " + provider);
    }

    @Override
    public IBinder onBind(Intent intent) {
        return binder;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        stopGPSTracking();
        Log.d(TAG, "GPS Tracker Service Destroyed");
    }

    private void stopGPSTracking() {
        if (locationManager != null) {
            locationManager.removeUpdates(this);
        }
        
        long endTime = System.currentTimeMillis();
        long durationSeconds = (endTime - startTime) / 1000;
        
        Log.d(TAG, "GPS Tracking Stopped");
        Log.d(TAG, "Total Distance: " + totalDistance + " meters");
        Log.d(TAG, "Duration: " + durationSeconds + " seconds");
    }

    public double getTotalDistance() {
        return totalDistance;
    }

    public long getTrackingDuration() {
        return (System.currentTimeMillis() - startTime) / 1000;
    }
}
