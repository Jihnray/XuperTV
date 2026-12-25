package s8;

import android.os.Bundle;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class b0$a extends kotlin.jvm.internal.l implements ee.a<l> {
    public static final b0$a e = new b0$a();

    b0$a() {
        super(0);
    }

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public final l invoke() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_restricted", true);
        l lVar = new l();
        lVar.T8(bundle);
        return lVar;
    }
}
