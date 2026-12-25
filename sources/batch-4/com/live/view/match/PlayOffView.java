package com.live.view.match;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import bd.b;
import com.live.R$color;
import com.zhy.autolayout.AutoFrameLayout;
import core.request.result.MatchPromotion;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.k;
import r7.c;
import ud.j;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class PlayOffView extends AutoFrameLayout {
    private final ArrayList<View> A;
    private View B;
    private View C;
    private c D;
    private boolean E;
    public Map<Integer, View> F;
    private final String a;
    private float b;
    private float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f412d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f413e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f414f;
    private float g;
    private float h;
    private final Paint i;
    private final TextPaint j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Paint f415k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final TextPaint f416l;
    private float m;
    private float n;
    private float o;
    private float p;
    private final RectF q;
    private final RectF r;
    private final int s;
    private final int t;
    private final RectF u;
    private final int v;
    private int w;
    private int x;
    private MatchPromotion y;
    private final ArrayList<MatchPromotion> z;

    public PlayOffView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private final void s(MatchPromotion matchPromotion, MatchPromotion matchPromotion2, boolean z, int i, int i2, Paint paint) {
        if (z) {
            if (matchPromotion.getLeft() != null || matchPromotion.getRight() != null) {
                if (i == -1 && i2 <= 0) {
                    paint.setColor(this.v);
                    return;
                } else if (i != 1 || i2 < 0) {
                    paint.setColor(this.t);
                    return;
                } else {
                    paint.setColor(this.v);
                    return;
                }
            }
            int iO = o(matchPromotion2);
            if (iO == -1 && k.a(matchPromotion2.getLeft(), matchPromotion)) {
                paint.setColor(this.v);
                return;
            } else if (iO == 1 && k.a(matchPromotion2.getRight(), matchPromotion)) {
                paint.setColor(this.v);
                return;
            } else {
                paint.setColor(this.t);
                return;
            }
        }
        if (matchPromotion.getLeft() != null || matchPromotion.getRight() != null) {
            if (i == -1 && i2 <= 0) {
                paint.setColor(-1);
                return;
            } else if (i != 1 || i2 < 0) {
                paint.setColor(this.t);
                return;
            } else {
                paint.setColor(-1);
                return;
            }
        }
        int iO2 = o(matchPromotion2);
        if (iO2 == -1 && k.a(matchPromotion2.getLeft(), matchPromotion)) {
            paint.setColor(-1);
        } else if (iO2 == 1 && k.a(matchPromotion2.getRight(), matchPromotion)) {
            paint.setColor(-1);
        } else {
            paint.setColor(this.t);
        }
    }

    public final void q() {
        this.E = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayOffView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.F = new LinkedHashMap();
        this.a = "Final";
        this.i = new Paint(5);
        this.j = new TextPaint(5);
        this.f415k = new Paint(5);
        this.f416l = new TextPaint(5);
        this.q = new RectF();
        this.r = new RectF();
        this.s = Color.parseColor("#484a4d");
        this.t = Color.parseColor("#666666");
        this.u = new RectF();
        this.v = getResources().getColor(R$color.color_main);
        this.z = new ArrayList<>();
        this.A = new ArrayList<>();
        l();
    }

    private final void h(Canvas canvas, MatchPromotion matchPromotion, MatchPromotion matchPromotion2, int i, float f4, float f5, int i2, float f6, boolean z) {
        int i3;
        boolean z2;
        if (matchPromotion == null) {
            return;
        }
        int i4 = i2 / 2;
        float f8 = f4 - ((i4 == 0 ? this.p + this.b : i4 * ((this.p * 3) + this.b)) / 2);
        float f9 = (f4 + f4) - f8;
        float f10 = i == 1 ? f6 - f5 : f6 - this.f414f;
        int iO = o(matchPromotion);
        s(matchPromotion, matchPromotion2, z, iO, 0, this.i);
        canvas.drawLine(f10, f4, f6, f4, this.i);
        String str = "-1";
        if (matchPromotion.getLeft() != null) {
            if (!k.a(matchPromotion.getLeftScore(), "-1")) {
                s(matchPromotion, matchPromotion2, z, iO, -1, this.j);
                String leftScore = matchPromotion.getLeftScore();
                float f11 = this.b;
                canvas.drawText(leftScore, f10 + f11, f4 - f11, this.j);
            }
            s(matchPromotion, matchPromotion2, z, iO, -1, this.i);
            canvas.drawLine(f10, f8, f10, f4, this.i);
        } else {
            str = "-1";
        }
        if (matchPromotion.getRight() != null) {
            if (!k.a(matchPromotion.getRightScore(), str)) {
                s(matchPromotion, matchPromotion2, z, iO, 1, this.j);
                canvas.drawText(matchPromotion.getRightScore(), this.b + f10, f4 + this.f413e, this.j);
            }
            s(matchPromotion, matchPromotion2, z, iO, 1, this.i);
            canvas.drawLine(f10, f4, f10, f9, this.i);
        }
        if (iO == -1 && z) {
            i3 = 1;
            z2 = true;
        } else {
            i3 = 1;
            z2 = false;
        }
        boolean z3 = iO == i3 && z;
        int i5 = i + 1;
        h(canvas, matchPromotion.getLeft(), matchPromotion, i5, f8, f5, i4, f10, z2);
        h(canvas, matchPromotion.getRight(), matchPromotion, i5, f9, f5, i4, f10, z3);
    }

    private final void i(Canvas canvas) {
        if (this.y == null) {
            return;
        }
        this.i.setColor(this.t);
        float f4 = 2;
        float measuredHeight = getMeasuredHeight() / f4;
        int i = this.w / 4;
        float measuredWidth = ((getMeasuredWidth() - (this.o * f4)) - this.g) / f4;
        float f5 = measuredWidth - ((this.x - 1) * this.f414f);
        float measuredWidth2 = getMeasuredWidth();
        float f6 = this.o;
        float f8 = (measuredWidth2 - f6) - measuredWidth;
        float f9 = f6 + measuredWidth;
        MatchPromotion matchPromotion = this.y;
        k.c(matchPromotion);
        boolean zN = n(matchPromotion.getLeft());
        MatchPromotion matchPromotion2 = this.y;
        k.c(matchPromotion2);
        MatchPromotion left = matchPromotion2.getLeft();
        MatchPromotion matchPromotion3 = this.y;
        k.c(matchPromotion3);
        h(canvas, left, matchPromotion3, 1, measuredHeight, f5, i, f9, zN);
        MatchPromotion matchPromotion4 = this.y;
        k.c(matchPromotion4);
        boolean zN2 = n(matchPromotion4.getRight());
        MatchPromotion matchPromotion5 = this.y;
        k.c(matchPromotion5);
        MatchPromotion right = matchPromotion5.getRight();
        MatchPromotion matchPromotion6 = this.y;
        k.c(matchPromotion6);
        j(canvas, right, matchPromotion6, 1, measuredHeight, f5, i, f8, zN2);
    }

    private final void j(Canvas canvas, MatchPromotion matchPromotion, MatchPromotion matchPromotion2, int i, float f4, float f5, int i2, float f6, boolean z) {
        int i3;
        boolean z2;
        if (matchPromotion == null) {
            return;
        }
        int i4 = i2 / 2;
        float f8 = f4 - ((i4 == 0 ? this.p + this.b : i4 * ((this.p * 3) + this.b)) / 2);
        float f9 = (f4 + f4) - f8;
        float f10 = i == 1 ? f6 + f5 : f6 + this.f414f;
        int iO = o(matchPromotion);
        s(matchPromotion, matchPromotion2, z, iO, 0, this.i);
        canvas.drawLine(f6, f4, f10, f4, this.i);
        String str = "-1";
        if (matchPromotion.getLeft() != null) {
            if (!k.a(matchPromotion.getLeftScore(), "-1")) {
                s(matchPromotion, matchPromotion2, z, iO, -1, this.j);
                canvas.drawText(matchPromotion.getLeftScore(), f10 - this.f412d, f4 - this.b, this.j);
            }
            s(matchPromotion, matchPromotion2, z, iO, -1, this.i);
            canvas.drawLine(f10, f8, f10, f4, this.i);
        } else {
            str = "-1";
        }
        if (matchPromotion.getRight() != null) {
            if (!k.a(matchPromotion.getRightScore(), str)) {
                s(matchPromotion, matchPromotion2, z, iO, 1, this.j);
                canvas.drawText(matchPromotion.getRightScore(), f10 - this.f412d, f4 + this.f413e, this.j);
            }
            s(matchPromotion, matchPromotion2, z, iO, 1, this.i);
            canvas.drawLine(f10, f4, f10, f9, this.i);
        }
        if (iO == -1 && z) {
            i3 = 1;
            z2 = true;
        } else {
            i3 = 1;
            z2 = false;
        }
        boolean z3 = iO == i3 && z;
        int i5 = i + 1;
        j(canvas, matchPromotion.getLeft(), matchPromotion, i5, f8, f5, i4, f10, z2);
        j(canvas, matchPromotion.getRight(), matchPromotion, i5, f9, f5, i4, f10, z3);
    }

    private final void k(Canvas canvas) {
        this.i.setColor(this.s);
        int i = this.w / 4;
        for (int i2 = 0; i2 < i; i2++) {
            float f4 = this.p;
            float f5 = i2 * ((3 * f4) + this.b);
            float f6 = f4 + f5;
            RectF rectF = this.q;
            rectF.top = f5;
            rectF.bottom = f6;
            canvas.drawRect(rectF, this.i);
            RectF rectF2 = this.r;
            rectF2.top = f5;
            rectF2.bottom = f6;
            canvas.drawRect(rectF2, this.i);
            float f8 = this.p;
            float f9 = f5 + this.b + f8;
            float f10 = f8 + f9;
            RectF rectF3 = this.q;
            rectF3.top = f9;
            rectF3.bottom = f10;
            canvas.drawRect(rectF3, this.i);
            RectF rectF4 = this.r;
            rectF4.top = f9;
            rectF4.bottom = f10;
            canvas.drawRect(rectF4, this.i);
        }
    }

    private final void l() {
        this.b = b.j(10);
        this.c = b.j(15);
        float f4 = this.b;
        this.f412d = 2 * f4;
        this.f413e = 3 * f4;
        this.f414f = f4 * 6;
        this.j.setTextSize(b.j(24));
        this.f416l.setColor(-1);
        this.f416l.setFakeBoldText(true);
        this.f416l.setTextSize(b.j(32));
    }

    private final boolean n(MatchPromotion matchPromotion) {
        String leftScore;
        String rightScore;
        String str = "0";
        if (matchPromotion == null || (leftScore = matchPromotion.getLeftScore()) == null) {
            leftScore = "0";
        }
        if (matchPromotion != null && (rightScore = matchPromotion.getRightScore()) != null) {
            str = rightScore;
        }
        return !k.a(leftScore, str);
    }

    private final int o(MatchPromotion matchPromotion) {
        String leftScore;
        String rightScore;
        String str = "0";
        if (matchPromotion == null || (leftScore = matchPromotion.getLeftScore()) == null) {
            leftScore = "0";
        }
        if (matchPromotion != null && (rightScore = matchPromotion.getRightScore()) != null) {
            str = rightScore;
        }
        if (k.a(leftScore, str)) {
            return 0;
        }
        return leftScore.compareTo(str) > 0 ? -1 : 1;
    }

    public final void a() {
        c cVar = this.D;
        if (cVar != null) {
            int i = 0;
            for (Object obj : this.A) {
                int i2 = i + 1;
                if (i < 0) {
                    j.l();
                }
                View view = (View) obj;
                MatchPromotion matchPromotion = this.z.get(i);
                k.e(matchPromotion, "mTeamData[index]");
                MatchPromotion matchPromotion2 = matchPromotion;
                Context context = getContext();
                k.e(context, "context");
                cVar.c(context, view, matchPromotion2, i % 2 == 0);
                i = i2;
            }
            View view2 = this.B;
            if (view2 != null) {
                Context context2 = getContext();
                k.e(context2, "context");
                cVar.a(context2, view2, this.y);
            }
            View view3 = this.C;
            if (view3 != null) {
                Context context3 = getContext();
                k.e(context3, "context");
                cVar.f(context3, view3, this.y);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        k.f(canvas, "canvas");
        if (this.w == 0) {
            super.dispatchDraw(canvas);
            return;
        }
        k(canvas);
        i(canvas);
        g(canvas);
        super.dispatchDraw(canvas);
    }

    public final boolean m() {
        return this.E;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.w == 0) {
            return;
        }
        this.q.setEmpty();
        RectF rectF = this.q;
        rectF.left = 0.0f;
        rectF.right = this.o;
        this.r.setEmpty();
        this.r.left = getMeasuredWidth() - this.o;
        this.r.right = getMeasuredWidth();
        if (this.A.isEmpty()) {
            return;
        }
        int size = this.A.size() / 2;
        int i5 = size / 2;
        int i6 = (int) ((this.p * 3) + this.b);
        int measuredWidth = (int) (getMeasuredWidth() - this.o);
        for (int i8 = 0; i8 < i5; i8++) {
            int i9 = i8 * i6;
            int i10 = i8 * 2;
            View view = this.A.get(i10);
            k.e(view, "mTeamViews[teamIndex * 2]");
            View view2 = view;
            view2.layout(0, i9, view2.getMeasuredWidth(), view2.getMeasuredHeight() + i9);
            int i11 = size + i10;
            View view3 = this.A.get(i11);
            k.e(view3, "mTeamViews[leftCount + teamIndex * 2]");
            View view4 = view3;
            view4.layout(measuredWidth, i9, view4.getMeasuredWidth() + measuredWidth, view4.getMeasuredHeight() + i9);
            int i12 = i9 + ((int) (this.p + this.b));
            View view5 = this.A.get(i10 + 1);
            k.e(view5, "mTeamViews[teamIndex * 2 + 1]");
            View view6 = view5;
            view6.layout(0, i12, view6.getMeasuredWidth(), view6.getMeasuredHeight() + i12);
            View view7 = this.A.get(i11 + 1);
            k.e(view7, "mTeamViews[leftCount + teamIndex * 2 + 1]");
            View view8 = view7;
            view8.layout(measuredWidth, i12, view8.getMeasuredWidth() + measuredWidth, view8.getMeasuredHeight() + i12);
        }
        View view9 = this.B;
        if (view9 != null) {
            int measuredWidth2 = (getMeasuredWidth() - view9.getMeasuredWidth()) / 2;
            int measuredHeight = (getMeasuredHeight() - view9.getMeasuredHeight()) / 2;
            view9.layout(measuredWidth2, measuredHeight, view9.getMeasuredWidth() + measuredWidth2, view9.getMeasuredHeight() + measuredHeight);
        }
        View view10 = this.C;
        if (view10 == null || view10.getVisibility() != 0) {
            return;
        }
        int measuredWidth3 = (getMeasuredWidth() - view10.getMeasuredWidth()) / 2;
        int measuredHeight2 = getMeasuredHeight();
        View view11 = this.B;
        int measuredHeight3 = (int) ((((measuredHeight2 - (view11 != null ? view11.getMeasuredHeight() : 0)) / 2) - view10.getMeasuredHeight()) - this.n);
        view10.layout(measuredWidth3, measuredHeight3, view10.getMeasuredWidth() + measuredWidth3, view10.getMeasuredHeight() + measuredHeight3);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        if (this.w == 0) {
            super.onMeasure(i, i2);
            return;
        }
        if (getChildCount() != 0) {
            int childCount = getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                measureChildWithMargins(getChildAt(i3), i, 0, i2, 0);
            }
        }
        int i4 = this.w / 2;
        int i5 = i4 / 2;
        setMeasuredDimension(i, (int) ((((i4 + i5) - 1) * this.p) + (this.b * i5)));
    }

    public final void p(float f4, float f5, float f6, float f8) {
        this.o = f4;
        this.p = f5;
        this.g = f6;
        this.h = f8;
    }

    public final void r(float f4, float f5) {
        this.m = f4;
        this.n = f5;
    }

    public final void setAdapter(c cVar) {
        k.f(cVar, "adapter");
        this.D = cVar;
    }

    public final void t(MatchPromotion matchPromotion, ArrayList<MatchPromotion> arrayList, int i, int i2) {
        k.f(matchPromotion, "playOffGragh");
        k.f(arrayList, "promotionTeamList");
        this.y = matchPromotion;
        this.z.clear();
        this.z.addAll(arrayList);
        this.x = i;
        this.w = i2;
    }

    private final void g(Canvas canvas) {
        float f4 = 2;
        float measuredWidth = getMeasuredWidth() / f4;
        float measuredHeight = getMeasuredHeight() / f4;
        float f5 = this.g / f4;
        float f6 = this.h / f4;
        this.f415k.setColor(this.t);
        this.f415k.setStyle(Paint.Style.STROKE);
        this.u.setEmpty();
        RectF rectF = this.u;
        rectF.left = measuredWidth - f5;
        float f8 = measuredHeight - f6;
        rectF.top = f8;
        rectF.right = f5 + measuredWidth;
        rectF.bottom = measuredHeight + f6;
        float f9 = this.b;
        canvas.drawRoundRect(rectF, f9, f9, this.f415k);
        this.f415k.setColor(-1);
        this.f415k.setStyle(Paint.Style.FILL);
        RectF rectF2 = this.u;
        float f10 = this.b;
        rectF2.inset(f10, f10);
        RectF rectF3 = this.u;
        float f11 = this.b;
        canvas.drawRoundRect(rectF3, f11, f11, this.f415k);
        this.f415k.setColor(this.v);
        this.u.setEmpty();
        RectF rectF4 = this.u;
        float f12 = this.m;
        float f13 = measuredWidth - (f12 / f4);
        rectF4.left = f13;
        float f14 = this.n;
        float f15 = f8 - (f14 / f4);
        rectF4.top = f15;
        rectF4.right = f13 + f12;
        rectF4.bottom = f15 + f14;
        float f16 = this.f412d;
        canvas.drawRoundRect(rectF4, f16, f16, this.f415k);
        String str = this.a;
        canvas.drawText(str, measuredWidth - (this.f416l.measureText(str) / f4), this.u.bottom - this.c, this.f416l);
    }

    public final void c() {
        if (m()) {
            return;
        }
        removeAllViews();
        this.A.clear();
        c cVar = this.D;
        if (cVar != null) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
            int i = this.w / 2;
            for (int i2 = 0; i2 < i; i2++) {
                c cVar2 = this.D;
                if (cVar2 != null) {
                    k.e(layoutInflaterFrom, "layoutInflater");
                    View viewE = cVar2.e(layoutInflaterFrom, true);
                    addView(viewE, (int) this.o, (int) this.p);
                    this.A.add(viewE);
                }
            }
            for (int i3 = 0; i3 < i; i3++) {
                c cVar3 = this.D;
                if (cVar3 != null) {
                    k.e(layoutInflaterFrom, "layoutInflater");
                    View viewE2 = cVar3.e(layoutInflaterFrom, false);
                    addView(viewE2, (int) this.o, (int) this.p);
                    this.A.add(viewE2);
                }
            }
            k.e(layoutInflaterFrom, "layoutInflater");
            View viewD = cVar.d(layoutInflaterFrom);
            this.B = viewD;
            k.c(viewD);
            addView(viewD, (int) this.g, (int) this.h);
            View viewB = cVar.b(layoutInflaterFrom);
            this.C = viewB;
            k.c(viewB);
            addView(viewB, b.j(155), b.j(150));
        }
        q();
    }
}
