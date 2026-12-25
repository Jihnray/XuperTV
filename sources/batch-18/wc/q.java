package wc;

import android.view.View;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class q implements View.OnFocusChangeListener {
    public final /* synthetic */ r a;

    public /* synthetic */ q(r rVar) {
        this.a = rVar;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        r.N9(this.a, view, z);
    }
}
