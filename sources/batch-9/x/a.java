package x;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a extends ClickableSpan {
    private final int a;
    private final d0 b;
    private final int c;

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.a);
        this.b.G(this.c, bundle);
    }

    public a(int i, d0 d0Var, int i2) {
        this.a = i;
        this.b = d0Var;
        this.c = i2;
    }
}
