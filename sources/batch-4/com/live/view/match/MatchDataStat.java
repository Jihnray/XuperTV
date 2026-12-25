package com.live.view.match;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import bd.b;
import com.live.R$color;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.k;
import r7.a;
import ud.j;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class MatchDataStat extends View {
    private float a;
    private float b;
    private float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f402d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final TextPaint f403e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ArrayList<a> f404f;
    public Map<Integer, View> g;

    public MatchDataStat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MatchDataStat(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.g = new LinkedHashMap();
        this.f403e = new TextPaint(5);
        this.f404f = new ArrayList<>();
        a();
    }

    private final void a() {
        this.f403e.setColor(androidx.core.content.a.d(getContext(), R$color.color_font_normal));
        this.f403e.setTextSize(b.j(28));
        this.b = b.j(40);
        this.c = b.j(55);
        Paint.FontMetrics fontMetrics = this.f403e.getFontMetrics();
        this.f402d = ((this.c - fontMetrics.descent) - fontMetrics.ascent) / 2;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        k.f(canvas, "canvas");
        super.draw(canvas);
        int i = 0;
        for (Object obj : this.f404f) {
            int i2 = i + 1;
            if (i < 0) {
                j.l();
            }
            a aVar = (a) obj;
            float f4 = (i * this.c) + this.f402d;
            if (canvas != null) {
                canvas.drawText(aVar.c(), this.b, f4, this.f403e);
            }
            float fMeasureText = this.f403e.measureText(aVar.a());
            if (canvas != null) {
                canvas.drawText(aVar.a(), (getMeasuredWidth() - this.b) - fMeasureText, f4, this.f403e);
            }
            float fMeasureText2 = this.f403e.measureText(aVar.b());
            if (canvas != null) {
                canvas.drawText(aVar.b(), this.a - (fMeasureText2 / 2), f4, this.f403e);
            }
            i = i2;
        }
    }

    public final void setDataStats(ArrayList<a> arrayList) {
        k.f(arrayList, "dataStats");
        this.f404f.clear();
        this.f404f.addAll(arrayList);
        invalidate();
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a = getMeasuredWidth() / 2;
    }
}
