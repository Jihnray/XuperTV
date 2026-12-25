package io.appmetrica.analytics.impl;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C6 extends ResultReceiver {
    public final B6 a;

    public static void a(ResultReceiver resultReceiver, T3 t3) {
        if (resultReceiver != null) {
            Bundle bundle = new Bundle();
            t3.b(bundle);
            resultReceiver.send(1, bundle);
        }
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        this.a.a(i, bundle);
    }

    public C6(Handler handler, B6 b6) {
        super(handler);
        this.a = b6;
    }

    public static void a(ResultReceiver resultReceiver, Kl kl, T3 t3) {
        if (resultReceiver != null) {
            Bundle bundle = new Bundle();
            bundle.putInt("startup_error_key_code", kl.a);
            t3.b(bundle);
            resultReceiver.send(2, bundle);
        }
    }
}
