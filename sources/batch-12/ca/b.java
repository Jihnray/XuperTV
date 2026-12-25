package ca;

import android.animation.AnimatorSet;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.view.View;
import android.view.animation.DecelerateInterpolator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class b {
    public static /* synthetic */ void e(b bVar, View view, float f, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 1.1f;
        }
        bVar.c(view, f);
    }

    public static /* synthetic */ void h(b bVar, View view, float f, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 1.1f;
        }
        bVar.f(view, f);
    }

    public final ObjectAnimator a(View view) {
        kotlin.jvm.internal.k.f(view, "view");
        ObjectAnimator duration = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofKeyframe(View.TRANSLATION_X, Keyframe.ofFloat(0.0f, 0.0f), Keyframe.ofFloat(0.1f, -10.0f), Keyframe.ofFloat(0.28f, 10.0f), Keyframe.ofFloat(0.46f, -15.0f), Keyframe.ofFloat(0.64f, 15.0f), Keyframe.ofFloat(0.82f, -10.0f), Keyframe.ofFloat(0.98f, 10.0f), Keyframe.ofFloat(1.0f, 0.0f))).setDuration(800L);
        kotlin.jvm.internal.k.e(duration, "ofPropertyValuesHolder(v…nslateX).setDuration(800)");
        return duration;
    }

    public final ObjectAnimator b(View view) {
        kotlin.jvm.internal.k.f(view, "view");
        ObjectAnimator duration = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofKeyframe(View.TRANSLATION_Y, Keyframe.ofFloat(0.0f, 0.0f), Keyframe.ofFloat(0.1f, -10.0f), Keyframe.ofFloat(0.28f, 10.0f), Keyframe.ofFloat(0.46f, -15.0f), Keyframe.ofFloat(0.64f, 15.0f), Keyframe.ofFloat(0.82f, -10.0f), Keyframe.ofFloat(0.98f, 10.0f), Keyframe.ofFloat(1.0f, 0.0f))).setDuration(800L);
        kotlin.jvm.internal.k.e(duration, "ofPropertyValuesHolder(v…nslateY).setDuration(800)");
        return duration;
    }

    public final void c(View view, float f) {
        kotlin.jvm.internal.k.f(view, "view");
        d(view, f, f);
    }

    public final void d(View view, float f, float f2) {
        kotlin.jvm.internal.k.f(view, "view");
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleX", 1.0f, f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "scaleY", 1.0f, f2);
        animatorSet.setDuration(200L);
        animatorSet.setInterpolator(new DecelerateInterpolator());
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
        animatorSet.start();
    }

    public final void f(View view, float f) {
        kotlin.jvm.internal.k.f(view, "view");
        g(view, f, f);
    }

    public final void g(View view, float f, float f2) {
        kotlin.jvm.internal.k.f(view, "view");
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleX", f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "scaleY", f2, 1.0f);
        animatorSet.setDuration(200L);
        animatorSet.setInterpolator(new DecelerateInterpolator());
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
        animatorSet.start();
    }
}
