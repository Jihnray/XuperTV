package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.Transformation;
import androidx.core.view.m0;
import androidx.fragment.R$animator;
import androidx.fragment.R$id;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class f {

    class a implements t.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f1534a;

        a(Fragment fragment) {
            this.f1534a = fragment;
        }

        @Override // t.b.a
        public void a() {
            if (this.f1534a.C6() != null) {
                View viewC6 = this.f1534a.C6();
                this.f1534a.Q8(null);
                viewC6.clearAnimation();
            }
            this.f1534a.S8(null);
        }
    }

    class b implements Animation.AnimationListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewGroup f1535a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Fragment f1536b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ y.g f1537c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ t.b f1538d;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (b.this.f1536b.C6() != null) {
                    b.this.f1536b.Q8(null);
                    b bVar = b.this;
                    bVar.f1537c.a(bVar.f1536b, bVar.f1538d);
                }
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }

        b(ViewGroup viewGroup, Fragment fragment, y.g gVar, t.b bVar) {
            this.f1535a = viewGroup;
            this.f1536b = fragment;
            this.f1537c = gVar;
            this.f1538d = bVar;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.f1535a.post(new a());
        }
    }

    class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewGroup f1540a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f1541b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Fragment f1542c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ y.g f1543d;
        final /* synthetic */ t.b e;

        c(ViewGroup viewGroup, View view, Fragment fragment, y.g gVar, t.b bVar) {
            this.f1540a = viewGroup;
            this.f1541b = view;
            this.f1542c = fragment;
            this.f1543d = gVar;
            this.e = bVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f1540a.endViewTransition(this.f1541b);
            Animator animatorD6 = this.f1542c.D6();
            this.f1542c.S8(null);
            if (animatorD6 == null || this.f1540a.indexOfChild(this.f1541b) >= 0) {
                return;
            }
            this.f1543d.a(this.f1542c, this.e);
        }
    }

    static class e extends AnimationSet implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ViewGroup f1546a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final View f1547b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f1548c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f1549d;
        private boolean e;

        e(Animation animation, ViewGroup viewGroup, View view) {
            super(false);
            this.e = true;
            this.f1546a = viewGroup;
            this.f1547b = view;
            addAnimation(animation);
            viewGroup.post(this);
        }

        @Override // android.view.animation.AnimationSet, android.view.animation.Animation
        public boolean getTransformation(long j, Transformation transformation) {
            this.e = true;
            if (this.f1548c) {
                return !this.f1549d;
            }
            if (!super.getTransformation(j, transformation)) {
                this.f1548c = true;
                m0.a(this.f1546a, this);
            }
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f1548c || !this.e) {
                this.f1546a.endViewTransition(this.f1547b);
                this.f1549d = true;
            } else {
                this.e = false;
                this.f1546a.post(this);
            }
        }

        @Override // android.view.animation.Animation
        public boolean getTransformation(long j, Transformation transformation, float f2) {
            this.e = true;
            if (this.f1548c) {
                return !this.f1549d;
            }
            if (!super.getTransformation(j, transformation, f2)) {
                this.f1548c = true;
                m0.a(this.f1546a, this);
            }
            return true;
        }
    }

    static void a(Fragment fragment, d dVar, y.g gVar) {
        View view = fragment.H;
        ViewGroup viewGroup = fragment.G;
        viewGroup.startViewTransition(view);
        t.b bVar = new t.b();
        bVar.c(new a(fragment));
        gVar.b(fragment, bVar);
        if (dVar.f1544a != null) {
            e eVar = new e(dVar.f1544a, viewGroup, view);
            fragment.Q8(fragment.H);
            eVar.setAnimationListener(new b(viewGroup, fragment, gVar, bVar));
            fragment.H.startAnimation(eVar);
            return;
        }
        Animator animator = dVar.f1545b;
        fragment.S8(animator);
        animator.addListener(new c(viewGroup, view, fragment, gVar, bVar));
        animator.setTarget(fragment.H);
        animator.start();
    }

    private static int b(Fragment fragment, boolean z2, boolean z3) {
        if (z3) {
            return z2 ? fragment.W6() : fragment.X6();
        }
        return z2 ? fragment.H6() : fragment.K6();
    }

    private static int d(int i, boolean z2) {
        if (i == 4097) {
            return z2 ? R$animator.fragment_open_enter : R$animator.fragment_open_exit;
        }
        if (i == 4099) {
            return z2 ? R$animator.fragment_fade_enter : R$animator.fragment_fade_exit;
        }
        if (i != 8194) {
            return -1;
        }
        return z2 ? R$animator.fragment_close_enter : R$animator.fragment_close_exit;
    }

    static d c(Context context, Fragment fragment, boolean z2, boolean z3) {
        int iS6 = fragment.S6();
        int iB = b(fragment, z2, z3);
        boolean z5 = false;
        fragment.R8(0, 0, 0, 0);
        ViewGroup viewGroup = fragment.G;
        if (viewGroup != null) {
            int i = R$id.visible_removing_fragment_view_tag;
            if (viewGroup.getTag(i) != null) {
                fragment.G.setTag(i, null);
            }
        }
        ViewGroup viewGroup2 = fragment.G;
        if (viewGroup2 != null && viewGroup2.getLayoutTransition() != null) {
            return null;
        }
        Animation animationK7 = fragment.K7(iS6, z2, iB);
        if (animationK7 != null) {
            return new d(animationK7);
        }
        Animator animatorL7 = fragment.L7(iS6, z2, iB);
        if (animatorL7 != null) {
            return new d(animatorL7);
        }
        if (iB == 0 && iS6 != 0) {
            iB = d(iS6, z2);
        }
        if (iB != 0) {
            boolean zEquals = "anim".equals(context.getResources().getResourceTypeName(iB));
            if (zEquals) {
                try {
                    Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, iB);
                    if (animationLoadAnimation != null) {
                        return new d(animationLoadAnimation);
                    }
                    z5 = true;
                } catch (Resources.NotFoundException e2) {
                    throw e2;
                } catch (RuntimeException unused) {
                }
            }
            if (!z5) {
                try {
                    Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, iB);
                    if (animatorLoadAnimator != null) {
                        return new d(animatorLoadAnimator);
                    }
                } catch (RuntimeException e3) {
                    if (!zEquals) {
                        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, iB);
                        if (animationLoadAnimation2 != null) {
                            return new d(animationLoadAnimation2);
                        }
                    } else {
                        throw e3;
                    }
                }
            }
        }
        return null;
    }

    static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Animation f1544a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Animator f1545b;

        d(Animation animation) {
            this.f1544a = animation;
            this.f1545b = null;
            if (animation == null) {
                throw new IllegalStateException("Animation cannot be null");
            }
        }

        d(Animator animator) {
            this.f1544a = null;
            this.f1545b = animator;
            if (animator == null) {
                throw new IllegalStateException("Animator cannot be null");
            }
        }
    }
}
