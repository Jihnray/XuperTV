package uc;

import android.view.View;
import android.widget.AdapterView;
import com.vod.ui.activity.TopicActivity;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class r0 implements AdapterView.OnItemClickListener {
    public final /* synthetic */ TopicActivity a;

    public /* synthetic */ r0(TopicActivity topicActivity) {
        this.a = topicActivity;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        TopicActivity.U5(this.a, adapterView, view, i, j);
    }
}
