package q8;

import android.view.KeyEvent;
import android.view.View;
import com.mine.ui.activity.EventCenterActivity;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class a implements View.OnKeyListener {
    public final /* synthetic */ EventCenterActivity a;

    public /* synthetic */ a(EventCenterActivity eventCenterActivity) {
        this.a = eventCenterActivity;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        return EventCenterActivity.P5(this.a, view, i, keyEvent);
    }
}
