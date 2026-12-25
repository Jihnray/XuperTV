package androidx.core.widget;

import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import androidx.core.view.q0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class a implements View.OnTouchListener {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f1346r = ViewConfiguration.getTapTimeout();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final View f1349c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Runnable f1350d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f1352g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f1353h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f1354l;
    boolean m;
    boolean n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    boolean f1355o;
    private boolean p;
    private boolean q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final C0022a f1347a = new C0022a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Interpolator f1348b = new AccelerateInterpolator();
    private float[] e = {0.0f, 0.0f};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float[] f1351f = {Float.MAX_VALUE, Float.MAX_VALUE};
    private float[] i = {0.0f, 0.0f};
    private float[] j = {0.0f, 0.0f};
    private float[] k = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* JADX INFO: renamed from: androidx.core.widget.a$a, reason: collision with other inner class name */
    private static class C0022a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f1356a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f1357b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f1358c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f1359d;
        private float j;
        private int k;
        private long e = Long.MIN_VALUE;
        private long i = -1L;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f1360f = 0L;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f1361g = 0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f1362h = 0;

        private float g(float f2) {
            return ((-4.0f) * f2 * f2) + (f2 * 4.0f);
        }

        private float e(long j) {
            long j2 = this.e;
            if (j < j2) {
                return 0.0f;
            }
            long j3 = this.i;
            if (j3 < 0 || j < j3) {
                return a.e((j - j2) / this.f1356a, 0.0f, 1.0f) * 0.5f;
            }
            float f2 = this.j;
            return (1.0f - f2) + (f2 * a.e((j - j3) / this.k, 0.0f, 1.0f));
        }

        public void a() {
            if (this.f1360f == 0) {
                throw new RuntimeException("Cannot compute scroll delta before calling start()");
            }
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float fG = g(e(jCurrentAnimationTimeMillis));
            long j = jCurrentAnimationTimeMillis - this.f1360f;
            this.f1360f = jCurrentAnimationTimeMillis;
            float f2 = j * fG;
            this.f1361g = (int) (this.f1358c * f2);
            this.f1362h = (int) (f2 * this.f1359d);
        }

        public int b() {
            return this.f1361g;
        }

        public int c() {
            return this.f1362h;
        }

        public int d() {
            float f2 = this.f1358c;
            return (int) (f2 / Math.abs(f2));
        }

        public int f() {
            float f2 = this.f1359d;
            return (int) (f2 / Math.abs(f2));
        }

        public boolean h() {
            return this.i > 0 && AnimationUtils.currentAnimationTimeMillis() > this.i + ((long) this.k);
        }

        public void j(int i) {
            this.f1357b = i;
        }

        public void k(int i) {
            this.f1356a = i;
        }

        public void l(float f2, float f3) {
            this.f1358c = f2;
            this.f1359d = f3;
        }

        C0022a() {
        }

        public void i() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.k = a.f((int) (jCurrentAnimationTimeMillis - this.e), 0, this.f1357b);
            this.j = e(jCurrentAnimationTimeMillis);
            this.i = jCurrentAnimationTimeMillis;
        }

        public void m() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.e = jCurrentAnimationTimeMillis;
            this.i = -1L;
            this.f1360f = jCurrentAnimationTimeMillis;
            this.j = 0.5f;
            this.f1361g = 0;
            this.f1362h = 0;
        }
    }

    private class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVar = a.this;
            if (aVar.f1355o) {
                if (aVar.m) {
                    aVar.m = false;
                    aVar.f1347a.m();
                }
                C0022a c0022a = a.this.f1347a;
                if (c0022a.h() || !a.this.u()) {
                    a.this.f1355o = false;
                    return;
                }
                a aVar2 = a.this;
                if (aVar2.n) {
                    aVar2.n = false;
                    aVar2.c();
                }
                c0022a.a();
                a.this.j(c0022a.b(), c0022a.c());
                q0.R(a.this.f1349c, this);
            }
        }
    }

    static float e(float f2, float f3, float f4) {
        if (f2 > f4) {
            return f4;
        }
        return f2 < f3 ? f3 : f2;
    }

    static int f(int i, int i2, int i3) {
        if (i > i3) {
            return i3;
        }
        return i < i2 ? i2 : i;
    }

    private float g(float f2, float f3) {
        if (f3 == 0.0f) {
            return 0.0f;
        }
        int i = this.f1352g;
        if (i == 0 || i == 1) {
            if (f2 < f3) {
                if (f2 >= 0.0f) {
                    return 1.0f - (f2 / f3);
                }
                if (this.f1355o && i == 1) {
                    return 1.0f;
                }
            }
        } else if (i == 2 && f2 < 0.0f) {
            return f2 / (-f3);
        }
        return 0.0f;
    }

    public abstract boolean a(int i);

    public abstract boolean b(int i);

    public abstract void j(int i, int i2);

    private float d(int i, float f2, float f3, float f4) {
        float fH = h(this.e[i], f3, this.f1351f[i], f2);
        if (fH == 0.0f) {
            return 0.0f;
        }
        float f5 = this.i[i];
        float f6 = this.j[i];
        float f7 = this.k[i];
        float f8 = f5 * f4;
        return fH > 0.0f ? e(fH * f8, f6, f7) : -e((-fH) * f8, f6, f7);
    }

    private float h(float f2, float f3, float f4, float f5) {
        float interpolation;
        float fE = e(f2 * f3, 0.0f, f4);
        float fG = g(f3 - f5, fE) - g(f5, fE);
        if (fG < 0.0f) {
            interpolation = -this.f1348b.getInterpolation(-fG);
        } else {
            if (fG <= 0.0f) {
                return 0.0f;
            }
            interpolation = this.f1348b.getInterpolation(fG);
        }
        return e(interpolation, -1.0f, 1.0f);
    }

    private void i() {
        if (this.m) {
            this.f1355o = false;
        } else {
            this.f1347a.i();
        }
    }

    private void v() {
        int i;
        if (this.f1350d == null) {
            this.f1350d = new b();
        }
        this.f1355o = true;
        this.m = true;
        if (this.f1354l || (i = this.f1353h) <= 0) {
            this.f1350d.run();
        } else {
            q0.S(this.f1349c, this.f1350d, i);
        }
        this.f1354l = true;
    }

    public a k(int i) {
        this.f1353h = i;
        return this;
    }

    public a l(int i) {
        this.f1352g = i;
        return this;
    }

    public a m(boolean z2) {
        if (this.p && !z2) {
            i();
        }
        this.p = z2;
        return this;
    }

    public a n(float f2, float f3) {
        float[] fArr = this.f1351f;
        fArr[0] = f2;
        fArr[1] = f3;
        return this;
    }

    public a o(float f2, float f3) {
        float[] fArr = this.k;
        fArr[0] = f2 / 1000.0f;
        fArr[1] = f3 / 1000.0f;
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0016 */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (!this.p) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                i();
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                    i();
                }
            }
            return this.q && this.f1355o;
        }
        this.n = true;
        this.f1354l = false;
        this.f1347a.l(d(0, motionEvent.getX(), view.getWidth(), this.f1349c.getWidth()), d(1, motionEvent.getY(), view.getHeight(), this.f1349c.getHeight()));
        if (!this.f1355o && u()) {
            v();
        }
        if (this.q) {
            return false;
        }
    }

    public a p(float f2, float f3) {
        float[] fArr = this.j;
        fArr[0] = f2 / 1000.0f;
        fArr[1] = f3 / 1000.0f;
        return this;
    }

    public a q(int i) {
        this.f1347a.j(i);
        return this;
    }

    public a r(int i) {
        this.f1347a.k(i);
        return this;
    }

    public a s(float f2, float f3) {
        float[] fArr = this.e;
        fArr[0] = f2;
        fArr[1] = f3;
        return this;
    }

    public a t(float f2, float f3) {
        float[] fArr = this.i;
        fArr[0] = f2 / 1000.0f;
        fArr[1] = f3 / 1000.0f;
        return this;
    }

    boolean u() {
        C0022a c0022a = this.f1347a;
        int iF = c0022a.f();
        int iD = c0022a.d();
        return (iF != 0 && b(iF)) || (iD != 0 && a(iD));
    }

    public a(View view) {
        this.f1349c = view;
        float f2 = Resources.getSystem().getDisplayMetrics().density;
        float f3 = (int) ((1575.0f * f2) + 0.5f);
        o(f3, f3);
        float f4 = (int) ((f2 * 315.0f) + 0.5f);
        p(f4, f4);
        l(1);
        n(Float.MAX_VALUE, Float.MAX_VALUE);
        s(0.2f, 0.2f);
        t(1.0f, 1.0f);
        k(f1346r);
        r(500);
        q(500);
    }

    void c() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
        this.f1349c.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }
}
