package s8;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.mine.R;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class u0$b extends kotlin.jvm.internal.l implements ee.l<Bitmap, td.t> {
    final /* synthetic */ u0 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    u0$b(u0 u0Var) {
        super(1);
        this.e = u0Var;
    }

    public final void b(Bitmap bitmap) {
        ImageView imageView;
        if (bitmap == null || (imageView = (ImageView) this.e.ea(R.id.mImgQrCode)) == null) {
            return;
        }
        imageView.setImageBitmap(bitmap);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        b((Bitmap) obj);
        return td.t.a;
    }
}
