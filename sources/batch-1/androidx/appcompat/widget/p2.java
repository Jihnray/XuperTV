package androidx.appcompat.widget;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.os.Build;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class p2 extends ContextWrapper {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f929c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static ArrayList<WeakReference<p2>> f930d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Resources f931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources.Theme f932b;

    private static boolean a(Context context) {
        if ((context instanceof p2) || (context.getResources() instanceof r2) || (context.getResources() instanceof y2)) {
            return false;
        }
        return Build.VERSION.SDK_INT < 21 || y2.b();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return this.f931a.getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return this.f931a;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f932b;
        return theme == null ? super.getTheme() : theme;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        Resources.Theme theme = this.f932b;
        if (theme == null) {
            super.setTheme(i);
        } else {
            theme.applyStyle(i, true);
        }
    }

    private p2(Context context) {
        super(context);
        if (y2.b()) {
            y2 y2Var = new y2(this, context.getResources());
            this.f931a = y2Var;
            Resources.Theme themeNewTheme = y2Var.newTheme();
            this.f932b = themeNewTheme;
            themeNewTheme.setTo(context.getTheme());
            return;
        }
        this.f931a = new r2(this, context.getResources());
        this.f932b = null;
    }

    public static Context b(Context context) {
        p2 p2Var;
        if (a(context)) {
            synchronized (f929c) {
                ArrayList<WeakReference<p2>> arrayList = f930d;
                if (arrayList == null) {
                    f930d = new ArrayList<>();
                } else {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        WeakReference<p2> weakReference = f930d.get(size);
                        if (weakReference == null || weakReference.get() == null) {
                            f930d.remove(size);
                        }
                    }
                    for (int size2 = f930d.size() - 1; size2 >= 0; size2--) {
                        WeakReference<p2> weakReference2 = f930d.get(size2);
                        if (weakReference2 != null) {
                            p2Var = weakReference2.get();
                        } else {
                            p2Var = null;
                        }
                        if (p2Var != null && p2Var.getBaseContext() == context) {
                            return p2Var;
                        }
                    }
                }
                p2 p2Var2 = new p2(context);
                f930d.add(new WeakReference<>(p2Var2));
                return p2Var2;
            }
        }
        return context;
    }
}
