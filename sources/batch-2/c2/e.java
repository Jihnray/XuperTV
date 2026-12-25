package c2;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class e extends f<Drawable> {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // c2.f
    /* JADX INFO: renamed from: i, reason: from bridge method before code generation */
    public void g(Drawable drawable) {
        ((ImageView) this.a).setImageDrawable(drawable);
    }

    public e(ImageView imageView) {
        super(imageView);
    }
}
