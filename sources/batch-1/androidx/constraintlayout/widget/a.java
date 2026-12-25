package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class a extends b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f1090g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f1091h;
    private n.b i;

    public int getType() {
        return this.f1090g;
    }

    public void setAllowsGoneWidget(boolean z2) {
        this.i.K0(z2);
    }

    public void setType(int i) {
        this.f1090g = i;
        this.f1091h = i;
        if (1 == getResources().getConfiguration().getLayoutDirection()) {
            int i2 = this.f1090g;
            if (i2 == 5) {
                this.f1091h = 1;
            } else if (i2 == 6) {
                this.f1091h = 0;
            }
        } else {
            int i3 = this.f1090g;
            if (i3 == 5) {
                this.f1091h = 0;
            } else if (i3 == 6) {
                this.f1091h = 1;
            }
        }
        this.i.L0(this.f1091h);
    }

    public a(Context context) {
        super(context);
        super.setVisibility(8);
    }

    @Override // androidx.constraintlayout.widget.b
    protected void b(AttributeSet attributeSet) {
        super.b(attributeSet);
        this.i = new n.b();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.f1086a);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == R$styleable.ConstraintLayout_Layout_barrierDirection) {
                    setType(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_barrierAllowsGoneWidgets) {
                    this.i.K0(typedArrayObtainStyledAttributes.getBoolean(index, true));
                }
            }
        }
        this.f1095d = this.i;
        f();
    }
}
