package io.appmetrica.analytics.impl;

import android.content.Context;
import android.text.TextUtils;
import io.appmetrica.analytics.coreutils.internal.io.FileUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class G1 {
    public final ba a;
    public boolean b;

    public G1() {
        this(new ba());
    }

    public final synchronized long a(Context context) {
        long jOptLong;
        try {
            this.a.getClass();
            String strA = Ka.a(FileUtils.getFileFromAppStorage(context, "metrica_service_settings.dat"));
            if (TextUtils.isEmpty(strA)) {
                jOptLong = 0;
            } else {
                jOptLong = new JSONObject(strA).optLong("delay");
            }
        } catch (Throwable unused) {
        }
        return jOptLong;
    }

    public final void b(Context context) {
        synchronized (this) {
        }
        if (this.b) {
            return;
        }
        long jA = a(context);
        if (jA > 0) {
            try {
                Thread.sleep(jA);
            } catch (Throwable unused) {
            }
        }
        this.b = true;
    }

    public G1(ba baVar) {
        this.b = false;
        this.a = baVar;
    }
}
