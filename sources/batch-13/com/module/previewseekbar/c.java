package com.module.previewseekbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.TargetApi;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
class c extends com.module.previewseekbar.a {
    private Animator.AnimatorListener f;
    private Animator.AnimatorListener g;
    private boolean h;

    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            c.this.a.animate().setListener(null);
            c.this.u();
            c.this.h = false;
        }
    }

    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            c.this.a.setVisibility(4);
            c.this.a.animate().setListener(null);
        }
    }

    /* JADX INFO: renamed from: com.module.previewseekbar.c$c, reason: collision with other inner class name */
    class C0000c extends AnimatorListenerAdapter {
        C0000c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            c.this.c.animate().setListener(null);
            c.this.b.setVisibility(4);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            c.this.b.setAlpha(1.0f);
            c.this.c.setVisibility(0);
            c.this.b.setVisibility(0);
            c.this.a.setVisibility(4);
            c.this.b.animate().alpha(0.0f).setDuration(150L);
        }
    }

    class d extends AnimatorListenerAdapter {
        d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            c.this.c.animate().setListener(null);
            c.this.b.setVisibility(4);
            c.this.c.setVisibility(4);
            c.this.a.setVisibility(0);
            c cVar = c.this;
            cVar.a.setX(cVar.p());
            c.this.a.animate().x(c.this.r()).y(c.this.s()).scaleY(0.0f).scaleX(0.0f).setDuration(200L).setInterpolator(new AccelerateInterpolator()).setListener(c.this.g);
        }
    }

    @Override // com.module.previewseekbar.a
    public void e() {
        this.h = false;
        this.b.setVisibility(0);
        this.c.setVisibility(0);
        this.a.setX(p());
        this.a.setY(q());
        this.a.setScaleX(4.0f);
        this.a.setScaleY(4.0f);
        this.a.setVisibility(4);
        this.a.animate().cancel();
        this.c.animate().cancel();
        v();
    }

    @Override // com.module.previewseekbar.a
    public void g() {
        this.h = true;
        f();
        this.c.setVisibility(4);
        this.b.setVisibility(4);
        this.a.setY(((View) this.d).getY());
        this.a.setX(r());
        this.a.setScaleX(0.0f);
        this.a.setScaleY(0.0f);
        this.a.setVisibility(0);
        this.a.animate().x(p()).y(q()).scaleY(4.0f).scaleX(4.0f).setDuration(200L).setInterpolator(new AccelerateDecelerateInterpolator()).setListener(this.f);
    }

    private float q() {
        return (int) (this.c.getY() + (this.c.getHeight() / 2.0f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float s() {
        return ((View) this.d).getY() + this.d.getThumbOffset();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(21)
    public void u() {
        FrameLayout frameLayout = this.c;
        Animator animatorA = x9.a.a(frameLayout, n(frameLayout), o(this.c), this.a.getWidth() * 2, t(this.c));
        animatorA.setTarget(this.c);
        animatorA.setDuration(150L);
        animatorA.setInterpolator(new AccelerateInterpolator());
        animatorA.addListener(new C0000c());
        animatorA.start();
    }

    @TargetApi(21)
    private void v() {
        FrameLayout frameLayout = this.c;
        Animator animatorA = x9.a.a(frameLayout, n(frameLayout), o(this.c), t(this.c), this.a.getWidth() * 2);
        animatorA.setTarget(this.c);
        animatorA.addListener(new d());
        this.b.animate().alpha(1.0f).setDuration(150L).setInterpolator(new AccelerateInterpolator());
        animatorA.setDuration(150L).setInterpolator(new AccelerateInterpolator());
        animatorA.start();
    }

    @Override // com.module.previewseekbar.a
    public void f() {
        this.c.setX(a());
        this.a.animate().x(this.h ? p() : r());
    }

    c(ViewGroup viewGroup, e eVar, View view, FrameLayout frameLayout, View view2) {
        super(viewGroup, eVar, view, frameLayout, view2);
        this.f = new a();
        this.g = new b();
    }

    private int n(View view) {
        return view.getWidth() / 2;
    }

    private int o(View view) {
        return view.getHeight() / 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float p() {
        return (a() + (this.c.getWidth() / 2.0f)) - this.d.getThumbOffset();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float r() {
        float fC = c() + this.d.getThumbOffset();
        return ((((b() - this.d.getThumbOffset()) - fC) * d(this.d.getProgress())) + fC) - this.d.getThumbOffset();
    }

    private int t(View view) {
        return (int) Math.hypot(view.getWidth() / 2, view.getHeight() / 2);
    }
}
