package ob;

import a.TheRouterServiceProvideInjecter;
import android.app.Application;
import android.content.Context;
import com.therouter.inject.RouterInject;
import ee.p;
import java.util.Arrays;
import java.util.LinkedList;
import pb.Digraph;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i {
    private static boolean b;
    public static final i a = new i();
    private static final LinkedList<wb.a> c = new LinkedList<>();
    private static final RouterInject d = new RouterInject();
    private static p<? super String, ? super String, t> e = a.e;
    private static final Digraph f = new Digraph();

    static final class a extends kotlin.jvm.internal.l implements p<String, String, t> {
        public static final a e = new a();

        a() {
            super(2);
        }

        public final void b(String str, String str2) {
            kotlin.jvm.internal.k.f(str, "<anonymous parameter 0>");
            kotlin.jvm.internal.k.f(str2, "<anonymous parameter 1>");
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((String) obj, (String) obj2);
            return t.a;
        }
    }

    private i() {
    }

    public static final void j(Context context) {
        k(context, true);
    }

    public static final sb.c d(String str) {
        return new sb.c(str);
    }

    public static final <T> T e(Class<T> cls, Object... objArr) {
        kotlin.jvm.internal.k.f(cls, "clazz");
        kotlin.jvm.internal.k.f(objArr, "params");
        return (T) d.f(cls, Arrays.copyOf(objArr, objArr.length));
    }

    public static final p<String, String, t> g() {
        return e;
    }

    public static final LinkedList<wb.a> h() {
        return c;
    }

    public static final RouterInject i() {
        return d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l() {
        j.d("init", "TheRouter.init() method do @FlowTask init", null, 4, null);
        f.g();
        j.d("init", "TheRouter.init() method do @FlowTask schedule", null, 4, null);
        pb.g.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(Context context) {
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.app.Application");
            }
            ((Application) applicationContext).registerActivityLifecycleCallbacks(k.a);
        }
        LinkedList<wb.a> linkedList = c;
        linkedList.addFirst(new vb.b());
        linkedList.addFirst(new vb.c());
        linkedList.addFirst(new vb.d());
        linkedList.addFirst(new vb.a());
    }

    public static final boolean o() {
        return b;
    }

    public static final void p(final String str) {
        kotlin.jvm.internal.k.f(str, "taskName");
        Digraph digraph = f;
        if (digraph.e()) {
            digraph.f(str).k();
        } else {
            digraph.a(new Runnable() { // from class: ob.h
                @Override // java.lang.Runnable
                public final void run() {
                    i.q(str);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(String str) {
        kotlin.jvm.internal.k.f(str, "$taskName");
        f.f(str).k();
    }

    public static final void r(boolean z) {
        b = z;
    }

    public final Digraph f() {
        return f;
    }

    public static final void k(final Context context, boolean z) {
        if (!j.a) {
            j.d("init", "TheRouter init start!", null, 4, null);
            Digraph digraph = f;
            TheRouterServiceProvideInjecter.addFlowTask(context, digraph);
            j.d("init", "TheRouter.init() method do @FlowTask before task", null, 4, null);
            digraph.b();
            l.f(new Runnable() { // from class: ob.f
                @Override // java.lang.Runnable
                public final void run() {
                    i.l();
                }
            });
            if (z) {
                d.c(context);
            } else {
                d.k(context);
            }
            sb.j.e();
            l.f(new Runnable() { // from class: ob.g
                @Override // java.lang.Runnable
                public final void run() {
                    i.m(context);
                }
            });
            j.d("init", "TheRouter init finish!", null, 4, null);
            j.a = true;
        }
    }

    public static final void n(Object obj) {
        TheRouterServiceProvideInjecter.autowiredInject(obj);
    }
}
