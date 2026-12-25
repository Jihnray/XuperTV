package com.open.leanback.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class NonOverlappingLinearLayout extends LinearLayout {
    boolean a;
    boolean b;
    final ArrayList<ArrayList<View>> c;

    public NonOverlappingLinearLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        int size;
        ?? r0 = 0;
        int i5 = 0;
        try {
            boolean z3 = this.a && getOrientation() == 0 && getLayoutDirection() == 1;
            this.b = z3;
            if (z3) {
                while (this.c.size() > getChildCount()) {
                    ArrayList<ArrayList<View>> arrayList = this.c;
                    arrayList.remove(arrayList.size() - 1);
                }
                while (this.c.size() < getChildCount()) {
                    this.c.add(new ArrayList<>());
                }
            }
            super.onLayout(z, i, i2, i3, i4);
            if (this.b) {
                for (int i6 = 0; i6 < this.c.size(); i6++) {
                    for (int i7 = 0; i7 < this.c.get(i6).size(); i7++) {
                        super.focusableViewAvailable(this.c.get(i6).get(i7));
                    }
                }
            }
            if (z2) {
                while (true) {
                    if (i5 >= size) {
                        return;
                    }
                }
            }
        } finally {
            if (this.b) {
                this.b = false;
                while (r0 < this.c.size()) {
                    this.c.get(r0).clear();
                    r0++;
                }
            }
        }
    }

    public NonOverlappingLinearLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = false;
        this.c = new ArrayList<>();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void focusableViewAvailable(View view) {
        int iIndexOfChild;
        if (!this.b) {
            super.focusableViewAvailable(view);
            return;
        }
        View view2 = view;
        while (true) {
            if (view2 == this || view2 == null) {
                iIndexOfChild = -1;
                break;
            } else {
                if (view2.getParent() == this) {
                    iIndexOfChild = indexOfChild(view2);
                    break;
                }
                view2 = (View) view2.getParent();
            }
        }
        if (iIndexOfChild != -1) {
            this.c.get(iIndexOfChild).add(view);
        }
    }

    public void setFocusableViewAvailableFixEnabled(boolean z) {
        this.a = z;
    }
}
