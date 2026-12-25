package uc;

import android.view.View;
import android.widget.AdapterView;
import com.vod.ui.activity.ActorDetailsActivity;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class m implements AdapterView.OnItemClickListener {
    public final /* synthetic */ ActorDetailsActivity a;

    public /* synthetic */ m(ActorDetailsActivity actorDetailsActivity) {
        this.a = actorDetailsActivity;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        ActorDetailsActivity.m6(this.a, adapterView, view, i, j);
    }
}
