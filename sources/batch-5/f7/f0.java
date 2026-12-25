package f7;

import android.view.View;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class f0 implements View.OnFocusChangeListener {
    public final /* synthetic */ g0.b a;
    public final /* synthetic */ g0 b;
    public final /* synthetic */ int c;

    public /* synthetic */ f0(g0.b bVar, g0 g0Var, int i8) {
        this.a = bVar;
        this.b = g0Var;
        this.c = i8;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        g0.b(this.a, this.b, this.c, view, z);
    }
}
