package io.appmetrica.analytics.locationapi.internal;

import android.location.Location;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public interface LocationProvider {
    Location getSystemLocation();

    Location getUserLocation();
}
