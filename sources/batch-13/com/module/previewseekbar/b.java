package com.module.previewseekbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
class b extends com.module.previewseekbar.a {
    private AnimatorListenerAdapter f;

    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            b.this.c.setVisibility(4);
        }
    }

    @Override // com.module.previewseekbar.a
    public void e() {
        this.c.setAlpha(1.0f);
        this.c.animate().cancel();
        this.c.animate().setDuration(200L).alpha(0.0f).setListener(this.f);
    }

    @Override // com.module.previewseekbar.a
    public void f() {
        this.c.setX(a());
    }

    public b(ViewGroup viewGroup, e eVar, View view, FrameLayout frameLayout, View view2) {
        super(viewGroup, eVar, view, frameLayout, view2);
        this.f = new a();
    }

    @Override // com.module.previewseekbar.a
    public void g() {
        f();
        this.c.setVisibility(0);
        this.c.setAlpha(0.0f);
        this.c.animate().cancel();
        this.c.animate().setDuration(200L).alpha(1.0f).setListener(null);
    }
}
