package uc;

import android.view.View;
import com.vod.ui.activity.ActorDetailsActivity;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class q implements View.OnFocusChangeListener {
    public final /* synthetic */ ActorDetailsActivity a;

    public /* synthetic */ q(ActorDetailsActivity actorDetailsActivity) {
        this.a = actorDetailsActivity;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        ActorDetailsActivity.b6(this.a, view, z);
    }
}
