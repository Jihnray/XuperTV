package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class s2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TypedArray f967b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TypedValue f968c;

    public static s2 s(Context context, int i, int[] iArr) {
        return new s2(context, context.obtainStyledAttributes(i, iArr));
    }

    public static s2 t(Context context, AttributeSet attributeSet, int[] iArr) {
        return new s2(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public static s2 u(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2) {
        return new s2(context, context.obtainStyledAttributes(attributeSet, iArr, i, i2));
    }

    public boolean a(int i, boolean z2) {
        return this.f967b.getBoolean(i, z2);
    }

    public int b(int i, int i2) {
        return this.f967b.getColor(i, i2);
    }

    public ColorStateList c(int i) {
        int resourceId;
        ColorStateList colorStateListC;
        return (!this.f967b.hasValue(i) || (resourceId = this.f967b.getResourceId(i, 0)) == 0 || (colorStateListC = e.b.c(this.f966a, resourceId)) == null) ? this.f967b.getColorStateList(i) : colorStateListC;
    }

    public int d(int i, int i2) {
        return this.f967b.getDimensionPixelOffset(i, i2);
    }

    public int e(int i, int i2) {
        return this.f967b.getDimensionPixelSize(i, i2);
    }

    public Drawable f(int i) {
        int resourceId;
        return (!this.f967b.hasValue(i) || (resourceId = this.f967b.getResourceId(i, 0)) == 0) ? this.f967b.getDrawable(i) : e.b.d(this.f966a, resourceId);
    }

    public Drawable g(int i) {
        int resourceId;
        if (!this.f967b.hasValue(i) || (resourceId = this.f967b.getResourceId(i, 0)) == 0) {
            return null;
        }
        return l.b().d(this.f966a, resourceId, true);
    }

    public float h(int i, float f2) {
        return this.f967b.getFloat(i, f2);
    }

    public Typeface i(int i, int i2, o.i.d dVar) {
        int resourceId = this.f967b.getResourceId(i, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f968c == null) {
            this.f968c = new TypedValue();
        }
        return o.i.e(this.f966a, resourceId, this.f968c, i2, dVar);
    }

    public int j(int i, int i2) {
        return this.f967b.getInt(i, i2);
    }

    public int k(int i, int i2) {
        return this.f967b.getInteger(i, i2);
    }

    public int l(int i, int i2) {
        return this.f967b.getLayoutDimension(i, i2);
    }

    public int m(int i, int i2) {
        return this.f967b.getResourceId(i, i2);
    }

    public String n(int i) {
        return this.f967b.getString(i);
    }

    public CharSequence o(int i) {
        return this.f967b.getText(i);
    }

    public CharSequence[] p(int i) {
        return this.f967b.getTextArray(i);
    }

    public TypedArray q() {
        return this.f967b;
    }

    public boolean r(int i) {
        return this.f967b.hasValue(i);
    }

    public void v() {
        this.f967b.recycle();
    }

    private s2(Context context, TypedArray typedArray) {
        this.f966a = context;
        this.f967b = typedArray;
    }
}
