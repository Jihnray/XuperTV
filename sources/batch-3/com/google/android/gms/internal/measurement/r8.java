package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class r8 {
    private static volatile r8 b;
    static final r8 c = new r8(true);
    private final Map a;

    r8() {
        this.a = new HashMap();
    }

    r8(boolean z) {
        this.a = Collections.emptyMap();
    }

    public static r8 a() {
        r8 r8Var = b;
        if (r8Var != null) {
            return r8Var;
        }
        synchronized (r8.class) {
            r8 r8Var2 = b;
            if (r8Var2 != null) {
                return r8Var2;
            }
            r8 r8VarB = z8.b(r8.class);
            b = r8VarB;
            return r8VarB;
        }
    }

    public final e9 b(la laVar, int i) {
        return (e9) this.a.get(new q8(laVar, i));
    }
}
