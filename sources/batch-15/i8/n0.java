package i8;

import android.view.KeyEvent;
import android.view.View;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class n0 implements View.OnKeyListener {
    public final /* synthetic */ p0 a;
    public final /* synthetic */ int b;

    public /* synthetic */ n0(p0 p0Var, int i) {
        this.a = p0Var;
        this.b = i;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        return p0.p(this.a, this.b, view, i, keyEvent);
    }
}
