package com.google.android.gms.measurement;

import android.content.Context;
import android.content.Intent;
import r4.j;
import r4.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class AppMeasurementReceiver extends d0.a implements j {
    private k c;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (this.c == null) {
            this.c = new k(this);
        }
        this.c.a(context, intent);
    }

    @Override // r4.j
    public void a(Context context, Intent intent) {
        d0.a.c(context, intent);
    }
}
