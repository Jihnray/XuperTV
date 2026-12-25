package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.Handler;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class D0 {
    public static C6 a(Handler handler, C0 c0) {
        return new C6(handler, c0);
    }

    public static Cf a(Context context, C6 c6) {
        return new Cf(context, c6);
    }

    public static xi a(Cf cf, Context context, ICommonExecutor iCommonExecutor) {
        p0 p0Var = new p0(context, iCommonExecutor);
        return new xi(p0Var, new Tn(new mb()), new G4(cf), new Zj(context, p0Var));
    }

    public static Pl a(Context context, xi xiVar, We we, Handler handler) {
        return new Pl(xiVar, new Xl(context, we), handler);
    }

    public static kg a(xi xiVar, We we, Handler handler) {
        return new kg(xiVar, we, handler, we.s());
    }

    public static ki a(Context context, Cf cf, xi xiVar, Handler handler, Pl pl) {
        return new ki(context, cf, xiVar, handler, pl);
    }

    public static dd a(Context context) {
        return new dd(c4.l().c.a(), c4.l().b(context), "client_modules", new SystemTimeProvider());
    }
}
