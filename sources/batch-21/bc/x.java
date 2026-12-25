package bc;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class x implements Runnable {
    public final /* synthetic */ List a;
    public final /* synthetic */ String b;

    public /* synthetic */ x(List list, String str) {
        this.a = list;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m0.a(this.a, this.b);
    }
}
