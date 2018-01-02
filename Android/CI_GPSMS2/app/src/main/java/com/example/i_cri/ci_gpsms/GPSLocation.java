package com.example.i_cri.ci_gpsms;

import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.os.Bundle;
import android.widget.Toast;


public class GPSLocation implements LocationListener {
    private Context context;
    private Location location;
    private boolean monitorStatus;

    @Override
    public void onLocationChanged(Location location) {
        this.location = location;
        if(this.monitorStatus) {
            SendRequestToServer sendRequestToServer = new SendRequestToServer();
            sendRequestToServer.setContext(context);
            String[] request = {"add-new-position", "POST", this.getLocation().getLongitude()+";"+this.getLocation().getLatitude()};
            sendRequestToServer.execute(request);
        }
    }

    @Override
    public void onStatusChanged(String provider, int status, Bundle extras) {

    }

    @Override
    public void onProviderEnabled(String provider) {
        Toast toast = Toast.makeText(context, "Provider enabled", Toast.LENGTH_SHORT);
        toast.show();
    }

    @Override
    public void onProviderDisabled(String provider) {
        Toast toast = Toast.makeText(context, "Provider disabled", Toast.LENGTH_SHORT);
        toast.show();
    }

    public void setContext(Context context) {
        this.context = context;
    }

    public Location getLocation() {
        return this.location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

    public boolean isMonitorStatus() {
        return monitorStatus;
    }

    public void setMonitorStatus(boolean monitorStatus) {
        this.monitorStatus = monitorStatus;
    }
}
