package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class g extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    f f1118a;

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z2, int i, int i2, int i3, int i4) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public a generateDefaultLayoutParams() {
        return new a(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public a generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new c.a(layoutParams);
    }

    public f getConstraintSet() {
        if (this.f1118a == null) {
            this.f1118a = new f();
        }
        this.f1118a.b(this);
        return this.f1118a;
    }

    public static class a extends c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f1119a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f1120b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f1121c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f1122d;
        public float e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f1123f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f1124g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f1125h;
        public float i;
        public float j;
        public float k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public float f1126l;
        public float m;

        public a(int i, int i2) {
            super(i, i2);
            this.f1119a = 1.0f;
            this.f1120b = false;
            this.f1121c = 0.0f;
            this.f1122d = 0.0f;
            this.e = 0.0f;
            this.f1123f = 0.0f;
            this.f1124g = 1.0f;
            this.f1125h = 1.0f;
            this.i = 0.0f;
            this.j = 0.0f;
            this.k = 0.0f;
            this.f1126l = 0.0f;
            this.m = 0.0f;
        }

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1119a = 1.0f;
            this.f1120b = false;
            this.f1121c = 0.0f;
            this.f1122d = 0.0f;
            this.e = 0.0f;
            this.f1123f = 0.0f;
            this.f1124g = 1.0f;
            this.f1125h = 1.0f;
            this.i = 0.0f;
            this.j = 0.0f;
            this.k = 0.0f;
            this.f1126l = 0.0f;
            this.m = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.f1088c);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == R$styleable.ConstraintSet_android_alpha) {
                    this.f1119a = typedArrayObtainStyledAttributes.getFloat(index, this.f1119a);
                } else if (index == R$styleable.ConstraintSet_android_elevation) {
                    this.f1121c = typedArrayObtainStyledAttributes.getFloat(index, this.f1121c);
                    this.f1120b = true;
                } else if (index == R$styleable.ConstraintSet_android_rotationX) {
                    this.e = typedArrayObtainStyledAttributes.getFloat(index, this.e);
                } else if (index == R$styleable.ConstraintSet_android_rotationY) {
                    this.f1123f = typedArrayObtainStyledAttributes.getFloat(index, this.f1123f);
                } else if (index == R$styleable.ConstraintSet_android_rotation) {
                    this.f1122d = typedArrayObtainStyledAttributes.getFloat(index, this.f1122d);
                } else if (index == R$styleable.ConstraintSet_android_scaleX) {
                    this.f1124g = typedArrayObtainStyledAttributes.getFloat(index, this.f1124g);
                } else if (index == R$styleable.ConstraintSet_android_scaleY) {
                    this.f1125h = typedArrayObtainStyledAttributes.getFloat(index, this.f1125h);
                } else if (index == R$styleable.ConstraintSet_android_transformPivotX) {
                    this.i = typedArrayObtainStyledAttributes.getFloat(index, this.i);
                } else if (index == R$styleable.ConstraintSet_android_transformPivotY) {
                    this.j = typedArrayObtainStyledAttributes.getFloat(index, this.j);
                } else if (index == R$styleable.ConstraintSet_android_translationX) {
                    this.k = typedArrayObtainStyledAttributes.getFloat(index, this.k);
                } else if (index == R$styleable.ConstraintSet_android_translationY) {
                    this.f1126l = typedArrayObtainStyledAttributes.getFloat(index, this.f1126l);
                } else if (index == R$styleable.ConstraintSet_android_translationZ) {
                    this.k = typedArrayObtainStyledAttributes.getFloat(index, this.m);
                }
            }
        }
    }
}
