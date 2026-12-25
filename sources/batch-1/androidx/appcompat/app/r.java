package androidx.appcompat.app;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;
import java.util.Calendar;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static r f526d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LocationManager f528b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f529c = new a();

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f530a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f531b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f532c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        long f533d;
        long e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f534f;

        a() {
        }
    }

    static r a(Context context) {
        if (f526d == null) {
            Context applicationContext = context.getApplicationContext();
            f526d = new r(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
        }
        return f526d;
    }

    @SuppressLint({"MissingPermission"})
    private Location b() {
        Location locationC = androidx.core.content.d.b(this.f527a, "android.permission.ACCESS_COARSE_LOCATION") == 0 ? c("network") : null;
        Location locationC2 = androidx.core.content.d.b(this.f527a, "android.permission.ACCESS_FINE_LOCATION") == 0 ? c("gps") : null;
        if (locationC2 == null || locationC == null) {
            return locationC2 != null ? locationC2 : locationC;
        }
        return locationC2.getTime() > locationC.getTime() ? locationC2 : locationC;
    }

    private Location c(String str) {
        try {
            if (this.f528b.isProviderEnabled(str)) {
                return this.f528b.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception e) {
            Log.d("TwilightManager", "Failed to get last known location", e);
            return null;
        }
    }

    private boolean e() {
        return this.f529c.f534f > System.currentTimeMillis();
    }

    private void f(Location location) {
        long j;
        long j2;
        a aVar = this.f529c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        q qVarB = q.b();
        qVarB.a(jCurrentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
        long j3 = qVarB.f523a;
        qVarB.a(jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
        boolean z2 = qVarB.f525c == 1;
        long j4 = qVarB.f524b;
        long j5 = qVarB.f523a;
        boolean z3 = z2;
        qVarB.a(86400000 + jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
        long j6 = qVarB.f524b;
        if (j4 == -1 || j5 == -1) {
            j = 43200000 + jCurrentTimeMillis;
        } else {
            if (jCurrentTimeMillis > j5) {
                j2 = 0 + j6;
            } else {
                j2 = jCurrentTimeMillis > j4 ? 0 + j5 : 0 + j4;
            }
            j = j2 + 60000;
        }
        aVar.f530a = z3;
        aVar.f531b = j3;
        aVar.f532c = j4;
        aVar.f533d = j5;
        aVar.e = j6;
        aVar.f534f = j;
    }

    boolean d() {
        a aVar = this.f529c;
        if (e()) {
            return aVar.f530a;
        }
        Location locationB = b();
        if (locationB != null) {
            f(locationB);
            return aVar.f530a;
        }
        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
        int i = Calendar.getInstance().get(11);
        return i < 6 || i >= 22;
    }

    r(Context context, LocationManager locationManager) {
        this.f527a = context;
        this.f528b = locationManager;
    }
}
