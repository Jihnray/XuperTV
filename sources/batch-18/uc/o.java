package uc;

import android.view.KeyEvent;
import android.view.View;
import com.vod.ui.activity.ActorDetailsActivity;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class o implements View.OnKeyListener {
    public final /* synthetic */ ActorDetailsActivity a;

    public /* synthetic */ o(ActorDetailsActivity actorDetailsActivity) {
        this.a = actorDetailsActivity;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        return ActorDetailsActivity.X5(this.a, view, i, keyEvent);
    }
}
