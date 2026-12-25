package xc;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import ca.c0;
import com.bumptech.glide.l;
import com.vod.R;
import com.youth.banner.loader.ImageLoader;
import kotlin.jvm.internal.k;
import m0.e;
import v2.c;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a extends ImageLoader {
    private final String a = "GlideImageLoader";

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public void displayImage(Context context, Object obj, ImageView imageView) {
        k.f(context, "context");
        k.f(imageView, "imageView");
        if (e.a(context)) {
            return;
        }
        Drawable drawableA = c.a(context, R.drawable.bg_placehoder_vertical);
        l lVarU = com.bumptech.glide.c.u(context.getApplicationContext());
        k.e(lVarU, "with(context.applicationContext)");
        ((com.bumptech.glide.k) ((com.bumptech.glide.k) c0.k(lVarU, String.valueOf(obj), false).d0(drawableA)).j(drawableA)).E0(imageView);
    }
}
