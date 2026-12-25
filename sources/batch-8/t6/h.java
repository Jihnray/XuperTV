package t6;

import com.interactive.brasiliptv.ui.activity.WelcomeActivity;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class h implements Runnable {
    public final /* synthetic */ WelcomeActivity a;
    public final /* synthetic */ String b;

    public /* synthetic */ h(WelcomeActivity welcomeActivity, String str) {
        this.a = welcomeActivity;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WelcomeActivity.Y5(this.a, this.b);
    }
}
