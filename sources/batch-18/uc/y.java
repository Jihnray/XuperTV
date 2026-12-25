package uc;

import android.animation.ValueAnimator;
import com.vod.ui.activity.FilterActivity;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class y implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ FilterActivity a;

    public /* synthetic */ y(FilterActivity filterActivity) {
        this.a = filterActivity;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        FilterActivity.X5(this.a, valueAnimator);
    }
}
