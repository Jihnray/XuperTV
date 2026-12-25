package io.appmetrica.analytics.impl;

import android.util.SparseArray;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Hc {
    public static final SparseArray c;
    public final String a;
    public final String b;

    static {
        SparseArray sparseArray = new SparseArray();
        c = sparseArray;
        cb cbVar = cb.c;
        sparseArray.put(5891, new Hc("jvm", "binder"));
        sparseArray.put(5890, new Hc("jvm", "file"));
        sparseArray.put(5889, new Hc("jvm", "file"));
        sparseArray.put(5897, new Hc("jni_native", "file"));
        sparseArray.put(5898, new Hc("jni_native", "file"));
    }

    public Hc(String str, String str2) {
        this.a = str;
        this.b = str2;
    }
}
