package f7;

import android.view.View;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class i0 implements View.OnFocusChangeListener {
    public final /* synthetic */ j0.b a;
    public final /* synthetic */ j0 b;
    public final /* synthetic */ int c;

    public /* synthetic */ i0(j0.b bVar, j0 j0Var, int i8) {
        this.a = bVar;
        this.b = j0Var;
        this.c = i8;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        j0.a(this.a, this.b, this.c, view, z);
    }
}
