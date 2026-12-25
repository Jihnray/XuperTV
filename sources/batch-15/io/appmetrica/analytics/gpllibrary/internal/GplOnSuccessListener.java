package io.appmetrica.analytics.gpllibrary.internal;

import android.location.Location;
import android.location.LocationListener;
import v4.f;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
class GplOnSuccessListener implements f<Location> {
    private final LocationListener a;

    public void onSuccess(Location location) {
        this.a.onLocationChanged(location);
    }

    GplOnSuccessListener(LocationListener locationListener) {
        this.a = locationListener;
    }
}
