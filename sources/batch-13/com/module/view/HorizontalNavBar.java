package com.module.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import ia.m;
import ia.n;
import ia.o;
import ia.t0;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class HorizontalNavBar extends LinearLayout {
    private int a;
    private final ArrayList<View> b;
    private t0 c;
    public Map<Integer, View> d = new LinkedHashMap();

    private final void j() {
        setOrientation(0);
    }

    public HorizontalNavBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = -1;
        this.b = new ArrayList<>();
        j();
    }

    private final View d(int i, Object obj) throws InstantiationException {
        View viewC1;
        t0 t0Var = this.c;
        if (t0Var == null || (viewC1 = t0Var.C1(i, obj)) == null) {
            throw new InstantiationException("tab container instantiation error.");
        }
        if (viewC1 instanceof ViewGroup) {
            ((ViewGroup) viewC1).setDescendantFocusability(393216);
        }
        viewC1.setFocusable(true);
        viewC1.setFocusableInTouchMode(true);
        viewC1.setOnKeyListener(new m(this, i));
        viewC1.setOnFocusChangeListener(new n(this, i));
        viewC1.setOnTouchListener(new o(this, viewC1));
        return viewC1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static final boolean e(HorizontalNavBar horizontalNavBar, int i, View view, int i2, KeyEvent keyEvent) {
        k.f(horizontalNavBar, "this$0");
        if ((keyEvent != null && keyEvent.getAction() == 0) && keyEvent.getRepeatCount() == 0) {
            switch (i2) {
                case 19:
                    t0 t0Var = horizontalNavBar.c;
                    if (t0Var != null && t0Var.n3(i)) {
                        return true;
                    }
                    break;
                case 20:
                    t0 t0Var2 = horizontalNavBar.c;
                    if (t0Var2 != null && t0Var2.R(i)) {
                        return true;
                    }
                    break;
                case 21:
                    if (i <= 0) {
                        t0 t0Var3 = horizontalNavBar.c;
                        if (t0Var3 != null && t0Var3.O3(i)) {
                            return true;
                        }
                    }
                    horizontalNavBar.k(-1);
                    break;
                case 22:
                    if (i >= horizontalNavBar.b.size() - 1) {
                        t0 t0Var4 = horizontalNavBar.c;
                        if (t0Var4 != null && t0Var4.g1(i)) {
                            return true;
                        }
                    }
                    horizontalNavBar.k(-1);
                    break;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(HorizontalNavBar horizontalNavBar, int i, View view, boolean z) {
        k.f(horizontalNavBar, "this$0");
        if (!z || horizontalNavBar.a == i) {
            return;
        }
        horizontalNavBar.a = i;
        view.setSelected(false);
        t0 t0Var = horizontalNavBar.c;
        if (t0Var != null) {
            t0Var.W(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean g(HorizontalNavBar horizontalNavBar, View view, View view2, MotionEvent motionEvent) {
        k.f(horizontalNavBar, "this$0");
        k.f(view, "$tabContainer");
        if (motionEvent.getAction() == 1) {
            horizontalNavBar.k(-1);
            view.requestFocus();
        }
        return true;
    }

    public final int getSelectedIndex() {
        int i = 0;
        int i2 = 0;
        for (Object obj : this.b) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                ud.j.l();
            }
            if (((View) obj).isSelected()) {
                return i2;
            }
            i2 = i3;
        }
        for (Object obj2 : this.b) {
            int i4 = i + 1;
            if (i < 0) {
                ud.j.l();
            }
            if (((View) obj2).isFocused()) {
                return i;
            }
            i = i4;
        }
        return -1;
    }

    public final boolean h() {
        int i = 0;
        for (Object obj : this.b) {
            int i2 = i + 1;
            if (i < 0) {
                ud.j.l();
            }
            View view = (View) obj;
            view.setSelected(false);
            if (this.a == i) {
                return view.requestFocus();
            }
            i = i2;
        }
        return false;
    }

    public final void k(int i) {
        int i2 = 0;
        for (Object obj : this.b) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                ud.j.l();
            }
            ((View) obj).setSelected(i == i2);
            i2 = i3;
        }
    }

    public final void setNavData(List<? extends Object> list) throws InstantiationException {
        k.f(list, "navDatas");
        if (wa.b.d(list)) {
            return;
        }
        this.b.clear();
        removeAllViews();
        i(list);
    }

    public final void setOnNavListener(t0 t0Var) {
        k.f(t0Var, "listener");
        this.c = t0Var;
    }

    private final void i(List<? extends Object> list) throws InstantiationException {
        if (wa.b.d(list) || this.c == null) {
            return;
        }
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                ud.j.l();
            }
            View viewD = d(i, obj);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            t0 t0Var = this.c;
            if (t0Var != null) {
                t0Var.g2(i, layoutParams);
            }
            addView(viewD, layoutParams);
            this.b.add(viewD);
            i = i2;
        }
        k(0);
        this.a = 0;
    }
}
