package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class ContentFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TypedValue f720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TypedValue f721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TypedValue f722c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TypedValue f723d;
    private TypedValue e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TypedValue f724f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Rect f725g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private a f726h;

    public interface a {
        void a();

        void onDetachedFromWindow();
    }

    public ContentFrameLayout(Context context) {
        this(context, null);
    }

    public ContentFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void b(int i, int i2, int i3, int i4) {
        this.f725g.set(i, i2, i3, i4);
        if (androidx.core.view.q0.J(this)) {
            requestLayout();
        }
    }

    public TypedValue getFixedHeightMajor() {
        if (this.e == null) {
            this.e = new TypedValue();
        }
        return this.e;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.f724f == null) {
            this.f724f = new TypedValue();
        }
        return this.f724f;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.f722c == null) {
            this.f722c = new TypedValue();
        }
        return this.f722c;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.f723d == null) {
            this.f723d = new TypedValue();
        }
        return this.f723d;
    }

    public TypedValue getMinWidthMajor() {
        if (this.f720a == null) {
            this.f720a = new TypedValue();
        }
        return this.f720a;
    }

    public TypedValue getMinWidthMinor() {
        if (this.f721b == null) {
            this.f721b = new TypedValue();
        }
        return this.f721b;
    }

    public void setAttachListener(a aVar) {
        this.f726h = aVar;
    }

    public ContentFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f725g = new Rect();
    }

    public void a(Rect rect) {
        fitSystemWindows(rect);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        a aVar = this.f726h;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a aVar = this.f726h;
        if (aVar != null) {
            aVar.onDetachedFromWindow();
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004a */
    /* JADX WARN: Code duplicated, block: B:22:0x0060 */
    /* JADX WARN: Code duplicated, block: B:37:0x0086 */
    /* JADX WARN: Code duplicated, block: B:54:0x00cc */
    /* JADX WARN: Code duplicated, block: B:56:0x00d6 */
    /* JADX WARN: Code duplicated, block: B:57:0x00db */
    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        boolean z2;
        boolean z3;
        TypedValue typedValue;
        int i3;
        int i4;
        float fraction;
        TypedValue typedValue2;
        int i5;
        int i6;
        float fraction2;
        TypedValue typedValue3;
        int i7;
        int i8;
        float fraction3;
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        boolean z5 = true;
        if (displayMetrics.widthPixels < displayMetrics.heightPixels) {
            z2 = true;
        } else {
            z2 = false;
        }
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode == Integer.MIN_VALUE) {
            if (z2) {
                typedValue3 = this.f723d;
            } else {
                typedValue3 = this.f722c;
            }
            if (typedValue3 != null && (i7 = typedValue3.type) != 0) {
                if (i7 == 5) {
                    fraction3 = typedValue3.getDimension(displayMetrics);
                } else {
                    if (i7 == 6) {
                        int i9 = displayMetrics.widthPixels;
                        fraction3 = typedValue3.getFraction(i9, i9);
                    } else {
                        i8 = 0;
                    }
                    if (i8 > 0) {
                        Rect rect = this.f725g;
                        i = View.MeasureSpec.makeMeasureSpec(Math.min(i8 - (rect.left + rect.right), View.MeasureSpec.getSize(i)), 1073741824);
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                }
                i8 = (int) fraction3;
                if (i8 > 0) {
                    Rect rect2 = this.f725g;
                    i = View.MeasureSpec.makeMeasureSpec(Math.min(i8 - (rect2.left + rect2.right), View.MeasureSpec.getSize(i)), 1073741824);
                    z3 = true;
                } else {
                    z3 = false;
                }
            } else {
                z3 = false;
            }
        } else {
            z3 = false;
        }
        if (mode2 == Integer.MIN_VALUE) {
            if (z2) {
                typedValue2 = this.e;
            } else {
                typedValue2 = this.f724f;
            }
            if (typedValue2 != null && (i5 = typedValue2.type) != 0) {
                if (i5 == 5) {
                    fraction2 = typedValue2.getDimension(displayMetrics);
                } else {
                    if (i5 == 6) {
                        int i10 = displayMetrics.heightPixels;
                        fraction2 = typedValue2.getFraction(i10, i10);
                    } else {
                        i6 = 0;
                    }
                    if (i6 > 0) {
                        Rect rect3 = this.f725g;
                        i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i6 - (rect3.top + rect3.bottom), View.MeasureSpec.getSize(i2)), 1073741824);
                    }
                }
                i6 = (int) fraction2;
                if (i6 > 0) {
                    Rect rect4 = this.f725g;
                    i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i6 - (rect4.top + rect4.bottom), View.MeasureSpec.getSize(i2)), 1073741824);
                }
            }
        }
        super.onMeasure(i, i2);
        int measuredWidth = getMeasuredWidth();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        if (!z3 && mode == Integer.MIN_VALUE) {
            if (z2) {
                typedValue = this.f721b;
            } else {
                typedValue = this.f720a;
            }
            if (typedValue != null && (i3 = typedValue.type) != 0) {
                if (i3 == 5) {
                    fraction = typedValue.getDimension(displayMetrics);
                } else {
                    if (i3 == 6) {
                        int i11 = displayMetrics.widthPixels;
                        fraction = typedValue.getFraction(i11, i11);
                    } else {
                        i4 = 0;
                    }
                    if (i4 > 0) {
                        Rect rect5 = this.f725g;
                        i4 -= rect5.left + rect5.right;
                    }
                    if (measuredWidth < i4) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
                    } else {
                        z5 = false;
                    }
                }
                i4 = (int) fraction;
                if (i4 > 0) {
                    Rect rect6 = this.f725g;
                    i4 -= rect6.left + rect6.right;
                }
                if (measuredWidth < i4) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
                } else {
                    z5 = false;
                }
            } else {
                z5 = false;
            }
        } else {
            z5 = false;
        }
        if (z5) {
            super.onMeasure(iMakeMeasureSpec, i2);
        }
    }
}
