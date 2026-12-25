package fa;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.Looper;
import io.appmetrica.analytics.AppMetricaDefaultValues;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.k;
import v2.g;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class d {
    private static boolean c;
    private static long e;
    private static Context f;
    private static Future<?> h;
    public static final d a = new d();
    private static final BroadcastReceiver b = new a();
    private static String d = "eth0";
    private static ArrayList<fa.a> g = new ArrayList<>();
    private static Handler i = new Handler(Looper.getMainLooper());

    public static final class a extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            k.f(context, "context");
            k.f(intent, "intent");
            String strI = d.a.i();
            if (strI == null) {
                strI = "eth0";
            }
            d.d = strI;
        }

        a() {
        }
    }

    private d() {
    }

    private final void f() {
        Future<?> future = h;
        if (future != null) {
            future.cancel(true);
        }
        h = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String i() {
        Context context = f;
        Object systemService = context != null ? context.getSystemService("connectivity") : null;
        ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
        if (connectivityManager != null) {
            NetworkInfo[] allNetworkInfo = connectivityManager.getAllNetworkInfo();
            k.e(allNetworkInfo, "connectivity.allNetworkInfo");
            int length = allNetworkInfo.length;
            for (int i2 = 0; i2 < length; i2++) {
                if (allNetworkInfo[i2].isConnected()) {
                    String typeName = allNetworkInfo[i2].getTypeName();
                    if (k.a(typeName, "WIFI")) {
                        return "wlan0";
                    }
                    return k.a(typeName, "MOBILE") ? "ippp0" : "eth0";
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l() {
        e = e.a.a();
        try {
            Thread.sleep(200L);
            d dVar = a;
            dVar.o(dVar.m(200L));
            while (true) {
                Thread.sleep(2000L);
                d dVar2 = a;
                dVar2.o(dVar2.m(2000L));
            }
        } catch (InterruptedException unused) {
        }
    }

    private final String m(long j) {
        long j2 = e;
        long jA = e.a.a();
        e = jA;
        long j3 = ((jA - j2) * ((long) AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_IN_DATABASE_COUNT)) / j;
        if (j3 <= 0) {
            return "0B/S";
        }
        boolean z = false;
        if (1 <= j3 && j3 < 1024) {
            z = true;
        }
        if (z) {
            return j3 + "B/S";
        }
        if (j3 >= 1048576) {
            return (j3 / 1048576) + "MB/S";
        }
        return (j3 / 1024) + "KB/S";
    }

    private final void o(final String str) {
        i.post(new Runnable() { // from class: fa.c
            @Override // java.lang.Runnable
            public final void run() {
                d.p(str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(String str) {
        k.f(str, "$speedInfo");
        Iterator<T> it = g.iterator();
        while (it.hasNext()) {
            ((fa.a) it.next()).a(str);
        }
    }

    public final void e(fa.a aVar) {
        k.f(aVar, "listener");
        g("addSpeedListener");
        if (g.isEmpty()) {
            k();
        }
        g.add(aVar);
    }

    public final void j(Context context) {
        k.f(context, "context");
        f = context.getApplicationContext();
    }

    public final void n(fa.a aVar) {
        k.f(aVar, "listener");
        g("removeSpeedListener");
        g.remove(aVar);
        if (g.isEmpty()) {
            f();
        }
    }

    private final void g(String str) {
        if (k.a(Looper.getMainLooper(), Looper.myLooper())) {
            return;
        }
        throw new UnsupportedOperationException("please invoke " + str + " method in main thread");
    }

    private final void k() {
        f();
        h = g.d().schedule(new g.e("speed monitor", new Runnable() { // from class: fa.b
            @Override // java.lang.Runnable
            public final void run() {
                d.l();
            }
        }, true), 0L, TimeUnit.SECONDS);
    }

    public final void h() {
        f();
        g.clear();
        if (c) {
            Context context = f;
            if (context != null) {
                context.unregisterReceiver(b);
            }
            c = false;
        }
    }
}
