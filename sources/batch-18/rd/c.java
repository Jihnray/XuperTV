package rd;

import android.location.LocationManager;
import io.appmetrica.analytics.coreapi.internal.backport.FunctionWithThrowable;
import io.appmetrica.analytics.location.impl.u;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class c implements FunctionWithThrowable {
    public final /* synthetic */ u a;

    public /* synthetic */ c(u uVar) {
        this.a = uVar;
    }

    public final Object apply(Object obj) {
        return u.a(this.a, (LocationManager) obj);
    }
}
