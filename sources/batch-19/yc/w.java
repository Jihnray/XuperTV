package yc;

import android.view.KeyEvent;
import com.vod.view.VodDetailBottomScrollView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class w implements com.open.leanback.widget.a.c {
    public final /* synthetic */ VodDetailBottomScrollView a;

    public /* synthetic */ w(VodDetailBottomScrollView vodDetailBottomScrollView) {
        this.a = vodDetailBottomScrollView;
    }

    public final boolean a(KeyEvent keyEvent) {
        return VodDetailBottomScrollView.V(this.a, keyEvent);
    }
}
