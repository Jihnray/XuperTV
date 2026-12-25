package com.module.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class DownloadStatusView extends View {
    private final td.f a;
    private final RectF b;
    private float c;
    private final Path d;
    private final Path e;
    private float f;
    private float g;
    public Map<Integer, View> h = new LinkedHashMap();

    public DownloadStatusView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = td.g.a(a.e);
        this.b = new RectF();
        this.c = 2.0f;
        this.d = new Path();
        this.e = new Path();
    }

    private final Paint getPaint() {
        return (Paint) this.a.getValue();
    }

    public final float getFraction() {
        return this.g;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        k.f(canvas, "canvas");
        super.onDraw(canvas);
        getPaint().setStyle(Paint.Style.STROKE);
        getPaint().setStrokeWidth(this.c);
        getPaint().setColor(Color.parseColor("#b3b3b3"));
        canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, (getWidth() / 2.0f) - this.c, getPaint());
        getPaint().setColor(Color.parseColor("#0fbd13"));
        canvas.drawArc(this.b, -90.0f, 360 * getFraction(), false, getPaint());
        getPaint().setStrokeCap(Paint.Cap.ROUND);
        if (getFraction() == 1.0f) {
            getPaint().setColor(Color.parseColor("#0fbd13"));
            Path path = this.e;
            path.reset();
            path.moveTo(this.f, getHeight() / 2.0f);
            path.lineTo(this.f * 1.5f, (getHeight() * 2) / 3.0f);
            float width = getWidth();
            float f = this.f;
            path.lineTo(width - f, f);
            canvas.drawPath(this.e, getPaint());
            return;
        }
        getPaint().setColor(-1);
        Path path2 = this.d;
        path2.reset();
        path2.moveTo(getWidth() / 2.0f, this.f);
        path2.lineTo(getWidth() / 2.0f, getHeight() - this.f);
        path2.moveTo(this.f, getHeight() / 2.0f);
        path2.lineTo(getWidth() / 2.0f, getHeight() - this.f);
        path2.lineTo(getWidth() - this.f, getHeight() / 2.0f);
        canvas.drawPath(this.d, getPaint());
    }

    public final void setFraction(float f) {
        this.g = f;
        invalidate();
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        RectF rectF = this.b;
        float f = this.c;
        rectF.set(f, f, getWidth() - this.c, getHeight() - this.c);
        this.c = getWidth() / 12.0f;
        this.f = getWidth() * 0.3f;
    }
}
