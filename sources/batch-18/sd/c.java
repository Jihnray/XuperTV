package sd;

import android.app.ActivityManager;
import io.appmetrica.analytics.coreapi.internal.backport.FunctionWithThrowable;
import io.appmetrica.analytics.screenshot.impl.d0;
import io.appmetrica.analytics.screenshot.impl.g0;
import io.appmetrica.analytics.screenshot.impl.n;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class c implements FunctionWithThrowable {
    public final /* synthetic */ g0 a;
    public final /* synthetic */ d0 b;
    public final /* synthetic */ n c;

    public /* synthetic */ c(g0 g0Var, d0 d0Var, n nVar) {
        this.a = g0Var;
        this.b = d0Var;
        this.c = nVar;
    }

    public final Object apply(Object obj) {
        return d0.a(this.a, this.b, this.c, (ActivityManager) obj);
    }
}
