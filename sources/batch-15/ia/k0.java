package ia;

import com.module.view.MFInfoBar;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class k0 implements Runnable {
    public final /* synthetic */ MFInfoBar a;

    public /* synthetic */ k0(MFInfoBar mFInfoBar) {
        this.a = mFInfoBar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MFInfoBar.s(this.a);
    }
}
