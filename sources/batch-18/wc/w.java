package wc;

import android.view.View;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class w implements View.OnFocusChangeListener {
    public final /* synthetic */ x a;

    public /* synthetic */ w(x xVar) {
        this.a = xVar;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        x.N9(this.a, view, z);
    }
}
