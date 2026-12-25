package n7;

import android.view.View;
import com.live.ui.activity.MatchRankCategoryActivity;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class m implements View.OnFocusChangeListener {
    public final /* synthetic */ MatchRankCategoryActivity a;

    public /* synthetic */ m(MatchRankCategoryActivity matchRankCategoryActivity) {
        this.a = matchRankCategoryActivity;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        MatchRankCategoryActivity.U5(this.a, view, z);
    }
}
