package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class y2 extends Resources {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f1053b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference<Context> f1054a;

    public static boolean a() {
        return f1053b;
    }

    @Override // android.content.res.Resources
    public Drawable getDrawable(int i) {
        Context context = this.f1054a.get();
        return context != null ? d2.h().t(context, this, i) : super.getDrawable(i);
    }

    public y2(Context context, Resources resources) {
        super(resources.getAssets(), resources.getDisplayMetrics(), resources.getConfiguration());
        this.f1054a = new WeakReference<>(context);
    }

    public static boolean b() {
        if (a() && Build.VERSION.SDK_INT <= 20) {
            return true;
        }
        return false;
    }

    final Drawable c(int i) {
        return super.getDrawable(i);
    }
}
