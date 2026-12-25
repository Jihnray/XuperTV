package androidx.appcompat.widget;

import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class w2 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {
    private static w2 j;
    private static w2 k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f1017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CharSequence f1018b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f1019c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Runnable f1020d = new a();
    private final Runnable e = new b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f1021f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f1022g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private x2 f1023h;
    private boolean i;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            w2.this.g(false);
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            w2.this.c();
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    private void a() {
        this.f1017a.removeCallbacks(this.f1020d);
    }

    private void d() {
        this.f1017a.postDelayed(this.f1020d, ViewConfiguration.getLongPressTimeout());
    }

    private static void e(w2 w2Var) {
        w2 w2Var2 = j;
        if (w2Var2 != null) {
            w2Var2.a();
        }
        j = w2Var;
        if (w2Var != null) {
            w2Var.d();
        }
    }

    public static void f(View view, CharSequence charSequence) {
        w2 w2Var = j;
        if (w2Var != null && w2Var.f1017a == view) {
            e(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new w2(view, charSequence);
            return;
        }
        w2 w2Var2 = k;
        if (w2Var2 != null && w2Var2.f1017a == view) {
            w2Var2.c();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }

    void c() {
        if (k == this) {
            k = null;
            x2 x2Var = this.f1023h;
            if (x2Var != null) {
                x2Var.c();
                this.f1023h = null;
                b();
                this.f1017a.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (j == this) {
            e(null);
        }
        this.f1017a.removeCallbacks(this.e);
    }

    void g(boolean z2) {
        long longPressTimeout;
        long j2;
        long j3;
        if (androidx.core.view.q0.I(this.f1017a)) {
            e(null);
            w2 w2Var = k;
            if (w2Var != null) {
                w2Var.c();
            }
            k = this;
            this.i = z2;
            x2 x2Var = new x2(this.f1017a.getContext());
            this.f1023h = x2Var;
            x2Var.e(this.f1017a, this.f1021f, this.f1022g, this.i, this.f1018b);
            this.f1017a.addOnAttachStateChangeListener(this);
            if (this.i) {
                j3 = 2500;
            } else {
                if ((androidx.core.view.q0.E(this.f1017a) & 1) == 1) {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j2 = 3000;
                } else {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j2 = 15000;
                }
                j3 = j2 - longPressTimeout;
            }
            this.f1017a.removeCallbacks(this.e);
            this.f1017a.postDelayed(this.e, j3);
        }
    }

    @Override // android.view.View.OnHoverListener
    public boolean onHover(View view, MotionEvent motionEvent) {
        if (this.f1023h != null && this.i) {
            return false;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.f1017a.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            if (action == 10) {
                b();
                c();
            }
        } else if (this.f1017a.isEnabled() && this.f1023h == null && h(motionEvent)) {
            e(this);
        }
        return false;
    }

    private w2(View view, CharSequence charSequence) {
        this.f1017a = view;
        this.f1018b = charSequence;
        this.f1019c = androidx.core.view.w0.c(ViewConfiguration.get(view.getContext()));
        b();
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    private void b() {
        this.f1021f = Integer.MAX_VALUE;
        this.f1022g = Integer.MAX_VALUE;
    }

    private boolean h(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y2 = (int) motionEvent.getY();
        if (Math.abs(x - this.f1021f) <= this.f1019c && Math.abs(y2 - this.f1022g) <= this.f1019c) {
            return false;
        }
        this.f1021f = x;
        this.f1022g = y2;
        return true;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        this.f1021f = view.getWidth() / 2;
        this.f1022g = view.getHeight() / 2;
        g(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        c();
    }
}
