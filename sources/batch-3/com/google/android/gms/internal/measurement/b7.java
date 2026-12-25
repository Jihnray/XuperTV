package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.StrictMode;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b7 implements h6 {
    private static final Map b = new l.a();
    private final SharedPreferences a;

    @Override // com.google.android.gms.internal.measurement.h6
    public final Object a(String str) {
        throw null;
    }

    static synchronized void c() {
        Map map = b;
        Iterator it = map.values().iterator();
        if (it.hasNext()) {
            SharedPreferences sharedPreferences = ((b7) it.next()).a;
            throw null;
        }
        map.clear();
    }

    static b7 b(Context context, String str, Runnable runnable) {
        b7 b7Var;
        if (!y5.b()) {
            synchronized (b7.class) {
                b7Var = (b7) b.get(null);
                if (b7Var == null) {
                    StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    try {
                        throw null;
                    } catch (Throwable th) {
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                        throw th;
                    }
                }
            }
            return b7Var;
        }
        throw null;
    }
}
