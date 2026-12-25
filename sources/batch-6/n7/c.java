package n7;

import com.live.ui.activity.MatchCategoryActivity;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class c implements Runnable {
    public final /* synthetic */ MatchCategoryActivity a;
    public final /* synthetic */ u b;

    public /* synthetic */ c(MatchCategoryActivity matchCategoryActivity, u uVar) {
        this.a = matchCategoryActivity;
        this.b = uVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MatchCategoryActivity.W5(this.a, this.b);
    }
}
