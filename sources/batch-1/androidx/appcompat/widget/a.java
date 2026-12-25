package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$styleable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
abstract class a extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final C0011a f784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Context f785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected ActionMenuView f786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected e f787d;
    protected int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected androidx.core.view.j1 f788f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f789g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f790h;

    /* JADX INFO: renamed from: androidx.appcompat.widget.a$a, reason: collision with other inner class name */
    protected class C0011a implements androidx.core.view.k1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f791a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f792b;

        @Override // androidx.core.view.k1
        public void a(View view) {
            this.f791a = true;
        }

        protected C0011a() {
        }

        @Override // androidx.core.view.k1
        public void b(View view) {
            if (this.f791a) {
                return;
            }
            a aVar = a.this;
            aVar.f788f = null;
            a.super.setVisibility(this.f792b);
        }

        @Override // androidx.core.view.k1
        public void c(View view) {
            a.super.setVisibility(0);
            this.f791a = false;
        }

        public C0011a d(androidx.core.view.j1 j1Var, int i) {
            a.this.f788f = j1Var;
            this.f792b = i;
            return this;
        }
    }

    a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    protected static int d(int i, int i2, boolean z2) {
        return z2 ? i - i2 : i + i2;
    }

    a(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f784a = new C0011a();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(R$attr.actionBarPopupTheme, typedValue, true) || typedValue.resourceId == 0) {
            this.f785b = context;
        } else {
            this.f785b = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }

    protected int c(View view, int i, int i2, int i3) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), i2);
        return Math.max(0, (i - view.getMeasuredWidth()) - i3);
    }

    public androidx.core.view.j1 f(int i, long j) {
        androidx.core.view.j1 j1Var = this.f788f;
        if (j1Var != null) {
            j1Var.b();
        }
        if (i != 0) {
            androidx.core.view.j1 j1VarA = androidx.core.view.q0.d(this).a(0.0f);
            j1VarA.d(j);
            j1VarA.f(this.f784a.d(j1VarA, i));
            return j1VarA;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        androidx.core.view.j1 j1VarA2 = androidx.core.view.q0.d(this).a(1.0f);
        j1VarA2.d(j);
        j1VarA2.f(this.f784a.d(j1VarA2, i));
        return j1VarA2;
    }

    public int getAnimatedVisibility() {
        return this.f788f != null ? this.f784a.f792b : getVisibility();
    }

    public int getContentHeight() {
        return this.e;
    }

    public void setContentHeight(int i) {
        this.e = i;
        requestLayout();
    }

    protected int e(View view, int i, int i2, int i3, boolean z2) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i4 = i2 + ((i3 - measuredHeight) / 2);
        if (z2) {
            view.layout(i - measuredWidth, i4, i, measuredHeight + i4);
        } else {
            view.layout(i, i4, i + measuredWidth, measuredHeight + i4);
        }
        if (z2) {
            return -measuredWidth;
        }
        return measuredWidth;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, R$styleable.f388a, R$attr.actionBarStyle, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(R$styleable.ActionBar_height, 0));
        typedArrayObtainStyledAttributes.recycle();
        e eVar = this.f787d;
        if (eVar != null) {
            eVar.F(configuration);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f790h = false;
        }
        if (!this.f790h) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f790h = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f790h = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f789g = false;
        }
        if (!this.f789g) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f789g = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f789g = false;
        }
        return true;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (i != getVisibility()) {
            androidx.core.view.j1 j1Var = this.f788f;
            if (j1Var != null) {
                j1Var.b();
            }
            super.setVisibility(i);
        }
    }
}
