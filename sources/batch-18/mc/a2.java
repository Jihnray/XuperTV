package mc;

import android.view.View;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class a2 implements View.OnClickListener {
    public final /* synthetic */ b2 a;
    public final /* synthetic */ int b;

    public /* synthetic */ a2(b2 b2Var, int i) {
        this.a = b2Var;
        this.b = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        b2.a(this.a, this.b, view);
    }
}
