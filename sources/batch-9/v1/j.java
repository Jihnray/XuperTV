package v1;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import m1.r;
import m1.v;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class j<T extends Drawable> implements v<T>, r {
    protected final T a;

    public void a() {
        T t = this.a;
        if (t instanceof BitmapDrawable) {
            ((BitmapDrawable) t).getBitmap().prepareToDraw();
        } else if (t instanceof x1.c) {
            ((x1.c) t).e().prepareToDraw();
        }
    }

    /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
    public final T get() {
        Drawable.ConstantState constantState = this.a.getConstantState();
        return constantState == null ? this.a : (T) constantState.newDrawable();
    }

    public j(T t) {
        this.a = (T) f2.k.d(t);
    }
}
