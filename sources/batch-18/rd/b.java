package rd;

import android.location.LocationManager;
import io.appmetrica.analytics.coreapi.internal.backport.FunctionWithThrowable;
import io.appmetrica.analytics.location.impl.r;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class b implements FunctionWithThrowable {
    public final /* synthetic */ r a;

    public /* synthetic */ b(r rVar) {
        this.a = rVar;
    }

    public final Object apply(Object obj) {
        return r.b(this.a, (LocationManager) obj);
    }
}
