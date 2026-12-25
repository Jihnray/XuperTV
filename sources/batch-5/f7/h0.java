package f7;

import android.view.View;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class h0 implements View.OnClickListener {
    public final /* synthetic */ j0 a;
    public final /* synthetic */ int b;

    public /* synthetic */ h0(j0 j0Var, int i8) {
        this.a = j0Var;
        this.b = i8;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        j0.b(this.a, this.b, view);
    }
}
