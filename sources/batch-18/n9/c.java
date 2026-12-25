package n9;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import c2.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class c extends k<ImageView, x1.c> implements d2.b.a {
    private final int h;
    private x1.c i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(ImageView imageView, int i) {
        super(imageView);
        kotlin.jvm.internal.k.f(imageView, "view");
        this.h = i;
    }

    private final void e(x1.c cVar) {
        if (!(cVar instanceof Animatable)) {
            this.i = null;
            return;
        }
        this.i = cVar;
        if (cVar != null ? cVar.isRunning() : false) {
            x1.c cVar2 = this.i;
            if (cVar2 != null) {
                cVar2.start();
                return;
            }
            return;
        }
        x1.c cVar3 = this.i;
        if (cVar3 != null) {
            cVar3.o();
        }
    }

    /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
    public void onResourceReady(x1.c cVar, d2.b<? super x1.c> bVar) {
        kotlin.jvm.internal.k.f(cVar, "resource");
        if (bVar == null || !bVar.a(cVar, this)) {
            i(cVar);
        } else {
            e(cVar);
        }
    }

    public void g(Drawable drawable) {
        ((ImageView) ((k) this).a).setImageDrawable(drawable);
    }

    protected final void h(x1.c cVar) {
        int i = this.h;
        if (i >= 0 && cVar != null) {
            cVar.n(i);
        }
        ((ImageView) ((k) this).a).setImageDrawable(cVar);
    }

    public void onStart() {
        x1.c cVar = this.i;
        if (cVar != null ? cVar.isRunning() : false) {
            x1.c cVar2 = this.i;
            if (cVar2 != null) {
                cVar2.start();
                return;
            }
            return;
        }
        x1.c cVar3 = this.i;
        if (cVar3 != null) {
            cVar3.o();
        }
    }

    public void onStop() {
        x1.c cVar = this.i;
        if (cVar != null) {
            cVar.stop();
        }
    }

    private final void i(x1.c cVar) {
        h(cVar);
        e(cVar);
    }

    public void onLoadCleared(Drawable drawable) {
        super.onLoadCleared(drawable);
        x1.c cVar = this.i;
        if (cVar != null) {
            cVar.stop();
        }
        i(null);
        g(drawable);
    }

    public void onLoadFailed(Drawable drawable) {
        super.onLoadFailed(drawable);
        i(null);
        g(drawable);
    }

    public void onLoadStarted(Drawable drawable) {
        super.onLoadStarted(drawable);
        i(null);
        g(drawable);
    }
}
