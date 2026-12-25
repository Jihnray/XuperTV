package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public enum ea {
    UNKNOWN(0),
    FIRST_OCCURRENCE(1),
    NON_FIRST_OCCURENCE(2);

    public final int a;

    public static ea a(Integer num) {
        if (num != null) {
            for (ea eaVar : values()) {
                if (eaVar.a == num.intValue()) {
                    return eaVar;
                }
            }
        }
        return UNKNOWN;
    }

    ea(int i) {
        this.a = i;
    }
}
