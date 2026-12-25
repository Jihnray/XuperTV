package com.open.leanback.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.util.AttributeSet;
import com.open.leanback.R$styleable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class HorizontalGridView extends a {
    private boolean m;
    private boolean n;
    private Paint o;
    private Bitmap p;
    private LinearGradient q;
    private int r;
    private int s;
    private Bitmap t;
    private LinearGradient u;
    private int v;
    private int w;
    private Rect x;

    public HorizontalGridView(Context context) {
        this(context, null);
    }

    void setRowHeight(TypedArray typedArray) {
        int i = R$styleable.lbHorizontalGridView_rowHeight;
        if (typedArray.peekValue(i) != null) {
            setRowHeight(typedArray.getLayoutDimension(i, 0));
        }
    }

    public HorizontalGridView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private boolean g() {
        if (!this.n) {
            return false;
        }
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (((a) this).a.E(getChildAt(childCount)) > (getWidth() - getPaddingRight()) + this.w) {
                return true;
            }
        }
        return false;
    }

    private Bitmap getTempBitmapHigh() {
        Bitmap bitmap = this.t;
        if (bitmap == null || bitmap.getWidth() != this.v || this.t.getHeight() != getHeight()) {
            this.t = Bitmap.createBitmap(this.v, getHeight(), Bitmap.Config.ARGB_8888);
        }
        return this.t;
    }

    private Bitmap getTempBitmapLow() {
        Bitmap bitmap = this.p;
        if (bitmap == null || bitmap.getWidth() != this.r || this.p.getHeight() != getHeight()) {
            this.p = Bitmap.createBitmap(this.r, getHeight(), Bitmap.Config.ARGB_8888);
        }
        return this.p;
    }

    private boolean h() {
        if (!this.m) {
            return false;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (((a) this).a.D(getChildAt(i)) < getPaddingLeft() - this.s) {
                return true;
            }
        }
        return false;
    }

    private void i() {
        if (this.m || this.n) {
            setLayerType(2, null);
            setWillNotDraw(false);
        } else {
            setLayerType(0, null);
            setWillNotDraw(true);
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean zH = h();
        boolean zG = g();
        if (!zH) {
            this.p = null;
        }
        if (!zG) {
            this.t = null;
        }
        if (!zH && !zG) {
            super.draw(canvas);
            return;
        }
        int paddingLeft = this.m ? (getPaddingLeft() - this.s) - this.r : 0;
        int width = this.n ? (getWidth() - getPaddingRight()) + this.w + this.v : getWidth();
        int iSave = canvas.save();
        canvas.clipRect((this.m ? this.r : 0) + paddingLeft, 0, width - (this.n ? this.v : 0), getHeight());
        super.draw(canvas);
        canvas.restoreToCount(iSave);
        Canvas canvas2 = new Canvas();
        Rect rect = this.x;
        rect.top = 0;
        rect.bottom = getHeight();
        if (zH && this.r > 0) {
            Bitmap tempBitmapLow = getTempBitmapLow();
            tempBitmapLow.eraseColor(0);
            canvas2.setBitmap(tempBitmapLow);
            int iSave2 = canvas2.save();
            canvas2.clipRect(0, 0, this.r, getHeight());
            float f = -paddingLeft;
            canvas2.translate(f, 0.0f);
            super.draw(canvas2);
            canvas2.restoreToCount(iSave2);
            this.o.setShader(this.q);
            canvas2.drawRect(0.0f, 0.0f, this.r, getHeight(), this.o);
            Rect rect2 = this.x;
            rect2.left = 0;
            rect2.right = this.r;
            canvas.translate(paddingLeft, 0.0f);
            Rect rect3 = this.x;
            canvas.drawBitmap(tempBitmapLow, rect3, rect3, (Paint) null);
            canvas.translate(f, 0.0f);
        }
        if (!zG || this.v <= 0) {
            return;
        }
        Bitmap tempBitmapHigh = getTempBitmapHigh();
        tempBitmapHigh.eraseColor(0);
        canvas2.setBitmap(tempBitmapHigh);
        int iSave3 = canvas2.save();
        canvas2.clipRect(0, 0, this.v, getHeight());
        canvas2.translate(-(width - this.v), 0.0f);
        super.draw(canvas2);
        canvas2.restoreToCount(iSave3);
        this.o.setShader(this.u);
        canvas2.drawRect(0.0f, 0.0f, this.v, getHeight(), this.o);
        Rect rect4 = this.x;
        rect4.left = 0;
        int i = this.v;
        rect4.right = i;
        canvas.translate(width - i, 0.0f);
        Rect rect5 = this.x;
        canvas.drawBitmap(tempBitmapHigh, rect5, rect5, (Paint) null);
        canvas.translate(-(width - this.v), 0.0f);
    }

    public final boolean getFadingLeftEdge() {
        return this.m;
    }

    public final int getFadingLeftEdgeLength() {
        return this.r;
    }

    public final int getFadingLeftEdgeOffset() {
        return this.s;
    }

    public final boolean getFadingRightEdge() {
        return this.n;
    }

    public final int getFadingRightEdgeLength() {
        return this.v;
    }

    public final int getFadingRightEdgeOffset() {
        return this.w;
    }

    public final void setFadingLeftEdge(boolean z) {
        if (this.m != z) {
            this.m = z;
            if (!z) {
                this.p = null;
            }
            invalidate();
            i();
        }
    }

    public final void setFadingLeftEdgeLength(int i) {
        if (this.r != i) {
            this.r = i;
            if (i != 0) {
                this.q = new LinearGradient(0.0f, 0.0f, this.r, 0.0f, 0, -16777216, Shader.TileMode.CLAMP);
            } else {
                this.q = null;
            }
            invalidate();
        }
    }

    public final void setFadingLeftEdgeOffset(int i) {
        if (this.s != i) {
            this.s = i;
            invalidate();
        }
    }

    public final void setFadingRightEdge(boolean z) {
        if (this.n != z) {
            this.n = z;
            if (!z) {
                this.t = null;
            }
            invalidate();
            i();
        }
    }

    public final void setFadingRightEdgeLength(int i) {
        if (this.v != i) {
            this.v = i;
            if (i != 0) {
                this.u = new LinearGradient(0.0f, 0.0f, this.v, 0.0f, -16777216, 0, Shader.TileMode.CLAMP);
            } else {
                this.u = null;
            }
            invalidate();
        }
    }

    public final void setFadingRightEdgeOffset(int i) {
        if (this.w != i) {
            this.w = i;
            invalidate();
        }
    }

    public void setNumRows(int i) {
        ((a) this).a.d1(i);
        requestLayout();
    }

    public HorizontalGridView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.o = new Paint();
        this.x = new Rect();
        ((a) this).a.setOrientation(0);
        f(context, attributeSet);
    }

    protected void f(Context context, AttributeSet attributeSet) {
        d(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.a0);
        setRowHeight(typedArrayObtainStyledAttributes);
        setNumRows(typedArrayObtainStyledAttributes.getInt(R$styleable.lbHorizontalGridView_numberOfRows, 1));
        typedArrayObtainStyledAttributes.recycle();
        i();
        Paint paint = new Paint();
        this.o = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
    }

    public void setRowHeight(int i) {
        ((a) this).a.i1(i);
        requestLayout();
    }
}
