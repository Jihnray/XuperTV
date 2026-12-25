package n7;

import android.view.KeyEvent;
import android.view.View;
import com.live.ui.activity.MatchRankCategoryActivity;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class l implements View.OnKeyListener {
    public final /* synthetic */ MatchRankCategoryActivity a;

    public /* synthetic */ l(MatchRankCategoryActivity matchRankCategoryActivity) {
        this.a = matchRankCategoryActivity;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        return MatchRankCategoryActivity.P5(this.a, view, i, keyEvent);
    }
}
