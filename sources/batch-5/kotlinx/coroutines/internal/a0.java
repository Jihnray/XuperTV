package kotlinx.coroutines.internal;

import ne.s1;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a0 {
    public static final w a = new w("NO_THREAD_ELEMENTS");
    private static final ee.p<Object, wd.g.b, Object> b = a.e;
    private static final ee.p<s1<?>, wd.g.b, s1<?>> c = b.e;
    private static final ee.p<d0, wd.g.b, d0> d = c.e;

    static final class a extends kotlin.jvm.internal.l implements ee.p<Object, wd.g.b, Object> {
        public static final a e = new a();

        a() {
            super(2);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Object invoke(Object obj, wd.g.b bVar) {
            if (!(bVar instanceof s1)) {
                return obj;
            }
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            int iIntValue = num != null ? num.intValue() : 1;
            return iIntValue == 0 ? bVar : Integer.valueOf(iIntValue + 1);
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.p<s1<?>, wd.g.b, s1<?>> {
        public static final b e = new b();

        b() {
            super(2);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final s1<?> invoke(s1<?> s1Var, wd.g.b bVar) {
            if (s1Var != null) {
                return s1Var;
            }
            if (bVar instanceof s1) {
                return (s1) bVar;
            }
            return null;
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.p<d0, wd.g.b, d0> {
        public static final c e = new c();

        c() {
            super(2);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final d0 invoke(d0 d0Var, wd.g.b bVar) {
            if (bVar instanceof s1) {
                s1<?> s1Var = (s1) bVar;
                d0Var.a(s1Var, s1Var.g(d0Var.a));
            }
            return d0Var;
        }
    }

    public static final Object b(wd.g gVar) {
        Object objC = gVar.c(0, b);
        kotlin.jvm.internal.k.c(objC);
        return objC;
    }

    public static final void a(wd.g gVar, Object obj) {
        if (obj == a) {
            return;
        }
        if (obj instanceof d0) {
            ((d0) obj).b(gVar);
            return;
        }
        Object objC = gVar.c(null, c);
        if (objC == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        }
        ((s1) objC).j(gVar, obj);
    }

    public static final Object c(wd.g gVar, Object obj) {
        if (obj == null) {
            obj = b(gVar);
        }
        if (obj == 0) {
            return a;
        }
        return obj instanceof Integer ? gVar.c(new d0(gVar, ((Number) obj).intValue()), d) : ((s1) obj).g(gVar);
    }
}
