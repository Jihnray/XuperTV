package com.live.view.match;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.content.a;
import com.live.R$color;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.k;
import r7.b;
import ud.j;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class MatchPercentStat extends View {
    private float a;
    private float b;
    private float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f405d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f406e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f407f;
    private float g;
    private float h;
    private float i;
    private float j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final TextPaint f408k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final TextPaint f409l;
    private final TextPaint m;
    private final TextPaint n;
    private final ArrayList<b> o;
    public Map<Integer, View> p;

    public MatchPercentStat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MatchPercentStat(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.p = new LinkedHashMap();
        this.f408k = new TextPaint(5);
        this.f409l = new TextPaint(5);
        this.m = new TextPaint(5);
        this.n = new TextPaint(5);
        this.o = new ArrayList<>();
        c();
    }

    private final void a(Canvas canvas, b bVar, int i) {
        if (bVar.c() == bVar.a()) {
            if (canvas != null) {
                float f4 = this.f406e;
                float f5 = i;
                float f6 = this.h;
                canvas.drawRect(f4, (f5 * f6) + this.c, this.g - 1, (f5 * f6) + this.f407f, this.n);
            }
            if (canvas != null) {
                float f8 = i;
                canvas.drawRect(1 + this.g, (this.h * f8) + this.c, getMeasuredWidth() - this.f406e, this.f407f + (f8 * this.h), this.m);
                return;
            }
            return;
        }
        int iC = bVar.c();
        int iA = bVar.a();
        int i2 = (iC == 0 || iA == 0) ? 0 : 1;
        float measuredWidth = getMeasuredWidth();
        float f9 = this.f406e;
        int i3 = (iC * 100) / (iC + iA);
        float f10 = ((measuredWidth - (2 * f9)) * i3) / 100;
        if (i3 != 0 && canvas != null) {
            float f11 = i;
            float f12 = this.h;
            canvas.drawRect(f9, (f11 * f12) + this.c, (f9 + f10) - i2, (f11 * f12) + this.f407f, iC > iA ? this.n : this.m);
        }
        if (i3 == 100 || canvas == null) {
            return;
        }
        float f13 = i;
        canvas.drawRect(i2 + this.f406e + f10, (this.h * f13) + this.c, getMeasuredWidth() - this.f406e, this.f407f + (f13 * this.h), iC > iA ? this.m : this.n);
    }

    private final void c() {
        TextPaint textPaint = this.f408k;
        Context context = getContext();
        int i = R$color.color_font_normal;
        textPaint.setColor(a.d(context, i));
        this.f408k.setTextSize(bd.b.j(28));
        this.f409l.setColor(a.d(getContext(), i));
        this.f409l.setTextSize(bd.b.j(36));
        this.m.setColor(a.d(getContext(), R$color.color_main));
        this.n.setColor(a.d(getContext(), R$color.color_match_percent_stat));
        this.a = bd.b.j(20);
        this.b = bd.b.j(56);
        this.c = bd.b.j(75);
        this.f405d = bd.b.j(85);
        this.f406e = bd.b.j(94);
        this.f407f = bd.b.j(95);
        this.h = bd.b.j(110);
        Paint.FontMetrics fontMetrics = this.f408k.getFontMetrics();
        float fJ = bd.b.j(40);
        float f4 = fontMetrics.descent + fontMetrics.ascent;
        float f5 = 2;
        this.i = fJ - (f4 / f5);
        Paint.FontMetrics fontMetrics2 = this.f409l.getFontMetrics();
        this.j = this.f405d - ((fontMetrics2.descent + fontMetrics2.ascent) / f5);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        k.f(canvas, "canvas");
        super.onDraw(canvas);
        int i = 0;
        for (Object obj : this.o) {
            int i2 = i + 1;
            if (i < 0) {
                j.l();
            }
            b bVar = (b) obj;
            float fMeasureText = this.f408k.measureText(bVar.b());
            if (canvas != null) {
                canvas.drawText(bVar.b(), (getMeasuredWidth() - fMeasureText) / 2, this.i + (i * this.h), this.f408k);
            }
            a(canvas, bVar, i);
            b(canvas, bVar, i);
            i = i2;
        }
    }

    public final void setPercentStats(ArrayList<b> arrayList) {
        k.f(arrayList, "percentStats");
        this.o.clear();
        this.o.addAll(arrayList);
    }

    private final void b(Canvas canvas, b bVar, int i) {
        String strValueOf;
        String strValueOf2;
        if (bVar.d()) {
            StringBuilder sb = new StringBuilder();
            sb.append(bVar.c());
            sb.append('%');
            strValueOf = sb.toString();
        } else {
            strValueOf = String.valueOf(bVar.c());
        }
        float fMeasureText = this.f409l.measureText(strValueOf);
        if (canvas != null) {
            canvas.drawText(strValueOf, this.b - (fMeasureText / 2), this.j + (i * this.h), this.f409l);
        }
        if (bVar.d()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(bVar.a());
            sb2.append('%');
            strValueOf2 = sb2.toString();
        } else {
            strValueOf2 = String.valueOf(bVar.a());
        }
        float fMeasureText2 = this.f409l.measureText(strValueOf2);
        if (canvas != null) {
            canvas.drawText(strValueOf2, (getMeasuredWidth() - this.b) - (fMeasureText2 / 2), this.j + (i * this.h), this.f409l);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.g = getMeasuredWidth() / 2;
    }
}
