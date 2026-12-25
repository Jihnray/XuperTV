package com.google.android.gms.measurement.internal;

import java.util.HashMap;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class e4 implements Callable {
    public final /* synthetic */ k4 a;
    public final /* synthetic */ String b;

    public /* synthetic */ e4(k4 k4Var, String str) {
        this.a = k4Var;
        this.b = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws Throwable {
        k4 k4Var = this.a;
        String str = this.b;
        m5 m5VarR = k4Var.b.W().R(str);
        HashMap map = new HashMap();
        map.put("platform", "android");
        map.put("package_name", str);
        ((j5) k4Var).a.z().q();
        map.put("gmp_version", 73000L);
        if (m5VarR != null) {
            String strG0 = m5VarR.g0();
            if (strG0 != null) {
                map.put("app_version", strG0);
            }
            map.put("app_version_int", Long.valueOf(m5VarR.L()));
            map.put("dynamite_version", Long.valueOf(m5VarR.U()));
        }
        return map;
    }
}
