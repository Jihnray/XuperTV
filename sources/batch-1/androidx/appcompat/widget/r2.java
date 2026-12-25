package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class r2 extends h2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WeakReference<Context> f953b;

    public r2(Context context, Resources resources) {
        super(resources);
        this.f953b = new WeakReference<>(context);
    }

    @Override // androidx.appcompat.widget.h2, android.content.res.Resources
    public Drawable getDrawable(int i) {
        Drawable drawable = super.getDrawable(i);
        Context context = this.f953b.get();
        if (drawable != null && context != null) {
            d2.h().x(context, i, drawable);
        }
        return drawable;
    }
}
