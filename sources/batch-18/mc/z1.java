package mc;

import android.view.View;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class z1 implements View.OnFocusChangeListener {
    public final /* synthetic */ b2.b a;

    public /* synthetic */ z1(b2.b bVar) {
        this.a = bVar;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        b2.b(this.a, view, z);
    }
}
