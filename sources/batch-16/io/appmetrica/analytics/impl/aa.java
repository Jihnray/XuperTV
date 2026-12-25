package io.appmetrica.analytics.impl;

import android.content.Context;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class aa {
    public static volatile aa c;
    public final Context a;
    public final HashMap b = new HashMap();

    public static final aa a(Context context) {
        if (c == null) {
            synchronized (kotlin.jvm.internal.x.b(aa.class)) {
                if (c == null) {
                    c = new aa(context);
                }
                td.t tVar = td.t.a;
            }
        }
        aa aaVar = c;
        if (aaVar != null) {
            return aaVar;
        }
        kotlin.jvm.internal.k.u("INSTANCE");
        return null;
    }

    public final synchronized C0248y9 b(String str) {
        Object c0248y9;
        HashMap map = this.b;
        c0248y9 = map.get(str);
        if (c0248y9 == null) {
            c0248y9 = new C0248y9(this.a, str);
            map.put(str, c0248y9);
        }
        return (C0248y9) c0248y9;
    }

    public aa(Context context) {
        this.a = context;
    }

    public final synchronized void a(String str) {
        this.b.remove(str);
    }
}
