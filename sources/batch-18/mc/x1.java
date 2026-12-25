package mc;

import android.view.View;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class x1 implements View.OnClickListener {
    public final /* synthetic */ y1 a;
    public final /* synthetic */ int b;

    public /* synthetic */ x1(y1 y1Var, int i) {
        this.a = y1Var;
        this.b = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        y1.p(this.a, this.b, view);
    }
}
