package n0;

import com.adimage.view.LaunchAdView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ LaunchAdView a;

    public /* synthetic */ b(LaunchAdView launchAdView) {
        this.a = launchAdView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LaunchAdView.a(this.a);
    }
}
