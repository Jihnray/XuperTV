package com.live.view.match;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.content.a;
import bd.b;
import com.live.R$color;
import com.live.R$styleable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class MatchRankDesc extends View {
    private String a;
    private String b;
    private final TextPaint c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final TextPaint f410d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f411e;

    public MatchRankDesc(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MatchRankDesc(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f411e = new LinkedHashMap();
        this.a = "";
        this.b = "";
        this.c = new TextPaint(5);
        this.f410d = new TextPaint(5);
        a(attributeSet);
    }

    private final void a(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.V);
            k.e(typedArrayObtainStyledAttributes, "context.obtainStyledAttr….styleable.MatchRankDesc)");
            String string = typedArrayObtainStyledAttributes.getString(R$styleable.MatchRankDesc_simplifyText);
            String str = "";
            if (string == null) {
                string = "";
            } else {
                k.e(string, "ta.getString(R.styleable…kDesc_simplifyText) ?: \"\"");
            }
            this.a = string;
            String string2 = typedArrayObtainStyledAttributes.getString(R$styleable.MatchRankDesc_descText);
            if (string2 != null) {
                k.e(string2, "ta.getString(R.styleable…hRankDesc_descText) ?: \"\"");
                str = string2;
            }
            this.b = str;
            typedArrayObtainStyledAttributes.recycle();
        }
        this.c.setColor(a.d(getContext(), R$color.color_font_main));
        this.c.setTextSize(b.j(24));
        this.c.setFakeBoldText(true);
        this.f410d.setColor(a.d(getContext(), R$color.color_font_normal));
        this.f410d.setTextSize(b.j(20));
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        k.f(canvas, "canvas");
        super.onDraw(canvas);
        if (getVisibility() == 4 || wa.b.c(this.a) || wa.b.c(this.b)) {
            return;
        }
        Paint.FontMetrics fontMetrics = this.c.getFontMetrics();
        float measuredHeight = (getMeasuredHeight() / 2) - ((fontMetrics.descent + fontMetrics.ascent) / 2);
        float f4 = 0.0f;
        if (wa.b.f(this.a)) {
            float fMeasureText = this.c.measureText(this.a);
            canvas.drawText(this.a, 0.0f, measuredHeight, this.c);
            f4 = fMeasureText;
        }
        if (wa.b.f(this.b)) {
            canvas.drawText(this.b, f4, measuredHeight, this.f410d);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        if (getVisibility() == 4) {
            Paint.FontMetrics fontMetrics = this.c.getFontMetrics();
            setMeasuredDimension(0, (int) (fontMetrics.bottom - fontMetrics.top));
        } else {
            if (!wa.b.c(this.a) && !wa.b.c(this.b)) {
                float fMeasureText = this.c.measureText(this.a) + this.f410d.measureText(this.b);
                Paint.FontMetrics fontMetrics2 = this.c.getFontMetrics();
                setMeasuredDimension((int) fMeasureText, (int) (fontMetrics2.bottom - fontMetrics2.top));
                return;
            }
            setMeasuredDimension(0, 0);
        }
    }
}
