package n9;

import android.graphics.drawable.Drawable;
import android.view.View;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a extends e<Drawable> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(View view) {
        super(view);
        k.f(view, "view");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // n9.e
    /* JADX INFO: renamed from: i, reason: from bridge method before code generation */
    public void g(Drawable drawable) {
        ((c2.k) this).a.setBackground(drawable);
    }
}
