package uc;

import android.view.MotionEvent;
import android.view.View;
import com.vod.ui.activity.FilterActivity;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class a0 implements View.OnTouchListener {
    public final /* synthetic */ FilterActivity a;

    public /* synthetic */ a0(FilterActivity filterActivity) {
        this.a = filterActivity;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return FilterActivity.Z5(this.a, view, motionEvent);
    }
}
