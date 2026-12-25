package androidx.core.widget;

import android.content.Context;
import android.view.animation.Interpolator;
import android.widget.OverScroller;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Deprecated
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    OverScroller f1375a;

    @Deprecated
    public static r b(Context context, Interpolator interpolator) {
        return new r(context, interpolator);
    }

    @Deprecated
    public boolean a() {
        return this.f1375a.computeScrollOffset();
    }

    @Deprecated
    public int c() {
        return this.f1375a.getCurrX();
    }

    @Deprecated
    public int d() {
        return this.f1375a.getCurrY();
    }

    @Deprecated
    public void e(int i, int i2, int i3, int i4, int i5) {
        this.f1375a.startScroll(i, i2, i3, i4, i5);
    }

    r(Context context, Interpolator interpolator) {
        OverScroller overScroller;
        if (interpolator != null) {
            overScroller = new OverScroller(context, interpolator);
        } else {
            overScroller = new OverScroller(context);
        }
        this.f1375a = overScroller;
    }
}
