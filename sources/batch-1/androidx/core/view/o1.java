package androidx.core.view;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class o1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final o1 f1271b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f1272a;

    @SuppressLint({"SoonBlockedPrivateApi"})
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static Field f1273a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static Field f1274b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static Field f1275c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static boolean f1276d;

        static {
            try {
                Field declaredField = View.class.getDeclaredField("mAttachInfo");
                f1273a = declaredField;
                declaredField.setAccessible(true);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                Field declaredField2 = cls.getDeclaredField("mStableInsets");
                f1274b = declaredField2;
                declaredField2.setAccessible(true);
                Field declaredField3 = cls.getDeclaredField("mContentInsets");
                f1275c = declaredField3;
                declaredField3.setAccessible(true);
                f1276d = true;
            } catch (ReflectiveOperationException e) {
                Log.w("WindowInsetsCompat", "Failed to get visible insets from AttachInfo " + e.getMessage(), e);
            }
        }

        public static o1 a(View view) {
            if (f1276d && view.isAttachedToWindow()) {
                try {
                    Object obj = f1273a.get(view.getRootView());
                    if (obj != null) {
                        Rect rect = (Rect) f1274b.get(obj);
                        Rect rect2 = (Rect) f1275c.get(obj);
                        if (rect != null && rect2 != null) {
                            o1 o1VarA = new b().b(p.g.c(rect)).c(p.g.c(rect2)).a();
                            o1VarA.r(o1VarA);
                            o1VarA.d(view.getRootView());
                            return o1VarA;
                        }
                    }
                } catch (IllegalAccessException e) {
                    Log.w("WindowInsetsCompat", "Failed to get insets from AttachInfo. " + e.getMessage(), e);
                }
            }
            return null;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final f f1277a;

        public b() {
            int i = Build.VERSION.SDK_INT;
            if (i >= 30) {
                this.f1277a = new e();
                return;
            }
            if (i >= 29) {
                this.f1277a = new d();
            } else if (i >= 20) {
                this.f1277a = new c();
            } else {
                this.f1277a = new f();
            }
        }

        public o1 a() {
            return this.f1277a.b();
        }

        @Deprecated
        public b b(p.g gVar) {
            this.f1277a.d(gVar);
            return this;
        }

        @Deprecated
        public b c(p.g gVar) {
            this.f1277a.f(gVar);
            return this;
        }

        public b(o1 o1Var) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 30) {
                this.f1277a = new e(o1Var);
                return;
            }
            if (i >= 29) {
                this.f1277a = new d(o1Var);
            } else if (i >= 20) {
                this.f1277a = new c(o1Var);
            } else {
                this.f1277a = new f(o1Var);
            }
        }
    }

    private static class c extends f {
        private static Field e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static boolean f1278f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static Constructor<WindowInsets> f1279g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static boolean f1280h;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private WindowInsets f1281c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private p.g f1282d;

        c() {
            this.f1281c = h();
        }

        private static WindowInsets h() {
            if (!f1278f) {
                try {
                    e = p1.a().getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException e2) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e2);
                }
                f1278f = true;
            }
            Field field = e;
            if (field != null) {
                try {
                    WindowInsets windowInsetsA = n1.a(field.get(null));
                    if (windowInsetsA != null) {
                        return new WindowInsets(windowInsetsA);
                    }
                } catch (ReflectiveOperationException e3) {
                    Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e3);
                }
            }
            if (!f1280h) {
                try {
                    f1279g = p1.a().getConstructor(Rect.class);
                } catch (ReflectiveOperationException e4) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e4);
                }
                f1280h = true;
            }
            Constructor<WindowInsets> constructor = f1279g;
            if (constructor != null) {
                try {
                    return n1.a(constructor.newInstance(new Rect()));
                } catch (ReflectiveOperationException e5) {
                    Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e5);
                }
            }
            return null;
        }

        @Override // androidx.core.view.o1.f
        void d(p.g gVar) {
            this.f1282d = gVar;
        }

        @Override // androidx.core.view.o1.f
        void f(p.g gVar) {
            WindowInsets windowInsets = this.f1281c;
            if (windowInsets != null) {
                this.f1281c = windowInsets.replaceSystemWindowInsets(gVar.a, gVar.b, gVar.c, gVar.d);
            }
        }

        c(o1 o1Var) {
            super(o1Var);
            this.f1281c = o1Var.t();
        }

        @Override // androidx.core.view.o1.f
        o1 b() {
            a();
            o1 o1VarU = o1.u(this.f1281c);
            o1VarU.p(this.f1285b);
            o1VarU.s(this.f1282d);
            return o1VarU;
        }
    }

    private static class d extends f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final WindowInsets.Builder f1283c;

        d() {
            this.f1283c = new WindowInsets.Builder();
        }

        @Override // androidx.core.view.o1.f
        void c(p.g gVar) {
            this.f1283c.setMandatorySystemGestureInsets(gVar.e());
        }

        @Override // androidx.core.view.o1.f
        void d(p.g gVar) {
            this.f1283c.setStableInsets(gVar.e());
        }

        @Override // androidx.core.view.o1.f
        void e(p.g gVar) {
            this.f1283c.setSystemGestureInsets(gVar.e());
        }

        @Override // androidx.core.view.o1.f
        void f(p.g gVar) {
            this.f1283c.setSystemWindowInsets(gVar.e());
        }

        @Override // androidx.core.view.o1.f
        void g(p.g gVar) {
            this.f1283c.setTappableElementInsets(gVar.e());
        }

        d(o1 o1Var) {
            WindowInsets.Builder builder;
            super(o1Var);
            WindowInsets windowInsetsT = o1Var.t();
            if (windowInsetsT != null) {
                builder = new WindowInsets.Builder(windowInsetsT);
            } else {
                builder = new WindowInsets.Builder();
            }
            this.f1283c = builder;
        }

        @Override // androidx.core.view.o1.f
        o1 b() {
            a();
            o1 o1VarU = o1.u(this.f1283c.build());
            o1VarU.p(this.f1285b);
            return o1VarU;
        }
    }

    private static class e extends d {
        e() {
        }

        e(o1 o1Var) {
            super(o1Var);
        }
    }

    private static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final o1 f1284a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        p.g[] f1285b;

        f() {
            this(new o1((o1) null));
        }

        void c(p.g gVar) {
        }

        void d(p.g gVar) {
        }

        void e(p.g gVar) {
        }

        void f(p.g gVar) {
        }

        void g(p.g gVar) {
        }

        f(o1 o1Var) {
            this.f1284a = o1Var;
        }

        protected final void a() {
            p.g[] gVarArr = this.f1285b;
            if (gVarArr != null) {
                p.g gVarF = gVarArr[m.a(1)];
                p.g gVarF2 = this.f1285b[m.a(2)];
                if (gVarF2 == null) {
                    gVarF2 = this.f1284a.f(2);
                }
                if (gVarF == null) {
                    gVarF = this.f1284a.f(1);
                }
                f(p.g.a(gVarF, gVarF2));
                p.g gVar = this.f1285b[m.a(16)];
                if (gVar != null) {
                    e(gVar);
                }
                p.g gVar2 = this.f1285b[m.a(32)];
                if (gVar2 != null) {
                    c(gVar2);
                }
                p.g gVar3 = this.f1285b[m.a(64)];
                if (gVar3 != null) {
                    g(gVar3);
                }
            }
        }

        o1 b() {
            a();
            return this.f1284a;
        }
    }

    private static class g extends l {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static boolean f1286h;
        private static Method i;
        private static Class<?> j;
        private static Field k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static Field f1287l;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final WindowInsets f1288c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private p.g[] f1289d;
        private p.g e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private o1 f1290f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        p.g f1291g;

        g(o1 o1Var, WindowInsets windowInsets) {
            super(o1Var);
            this.e = null;
            this.f1288c = windowInsets;
        }

        @SuppressLint({"PrivateApi"})
        private static void x() {
            try {
                i = View.class.getDeclaredMethod("getViewRootImpl", new Class[0]);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                j = cls;
                k = cls.getDeclaredField("mVisibleInsets");
                f1287l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
                k.setAccessible(true);
                f1287l.setAccessible(true);
            } catch (ReflectiveOperationException e) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
            }
            f1286h = true;
        }

        @Override // androidx.core.view.o1.l
        public p.g g(int i2) {
            return t(i2, false);
        }

        protected p.g u(int i2, boolean z2) {
            p.g gVarG;
            int i3;
            if (i2 == 1) {
                return z2 ? p.g.b(0, Math.max(v().b, k().b), 0, 0) : p.g.b(0, k().b, 0, 0);
            }
            if (i2 == 2) {
                if (z2) {
                    p.g gVarV = v();
                    p.g gVarI = i();
                    return p.g.b(Math.max(gVarV.a, gVarI.a), 0, Math.max(gVarV.c, gVarI.c), Math.max(gVarV.d, gVarI.d));
                }
                p.g gVarK = k();
                o1 o1Var = this.f1290f;
                gVarG = o1Var != null ? o1Var.g() : null;
                int iMin = gVarK.d;
                if (gVarG != null) {
                    iMin = Math.min(iMin, gVarG.d);
                }
                return p.g.b(gVarK.a, 0, gVarK.c, iMin);
            }
            if (i2 != 8) {
                if (i2 == 16) {
                    return j();
                }
                if (i2 == 32) {
                    return h();
                }
                if (i2 == 64) {
                    return l();
                }
                if (i2 != 128) {
                    return p.g.e;
                }
                o1 o1Var2 = this.f1290f;
                q qVarE = o1Var2 != null ? o1Var2.e() : f();
                return qVarE != null ? p.g.b(qVarE.b(), qVarE.d(), qVarE.c(), qVarE.a()) : p.g.e;
            }
            p.g[] gVarArr = this.f1289d;
            gVarG = gVarArr != null ? gVarArr[m.a(8)] : null;
            if (gVarG != null) {
                return gVarG;
            }
            p.g gVarK2 = k();
            p.g gVarV2 = v();
            int i4 = gVarK2.d;
            if (i4 > gVarV2.d) {
                return p.g.b(0, 0, 0, i4);
            }
            p.g gVar = this.f1291g;
            return (gVar == null || gVar.equals(p.g.e) || (i3 = this.f1291g.d) <= gVarV2.d) ? p.g.e : p.g.b(0, 0, 0, i3);
        }

        @SuppressLint({"WrongConstant"})
        private p.g t(int i2, boolean z2) {
            p.g gVarA = p.g.e;
            for (int i3 = 1; i3 <= 256; i3 <<= 1) {
                if ((i2 & i3) != 0) {
                    gVarA = p.g.a(gVarA, u(i3, z2));
                }
            }
            return gVarA;
        }

        private p.g v() {
            o1 o1Var = this.f1290f;
            return o1Var != null ? o1Var.g() : p.g.e;
        }

        private p.g w(View view) {
            if (Build.VERSION.SDK_INT >= 30) {
                throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            }
            if (!f1286h) {
                x();
            }
            Method method = i;
            if (method != null && j != null && k != null) {
                try {
                    Object objInvoke = method.invoke(view, new Object[0]);
                    if (objInvoke == null) {
                        Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                        return null;
                    }
                    Rect rect = (Rect) k.get(f1287l.get(objInvoke));
                    if (rect != null) {
                        return p.g.c(rect);
                    }
                    return null;
                } catch (ReflectiveOperationException e) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
                }
            }
            return null;
        }

        @Override // androidx.core.view.o1.l
        void e(o1 o1Var) {
            o1Var.r(this.f1290f);
            o1Var.q(this.f1291g);
        }

        @Override // androidx.core.view.o1.l
        final p.g k() {
            if (this.e == null) {
                this.e = p.g.b(this.f1288c.getSystemWindowInsetLeft(), this.f1288c.getSystemWindowInsetTop(), this.f1288c.getSystemWindowInsetRight(), this.f1288c.getSystemWindowInsetBottom());
            }
            return this.e;
        }

        @Override // androidx.core.view.o1.l
        o1 m(int i2, int i3, int i4, int i5) {
            b bVar = new b(o1.u(this.f1288c));
            bVar.c(o1.m(k(), i2, i3, i4, i5));
            bVar.b(o1.m(i(), i2, i3, i4, i5));
            return bVar.a();
        }

        @Override // androidx.core.view.o1.l
        boolean o() {
            return this.f1288c.isRound();
        }

        @Override // androidx.core.view.o1.l
        public void p(p.g[] gVarArr) {
            this.f1289d = gVarArr;
        }

        @Override // androidx.core.view.o1.l
        void q(p.g gVar) {
            this.f1291g = gVar;
        }

        @Override // androidx.core.view.o1.l
        void r(o1 o1Var) {
            this.f1290f = o1Var;
        }

        @Override // androidx.core.view.o1.l
        void d(View view) {
            p.g gVarW = w(view);
            if (gVarW == null) {
                gVarW = p.g.e;
            }
            q(gVarW);
        }

        @Override // androidx.core.view.o1.l
        public boolean equals(Object obj) {
            if (!super.equals(obj)) {
                return false;
            }
            return Objects.equals(this.f1291g, ((g) obj).f1291g);
        }

        g(o1 o1Var, g gVar) {
            this(o1Var, new WindowInsets(gVar.f1288c));
        }
    }

    private static class h extends g {
        private p.g m;

        h(o1 o1Var, WindowInsets windowInsets) {
            super(o1Var, windowInsets);
            this.m = null;
        }

        @Override // androidx.core.view.o1.l
        o1 b() {
            return o1.u(this.f1288c.consumeStableInsets());
        }

        @Override // androidx.core.view.o1.l
        o1 c() {
            return o1.u(this.f1288c.consumeSystemWindowInsets());
        }

        @Override // androidx.core.view.o1.l
        final p.g i() {
            if (this.m == null) {
                this.m = p.g.b(this.f1288c.getStableInsetLeft(), this.f1288c.getStableInsetTop(), this.f1288c.getStableInsetRight(), this.f1288c.getStableInsetBottom());
            }
            return this.m;
        }

        @Override // androidx.core.view.o1.l
        boolean n() {
            return this.f1288c.isConsumed();
        }

        @Override // androidx.core.view.o1.l
        public void s(p.g gVar) {
            this.m = gVar;
        }

        h(o1 o1Var, h hVar) {
            super(o1Var, hVar);
            this.m = null;
            this.m = hVar.m;
        }
    }

    private static class i extends h {
        i(o1 o1Var, WindowInsets windowInsets) {
            super(o1Var, windowInsets);
        }

        @Override // androidx.core.view.o1.g, androidx.core.view.o1.l
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            return Objects.equals(this.f1288c, iVar.f1288c) && Objects.equals(this.f1291g, iVar.f1291g);
        }

        i(o1 o1Var, i iVar) {
            super(o1Var, iVar);
        }

        @Override // androidx.core.view.o1.l
        o1 a() {
            return o1.u(this.f1288c.consumeDisplayCutout());
        }

        @Override // androidx.core.view.o1.l
        q f() {
            return q.e(this.f1288c.getDisplayCutout());
        }

        @Override // androidx.core.view.o1.l
        public int hashCode() {
            return this.f1288c.hashCode();
        }
    }

    private static class j extends i {
        private p.g n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private p.g f1292o;
        private p.g p;

        j(o1 o1Var, WindowInsets windowInsets) {
            super(o1Var, windowInsets);
            this.n = null;
            this.f1292o = null;
            this.p = null;
        }

        @Override // androidx.core.view.o1.h, androidx.core.view.o1.l
        public void s(p.g gVar) {
        }

        @Override // androidx.core.view.o1.l
        p.g h() {
            if (this.f1292o == null) {
                this.f1292o = p.g.d(this.f1288c.getMandatorySystemGestureInsets());
            }
            return this.f1292o;
        }

        @Override // androidx.core.view.o1.l
        p.g j() {
            if (this.n == null) {
                this.n = p.g.d(this.f1288c.getSystemGestureInsets());
            }
            return this.n;
        }

        @Override // androidx.core.view.o1.l
        p.g l() {
            if (this.p == null) {
                this.p = p.g.d(this.f1288c.getTappableElementInsets());
            }
            return this.p;
        }

        @Override // androidx.core.view.o1.g, androidx.core.view.o1.l
        o1 m(int i, int i2, int i3, int i4) {
            return o1.u(this.f1288c.inset(i, i2, i3, i4));
        }

        j(o1 o1Var, j jVar) {
            super(o1Var, jVar);
            this.n = null;
            this.f1292o = null;
            this.p = null;
        }
    }

    private static class k extends j {
        static final o1 q = o1.u(WindowInsets.CONSUMED);

        k(o1 o1Var, WindowInsets windowInsets) {
            super(o1Var, windowInsets);
        }

        @Override // androidx.core.view.o1.g, androidx.core.view.o1.l
        final void d(View view) {
        }

        k(o1 o1Var, k kVar) {
            super(o1Var, kVar);
        }

        @Override // androidx.core.view.o1.g, androidx.core.view.o1.l
        public p.g g(int i) {
            return p.g.d(this.f1288c.getInsets(n.a(i)));
        }
    }

    private static class l {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final o1 f1293b = new b().a().a().b().c();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final o1 f1294a;

        void d(View view) {
        }

        void e(o1 o1Var) {
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof l)) {
                return false;
            }
            l lVar = (l) obj;
            return o() == lVar.o() && n() == lVar.n() && w.c.a(k(), lVar.k()) && w.c.a(i(), lVar.i()) && w.c.a(f(), lVar.f());
        }

        q f() {
            return null;
        }

        public int hashCode() {
            return w.c.b(new Object[]{Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), f()});
        }

        boolean n() {
            return false;
        }

        boolean o() {
            return false;
        }

        public void p(p.g[] gVarArr) {
        }

        void q(p.g gVar) {
        }

        void r(o1 o1Var) {
        }

        public void s(p.g gVar) {
        }

        o1 a() {
            return this.f1294a;
        }

        o1 b() {
            return this.f1294a;
        }

        o1 c() {
            return this.f1294a;
        }

        p.g g(int i) {
            return p.g.e;
        }

        p.g i() {
            return p.g.e;
        }

        p.g k() {
            return p.g.e;
        }

        o1 m(int i, int i2, int i3, int i4) {
            return f1293b;
        }

        l(o1 o1Var) {
            this.f1294a = o1Var;
        }

        p.g h() {
            return k();
        }

        p.g j() {
            return k();
        }

        p.g l() {
            return k();
        }
    }

    public static final class m {
        static int a(int i) {
            if (i == 1) {
                return 0;
            }
            if (i == 2) {
                return 1;
            }
            if (i == 4) {
                return 2;
            }
            if (i == 8) {
                return 3;
            }
            if (i == 16) {
                return 4;
            }
            if (i == 32) {
                return 5;
            }
            if (i == 64) {
                return 6;
            }
            if (i == 128) {
                return 7;
            }
            if (i == 256) {
                return 8;
            }
            throw new IllegalArgumentException("type needs to be >= FIRST and <= LAST, type=" + i);
        }
    }

    private static final class n {
        static int a(int i) {
            int iStatusBars;
            int i2 = 0;
            for (int i3 = 1; i3 <= 256; i3 <<= 1) {
                if ((i & i3) != 0) {
                    if (i3 == 1) {
                        iStatusBars = WindowInsets.Type.statusBars();
                    } else if (i3 == 2) {
                        iStatusBars = WindowInsets.Type.navigationBars();
                    } else if (i3 == 4) {
                        iStatusBars = WindowInsets.Type.captionBar();
                    } else if (i3 == 8) {
                        iStatusBars = WindowInsets.Type.ime();
                    } else if (i3 == 16) {
                        iStatusBars = WindowInsets.Type.systemGestures();
                    } else if (i3 == 32) {
                        iStatusBars = WindowInsets.Type.mandatorySystemGestures();
                    } else if (i3 == 64) {
                        iStatusBars = WindowInsets.Type.tappableElement();
                    } else if (i3 == 128) {
                        iStatusBars = WindowInsets.Type.displayCutout();
                    }
                    i2 |= iStatusBars;
                }
            }
            return i2;
        }
    }

    private o1(WindowInsets windowInsets) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            this.f1272a = new k(this, windowInsets);
            return;
        }
        if (i2 >= 29) {
            this.f1272a = new j(this, windowInsets);
            return;
        }
        if (i2 >= 28) {
            this.f1272a = new i(this, windowInsets);
            return;
        }
        if (i2 >= 21) {
            this.f1272a = new h(this, windowInsets);
        } else if (i2 >= 20) {
            this.f1272a = new g(this, windowInsets);
        } else {
            this.f1272a = new l(this);
        }
    }

    public static o1 u(WindowInsets windowInsets) {
        return v(windowInsets, null);
    }

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            f1271b = k.q;
        } else {
            f1271b = l.f1293b;
        }
    }

    static p.g m(p.g gVar, int i2, int i3, int i4, int i5) {
        int iMax = Math.max(0, gVar.a - i2);
        int iMax2 = Math.max(0, gVar.b - i3);
        int iMax3 = Math.max(0, gVar.c - i4);
        int iMax4 = Math.max(0, gVar.d - i5);
        return (iMax == i2 && iMax2 == i3 && iMax3 == i4 && iMax4 == i5) ? gVar : p.g.b(iMax, iMax2, iMax3, iMax4);
    }

    public static o1 v(WindowInsets windowInsets, View view) {
        o1 o1Var = new o1(n1.a(w.g.g(windowInsets)));
        if (view != null && q0.I(view)) {
            o1Var.r(q0.B(view));
            o1Var.d(view.getRootView());
        }
        return o1Var;
    }

    @Deprecated
    public o1 a() {
        return this.f1272a.a();
    }

    @Deprecated
    public o1 b() {
        return this.f1272a.b();
    }

    @Deprecated
    public o1 c() {
        return this.f1272a.c();
    }

    void d(View view) {
        this.f1272a.d(view);
    }

    public q e() {
        return this.f1272a.f();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof o1) {
            return w.c.a(this.f1272a, ((o1) obj).f1272a);
        }
        return false;
    }

    public p.g f(int i2) {
        return this.f1272a.g(i2);
    }

    @Deprecated
    public p.g g() {
        return this.f1272a.i();
    }

    @Deprecated
    public int h() {
        return this.f1272a.k().d;
    }

    public int hashCode() {
        l lVar = this.f1272a;
        if (lVar == null) {
            return 0;
        }
        return lVar.hashCode();
    }

    @Deprecated
    public int i() {
        return this.f1272a.k().a;
    }

    @Deprecated
    public int j() {
        return this.f1272a.k().c;
    }

    @Deprecated
    public int k() {
        return this.f1272a.k().b;
    }

    public o1 l(int i2, int i3, int i4, int i5) {
        return this.f1272a.m(i2, i3, i4, i5);
    }

    public boolean n() {
        return this.f1272a.n();
    }

    @Deprecated
    public o1 o(int i2, int i3, int i4, int i5) {
        return new b(this).c(p.g.b(i2, i3, i4, i5)).a();
    }

    void p(p.g[] gVarArr) {
        this.f1272a.p(gVarArr);
    }

    void q(p.g gVar) {
        this.f1272a.q(gVar);
    }

    void r(o1 o1Var) {
        this.f1272a.r(o1Var);
    }

    void s(p.g gVar) {
        this.f1272a.s(gVar);
    }

    public WindowInsets t() {
        l lVar = this.f1272a;
        if (lVar instanceof g) {
            return ((g) lVar).f1288c;
        }
        return null;
    }

    public o1(o1 o1Var) {
        if (o1Var != null) {
            l lVar = o1Var.f1272a;
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 30 && (lVar instanceof k)) {
                this.f1272a = new k(this, (k) lVar);
            } else if (i2 >= 29 && (lVar instanceof j)) {
                this.f1272a = new j(this, (j) lVar);
            } else if (i2 >= 28 && (lVar instanceof i)) {
                this.f1272a = new i(this, (i) lVar);
            } else if (i2 >= 21 && (lVar instanceof h)) {
                this.f1272a = new h(this, (h) lVar);
            } else if (i2 >= 20 && (lVar instanceof g)) {
                this.f1272a = new g(this, (g) lVar);
            } else {
                this.f1272a = new l(this);
            }
            lVar.e(this);
            return;
        }
        this.f1272a = new l(this);
    }
}
