package com.module.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.SeekBar;
import com.module.R;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.z;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class NumberSeekBar extends SeekBar {
    public static final a p = new a(null);
    private static final int q = 1;
    private static final int r = 2;
    private int a;
    private float b;
    private String c;
    private Bitmap d;
    private float e;
    private float f;
    private final Paint g;
    private int h;
    private float i;
    private float j;
    private int k;
    private int l;
    private int m;
    private int n;
    public Map<Integer, View> o;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected synchronized void onDraw(Canvas canvas) {
        k.f(canvas, "canvas");
        super.onDraw(canvas);
        getTextLocation();
        Rect bounds = getProgressDrawable().getBounds();
        k.e(bounds, "progressDrawable.bounds");
        float fWidth = bounds.width() * (getProgress() / getMax());
        float f = this.h == r ? this.f + 10 : 0.0f;
        float fAbs = (Math.abs(this.e - this.i) / 2) + fWidth;
        double d = this.j;
        double d2 = f;
        Double.isNaN(d);
        Double.isNaN(d2);
        double d3 = d + d2;
        double d4 = this.f;
        Double.isNaN(d4);
        double d5 = 2;
        Double.isNaN(d5);
        double d6 = d3 + ((d4 * 0.16d) / d5);
        double dG = bd.b.g(8);
        Double.isNaN(dG);
        float f2 = (float) (d6 - dG);
        Bitmap bitmap = this.d;
        k.c(bitmap);
        canvas.drawBitmap(bitmap, fWidth, f, this.g);
        String str = this.c;
        k.c(str);
        canvas.drawText(str, fAbs, f2, this.g);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NumberSeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        k.f(context, "context");
        k.f(attributeSet, "attrs");
        this.o = new LinkedHashMap();
        this.g = new Paint();
        this.k = 1;
        this.l = 10;
        this.m = 3;
        this.n = 2;
        a(context, attributeSet, 0);
    }

    private final void b() {
        int i;
        int i2 = this.m - 1;
        this.m = i2;
        if (i2 <= 0) {
            int i3 = this.n;
            if (i3 <= this.l && (i = this.k) != 0) {
                setKeyProgressIncrement(i3 * i);
                this.n++;
            }
            this.m = 3;
        }
    }

    private final String c(int i) {
        int i2 = i / 60;
        z zVar = z.a;
        String str = String.format(Locale.US, "%02d:%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i2 / 60), Integer.valueOf(i2 % 60), Integer.valueOf(i % 60)}, 3));
        k.e(str, "format(locale, format, *args)");
        return str;
    }

    private final void getTextLocation() {
        Paint.FontMetrics fontMetrics = this.g.getFontMetrics();
        String strC = c(getProgress() / 1000);
        this.c = strC;
        this.i = this.g.measureText(strC);
        float f = 2;
        this.j = (this.f / f) + ((fontMetrics.descent - fontMetrics.ascent) / f);
    }

    @Override // android.widget.AbsSeekBar, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        k.f(keyEvent, "event");
        int progress = getProgress();
        if (i != 21) {
            if (i == 22) {
                if (progress >= getMax()) {
                    return true;
                }
                b();
                if (isEnabled()) {
                    setProgress(progress + getKeyProgressIncrement());
                    return true;
                }
            }
        } else {
            if (progress <= 0) {
                return true;
            }
            b();
            if (isEnabled()) {
                setProgress(progress - getKeyProgressIncrement());
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        k.f(keyEvent, "event");
        if (i == 21 || i == 22) {
            this.m = 3;
            this.n = 2;
            setKeyProgressIncrement(this.k);
        }
        return super.onKeyUp(i, keyEvent);
    }

    private final void a(Context context, AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.d0, i, 0);
        k.e(typedArrayObtainStyledAttributes, "context.theme.obtainStyl…mberSeekBar, defStyle, 0)");
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i2);
            if (index == R.styleable.NumberSeekBar_textColor) {
                this.a = typedArrayObtainStyledAttributes.getColor(index, -1);
            } else if (index == R.styleable.NumberSeekBar_textSize) {
                this.b = bd.b.g((int) typedArrayObtainStyledAttributes.getDimension(index, 14.0f));
            } else if (index == R.styleable.NumberSeekBar_textBackground) {
                Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(getResources(), typedArrayObtainStyledAttributes.getResourceId(index, R.mipmap.bg_seekbar_text));
                this.d = bitmapDecodeResource;
                k.c(bitmapDecodeResource);
                this.e = bitmapDecodeResource.getWidth();
                Bitmap bitmap = this.d;
                k.c(bitmap);
                this.f = bitmap.getHeight();
            } else if (index == R.styleable.NumberSeekBar_textOrientation) {
                this.h = typedArrayObtainStyledAttributes.getInt(index, q);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        this.g.setAntiAlias(true);
        this.g.setColor(this.a);
        this.g.setTextSize(this.b);
        if (this.h == q) {
            setPadding(((int) Math.ceil(this.e)) / 2, ((int) Math.ceil(this.f)) + 5, ((int) Math.ceil(this.e)) / 2, 0);
        } else {
            setPadding(((int) Math.ceil(this.e)) / 2, 0, ((int) Math.ceil(this.e)) / 2, ((int) Math.ceil(this.f)) + 5);
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar
    public void setMax(int i) {
        super.setMax(i);
        if (i >= 3600000) {
            this.l = 30;
            this.k = getMax() / 500;
        } else if (i >= 1800000) {
            this.l = 20;
            this.k = getMax() / 500;
        } else if (i >= 600000) {
            this.l = 10;
            this.k = getMax() / 100;
        } else {
            this.l = 3;
            this.k = getMax() / 50;
        }
        setKeyProgressIncrement(this.k);
    }
}
