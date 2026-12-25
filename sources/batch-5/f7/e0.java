package f7;

import android.view.View;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class e0 implements View.OnClickListener {
    public final /* synthetic */ g0 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ g0.b c;
    public final /* synthetic */ String d;

    public /* synthetic */ e0(g0 g0Var, int i8, g0.b bVar, String str) {
        this.a = g0Var;
        this.b = i8;
        this.c = bVar;
        this.d = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        g0.a(this.a, this.b, this.c, this.d, view);
    }
}
