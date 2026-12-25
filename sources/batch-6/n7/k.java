package n7;

import com.live.ui.activity.MatchDetailActivity;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class k implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ MatchDetailActivity b;

    public /* synthetic */ k(String str, MatchDetailActivity matchDetailActivity) {
        this.a = str;
        this.b = matchDetailActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MatchDetailActivity.U5(this.a, this.b);
    }
}
