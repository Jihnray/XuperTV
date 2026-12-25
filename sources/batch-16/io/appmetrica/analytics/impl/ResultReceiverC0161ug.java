package io.appmetrica.analytics.impl;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ug, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ResultReceiverC0161ug extends ResultReceiver {
    public final gg a;

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        if (i == 1) {
            C0031og c0031og = null;
            try {
                byte[] byteArray = bundle.getByteArray("referrer");
                if (byteArray != null && byteArray.length != 0) {
                    c0031og = new C0031og(byteArray);
                }
            } catch (Throwable unused) {
            }
            this.a.a(c0031og);
        }
    }

    public static void a(ResultReceiver resultReceiver, C0031og c0031og) {
        if (resultReceiver != null) {
            Bundle bundle = new Bundle();
            bundle.putByteArray("referrer", c0031og == null ? null : c0031og.a());
            resultReceiver.send(1, bundle);
        }
    }

    public ResultReceiverC0161ug(Handler handler, gg ggVar) {
        super(handler);
        this.a = ggVar;
    }
}
