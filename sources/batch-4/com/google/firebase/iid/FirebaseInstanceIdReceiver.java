package com.google.firebase.iid;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.google.firebase.messaging.d0;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class FirebaseInstanceIdReceiver extends w3.b {
    private static Intent g(Context context, String str, Bundle bundle) {
        return new Intent(str).putExtras(bundle);
    }

    @Override // w3.b
    protected int b(Context context, w3.a aVar) {
        try {
            return ((Integer) v4.k.a(new com.google.firebase.messaging.m(context).i(aVar.f()))).intValue();
        } catch (InterruptedException | ExecutionException e8) {
            Log.e("FirebaseMessaging", "Failed to send message to service.", e8);
            return 500;
        }
    }

    @Override // w3.b
    protected void c(Context context, Bundle bundle) {
        Intent intentG = g(context, "com.google.firebase.messaging.NOTIFICATION_DISMISS", bundle);
        if (d0.A(intentG)) {
            d0.s(intentG);
        }
    }
}
