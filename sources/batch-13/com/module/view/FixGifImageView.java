package com.module.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.appcompat.widget.r;
import av.y0;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class FixGifImageView extends r {
    private ia.f c;
    public Map<Integer, View> d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FixGifImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        k.f(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FixGifImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        k.f(context, "context");
        this.d = new LinkedHashMap();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        k.f(canvas, "canvas");
        try {
            super.onDraw(canvas);
        } catch (RuntimeException e) {
            Log.e("FixGifImageView", "find exception and view is " + this);
            throw e;
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (drawable == null) {
            this.c = null;
        }
        if (!(drawable instanceof ia.f)) {
            super.setImageDrawable(drawable);
            y0.a(this, drawable);
            return;
        }
        ia.f fVar = (ia.f) drawable;
        this.c = fVar;
        if (isFocused() || getDrawableState()[0] == 16842908) {
            Drawable drawableA = fVar.a();
            super.setImageDrawable(drawableA);
            y0.a(this, drawableA);
            ia.f fVar2 = this.c;
            k.c(fVar2);
            if (fVar2.b() instanceof x1.c) {
                ia.f fVar3 = this.c;
                k.c(fVar3);
                Drawable drawableB = fVar3.b();
                k.d(drawableB, "null cannot be cast to non-null type com.bumptech.glide.load.resource.gif.GifDrawable");
                ((x1.c) drawableB).stop();
            }
            ia.f fVar4 = this.c;
            k.c(fVar4);
            if (fVar4.c() instanceof x1.c) {
                ia.f fVar5 = this.c;
                k.c(fVar5);
                Drawable drawableC = fVar5.c();
                k.d(drawableC, "null cannot be cast to non-null type com.bumptech.glide.load.resource.gif.GifDrawable");
                ((x1.c) drawableC).stop();
            }
            ia.f fVar6 = this.c;
            k.c(fVar6);
            if (fVar6.a() instanceof x1.c) {
                ia.f fVar7 = this.c;
                k.c(fVar7);
                Drawable drawableA2 = fVar7.a();
                k.d(drawableA2, "null cannot be cast to non-null type com.bumptech.glide.load.resource.gif.GifDrawable");
                ((x1.c) drawableA2).start();
                return;
            }
            return;
        }
        if (isSelected()) {
            Drawable drawableC2 = fVar.c();
            super.setImageDrawable(drawableC2);
            y0.a(this, drawableC2);
            ia.f fVar8 = this.c;
            k.c(fVar8);
            if (fVar8.b() instanceof x1.c) {
                ia.f fVar9 = this.c;
                k.c(fVar9);
                Drawable drawableB2 = fVar9.b();
                k.d(drawableB2, "null cannot be cast to non-null type com.bumptech.glide.load.resource.gif.GifDrawable");
                ((x1.c) drawableB2).stop();
            }
            ia.f fVar10 = this.c;
            k.c(fVar10);
            if (fVar10.c() instanceof x1.c) {
                ia.f fVar11 = this.c;
                k.c(fVar11);
                Drawable drawableC3 = fVar11.c();
                k.d(drawableC3, "null cannot be cast to non-null type com.bumptech.glide.load.resource.gif.GifDrawable");
                ((x1.c) drawableC3).start();
            }
            ia.f fVar12 = this.c;
            k.c(fVar12);
            if (fVar12.a() instanceof x1.c) {
                ia.f fVar13 = this.c;
                k.c(fVar13);
                Drawable drawableA3 = fVar13.a();
                k.d(drawableA3, "null cannot be cast to non-null type com.bumptech.glide.load.resource.gif.GifDrawable");
                ((x1.c) drawableA3).stop();
                return;
            }
            return;
        }
        Drawable drawableB3 = fVar.b();
        super.setImageDrawable(drawableB3);
        y0.a(this, drawableB3);
        ia.f fVar14 = this.c;
        k.c(fVar14);
        if (fVar14.b() instanceof x1.c) {
            ia.f fVar15 = this.c;
            k.c(fVar15);
            Drawable drawableB4 = fVar15.b();
            k.d(drawableB4, "null cannot be cast to non-null type com.bumptech.glide.load.resource.gif.GifDrawable");
            ((x1.c) drawableB4).start();
        }
        ia.f fVar16 = this.c;
        k.c(fVar16);
        if (fVar16.c() instanceof x1.c) {
            ia.f fVar17 = this.c;
            k.c(fVar17);
            Drawable drawableC4 = fVar17.c();
            k.d(drawableC4, "null cannot be cast to non-null type com.bumptech.glide.load.resource.gif.GifDrawable");
            ((x1.c) drawableC4).stop();
        }
        ia.f fVar18 = this.c;
        k.c(fVar18);
        if (fVar18.a() instanceof x1.c) {
            ia.f fVar19 = this.c;
            k.c(fVar19);
            Drawable drawableA4 = fVar19.a();
            k.d(drawableA4, "null cannot be cast to non-null type com.bumptech.glide.load.resource.gif.GifDrawable");
            ((x1.c) drawableA4).stop();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        if (!isFocused() && getDrawableState()[0] != 16842908) {
            if (isSelected()) {
                ia.f fVar = this.c;
                if (fVar != null) {
                    k.c(fVar);
                    Drawable drawableC = fVar.c();
                    super.setImageDrawable(drawableC);
                    y0.a(this, drawableC);
                    ia.f fVar2 = this.c;
                    k.c(fVar2);
                    if (fVar2.b() instanceof x1.c) {
                        ia.f fVar3 = this.c;
                        k.c(fVar3);
                        Drawable drawableB = fVar3.b();
                        k.d(drawableB, "null cannot be cast to non-null type com.bumptech.glide.load.resource.gif.GifDrawable");
                        ((x1.c) drawableB).stop();
                    }
                    ia.f fVar4 = this.c;
                    k.c(fVar4);
                    if (fVar4.c() instanceof x1.c) {
                        ia.f fVar5 = this.c;
                        k.c(fVar5);
                        Drawable drawableC2 = fVar5.c();
                        k.d(drawableC2, "null cannot be cast to non-null type com.bumptech.glide.load.resource.gif.GifDrawable");
                        ((x1.c) drawableC2).start();
                    }
                    ia.f fVar6 = this.c;
                    k.c(fVar6);
                    if (fVar6.a() instanceof x1.c) {
                        ia.f fVar7 = this.c;
                        k.c(fVar7);
                        Drawable drawableA = fVar7.a();
                        k.d(drawableA, "null cannot be cast to non-null type com.bumptech.glide.load.resource.gif.GifDrawable");
                        ((x1.c) drawableA).stop();
                        return;
                    }
                    return;
                }
                return;
            }
            ia.f fVar8 = this.c;
            if (fVar8 != null) {
                k.c(fVar8);
                Drawable drawableB2 = fVar8.b();
                super.setImageDrawable(drawableB2);
                y0.a(this, drawableB2);
                ia.f fVar9 = this.c;
                k.c(fVar9);
                if (fVar9.b() instanceof x1.c) {
                    ia.f fVar10 = this.c;
                    k.c(fVar10);
                    Drawable drawableB3 = fVar10.b();
                    k.d(drawableB3, "null cannot be cast to non-null type com.bumptech.glide.load.resource.gif.GifDrawable");
                    ((x1.c) drawableB3).start();
                }
                ia.f fVar11 = this.c;
                k.c(fVar11);
                if (fVar11.c() instanceof x1.c) {
                    ia.f fVar12 = this.c;
                    k.c(fVar12);
                    Drawable drawableC3 = fVar12.c();
                    k.d(drawableC3, "null cannot be cast to non-null type com.bumptech.glide.load.resource.gif.GifDrawable");
                    ((x1.c) drawableC3).stop();
                }
                ia.f fVar13 = this.c;
                k.c(fVar13);
                if (fVar13.a() instanceof x1.c) {
                    ia.f fVar14 = this.c;
                    k.c(fVar14);
                    Drawable drawableA2 = fVar14.a();
                    k.d(drawableA2, "null cannot be cast to non-null type com.bumptech.glide.load.resource.gif.GifDrawable");
                    ((x1.c) drawableA2).stop();
                    return;
                }
                return;
            }
            return;
        }
        ia.f fVar15 = this.c;
        if (fVar15 != null) {
            k.c(fVar15);
            Drawable drawableA3 = fVar15.a();
            super.setImageDrawable(drawableA3);
            y0.a(this, drawableA3);
            ia.f fVar16 = this.c;
            k.c(fVar16);
            if (fVar16.b() instanceof x1.c) {
                ia.f fVar17 = this.c;
                k.c(fVar17);
                Drawable drawableB4 = fVar17.b();
                k.d(drawableB4, "null cannot be cast to non-null type com.bumptech.glide.load.resource.gif.GifDrawable");
                ((x1.c) drawableB4).stop();
            }
            ia.f fVar18 = this.c;
            k.c(fVar18);
            if (fVar18.c() instanceof x1.c) {
                ia.f fVar19 = this.c;
                k.c(fVar19);
                Drawable drawableC4 = fVar19.c();
                k.d(drawableC4, "null cannot be cast to non-null type com.bumptech.glide.load.resource.gif.GifDrawable");
                ((x1.c) drawableC4).stop();
            }
            ia.f fVar20 = this.c;
            k.c(fVar20);
            if (fVar20.a() instanceof x1.c) {
                ia.f fVar21 = this.c;
                k.c(fVar21);
                Drawable drawableA4 = fVar21.a();
                k.d(drawableA4, "null cannot be cast to non-null type com.bumptech.glide.load.resource.gif.GifDrawable");
                ((x1.c) drawableA4).start();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ia.f fVar = this.c;
        if (fVar != null) {
            k.c(fVar);
            if (fVar.b() instanceof x1.c) {
                ia.f fVar2 = this.c;
                k.c(fVar2);
                Drawable drawableB = fVar2.b();
                k.d(drawableB, "null cannot be cast to non-null type com.bumptech.glide.load.resource.gif.GifDrawable");
                ((x1.c) drawableB).stop();
            }
            ia.f fVar3 = this.c;
            k.c(fVar3);
            if (fVar3.c() instanceof x1.c) {
                ia.f fVar4 = this.c;
                k.c(fVar4);
                Drawable drawableC = fVar4.c();
                k.d(drawableC, "null cannot be cast to non-null type com.bumptech.glide.load.resource.gif.GifDrawable");
                ((x1.c) drawableC).stop();
            }
            ia.f fVar5 = this.c;
            k.c(fVar5);
            if (fVar5.a() instanceof x1.c) {
                ia.f fVar6 = this.c;
                k.c(fVar6);
                Drawable drawableA = fVar6.a();
                k.d(drawableA, "null cannot be cast to non-null type com.bumptech.glide.load.resource.gif.GifDrawable");
                ((x1.c) drawableA).stop();
            }
        }
    }

    public /* synthetic */ FixGifImageView(Context context, AttributeSet attributeSet, int i, int i2, kotlin.jvm.internal.g gVar) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
