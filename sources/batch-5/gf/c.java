package gf;

import android.os.IBinder;
import android.os.ServiceManager;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class c {
    private static IBinder a;
    private static c b;

    public static c a() {
        if (b == null) {
            b = new c();
            a = ServiceManager.getService("SwlNativeService");
        }
        IBinder iBinder = a;
        if (iBinder == null || !iBinder.pingBinder()) {
            a = ServiceManager.getService("SwlNativeService");
        }
        return b;
    }

    public IBinder b() {
        if (a == null) {
            a = ServiceManager.getService("SwlNativeService");
        }
        IBinder iBinder = a;
        if (iBinder == null || !iBinder.pingBinder()) {
            a = ServiceManager.getService("SwlNativeService");
        }
        return a;
    }
}
