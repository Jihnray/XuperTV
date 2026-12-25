package com.widget.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import com.widget.R;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class LabelView extends View {
    private static final int DEFAULT_DEGREES = 45;
    private int mBackgroundColor;
    private Paint mBackgroundPaint;
    private boolean mFillTriangle;
    private int mGravity;
    private float mMinSize;
    private float mPadding;
    private Path mPath;
    private boolean mTextAllCaps;
    private boolean mTextBold;
    private int mTextColor;
    private String mTextContent;
    private Paint mTextPaint;
    private float mTextSize;

    public LabelView(Context context) {
        this(context, null);
    }

    public LabelView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mTextPaint = new Paint(1);
        this.mBackgroundPaint = new Paint(1);
        this.mPath = new Path();
        obtainAttributes(context, attributeSet);
        this.mTextPaint.setTextAlign(Paint.Align.CENTER);
    }

    private void obtainAttributes(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.LabelView);
        this.mTextContent = typedArrayObtainStyledAttributes.getString(R.styleable.LabelView_lv_text);
        this.mTextColor = typedArrayObtainStyledAttributes.getColor(R.styleable.LabelView_lv_text_color, Color.parseColor("#ffffff"));
        this.mTextSize = typedArrayObtainStyledAttributes.getDimension(R.styleable.LabelView_lv_text_size, sp2px(11.0f));
        this.mTextBold = typedArrayObtainStyledAttributes.getBoolean(R.styleable.LabelView_lv_text_bold, true);
        this.mTextAllCaps = typedArrayObtainStyledAttributes.getBoolean(R.styleable.LabelView_lv_text_all_caps, true);
        this.mFillTriangle = typedArrayObtainStyledAttributes.getBoolean(R.styleable.LabelView_lv_fill_triangle, false);
        this.mBackgroundColor = typedArrayObtainStyledAttributes.getColor(R.styleable.LabelView_lv_background_color, Color.parseColor("#FF4081"));
        this.mMinSize = typedArrayObtainStyledAttributes.getDimension(R.styleable.LabelView_lv_min_size, dp2px(this.mFillTriangle ? 35.0f : 50.0f));
        this.mPadding = typedArrayObtainStyledAttributes.getDimension(R.styleable.LabelView_lv_padding, dp2px(3.5f));
        this.mGravity = typedArrayObtainStyledAttributes.getInt(R.styleable.LabelView_lv_gravity, 51);
        typedArrayObtainStyledAttributes.recycle();
    }

    public int getBgColor() {
        return this.mBackgroundColor;
    }

    public int getGravity() {
        return this.mGravity;
    }

    public float getMinSize() {
        return this.mMinSize;
    }

    public float getPadding() {
        return this.mPadding;
    }

    public String getText() {
        return this.mTextContent;
    }

    public int getTextColor() {
        return this.mTextColor;
    }

    public float getTextSize() {
        return this.mTextSize;
    }

    public boolean isFillTriangle() {
        return this.mFillTriangle;
    }

    public boolean isTextAllCaps() {
        return this.mTextAllCaps;
    }

    public boolean isTextBold() {
        return this.mTextBold;
    }

    public void setBgColor(int i) {
        this.mBackgroundColor = i;
        invalidate();
    }

    public void setFillTriangle(boolean z) {
        this.mFillTriangle = z;
        invalidate();
    }

    public void setGravity(int i) {
        this.mGravity = i;
    }

    public void setText(String str) {
        this.mTextContent = str;
        invalidate();
    }

    public void setTextAllCaps(boolean z) {
        this.mTextAllCaps = z;
        invalidate();
    }

    public void setTextBold(boolean z) {
        this.mTextBold = z;
        invalidate();
    }

    public void setTextColor(int i) {
        this.mTextColor = i;
        invalidate();
    }

    private void drawText(int i, float f, Canvas canvas, float f2, boolean z) {
        float f3;
        canvas.save();
        float f4 = i / 2.0f;
        canvas.rotate(f, f4, f4);
        float f5 = f2 + (this.mPadding * 2.0f);
        if (z) {
            f3 = (-f5) / 2.0f;
        } else {
            f3 = f5 / 2.0f;
        }
        float fDescent = ((i / 2) - ((this.mTextPaint.descent() + this.mTextPaint.ascent()) / 2.0f)) + f3;
        String upperCase = this.mTextContent;
        if (upperCase != null) {
            if (this.mTextAllCaps) {
                upperCase = upperCase.toUpperCase();
            }
            canvas.drawText(upperCase, getPaddingLeft() + (((i - getPaddingLeft()) - getPaddingRight()) / 2), fDescent, this.mTextPaint);
        }
        canvas.restore();
    }

    private void drawTextWhenFill(int i, float f, Canvas canvas, boolean z) {
        int i2;
        String upperCase;
        canvas.save();
        float f2 = i / 2.0f;
        canvas.rotate(f, f2, f2);
        if (z) {
            i2 = (-i) / 4;
        } else {
            i2 = i / 4;
        }
        float fDescent = ((i / 2) - ((this.mTextPaint.descent() + this.mTextPaint.ascent()) / 2.0f)) + i2;
        if (this.mTextAllCaps) {
            upperCase = this.mTextContent.toUpperCase();
        } else {
            upperCase = this.mTextContent;
        }
        canvas.drawText(upperCase, getPaddingLeft() + (((i - getPaddingLeft()) - getPaddingRight()) / 2), fDescent, this.mTextPaint);
        canvas.restore();
    }

    private int measureWidth(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != 1073741824) {
            int paddingLeft = getPaddingLeft() + getPaddingRight();
            this.mTextPaint.setColor(this.mTextColor);
            this.mTextPaint.setTextSize(this.mTextSize);
            double dMeasureText = paddingLeft + ((int) this.mTextPaint.measureText(this.mTextContent + ""));
            double dSqrt = Math.sqrt(2.0d);
            Double.isNaN(dMeasureText);
            int iMin = (int) (dMeasureText * dSqrt);
            if (mode == Integer.MIN_VALUE) {
                iMin = Math.min(iMin, size);
            }
            return Math.max((int) this.mMinSize, iMin);
        }
        return size;
    }

    protected int dp2px(float f) {
        return (int) ((f * getResources().getDisplayMetrics().density) + 0.5f);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int height = getHeight();
        this.mTextPaint.setColor(this.mTextColor);
        this.mTextPaint.setTextSize(this.mTextSize);
        this.mTextPaint.setFakeBoldText(this.mTextBold);
        this.mBackgroundPaint.setColor(this.mBackgroundColor);
        float fDescent = this.mTextPaint.descent() - this.mTextPaint.ascent();
        if (this.mFillTriangle) {
            int i = this.mGravity;
            if (i == 51) {
                this.mPath.reset();
                this.mPath.moveTo(0.0f, 0.0f);
                float f = height;
                this.mPath.lineTo(0.0f, f);
                this.mPath.lineTo(f, 0.0f);
                this.mPath.close();
                canvas.drawPath(this.mPath, this.mBackgroundPaint);
                drawTextWhenFill(height, -45.0f, canvas, true);
                return;
            }
            if (i == 53) {
                this.mPath.reset();
                float f2 = height;
                this.mPath.moveTo(f2, 0.0f);
                this.mPath.lineTo(0.0f, 0.0f);
                this.mPath.lineTo(f2, f2);
                this.mPath.close();
                canvas.drawPath(this.mPath, this.mBackgroundPaint);
                drawTextWhenFill(height, 45.0f, canvas, true);
                return;
            }
            if (i == 83) {
                this.mPath.reset();
                float f3 = height;
                this.mPath.moveTo(0.0f, f3);
                this.mPath.lineTo(0.0f, 0.0f);
                this.mPath.lineTo(f3, f3);
                this.mPath.close();
                canvas.drawPath(this.mPath, this.mBackgroundPaint);
                drawTextWhenFill(height, 45.0f, canvas, false);
                return;
            }
            if (i == 85) {
                this.mPath.reset();
                float f4 = height;
                this.mPath.moveTo(f4, f4);
                this.mPath.lineTo(0.0f, f4);
                this.mPath.lineTo(f4, 0.0f);
                this.mPath.close();
                canvas.drawPath(this.mPath, this.mBackgroundPaint);
                drawTextWhenFill(height, -45.0f, canvas, false);
                return;
            }
            return;
        }
        double d = (this.mPadding * 2.0f) + fDescent;
        double dSqrt = Math.sqrt(2.0d);
        Double.isNaN(d);
        double d2 = d * dSqrt;
        int i2 = this.mGravity;
        if (i2 == 51) {
            this.mPath.reset();
            Path path = this.mPath;
            double d3 = height;
            Double.isNaN(d3);
            float f5 = (float) (d3 - d2);
            path.moveTo(0.0f, f5);
            float f6 = height;
            this.mPath.lineTo(0.0f, f6);
            this.mPath.lineTo(f6, 0.0f);
            this.mPath.lineTo(f5, 0.0f);
            this.mPath.close();
            canvas.drawPath(this.mPath, this.mBackgroundPaint);
            drawText(height, -45.0f, canvas, fDescent, true);
            return;
        }
        if (i2 == 53) {
            this.mPath.reset();
            this.mPath.moveTo(0.0f, 0.0f);
            this.mPath.lineTo((float) d2, 0.0f);
            Path path2 = this.mPath;
            float f7 = height;
            double d4 = height;
            Double.isNaN(d4);
            path2.lineTo(f7, (float) (d4 - d2));
            this.mPath.lineTo(f7, f7);
            this.mPath.close();
            canvas.drawPath(this.mPath, this.mBackgroundPaint);
            drawText(height, 45.0f, canvas, fDescent, true);
            return;
        }
        if (i2 == 83) {
            this.mPath.reset();
            this.mPath.moveTo(0.0f, 0.0f);
            this.mPath.lineTo(0.0f, (float) d2);
            Path path3 = this.mPath;
            double d5 = height;
            Double.isNaN(d5);
            float f8 = height;
            path3.lineTo((float) (d5 - d2), f8);
            this.mPath.lineTo(f8, f8);
            this.mPath.close();
            canvas.drawPath(this.mPath, this.mBackgroundPaint);
            drawText(height, 45.0f, canvas, fDescent, false);
            return;
        }
        if (i2 == 85) {
            this.mPath.reset();
            float f9 = height;
            this.mPath.moveTo(0.0f, f9);
            float f10 = (float) d2;
            this.mPath.lineTo(f10, f9);
            this.mPath.lineTo(f9, f10);
            this.mPath.lineTo(f9, 0.0f);
            this.mPath.close();
            canvas.drawPath(this.mPath, this.mBackgroundPaint);
            drawText(height, -45.0f, canvas, fDescent, false);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int iMeasureWidth = measureWidth(i);
        setMeasuredDimension(iMeasureWidth, iMeasureWidth);
    }

    public void setMinSize(float f) {
        this.mMinSize = dp2px(f);
        invalidate();
    }

    public void setPadding(float f) {
        this.mPadding = dp2px(f);
        invalidate();
    }

    public void setTextSize(float f) {
        this.mTextSize = sp2px(f);
        invalidate();
    }

    protected int sp2px(float f) {
        return (int) ((f * getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }
}
