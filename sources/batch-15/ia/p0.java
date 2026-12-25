package ia;

import android.widget.PopupWindow;
import com.module.view.NationSelectView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class p0 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ NationSelectView a;

    public /* synthetic */ p0(NationSelectView nationSelectView) {
        this.a = nationSelectView;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        NationSelectView.c(this.a);
    }
}
