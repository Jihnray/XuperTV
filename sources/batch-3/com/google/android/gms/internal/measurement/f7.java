package com.google.android.gms.internal.measurement;

import java.io.Serializable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class f7 implements Serializable {
    f7() {
    }

    public static f7 c() {
        return d7.a;
    }

    public static f7 d(Object obj) {
        return new g7(obj);
    }

    public abstract Object a();

    public abstract boolean b();
}
