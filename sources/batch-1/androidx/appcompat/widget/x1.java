package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import androidx.appcompat.R$styleable;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class x1 implements h.e {
    private static Method G;
    private static Method H;
    private static Method I;
    private Runnable A;
    final Handler B;
    private final Rect C;
    private Rect D;
    private boolean E;
    PopupWindow F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f1026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ListAdapter f1027b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    q1 f1028c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f1029d;
    private int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f1030f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f1031g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f1032h;
    private boolean i;
    private boolean j;
    private boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f1033l;
    private boolean m;
    private boolean n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f1034o;
    private View p;
    private int q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private DataSetObserver f1035r;
    private View s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Drawable f1036t;
    private AdapterView.OnItemClickListener u;
    private AdapterView.OnItemSelectedListener v;
    final g w;
    private final f x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final e f1037y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final c f1038z;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            View viewR = x1.this.r();
            if (viewR == null || viewR.getWindowToken() == null) {
                return;
            }
            x1.this.show();
        }
    }

    class b implements AdapterView.OnItemSelectedListener {
        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            q1 q1Var;
            if (i == -1 || (q1Var = x1.this.f1028c) == null) {
                return;
            }
            q1Var.setListSelectionHidden(false);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }

        b() {
        }
    }

    private class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            x1.this.p();
        }
    }

    private class d extends DataSetObserver {
        d() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            if (x1.this.isShowing()) {
                x1.this.show();
            }
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            x1.this.dismiss();
        }
    }

    private class e implements AbsListView.OnScrollListener {
        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i, int i2, int i3) {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i) {
            if (i != 1 || x1.this.u() || x1.this.F.getContentView() == null) {
                return;
            }
            x1 x1Var = x1.this;
            x1Var.B.removeCallbacks(x1Var.w);
            x1.this.w.run();
        }

        e() {
        }
    }

    private class f implements View.OnTouchListener {
        f() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            PopupWindow popupWindow;
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int y2 = (int) motionEvent.getY();
            if (action == 0 && (popupWindow = x1.this.F) != null && popupWindow.isShowing() && x >= 0 && x < x1.this.F.getWidth() && y2 >= 0 && y2 < x1.this.F.getHeight()) {
                x1 x1Var = x1.this;
                x1Var.B.postDelayed(x1Var.w, 250L);
                return false;
            }
            if (action == 1) {
                x1 x1Var2 = x1.this;
                x1Var2.B.removeCallbacks(x1Var2.w);
                return false;
            }
            return false;
        }
    }

    private class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            q1 q1Var = x1.this.f1028c;
            if (q1Var == null || !androidx.core.view.q0.I(q1Var) || x1.this.f1028c.getCount() <= x1.this.f1028c.getChildCount()) {
                return;
            }
            int childCount = x1.this.f1028c.getChildCount();
            x1 x1Var = x1.this;
            if (childCount <= x1Var.f1034o) {
                x1Var.F.setInputMethodMode(2);
                x1.this.show();
            }
        }
    }

    public x1(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public void G(boolean z2) {
        this.k = true;
        this.j = z2;
    }

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                G = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                I = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
        if (Build.VERSION.SDK_INT <= 23) {
            try {
                H = PopupWindow.class.getDeclaredMethod("getMaxAvailableHeight", View.class, Integer.TYPE, Boolean.TYPE);
            } catch (NoSuchMethodException unused3) {
                Log.i("ListPopupWindow", "Could not find method getMaxAvailableHeight(View, int, boolean) on PopupWindow. Oh well.");
            }
        }
    }

    public x1(Context context, AttributeSet attributeSet, int i, int i2) {
        this.f1029d = -2;
        this.e = -2;
        this.f1032h = 1002;
        this.f1033l = 0;
        this.m = false;
        this.n = false;
        this.f1034o = Integer.MAX_VALUE;
        this.q = 0;
        this.w = new g();
        this.x = new f();
        this.f1037y = new e();
        this.f1038z = new c();
        this.C = new Rect();
        this.f1026a = context;
        this.B = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.B, i, i2);
        this.f1030f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.ListPopupWindow_android_dropDownHorizontalOffset, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.ListPopupWindow_android_dropDownVerticalOffset, 0);
        this.f1031g = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.i = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        t tVar = new t(context, attributeSet, i, i2);
        this.F = tVar;
        tVar.setInputMethodMode(1);
    }

    private void H(boolean z2) {
        if (Build.VERSION.SDK_INT > 28) {
            this.F.setIsClippedToScreen(z2);
            return;
        }
        Method method = G;
        if (method != null) {
            try {
                method.invoke(this.F, Boolean.valueOf(z2));
            } catch (Exception unused) {
                Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
        }
    }

    private int o() {
        int measuredHeight;
        int i;
        int iMakeMeasureSpec;
        View view;
        int i2;
        if (this.f1028c == null) {
            Context context = this.f1026a;
            this.A = new a();
            q1 q1VarQ = q(context, !this.E);
            this.f1028c = q1VarQ;
            Drawable drawable = this.f1036t;
            if (drawable != null) {
                q1VarQ.setSelector(drawable);
            }
            this.f1028c.setAdapter(this.f1027b);
            this.f1028c.setOnItemClickListener(this.u);
            this.f1028c.setFocusable(true);
            this.f1028c.setFocusableInTouchMode(true);
            this.f1028c.setOnItemSelectedListener(new b());
            this.f1028c.setOnScrollListener(this.f1037y);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.v;
            if (onItemSelectedListener != null) {
                this.f1028c.setOnItemSelectedListener(onItemSelectedListener);
            }
            q1 q1Var = this.f1028c;
            View view2 = this.p;
            if (view2 != null) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0, 1.0f);
                int i3 = this.q;
                if (i3 == 0) {
                    linearLayout.addView(view2);
                    linearLayout.addView(q1Var, layoutParams);
                } else if (i3 != 1) {
                    Log.e("ListPopupWindow", "Invalid hint position " + this.q);
                } else {
                    linearLayout.addView(q1Var, layoutParams);
                    linearLayout.addView(view2);
                }
                int i4 = this.e;
                if (i4 >= 0) {
                    i2 = Integer.MIN_VALUE;
                } else {
                    i4 = 0;
                    i2 = 0;
                }
                view2.measure(View.MeasureSpec.makeMeasureSpec(i4, i2), 0);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) view2.getLayoutParams();
                measuredHeight = view2.getMeasuredHeight() + layoutParams2.topMargin + layoutParams2.bottomMargin;
                view = linearLayout;
            } else {
                measuredHeight = 0;
                view = q1Var;
            }
            this.F.setContentView(view);
        } else {
            View view3 = this.p;
            if (view3 != null) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) view3.getLayoutParams();
                measuredHeight = view3.getMeasuredHeight() + layoutParams3.topMargin + layoutParams3.bottomMargin;
            } else {
                measuredHeight = 0;
            }
        }
        Drawable background = this.F.getBackground();
        if (background != null) {
            background.getPadding(this.C);
            Rect rect = this.C;
            int i5 = rect.top;
            i = rect.bottom + i5;
            if (!this.i) {
                this.f1031g = -i5;
            }
        } else {
            this.C.setEmpty();
            i = 0;
        }
        int iS = s(r(), this.f1031g, this.F.getInputMethodMode() == 2);
        if (this.m || this.f1029d == -1) {
            return iS + i;
        }
        int i6 = this.e;
        if (i6 == -2) {
            int i7 = this.f1026a.getResources().getDisplayMetrics().widthPixels;
            Rect rect2 = this.C;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7 - (rect2.left + rect2.right), Integer.MIN_VALUE);
        } else if (i6 != -1) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i6, 1073741824);
        } else {
            int i8 = this.f1026a.getResources().getDisplayMetrics().widthPixels;
            Rect rect3 = this.C;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i8 - (rect3.left + rect3.right), 1073741824);
        }
        int iD = this.f1028c.d(iMakeMeasureSpec, 0, -1, iS - measuredHeight, -1);
        if (iD > 0) {
            measuredHeight += i + this.f1028c.getPaddingTop() + this.f1028c.getPaddingBottom();
        }
        return iD + measuredHeight;
    }

    private int s(View view, int i, boolean z2) {
        if (Build.VERSION.SDK_INT > 23) {
            return this.F.getMaxAvailableHeight(view, i, z2);
        }
        Method method = H;
        if (method != null) {
            try {
                return ((Integer) method.invoke(this.F, view, Integer.valueOf(i), Boolean.valueOf(z2))).intValue();
            } catch (Exception unused) {
                Log.i("ListPopupWindow", "Could not call getMaxAvailableHeightMethod(View, int, boolean) on PopupWindow. Using the public version.");
            }
        }
        return this.F.getMaxAvailableHeight(view, i);
    }

    private void w() {
        View view = this.p;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.p);
            }
        }
    }

    public void A(int i) {
        this.f1033l = i;
    }

    public void B(Rect rect) {
        this.D = rect != null ? new Rect(rect) : null;
    }

    public void C(int i) {
        this.F.setInputMethodMode(i);
    }

    public void D(boolean z2) {
        this.E = z2;
        this.F.setFocusable(z2);
    }

    public void E(PopupWindow.OnDismissListener onDismissListener) {
        this.F.setOnDismissListener(onDismissListener);
    }

    public void F(AdapterView.OnItemClickListener onItemClickListener) {
        this.u = onItemClickListener;
    }

    public void I(int i) {
        this.q = i;
    }

    public void J(int i) {
        q1 q1Var = this.f1028c;
        if (!isShowing() || q1Var == null) {
            return;
        }
        q1Var.setListSelectionHidden(false);
        q1Var.setSelection(i);
        if (q1Var.getChoiceMode() != 0) {
            q1Var.setItemChecked(i, true);
        }
    }

    public void K(int i) {
        this.e = i;
    }

    public int a() {
        return this.f1030f;
    }

    public void c(int i) {
        this.f1030f = i;
    }

    @Override // h.e
    public void dismiss() {
        this.F.dismiss();
        w();
        this.F.setContentView(null);
        this.f1028c = null;
        this.B.removeCallbacks(this.w);
    }

    public Drawable f() {
        return this.F.getBackground();
    }

    @Override // h.e
    public ListView h() {
        return this.f1028c;
    }

    public void i(Drawable drawable) {
        this.F.setBackgroundDrawable(drawable);
    }

    @Override // h.e
    public boolean isShowing() {
        return this.F.isShowing();
    }

    public void j(int i) {
        this.f1031g = i;
        this.i = true;
    }

    public int m() {
        if (this.i) {
            return this.f1031g;
        }
        return 0;
    }

    public void n(ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.f1035r;
        if (dataSetObserver == null) {
            this.f1035r = new d();
        } else {
            ListAdapter listAdapter2 = this.f1027b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f1027b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f1035r);
        }
        q1 q1Var = this.f1028c;
        if (q1Var != null) {
            q1Var.setAdapter(this.f1027b);
        }
    }

    public void p() {
        q1 q1Var = this.f1028c;
        if (q1Var != null) {
            q1Var.setListSelectionHidden(true);
            q1Var.requestLayout();
        }
    }

    q1 q(Context context, boolean z2) {
        return new q1(context, z2);
    }

    public View r() {
        return this.s;
    }

    public int t() {
        return this.e;
    }

    public boolean u() {
        return this.F.getInputMethodMode() == 2;
    }

    public boolean v() {
        return this.E;
    }

    public void x(View view) {
        this.s = view;
    }

    public void y(int i) {
        this.F.setAnimationStyle(i);
    }

    public void z(int i) {
        Drawable background = this.F.getBackground();
        if (background == null) {
            K(i);
            return;
        }
        background.getPadding(this.C);
        Rect rect = this.C;
        this.e = rect.left + rect.right + i;
    }

    @Override // h.e
    public void show() {
        boolean z2;
        int i;
        int i2;
        int i3;
        int i4;
        int iO = o();
        boolean zU = u();
        androidx.core.widget.q.b(this.F, this.f1032h);
        boolean z3 = true;
        if (this.F.isShowing()) {
            if (!androidx.core.view.q0.I(r())) {
                return;
            }
            int width = this.e;
            if (width == -1) {
                width = -1;
            } else if (width == -2) {
                width = r().getWidth();
            }
            int i5 = this.f1029d;
            if (i5 == -1) {
                if (!zU) {
                    iO = -1;
                }
                if (zU) {
                    PopupWindow popupWindow = this.F;
                    if (this.e == -1) {
                        i4 = -1;
                    } else {
                        i4 = 0;
                    }
                    popupWindow.setWidth(i4);
                    this.F.setHeight(0);
                } else {
                    PopupWindow popupWindow2 = this.F;
                    if (this.e == -1) {
                        i3 = -1;
                    } else {
                        i3 = 0;
                    }
                    popupWindow2.setWidth(i3);
                    this.F.setHeight(-1);
                }
            } else if (i5 != -2) {
                iO = i5;
            }
            PopupWindow popupWindow3 = this.F;
            if (this.n || this.m) {
                z3 = false;
            }
            popupWindow3.setOutsideTouchable(z3);
            PopupWindow popupWindow4 = this.F;
            View viewR = r();
            int i6 = this.f1030f;
            int i7 = this.f1031g;
            if (width < 0) {
                i = -1;
            } else {
                i = width;
            }
            if (iO < 0) {
                i2 = -1;
            } else {
                i2 = iO;
            }
            popupWindow4.update(viewR, i6, i7, i, i2);
            return;
        }
        int width2 = this.e;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = r().getWidth();
        }
        int i8 = this.f1029d;
        if (i8 == -1) {
            iO = -1;
        } else if (i8 != -2) {
            iO = i8;
        }
        this.F.setWidth(width2);
        this.F.setHeight(iO);
        H(true);
        PopupWindow popupWindow5 = this.F;
        if (!this.n && !this.m) {
            z2 = true;
        } else {
            z2 = false;
        }
        popupWindow5.setOutsideTouchable(z2);
        this.F.setTouchInterceptor(this.x);
        if (this.k) {
            androidx.core.widget.q.a(this.F, this.j);
        }
        if (Build.VERSION.SDK_INT > 28) {
            this.F.setEpicenterBounds(this.D);
        } else {
            Method method = I;
            if (method != null) {
                try {
                    method.invoke(this.F, this.D);
                } catch (Exception e2) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e2);
                }
            }
        }
        androidx.core.widget.q.c(this.F, r(), this.f1030f, this.f1031g, this.f1033l);
        this.f1028c.setSelection(-1);
        if (!this.E || this.f1028c.isInTouchMode()) {
            p();
        }
        if (!this.E) {
            this.B.post(this.f1038z);
        }
    }
}
