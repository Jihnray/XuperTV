package wc;

import android.view.View;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class t implements View.OnFocusChangeListener {
    public final /* synthetic */ u a;

    public /* synthetic */ t(u uVar) {
        this.a = uVar;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        u.M9(this.a, view, z);
    }
}
