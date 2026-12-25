package z9;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class a extends BroadcastReceiver {
    private InterfaceC0002a a;

    /* JADX INFO: renamed from: z9.a$a, reason: collision with other inner class name */
    public interface InterfaceC0002a {
        void a(NetworkInfo networkInfo);

        void b(int i);
    }

    public void a(InterfaceC0002a interfaceC0002a) {
        this.a = interfaceC0002a;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            try {
                WifiManager wifiManager = (WifiManager) context.getSystemService("wifi");
                if (wifiManager == null) {
                    return;
                }
                NetworkInfo networkInfo = connectivityManager.getNetworkInfo(9);
                int rssi = wifiManager.getConnectionInfo().getRssi();
                int i = -200;
                if (rssi != -200) {
                    if (rssi <= 0 && rssi >= -50) {
                        i = 4;
                    } else if (rssi < -50 && rssi >= -70) {
                        i = 3;
                    } else if (rssi < -70 && rssi >= -80) {
                        i = 2;
                    } else if (rssi < -80 && rssi >= -100) {
                        i = 1;
                    }
                }
                InterfaceC0002a interfaceC0002a = this.a;
                if (interfaceC0002a != null) {
                    interfaceC0002a.a(networkInfo);
                    this.a.b(i);
                }
            } catch (NullPointerException e) {
                e.printStackTrace();
            }
        }
    }
}
