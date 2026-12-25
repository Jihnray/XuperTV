package androidx.activity;

import android.app.Activity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.d;
import androidx.lifecycle.g;
import androidx.lifecycle.i;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class ImmLeaksCleaner implements g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f341b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Field f342c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Field f343d;
    private static Field e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Activity f344a;

    private static void d() {
        try {
            f341b = 2;
            Field declaredField = InputMethodManager.class.getDeclaredField("mServedView");
            f343d = declaredField;
            declaredField.setAccessible(true);
            Field declaredField2 = InputMethodManager.class.getDeclaredField("mNextServedView");
            e = declaredField2;
            declaredField2.setAccessible(true);
            Field declaredField3 = InputMethodManager.class.getDeclaredField("mH");
            f342c = declaredField3;
            declaredField3.setAccessible(true);
            f341b = 1;
        } catch (NoSuchFieldException unused) {
        }
    }

    @Override // androidx.lifecycle.g
    public void onStateChanged(i iVar, d.a aVar) {
        if (aVar != d.a.ON_DESTROY) {
            return;
        }
        if (f341b == 0) {
            d();
        }
        if (f341b == 1) {
            InputMethodManager inputMethodManager = (InputMethodManager) this.f344a.getSystemService("input_method");
            try {
                Object obj = f342c.get(inputMethodManager);
                if (obj == null) {
                    return;
                }
                synchronized (obj) {
                    try {
                        try {
                            View view = (View) f343d.get(inputMethodManager);
                            if (view == null) {
                                return;
                            }
                            if (view.isAttachedToWindow()) {
                                return;
                            }
                            try {
                                e.set(inputMethodManager, null);
                                inputMethodManager.isActive();
                            } catch (IllegalAccessException unused) {
                            }
                        } catch (ClassCastException unused2) {
                        } catch (IllegalAccessException unused3) {
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (IllegalAccessException unused4) {
            }
        }
    }

    ImmLeaksCleaner(Activity activity) {
        this.f344a = activity;
    }
}
