package com.example.i_cri.ci_gpsms;

import android.content.Context;
import android.location.LocationManager;
import android.os.AsyncTask;
import android.os.Build;
import android.widget.Toast;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.DataOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;


public class SendRequestToServer extends AsyncTask<String[], Integer, Integer> {

    private static final String SERVER_ADDR = "http://192.168.0.115:8080/";
    private Context context;
    private LocationManager locationManager;

    @Override
    protected Integer doInBackground(String[]... url) {
        int response = 0;
        try {
            String[] request = url[0];
            String reqAddr = SERVER_ADDR + request[0];
            String USER_AGENT = "Mozilla/5.0";
            URL obj = new URL(reqAddr);
            HttpURLConnection con = (HttpURLConnection) obj.openConnection();
            con.setRequestMethod(request[1]);
            con.setRequestProperty("User-Agent", USER_AGENT);
            con.setRequestProperty("Content-Type", "application/json");
            con.setRequestProperty("Accept", "application/json");
            con.setDoOutput(true);
            String[] coordinates = getCoordinatesFromParam(request[2]);
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("device", Build.MODEL);
            jsonObject.put("x", Double.parseDouble(coordinates[1]));
            jsonObject.put("y", Double.parseDouble(coordinates[0]));
            DataOutputStream wr = new DataOutputStream(con.getOutputStream());
            wr.writeBytes(jsonObject.toString());
            wr.flush();
            wr.close();
            response = con.getResponseCode();
            con.disconnect();
        } catch (IOException e) {
            e.printStackTrace();
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return response;
    }

    private String[] getCoordinatesFromParam(String s) {
        return s.split(";");
    }

    public void setContext(Context context) {
        this.context = context;
    }

    @Override
    protected void onPostExecute(Integer result) {
        Toast toast;
        if(result == 200) {
            toast = Toast.makeText(context, "Succesfully added position", Toast.LENGTH_SHORT);
        }
        else {
            toast = Toast.makeText(context, "Could not add position", Toast.LENGTH_SHORT);
        }
        toast.show();
    }

    public void setLocationManager(LocationManager locationManager) {
        this.locationManager = locationManager;
    }
}
