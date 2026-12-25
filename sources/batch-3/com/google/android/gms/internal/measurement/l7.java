package com.google.android.gms.internal.measurement;

import java.io.Serializable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class l7 {
    public static h7 b(Object obj) {
        return new k7(obj);
    }

    public static h7 a(h7 h7Var) {
        if ((h7Var instanceof j7) || (h7Var instanceof i7)) {
            return h7Var;
        }
        return h7Var instanceof Serializable ? new i7(h7Var) : new j7(h7Var);
    }
}
