package f8;

import com.main.ui.activity.HomeActivity;
import ia.l;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class j implements Runnable {
    public final /* synthetic */ l a;
    public final /* synthetic */ HomeActivity b;

    public /* synthetic */ j(l lVar, HomeActivity homeActivity) {
        this.a = lVar;
        this.b = homeActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HomeActivity.c6(this.a, this.b);
    }
}
