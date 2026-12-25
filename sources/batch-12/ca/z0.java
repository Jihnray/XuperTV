package ca;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import android.view.KeyEvent;
import com.module.view.NetConnectStatusView;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class z0 {
    public static final z0 a;
    private static final String b;
    private static ia.r0 c;
    private static ArrayList<String> d;
    private static ArrayList<String> e;
    private static long f;
    private static final td.f g;
    private static boolean h;
    private static String i;
    private static String j;
    private static String k;
    private static String l;
    private static String m;
    private static String n;
    private static String o;
    private static final td.f p;
    private static a q;
    private static boolean r;
    private static int s;
    private static String t;
    private static e u;
    private static final Runnable v;
    private static b w;

    public interface a {
        void a(int i, KeyEvent keyEvent);

        void b(boolean z, boolean z2, String str);
    }

    public static final class b implements ia.r0.b {
        b() {
        }

        @Override // ia.r0.b
        public void a(int i, KeyEvent keyEvent) {
            a aVar;
            kotlin.jvm.internal.k.f(keyEvent, "event");
            if (z0.h || (aVar = z0.q) == null) {
                return;
            }
            aVar.a(i, keyEvent);
        }

        @Override // ia.r0.b
        public void b() {
            z0 z0Var = z0.a;
            z0Var.w().u(null);
            ia.r0 r0Var = z0.c;
            if (r0Var != null) {
                ia.r0.g(r0Var, ia.r0.a.ExtraNet, NetConnectStatusView.a.a, z0.j, 0L, false, 24, null);
            }
            ia.r0 r0Var2 = z0.c;
            if (r0Var2 != null) {
                ia.r0.g(r0Var2, ia.r0.a.Server, NetConnectStatusView.a.a, z0.j, 0L, false, 24, null);
            }
            z0Var.s(ua.c.b.a());
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.a<Handler> {
        public static final c e = new c();

        c() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Handler invoke() {
            return new Handler();
        }
    }

    static final class d extends kotlin.jvm.internal.l implements ee.a<i0> {
        public static final d e = new d();

        d() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final i0 invoke() {
            return new i0();
        }
    }

    public static final class e implements a1 {
        e() {
        }

        @Override // ca.a1
        public void a(boolean z, boolean z2, int i) {
            if (!z2) {
                if (z) {
                    ia.r0 r0Var = z0.c;
                    if (r0Var != null) {
                        r0Var.f(ia.r0.a.ExtraNet, NetConnectStatusView.a.c, z0.j, i, z0.h);
                    }
                    z0.a.u(z0.e, z0.i, z0.h, true);
                    return;
                }
                ia.r0 r0Var2 = z0.c;
                if (r0Var2 != null) {
                    r0Var2.f(ia.r0.a.ExtraNet, NetConnectStatusView.a.d, z0.j, 0L, z0.h);
                }
                z0.a.A();
                return;
            }
            z0.r = z;
            z0.s = i;
            if (!z0.h) {
                long jElapsedRealtime = 60000 - (SystemClock.elapsedRealtime() - z0.f);
                if (jElapsedRealtime <= 0) {
                    jElapsedRealtime = 0;
                }
                z0 z0Var = z0.a;
                z0Var.v().removeCallbacks(z0.v);
                z0Var.v().postDelayed(z0.v, jElapsedRealtime);
                return;
            }
            if (z) {
                ia.r0 r0Var3 = z0.c;
                if (r0Var3 != null) {
                    r0Var3.f(ia.r0.a.Server, NetConnectStatusView.a.c, z0.j, i, z0.h);
                }
            } else {
                ia.r0 r0Var4 = z0.c;
                if (r0Var4 != null) {
                    r0Var4.f(ia.r0.a.Server, NetConnectStatusView.a.d, z0.j, 0L, z0.h);
                }
            }
            z0.a.A();
            a aVar = z0.q;
            if (aVar != null) {
                aVar.b(z, z0.h, z0.j);
            }
        }
    }

    private z0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s(Context context) {
        double d2;
        double d3;
        r = false;
        s = 0;
        f = SystemClock.elapsedRealtime();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        ia.r0 r0Var = c;
        if (r0Var != null) {
            ia.r0.g(r0Var, ia.r0.a.Route, NetConnectStatusView.a.b, j, 0L, false, 24, null);
        }
        if (m2.l.b(context)) {
            final long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
            v().postDelayed(new Runnable() { // from class: ca.y0
                @Override // java.lang.Runnable
                public final void run() {
                    z0.t(jElapsedRealtime2);
                }
            }, 1000L);
            d2 = jElapsedRealtime2;
            d3 = 1.0d;
        } else {
            ia.r0 r0Var2 = c;
            if (r0Var2 != null) {
                ia.r0.g(r0Var2, ia.r0.a.Route, NetConnectStatusView.a.d, j, 0L, false, 24, null);
            }
            A();
            d2 = 0.0d;
            d3 = 0.0d;
        }
        i.a.a(d2, d2, d2, d3, h ? "portal" : "cdn", "route", t, k, m, "", "", "", n, o, l);
    }

    static {
        z0 z0Var = new z0();
        a = z0Var;
        b = z0Var.getClass().getSimpleName();
        d = new ArrayList<>();
        e = new ArrayList<>();
        g = td.g.a(c.e);
        h = true;
        i = "";
        j = "";
        k = "";
        l = "";
        m = "";
        n = "";
        o = "";
        p = td.g.a(d.e);
        t = "";
        u = new e();
        v = new Runnable() { // from class: ca.x0
            @Override // java.lang.Runnable
            public final void run() {
                z0.B();
            }
        };
        w = new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A() {
        ia.r0 r0Var;
        ia.r0 r0Var2 = c;
        if ((r0Var2 == null || r0Var2.isShowing()) ? false : true) {
            ia.r0 r0Var3 = c;
            Context contextD = r0Var3 != null ? r0Var3.d() : null;
            Activity activity = contextD instanceof Activity ? (Activity) contextD : null;
            if (!((activity == null || activity.isFinishing()) ? false : true) || (r0Var = c) == null) {
                return;
            }
            r0Var.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B() {
        if (r) {
            ia.r0 r0Var = c;
            if (r0Var != null) {
                r0Var.f(ia.r0.a.Server, NetConnectStatusView.a.c, j, s, h);
            }
        } else {
            ia.r0 r0Var2 = c;
            if (r0Var2 != null) {
                r0Var2.f(ia.r0.a.Server, NetConnectStatusView.a.d, j, 0L, h);
            }
        }
        a.A();
        a aVar = q;
        if (aVar != null) {
            aVar.b(r, h, j);
        }
        ia.r0 r0Var3 = c;
        if (r0Var3 != null) {
            r0Var3.dismiss();
        }
    }

    private final void r() {
        ia.r0 r0Var = c;
        if (r0Var != null) {
            ia.r0.g(r0Var, ia.r0.a.ExtraNet, NetConnectStatusView.a.b, j, 0L, false, 24, null);
        }
        w().u(u);
        w().o(d, i, h, false, (3072 & 16) != 0 ? "" : k, (3072 & 32) != 0 ? "" : m, (3072 & 64) != 0 ? "" : n, (3072 & 128) != 0 ? "" : o, (3072 & 256) != 0 ? "" : l, (3072 & 512) != 0 ? "" : t, (3072 & 1024) != 0 ? 4 : 0, (3072 & 2048) != 0 ? 6 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(long j2) {
        ia.r0 r0Var = c;
        if (r0Var != null) {
            ia.r0.g(r0Var, ia.r0.a.Route, NetConnectStatusView.a.c, j, j2, false, 16, null);
        }
        a.r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Handler v() {
        return (Handler) g.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final i0 w() {
        return (i0) p.getValue();
    }

    public static /* synthetic */ void y(z0 z0Var, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = false;
        }
        z0Var.x(z);
    }

    public final void C(ArrayList<String> arrayList, ArrayList<String> arrayList2, boolean z, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        kotlin.jvm.internal.k.f(arrayList2, "serverList");
        kotlin.jvm.internal.k.f(str2, "errorCode");
        kotlin.jvm.internal.k.f(str3, "eCode");
        kotlin.jvm.internal.k.f(str4, "title");
        kotlin.jvm.internal.k.f(str5, "code");
        kotlin.jvm.internal.k.f(str6, "bussType");
        kotlin.jvm.internal.k.f(str7, "cdnType");
        kotlin.jvm.internal.k.f(str8, "transId");
        d.clear();
        if (wa.b.g(arrayList)) {
            ArrayList<String> arrayList3 = d;
            kotlin.jvm.internal.k.c(arrayList);
            arrayList3.addAll(arrayList);
        }
        e.clear();
        e.addAll(arrayList2);
        h = z;
        if (str == null) {
            str = "";
        }
        i = str;
        j = str2;
        m = str4;
        k = str5;
        n = str6;
        o = str7;
        l = str8;
        t = str3;
    }

    public final void E(a aVar) {
        kotlin.jvm.internal.k.f(aVar, "listener");
        q = aVar;
    }

    public final void F(Context context) {
        kotlin.jvm.internal.k.f(context, "context");
        ia.r0 r0Var = c;
        boolean z = false;
        if (r0Var != null && r0Var.isShowing()) {
            z = true;
        }
        if (z) {
            return;
        }
        ia.r0 r0Var2 = new ia.r0(context);
        c = r0Var2;
        r0Var2.k(w);
        try {
            ia.r0 r0Var3 = c;
            if (r0Var3 != null) {
                r0Var3.show();
            }
        } catch (RuntimeException e2) {
            e2.printStackTrace();
        }
    }

    public final void x(boolean z) {
        i0 i0VarW;
        ia.r0 r0Var;
        ia.r0 r0Var2 = c;
        boolean z2 = false;
        if (r0Var2 != null && r0Var2.isShowing()) {
            z2 = true;
        }
        if (z2 && (r0Var = c) != null) {
            r0Var.dismiss();
        }
        c = null;
        v().removeCallbacks(v);
        if (z && (i0VarW = w()) != null) {
            i0VarW.q();
        }
        w().u(null);
    }

    public final boolean z() {
        ia.r0 r0Var = c;
        return r0Var != null && r0Var.isShowing();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u(ArrayList<String> arrayList, String str, boolean z, boolean z2) {
        boolean z3;
        v().removeCallbacks(v);
        ia.r0 r0Var = c;
        if (r0Var != null) {
            ia.r0.g(r0Var, ia.r0.a.Server, NetConnectStatusView.a.b, j, 0L, false, 24, null);
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (z3 && z2) {
            return;
        }
        w().o(arrayList, str, z, z2, (3072 & 16) != 0 ? "" : k, (3072 & 32) != 0 ? "" : m, (3072 & 64) != 0 ? "" : n, (3072 & 128) != 0 ? "" : o, (3072 & 256) != 0 ? "" : l, (3072 & 512) != 0 ? "" : t, (3072 & 1024) != 0 ? 4 : 0, (3072 & 2048) != 0 ? 6 : 0);
    }
}
