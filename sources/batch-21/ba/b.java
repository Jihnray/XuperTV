package ba;

import android.view.View;
import com.module.ui.activity.CommonWebActivity;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class b implements View.OnFocusChangeListener {
    public final /* synthetic */ CommonWebActivity a;

    public /* synthetic */ b(CommonWebActivity commonWebActivity) {
        this.a = commonWebActivity;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        CommonWebActivity.P5(this.a, view, z);
    }
}
