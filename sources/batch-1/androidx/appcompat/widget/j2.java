package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.appcompat.R$attr;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class j2 extends HorizontalScrollView implements AdapterView.OnItemSelectedListener {
    private static final Interpolator j = new DecelerateInterpolator();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Runnable f870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    t1 f872c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Spinner f873d;
    private boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f874f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f875g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f876h;
    private int i;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f877a;

        a(View view) {
            this.f877a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            j2.this.smoothScrollTo(this.f877a.getLeft() - ((j2.this.getWidth() - this.f877a.getWidth()) / 2), 0);
            j2.this.f870a = null;
        }
    }

    private class b extends BaseAdapter {
        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        b() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return j2.this.f872c.getChildCount();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return ((d) j2.this.f872c.getChildAt(i)).b();
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                return j2.this.c((androidx.appcompat.app.a.c) getItem(i), true);
            }
            ((d) view).a((androidx.appcompat.app.a.c) getItem(i));
            return view;
        }
    }

    private class c implements View.OnClickListener {
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((d) view).b().e();
            int childCount = j2.this.f872c.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = j2.this.f872c.getChildAt(i);
                childAt.setSelected(childAt == view);
            }
        }

        c() {
        }
    }

    private class d extends LinearLayout {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int[] f881a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private androidx.appcompat.app.a.c f882b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private TextView f883c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ImageView f884d;
        private View e;

        /* JADX WARN: Illegal instructions before constructor call */
        public d(Context context, androidx.appcompat.app.a.c cVar, boolean z2) {
            int i = R$attr.actionBarTabStyle;
            super(context, null, i);
            int[] iArr = {R.attr.background};
            this.f881a = iArr;
            this.f882b = cVar;
            s2 s2VarU = s2.u(context, null, iArr, i, 0);
            if (s2VarU.r(0)) {
                setBackgroundDrawable(s2VarU.f(0));
            }
            s2VarU.v();
            if (z2) {
                setGravity(8388627);
            }
            c();
        }

        public void a(androidx.appcompat.app.a.c cVar) {
            this.f882b = cVar;
            c();
        }

        public androidx.appcompat.app.a.c b() {
            return this.f882b;
        }

        public void c() {
            androidx.appcompat.app.a.c cVar = this.f882b;
            View viewB = cVar.b();
            if (viewB != null) {
                ViewParent parent = viewB.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(viewB);
                    }
                    addView(viewB);
                }
                this.e = viewB;
                TextView textView = this.f883c;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f884d;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.f884d.setImageDrawable(null);
                    return;
                }
                return;
            }
            View view = this.e;
            if (view != null) {
                removeView(view);
                this.e = null;
            }
            Drawable drawableC = cVar.c();
            CharSequence charSequenceD = cVar.d();
            if (drawableC != null) {
                if (this.f884d == null) {
                    r rVar = new r(getContext());
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 16;
                    rVar.setLayoutParams(layoutParams);
                    addView(rVar, 0);
                    this.f884d = rVar;
                }
                this.f884d.setImageDrawable(drawableC);
                this.f884d.setVisibility(0);
            } else {
                ImageView imageView2 = this.f884d;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    this.f884d.setImageDrawable(null);
                }
            }
            boolean z2 = !TextUtils.isEmpty(charSequenceD);
            if (z2) {
                if (this.f883c == null) {
                    v0 v0Var = new v0(getContext(), null, R$attr.actionBarTabTextStyle);
                    v0Var.setEllipsize(TextUtils.TruncateAt.END);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams2.gravity = 16;
                    v0Var.setLayoutParams(layoutParams2);
                    addView(v0Var);
                    this.f883c = v0Var;
                }
                this.f883c.setText(charSequenceD);
                this.f883c.setVisibility(0);
            } else {
                TextView textView2 = this.f883c;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                    this.f883c.setText((CharSequence) null);
                }
            }
            ImageView imageView3 = this.f884d;
            if (imageView3 != null) {
                imageView3.setContentDescription(cVar.a());
            }
            v2.a(this, z2 ? null : cVar.a());
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setClassName("androidx.appcompat.app.ActionBar$Tab");
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName("androidx.appcompat.app.ActionBar$Tab");
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i, int i2) {
            super.onMeasure(i, i2);
            if (j2.this.f874f > 0) {
                int measuredWidth = getMeasuredWidth();
                int i3 = j2.this.f874f;
                if (measuredWidth > i3) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), i2);
                }
            }
        }

        @Override // android.view.View
        public void setSelected(boolean z2) {
            boolean z3;
            if (isSelected() != z2) {
                z3 = true;
            } else {
                z3 = false;
            }
            super.setSelected(z2);
            if (z3 && z2) {
                sendAccessibilityEvent(4);
            }
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> adapterView) {
    }

    private Spinner b() {
        b0 b0Var = new b0(getContext(), null, R$attr.actionDropDownStyle);
        b0Var.setLayoutParams(new t1.a(-2, -1));
        b0Var.setOnItemSelectedListener(this);
        return b0Var;
    }

    private boolean d() {
        Spinner spinner = this.f873d;
        return spinner != null && spinner.getParent() == this;
    }

    public void a(int i) {
        View childAt = this.f872c.getChildAt(i);
        Runnable runnable = this.f870a;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        a aVar = new a(childAt);
        this.f870a = aVar;
        post(aVar);
    }

    d c(androidx.appcompat.app.a.c cVar, boolean z2) {
        d dVar = new d(getContext(), cVar, z2);
        if (z2) {
            dVar.setBackgroundDrawable(null);
            dVar.setLayoutParams(new AbsListView.LayoutParams(-1, this.f876h));
        } else {
            dVar.setFocusable(true);
            if (this.f871b == null) {
                this.f871b = new c();
            }
            dVar.setOnClickListener(this.f871b);
        }
        return dVar;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j2) {
        ((d) view).b().e();
    }

    public void setAllowCollapse(boolean z2) {
        this.e = z2;
    }

    public void setContentHeight(int i) {
        this.f876h = i;
        requestLayout();
    }

    public void setTabSelected(int i) {
        this.i = i;
        int childCount = this.f872c.getChildCount();
        int i2 = 0;
        while (i2 < childCount) {
            View childAt = this.f872c.getChildAt(i2);
            boolean z2 = i2 == i;
            childAt.setSelected(z2);
            if (z2) {
                a(i);
            }
            i2++;
        }
        Spinner spinner = this.f873d;
        if (spinner == null || i < 0) {
            return;
        }
        spinner.setSelection(i);
    }

    private void e() {
        if (d()) {
            return;
        }
        if (this.f873d == null) {
            this.f873d = b();
        }
        removeView(this.f872c);
        addView(this.f873d, new ViewGroup.LayoutParams(-2, -1));
        if (this.f873d.getAdapter() == null) {
            this.f873d.setAdapter((SpinnerAdapter) new b());
        }
        Runnable runnable = this.f870a;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.f870a = null;
        }
        this.f873d.setSelection(this.i);
    }

    private boolean f() {
        if (!d()) {
            return false;
        }
        removeView(this.f873d);
        addView(this.f872c, new ViewGroup.LayoutParams(-2, -1));
        setTabSelected(this.f873d.getSelectedItemPosition());
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Runnable runnable = this.f870a;
        if (runnable != null) {
            post(runnable);
        }
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        g.a aVarB = g.a.b(getContext());
        setContentHeight(aVarB.f());
        this.f875g = aVarB.e();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.f870a;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        boolean z2;
        int mode = View.MeasureSpec.getMode(i);
        boolean z3 = true;
        if (mode == 1073741824) {
            z2 = true;
        } else {
            z2 = false;
        }
        setFillViewport(z2);
        int childCount = this.f872c.getChildCount();
        if (childCount > 1 && (mode == 1073741824 || mode == Integer.MIN_VALUE)) {
            if (childCount > 2) {
                this.f874f = (int) (View.MeasureSpec.getSize(i) * 0.4f);
            } else {
                this.f874f = View.MeasureSpec.getSize(i) / 2;
            }
            this.f874f = Math.min(this.f874f, this.f875g);
        } else {
            this.f874f = -1;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f876h, 1073741824);
        if (z2 || !this.e) {
            z3 = false;
        }
        if (z3) {
            this.f872c.measure(0, iMakeMeasureSpec);
            if (this.f872c.getMeasuredWidth() > View.MeasureSpec.getSize(i)) {
                e();
            } else {
                f();
            }
        } else {
            f();
        }
        int measuredWidth = getMeasuredWidth();
        super.onMeasure(i, iMakeMeasureSpec);
        int measuredWidth2 = getMeasuredWidth();
        if (z2 && measuredWidth != measuredWidth2) {
            setTabSelected(this.i);
        }
    }
}
