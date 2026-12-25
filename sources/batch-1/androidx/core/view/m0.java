package androidx.core.view;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class m0 implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f1268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ViewTreeObserver f1269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Runnable f1270c;

    public static m0 a(View view, Runnable runnable) {
        if (view == null) {
            throw new NullPointerException("view == null");
        }
        if (runnable == null) {
            throw new NullPointerException("runnable == null");
        }
        m0 m0Var = new m0(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(m0Var);
        view.addOnAttachStateChangeListener(m0Var);
        return m0Var;
    }

    public void b() {
        if (this.f1269b.isAlive()) {
            this.f1269b.removeOnPreDrawListener(this);
        } else {
            this.f1268a.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        this.f1268a.removeOnAttachStateChangeListener(this);
    }

    private m0(View view, Runnable runnable) {
        this.f1268a = view;
        this.f1269b = view.getViewTreeObserver();
        this.f1270c = runnable;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        b();
        this.f1270c.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.f1269b = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        b();
    }
}
