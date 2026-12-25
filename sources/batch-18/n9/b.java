package n9;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import c2.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class b extends k<ImageView, Drawable> implements d2.b.a {
    private Animatable h;

    /* JADX WARN: Multi-variable type inference failed */
    private void e(Drawable drawable) {
        if (!(drawable instanceof Animatable)) {
            this.h = null;
            return;
        }
        Animatable animatable = (Animatable) drawable;
        this.h = animatable;
        animatable.start();
    }

    /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
    public void onResourceReady(Drawable drawable, d2.b<? super Drawable> bVar) {
        if (bVar == null || !bVar.a(drawable, this)) {
            i(drawable);
        } else {
            e(drawable);
        }
    }

    public void g(Drawable drawable) {
        ((ImageView) ((k) this).a).setImageDrawable(drawable);
    }

    protected void h(Drawable drawable) {
        ((ImageView) ((k) this).a).setImageDrawable(drawable);
    }

    public void onStart() {
        Animatable animatable = this.h;
        if (animatable != null) {
            animatable.start();
        }
    }

    public void onStop() {
        Animatable animatable = this.h;
        if (animatable != null) {
            animatable.stop();
        }
    }

    public b(ImageView imageView) {
        super(imageView);
    }

    private void i(Drawable drawable) {
        h(drawable);
        e(drawable);
    }

    public void onLoadCleared(Drawable drawable) {
        super.onLoadCleared(drawable);
        Animatable animatable = this.h;
        if (animatable != null) {
            animatable.stop();
        }
        g(drawable);
    }

    public void onLoadFailed(Drawable drawable) {
        super.onLoadFailed(drawable);
        g(drawable);
    }

    public void onLoadStarted(Drawable drawable) {
        super.onLoadStarted(drawable);
        g(drawable);
    }
}
