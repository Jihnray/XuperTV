package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.database.ContentObserver;
import android.util.Log;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class k6 implements h6 {
    private static k6 c;

    @Nullable
    private final Context a;

    @Nullable
    private final ContentObserver b;

    private k6() {
        this.a = null;
        this.b = null;
    }

    private k6(Context context) {
        this.a = context;
        j6 j6Var = new j6(this, null);
        this.b = j6Var;
        context.getContentResolver().registerContentObserver(w5.a, true, j6Var);
    }

    static k6 b(Context context) {
        k6 k6Var;
        synchronized (k6.class) {
            if (c == null) {
                c = androidx.core.content.d.b(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0 ? new k6(context) : new k6();
            }
            k6Var = c;
        }
        return k6Var;
    }

    static synchronized void e() {
        Context context;
        k6 k6Var = c;
        if (k6Var != null && (context = k6Var.a) != null && k6Var.b != null) {
            context.getContentResolver().unregisterContentObserver(c.b);
        }
        c = null;
    }

    @Override // com.google.android.gms.internal.measurement.h6
    @Nullable
    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public final String a(final String str) {
        Context context = this.a;
        if (context != null && !y5.a(context)) {
            try {
                return (String) f6.a(new g6() { // from class: com.google.android.gms.internal.measurement.i6
                    @Override // com.google.android.gms.internal.measurement.g6
                    public final Object b() {
                        return this.a.d(str);
                    }
                });
            } catch (IllegalStateException | NullPointerException | SecurityException e) {
                Log.e("GservicesLoader", "Unable to read GServices for: ".concat(String.valueOf(str)), e);
            }
        }
        return null;
    }

    final /* synthetic */ String d(String str) {
        return w5.a(this.a.getContentResolver(), str, null);
    }
}
