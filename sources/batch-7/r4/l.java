package r4;

import com.google.android.gms.internal.measurement.we;
import com.google.android.gms.measurement.internal.e4;
import com.google.android.gms.measurement.internal.k4;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class l implements Callable {
    public final /* synthetic */ k4 a;
    public final /* synthetic */ String b;

    public /* synthetic */ l(k4 k4Var, String str) {
        this.a = k4Var;
        this.b = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return new we("internal.appMetadata", new e4(this.a, this.b));
    }
}
