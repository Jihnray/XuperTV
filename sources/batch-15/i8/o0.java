package i8;

import android.view.View;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class o0 implements View.OnClickListener {
    public final /* synthetic */ p0 a;
    public final /* synthetic */ int b;

    public /* synthetic */ o0(p0 p0Var, int i) {
        this.a = p0Var;
        this.b = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        p0.r(this.a, this.b, view);
    }
}
