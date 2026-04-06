package com.ptithcm.broadcastreceiverdemo.activities;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.os.Build;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.ptithcm.broadcastreceiverdemo.R;
import com.ptithcm.broadcastreceiverdemo.receivers.AirplaneModeReceiver;
import com.ptithcm.broadcastreceiverdemo.receivers.BatteryReceiver;
import com.ptithcm.broadcastreceiverdemo.receivers.NetworkChangeReceiver;

public class MainActivity extends AppCompatActivity {
    private NetworkChangeReceiver networkChangeReceiver;
    private BatteryReceiver batteryReceiver;
    private AirplaneModeReceiver airplaneModeReceiver;
    private TextView tvLog;
    private TextView tvNetworkStatus;
    private TextView tvBatteryStatus;
    private TextView tvAirplaneStatus;
    private TextView tvCustomMessage;

    private EditText edtMessage;
    private Button btnSendBroadcast;
    private Button btnOpenSecondActivity;
    private Button btnSendGlobalBroadcast;
    private StringBuilder logBuilder = new StringBuilder();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        initViews();
        networkChangeReceiver = new NetworkChangeReceiver((isConnected, networkType) -> {
            String status = isConnected ? "Ket noi: " + networkType : "Mat ket noi";
            tvNetworkStatus.setText(status);
            tvNetworkStatus.setTextColor(isConnected ? getResources().getColor(R.color.green) : getResources().getColor(R.color.red));
            appendLog("[NETWORK] " + status);
        });

        batteryReceiver = new BatteryReceiver(new BatteryReceiver.OnBatteryChangeListener() {
            @Override
            public void onBatteryChanged(int level, boolean isCharging, String status) {
                String text = "Pin: " + level + "% | " + status;
                tvBatteryStatus.setText(text);
                tvBatteryStatus.setTextColor(level < 20
                        ? getResources().getColor(R.color.red)
                        : getResources().getColor(R.color.green));
                appendLog("[BATTERY] " + text);
            }
        });
        airplaneModeReceiver = new AirplaneModeReceiver(new AirplaneModeReceiver.OnAirplaneModeListener() {
            @Override
            public void onAirplaneModeChanged(boolean isAirplaneModeOn) {
                String status = isAirplaneModeOn ? "BAT" : "TAT";
                tvAirplaneStatus.setText("Che do may bay: " + status);
                tvAirplaneStatus.setTextColor(isAirplaneModeOn
                        ? getResources().getColor(R.color.red)
                        : getResources().getColor(R.color.green));
                appendLog("[AIRPLANE] Che do may bay: " + status);
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    @Override
    protected void onStart() {
        super.onStart();
        IntentFilter networkFilter = new IntentFilter(ConnectivityManager.CONNECTIVITY_ACTION);
        IntentFilter batteryFilter = new IntentFilter(Intent.ACTION_BATTERY_CHANGED);
        IntentFilter airplaneFilter = new IntentFilter(Intent.ACTION_AIRPLANE_MODE_CHANGED);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            registerReceiver(networkChangeReceiver, networkFilter, Context.RECEIVER_NOT_EXPORTED);
            registerReceiver(batteryReceiver, batteryFilter, Context.RECEIVER_NOT_EXPORTED);
            registerReceiver(airplaneModeReceiver, airplaneFilter, Context.RECEIVER_NOT_EXPORTED);
        } else {
            registerReceiver(networkChangeReceiver, networkFilter);
            registerReceiver(batteryReceiver, batteryFilter);
            registerReceiver(airplaneModeReceiver, airplaneFilter);

        }

        appendLog("=== All receivers REGISTERED ===");
    }
    // ============================================================
    //  DIEM MU THEN CHOT:
    //  Phai goi intent.setPackage(getPackageName()) khi gui
    //  Custom Broadcast tren Android 14+.
    //  Neu khong, he thong se CHAN implicit broadcast
    //  va receiver SE KHONG BAO GIO NHAN DUOC!
    // ============================================================
    @Override
    protected void onStop() {
        super.onStop();
        unregisterReceiver(networkChangeReceiver);
        unregisterReceiver(batteryReceiver);
        unregisterReceiver(airplaneModeReceiver);

        appendLog("=== All receivers UNREGISTERED ===");
    }

    void initViews() {
        tvNetworkStatus = findViewById(R.id.tvNetworkStatus);
        tvBatteryStatus = findViewById(R.id.tvBatteryStatus);
        tvAirplaneStatus = findViewById(R.id.tvAirplaneStatus);

        tvLog = findViewById(R.id.tvLog);
    }

    private void appendLog(String message) {
        String time = java.text.DateFormat.getTimeInstance().format(new java.util.Date());
        logBuilder.insert(0, time + " - " + message + "\n");
        tvLog.setText(logBuilder.toString());
    }
}