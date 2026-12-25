package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.util.Arrays;
import n.j;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class b extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int[] f1092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f1093b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected Context f1094c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected j f1095d;
    protected boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f1096f;

    public void c(c cVar) {
    }

    public void d(c cVar) {
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
    }

    public void setReferencedIds(int[] iArr) {
        this.f1093b = 0;
        for (int i : iArr) {
            setTag(i, null);
        }
    }

    private void a(String str) {
        int iIntValue;
        Object designInformation;
        if (str == null || this.f1094c == null) {
            return;
        }
        String strTrim = str.trim();
        try {
            iIntValue = R$id.class.getField(strTrim).getInt(null);
        } catch (Exception unused) {
            iIntValue = 0;
        }
        if (iIntValue == 0) {
            iIntValue = this.f1094c.getResources().getIdentifier(strTrim, "id", this.f1094c.getPackageName());
        }
        if (iIntValue == 0 && isInEditMode() && (getParent() instanceof c) && (designInformation = ((c) getParent()).getDesignInformation(0, strTrim)) != null && (designInformation instanceof Integer)) {
            iIntValue = ((Integer) designInformation).intValue();
        }
        if (iIntValue != 0) {
            setTag(iIntValue, null);
            return;
        }
        Log.w("ConstraintHelper", "Could not find id of \"" + strTrim + "\"");
    }

    private void setIds(String str) {
        if (str == null) {
            return;
        }
        int i = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i);
            if (iIndexOf == -1) {
                a(str.substring(i));
                return;
            } else {
                a(str.substring(i, iIndexOf));
                i = iIndexOf + 1;
            }
        }
    }

    protected void b(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.f1086a);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == R$styleable.ConstraintLayout_Layout_constraint_referenced_ids) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f1096f = string;
                    setIds(string);
                }
            }
        }
    }

    public void f() {
        if (this.f1095d == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof c.a) {
            ((c.a) layoutParams).widget = this.f1095d;
        }
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f1092a, this.f1093b);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        if (this.e) {
            super.onMeasure(i, i2);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // android.view.View
    public void setTag(int i, Object obj) {
        int i2 = this.f1093b + 1;
        int[] iArr = this.f1092a;
        if (i2 > iArr.length) {
            this.f1092a = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.f1092a;
        int i3 = this.f1093b;
        iArr2[i3] = i;
        this.f1093b = i3 + 1;
    }

    public b(Context context) {
        super(context);
        this.f1092a = new int[32];
        this.e = false;
        this.f1094c = context;
        b(null);
    }

    public void e(c cVar) {
        if (isInEditMode()) {
            setIds(this.f1096f);
        }
        j jVar = this.f1095d;
        if (jVar == null) {
            return;
        }
        jVar.J0();
        for (int i = 0; i < this.f1093b; i++) {
            View viewById = cVar.getViewById(this.f1092a[i]);
            if (viewById != null) {
                this.f1095d.I0(cVar.getViewWidget(viewById));
            }
        }
    }
}
