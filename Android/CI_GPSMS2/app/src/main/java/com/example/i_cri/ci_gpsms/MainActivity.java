package com.example.i_cri.ci_gpsms;

import android.Manifest;
import android.annotation.TargetApi;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.app.ActivityCompat;
import android.support.v4.content.ContextCompat;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.Toolbar;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {
    Button send_position;
    Context context;
    int permissionsRespCode;
    GPSLocation gpsLocation;
    Button start_monitoring;
    Button stop_monitoring;

    double currentLatitude;
    double currentLongitude;

    ProgressDialog dialog;

    LocationManager locationManager;

    @TargetApi(Build.VERSION_CODES.M)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        context = getApplicationContext();
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        send_position = (Button) findViewById(R.id.send_position);
        start_monitoring = (Button) findViewById(R.id.start_monitoring);
        stop_monitoring = (Button) findViewById(R.id.stop_monitoring);
        stop_monitoring.setEnabled(false);
        gpsLocation = new GPSLocation();
        gpsLocation.setContext(context);
        LocationManager locationManager = (LocationManager) getSystemService(Context.LOCATION_SERVICE);
        if (ContextCompat.checkSelfPermission(getApplicationContext(), Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ContextCompat.checkSelfPermission(getApplicationContext(), Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION}, permissionsRespCode);
        }
        locationManager.requestLocationUpdates(LocationManager.GPS_PROVIDER, 10000, 5, gpsLocation);
        Location location = locationManager.getLastKnownLocation(LocationManager.PASSIVE_PROVIDER);
        gpsLocation.setLocation(location);
        addListeners();
    }

    private void addListeners() {
        send_position.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View arg0) {
                SendRequestToServer sendRequestToServer = new SendRequestToServer();
                sendRequestToServer.setContext(context);
                String[] request = {"add-new-position", "POST", currentLongitude+";"+currentLatitude};
                sendRequestToServer.execute(request);
            }
        });
        start_monitoring.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View arg0) {
                dialog = ProgressDialog.show(MainActivity.this, "Loading!", "Getting location!");
//                gpsLocation.setMonitorStatus(true);
                locationManager = (LocationManager) context.getSystemService(LOCATION_SERVICE);

                if (locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER)) {
                    GetLocation.LocationResultReceived locationResult = new GetLocation.LocationResultReceived() {
                        @Override
                        public void locationReceived(Location location) {
                            dialog.dismiss();
                            currentLatitude = location.getLatitude();
                            currentLongitude = location.getLongitude();


                        }
                    };
                    GetLocation getLocation = new GetLocation(MainActivity.this, locationResult);
                } else {

                }
                start_monitoring.setEnabled(false);
                stop_monitoring.setEnabled(true);
            }
        });
        stop_monitoring.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View arg0) {
                gpsLocation.setMonitorStatus(false);
                start_monitoring.setEnabled(true);
                stop_monitoring.setEnabled(false);
            }
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Handle action bar item clicks here. The action bar will
        // automatically handle clicks on the Home/Up button, so long
        // as you specify a parent activity in AndroidManifest.xml.
        int id = item.getItemId();

        //noinspection SimplifiableIfStatement
        if (id == R.id.action_settings) {
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode,
                                           String[] permissions,
                                           int[] grantResults){

    }
}
