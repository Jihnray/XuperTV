package androidx.appcompat.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class s1 implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f958b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f959c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final View f960d;
    private Runnable e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Runnable f961f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f962g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f963h;
    private final int[] i = new int[2];

    private class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewParent parent = s1.this.f960d.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
    }

    private class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            s1.this.e();
        }
    }

    private static boolean h(View view, float f2, float f3, float f4) {
        float f5 = -f4;
        return f2 >= f5 && f3 >= f5 && f2 < ((float) (view.getRight() - view.getLeft())) + f4 && f3 < ((float) (view.getBottom() - view.getTop())) + f4;
    }

    public abstract h.e b();

    protected abstract boolean c();

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.f962g = false;
        this.f963h = -1;
        Runnable runnable = this.e;
        if (runnable != null) {
            this.f960d.removeCallbacks(runnable);
        }
    }

    private void a() {
        Runnable runnable = this.f961f;
        if (runnable != null) {
            this.f960d.removeCallbacks(runnable);
        }
        Runnable runnable2 = this.e;
        if (runnable2 != null) {
            this.f960d.removeCallbacks(runnable2);
        }
    }

    private boolean f(MotionEvent motionEvent) {
        q1 q1Var;
        View view = this.f960d;
        h.e eVarB = b();
        if (eVarB == null || !eVarB.isShowing() || (q1Var = (q1) eVarB.h()) == null || !q1Var.isShown()) {
            return false;
        }
        MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
        i(view, motionEventObtainNoHistory);
        j(q1Var, motionEventObtainNoHistory);
        boolean zE = q1Var.e(motionEventObtainNoHistory, this.f963h);
        motionEventObtainNoHistory.recycle();
        int actionMasked = motionEvent.getActionMasked();
        return zE && (actionMasked != 1 && actionMasked != 3);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003d */
    private boolean g(MotionEvent motionEvent) {
        View view = this.f960d;
        if (!view.isEnabled()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f963h = motionEvent.getPointerId(0);
            if (this.e == null) {
                this.e = new a();
            }
            view.postDelayed(this.e, this.f958b);
            if (this.f961f == null) {
                this.f961f = new b();
            }
            view.postDelayed(this.f961f, this.f959c);
        } else if (actionMasked == 1) {
            a();
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.f963h);
            if (iFindPointerIndex >= 0 && !h(view, motionEvent.getX(iFindPointerIndex), motionEvent.getY(iFindPointerIndex), this.f957a)) {
                a();
                view.getParent().requestDisallowInterceptTouchEvent(true);
                return true;
            }
        } else if (actionMasked == 3) {
            a();
        }
        return false;
    }

    private boolean i(View view, MotionEvent motionEvent) {
        int[] iArr = this.i;
        view.getLocationOnScreen(iArr);
        motionEvent.offsetLocation(iArr[0], iArr[1]);
        return true;
    }

    private boolean j(View view, MotionEvent motionEvent) {
        int[] iArr = this.i;
        view.getLocationOnScreen(iArr);
        motionEvent.offsetLocation(-iArr[0], -iArr[1]);
        return true;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z2;
        boolean z3 = this.f962g;
        if (z3) {
            z2 = f(motionEvent) || !d();
        } else {
            z2 = g(motionEvent) && c();
            if (z2) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                this.f960d.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            }
        }
        this.f962g = z2;
        return z2 || z3;
    }

    public s1(View view) {
        this.f960d = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f957a = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f958b = tapTimeout;
        this.f959c = (tapTimeout + ViewConfiguration.getLongPressTimeout()) / 2;
    }

    protected boolean d() {
        h.e eVarB = b();
        if (eVarB != null && eVarB.isShowing()) {
            eVarB.dismiss();
            return true;
        }
        return true;
    }

    void e() {
        a();
        View view = this.f960d;
        if (!view.isEnabled() || view.isLongClickable() || !c()) {
            return;
        }
        view.getParent().requestDisallowInterceptTouchEvent(true);
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
        view.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
        this.f962g = true;
    }
}
