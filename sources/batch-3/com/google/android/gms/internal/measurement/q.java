package com.google.android.gms.internal.measurement;

import com.bytedance.boost_multidex.BuildConfig;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface q {
    public static final q N = new v();
    public static final q O = new o();
    public static final q P = new h("continue");
    public static final q Q = new h("break");
    public static final q R = new h("return");
    public static final q S = new g(Boolean.TRUE);
    public static final q T = new g(Boolean.FALSE);
    public static final q U = new u(BuildConfig.FLAVOR);

    Double a();

    q e();

    String f();

    Boolean h();

    Iterator i();

    q m(String str, w4 w4Var, List list);
}
