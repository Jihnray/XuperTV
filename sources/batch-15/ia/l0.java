package ia;

import com.module.view.MFInfoBar;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class l0 implements Callable {
    public final /* synthetic */ String a;

    public /* synthetic */ l0(String str) {
        this.a = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return MFInfoBar.u(this.a);
    }
}
