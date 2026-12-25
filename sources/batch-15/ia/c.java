package ia;

import android.widget.PopupWindow;
import com.module.view.DropDownListView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class c implements PopupWindow.OnDismissListener {
    public final /* synthetic */ DropDownListView a;

    public /* synthetic */ c(DropDownListView dropDownListView) {
        this.a = dropDownListView;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        DropDownListView.c(this.a);
    }
}
