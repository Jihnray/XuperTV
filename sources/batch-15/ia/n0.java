package ia;

import android.view.View;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class n0 implements View.OnFocusChangeListener {
    public final /* synthetic */ o0 a;

    public /* synthetic */ n0(o0 o0Var) {
        this.a = o0Var;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        o0.a(this.a, view, z);
    }
}
