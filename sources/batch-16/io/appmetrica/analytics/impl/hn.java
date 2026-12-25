package io.appmetrica.analytics.impl;

import android.app.Activity;
import android.content.Intent;
import io.appmetrica.analytics.coreapi.internal.backport.FunctionWithThrowable;
import io.appmetrica.analytics.coreutils.internal.system.SystemServiceUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class hn {
    public final C0263z0 a;
    public final Io b;
    public final C0015o c;
    public final Xk d;
    public final F5 e;
    public final da f;

    public hn(C0263z0 c0263z0, Io io2, C0015o c0015o, Xk xk, F5 f5, da daVar) {
        this.a = c0263z0;
        this.b = io2;
        this.c = c0015o;
        this.d = xk;
        this.e = f5;
        this.f = daVar;
    }

    public static Intent a(Activity activity) {
        return (Intent) SystemServiceUtils.accessSystemServiceSafely(activity, "getting intent", "activity", new FunctionWithThrowable() { // from class: io.appmetrica.analytics.impl.lq
            public final Object apply(Object obj) {
                return hn.b((Activity) obj);
            }
        });
    }

    public static final Intent b(Activity activity) {
        return activity.getIntent();
    }

    public hn(C0263z0 c0263z0, Io io2) {
        this(c0263z0, io2, c4.l().a(), c4.l().o(), c4.l().h(), c4.l().k());
    }
}
