package c2;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class b extends f<Bitmap> {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // c2.f
    /* JADX INFO: renamed from: i, reason: from bridge method before code generation */
    public void g(Bitmap bitmap) {
        ((ImageView) this.a).setImageBitmap(bitmap);
    }

    public b(ImageView imageView) {
        super(imageView);
    }
}
