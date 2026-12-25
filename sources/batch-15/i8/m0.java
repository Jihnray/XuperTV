package i8;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class m0 implements View.OnFocusChangeListener {
    public final /* synthetic */ p0 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ TextView c;
    public final /* synthetic */ ImageView d;
    public final /* synthetic */ w e;

    public /* synthetic */ m0(p0 p0Var, int i, TextView textView, ImageView imageView, w wVar) {
        this.a = p0Var;
        this.b = i;
        this.c = textView;
        this.d = imageView;
        this.e = wVar;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        p0.q(this.a, this.b, this.c, this.d, this.e, view, z);
    }
}
