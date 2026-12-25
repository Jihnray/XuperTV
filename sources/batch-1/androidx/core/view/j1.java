package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.Interpolator;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WeakReference<View> f1258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Runnable f1259b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Runnable f1260c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f1261d = -1;

    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ k1 f1262a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f1263b;

        a(k1 k1Var, View view) {
            this.f1262a = k1Var;
            this.f1263b = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f1262a.a(this.f1263b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f1262a.b(this.f1263b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f1262a.c(this.f1263b);
        }
    }

    class b implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m1 f1265a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f1266b;

        b(m1 m1Var, View view) {
            this.f1265a = m1Var;
            this.f1266b = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f1265a.a(this.f1266b);
        }
    }

    private void g(View view, k1 k1Var) {
        if (k1Var != null) {
            view.animate().setListener(new a(k1Var, view));
        } else {
            view.animate().setListener(null);
        }
    }

    public j1 a(float f2) {
        View view = this.f1258a.get();
        if (view != null) {
            view.animate().alpha(f2);
        }
        return this;
    }

    public void b() {
        View view = this.f1258a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public long c() {
        View view = this.f1258a.get();
        if (view != null) {
            return view.animate().getDuration();
        }
        return 0L;
    }

    public j1 d(long j) {
        View view = this.f1258a.get();
        if (view != null) {
            view.animate().setDuration(j);
        }
        return this;
    }

    public j1 e(Interpolator interpolator) {
        View view = this.f1258a.get();
        if (view != null) {
            view.animate().setInterpolator(interpolator);
        }
        return this;
    }

    public j1 f(k1 k1Var) {
        View view = this.f1258a.get();
        if (view != null) {
            g(view, k1Var);
        }
        return this;
    }

    public j1 h(long j) {
        View view = this.f1258a.get();
        if (view != null) {
            view.animate().setStartDelay(j);
        }
        return this;
    }

    public j1 i(m1 m1Var) {
        View view = this.f1258a.get();
        if (view != null) {
            view.animate().setUpdateListener(m1Var != null ? new b(m1Var, view) : null);
        }
        return this;
    }

    public void j() {
        View view = this.f1258a.get();
        if (view != null) {
            view.animate().start();
        }
    }

    public j1 k(float f2) {
        View view = this.f1258a.get();
        if (view != null) {
            view.animate().translationY(f2);
        }
        return this;
    }

    j1(View view) {
        this.f1258a = new WeakReference<>(view);
    }
}
