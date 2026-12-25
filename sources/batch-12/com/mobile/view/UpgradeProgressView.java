package com.mobile.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import bd.b;
import com.mobile.autoupdate.R$color;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class UpgradeProgressView extends View {
    private int a;
    private float b;
    private float c;
    private Paint d;
    private Paint e;
    private Paint f;
    private final RectF g;

    private void a() {
        Paint paint = new Paint(5);
        this.d = paint;
        paint.setStrokeCap(Paint.Cap.ROUND);
        this.d.setStyle(Paint.Style.FILL_AND_STROKE);
        this.d.setColor(Color.parseColor("#45454d"));
        this.e = new Paint(5);
        Paint paint2 = new Paint(5);
        this.f = paint2;
        paint2.setColor(-1);
        this.f.setTextSize(b.j(24));
    }

    public void setInvalid(boolean z) {
        this.e.setShader(z ? new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), new int[]{Color.parseColor("#5c5c66"), Color.parseColor("#5c5c66")}, (float[]) null, Shader.TileMode.CLAMP) : new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), new int[]{getResources().getColor(R$color.download_progress_start_color), getResources().getColor(R$color.download_progress_end_color)}, (float[]) null, Shader.TileMode.CLAMP));
        invalidate();
    }

    public void setProgress(int i) {
        if (i < 0 || i > 100) {
            return;
        }
        this.a = i;
        invalidate();
    }

    public UpgradeProgressView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = 0;
        this.c = 0.0f;
        this.g = new RectF();
        a();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        float fMeasureText;
        super.onDraw(canvas);
        float f = this.b;
        float measuredWidth = getMeasuredWidth();
        float f2 = this.b;
        canvas.drawLine(f, f, measuredWidth - f2, f2, this.d);
        float measuredWidth2 = ((this.a * 1.0f) * getMeasuredWidth()) / 100.0f;
        RectF rectF = this.g;
        rectF.left = 0.0f;
        rectF.top = 0.0f;
        rectF.right = measuredWidth2;
        rectF.bottom = getMeasuredHeight();
        RectF rectF2 = this.g;
        float f3 = this.b;
        canvas.drawRoundRect(rectF2, f3, f3, this.e);
        String str = this.a + "%";
        if (this.a <= 10) {
            fMeasureText = measuredWidth2 + this.b;
        } else {
            fMeasureText = (measuredWidth2 - this.f.measureText(str)) - this.b;
        }
        canvas.drawText(str, fMeasureText, this.c, this.f);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.b = (getMeasuredHeight() * 1.0f) / 2.0f;
        this.d.setStrokeWidth(getMeasuredHeight());
        this.e.setShader(new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), new int[]{getResources().getColor(R$color.download_progress_start_color), getResources().getColor(R$color.download_progress_end_color)}, (float[]) null, Shader.TileMode.CLAMP));
        this.e.setStrokeWidth(getMeasuredHeight());
        Paint.FontMetrics fontMetrics = this.f.getFontMetrics();
        float f = this.b;
        float f2 = fontMetrics.bottom;
        this.c = (f + ((f2 - fontMetrics.top) / 2.0f)) - f2;
    }
}
