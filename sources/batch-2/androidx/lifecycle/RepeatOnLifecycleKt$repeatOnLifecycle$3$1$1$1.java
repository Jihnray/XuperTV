package androidx.lifecycle;

import ne.c0;
import ne.d0;
import ne.d1;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1 implements g {
    final /* synthetic */ d.a a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ kotlin.jvm.internal.w<d1> f14b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ c0 f15c;
    final /* synthetic */ d.a d;
    final /* synthetic */ ne.j<td.t> e;
    final /* synthetic */ qe.a f;
    final /* synthetic */ ee.p<c0, wd.d<? super td.t>, Object> g;

    @yd.e(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1", f = "RepeatOnLifecycle.kt", l = {171, 110}, m = "invokeSuspend")
    static final class a extends yd.k implements ee.p<c0, wd.d<? super td.t>, Object> {
        Object e;
        Object f;
        int g;
        final /* synthetic */ qe.a h;
        final /* synthetic */ ee.p<c0, wd.d<? super td.t>, Object> i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(qe.a aVar, ee.p<? super c0, ? super wd.d<? super td.t>, ? extends Object> pVar, wd.d<? super a> dVar) {
            super(2, dVar);
            this.h = aVar;
            this.i = pVar;
        }

        public final wd.d<td.t> b(Object obj, wd.d<?> dVar) {
            return new a(this.h, this.i, dVar);
        }

        /* JADX INFO: renamed from: l, reason: from bridge method before code generation */
        public final Object invoke(c0 c0Var, wd.d<? super td.t> dVar) {
            return ((a) b(c0Var, dVar)).h(td.t.a);
        }

        /* JADX INFO: renamed from: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$a$a, reason: collision with other inner class name */
        @yd.e(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1", f = "RepeatOnLifecycle.kt", l = {111}, m = "invokeSuspend")
        static final class C0000a extends yd.k implements ee.p<c0, wd.d<? super td.t>, Object> {
            int e;
            private /* synthetic */ Object f;
            final /* synthetic */ ee.p<c0, wd.d<? super td.t>, Object> g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0000a(ee.p<? super c0, ? super wd.d<? super td.t>, ? extends Object> pVar, wd.d<? super C0000a> dVar) {
                super(2, dVar);
                this.g = pVar;
            }

            public final wd.d<td.t> b(Object obj, wd.d<?> dVar) {
                C0000a c0000a = new C0000a(this.g, dVar);
                c0000a.f = obj;
                return c0000a;
            }

            /* JADX INFO: renamed from: l, reason: from bridge method before code generation */
            public final Object invoke(c0 c0Var, wd.d<? super td.t> dVar) {
                return ((C0000a) b(c0Var, dVar)).h(td.t.a);
            }

            public final Object h(Object obj) {
                Object objC = xd.b.c();
                int i = this.e;
                if (i != 0) {
                    if (i == 1) {
                        td.n.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    td.n.b(obj);
                    c0 c0Var = (c0) this.f;
                    ee.p<c0, wd.d<? super td.t>, Object> pVar = this.g;
                    this.e = 1;
                    if (pVar.invoke(c0Var, this) == objC) {
                        return objC;
                    }
                }
                return td.t.a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r0v10 */
        /* JADX WARN: Type inference failed for: r0v6, types: [qe.a] */
        public final Object h(Object obj) throws Throwable {
            Throwable th;
            qe.a aVar;
            ee.p<c0, wd.d<? super td.t>, Object> pVar;
            qe.a aVarC = xd.b.c();
            int i = this.g;
            try {
                try {
                    if (i != 0) {
                        if (i != 1) {
                            if (i == 2) {
                                qe.a aVar2 = (qe.a) this.e;
                                td.n.b(obj);
                                aVarC = aVar2;
                            } else {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } else {
                            pVar = (ee.p) this.f;
                            qe.a aVar3 = (qe.a) this.e;
                            td.n.b(obj);
                            aVar = aVar3;
                        }
                        td.t tVar = td.t.a;
                        aVarC.b(null);
                        return td.t.a;
                    }
                    td.n.b(obj);
                    aVar = this.h;
                    pVar = this.i;
                    this.e = aVar;
                    this.f = pVar;
                    this.g = 1;
                    if (aVar.a(null, this) == aVarC) {
                        return aVarC;
                    }
                    C0000a c0000a = new C0000a(pVar, null);
                    this.e = aVar;
                    this.f = null;
                    this.g = 2;
                    if (d0.a(c0000a, this) == aVarC) {
                        return aVarC;
                    }
                    aVarC = aVar;
                    td.t tVar2 = td.t.a;
                    aVarC.b(null);
                    return td.t.a;
                } catch (Throwable th2) {
                    aVarC = aVar;
                    th = th2;
                    aVarC.b(null);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    public final void onStateChanged(i iVar, d.a aVar) {
        kotlin.jvm.internal.k.f(iVar, "<anonymous parameter 0>");
        kotlin.jvm.internal.k.f(aVar, "event");
        if (aVar == this.a) {
            this.f14b.a = ne.f.b(this.f15c, null, null, new a(this.f, this.g, null), 3, null);
            return;
        }
        if (aVar == this.d) {
            d1 d1Var = (d1) this.f14b.a;
            if (d1Var != null) {
                d1.a.a(d1Var, null, 1, null);
            }
            this.f14b.a = null;
        }
        if (aVar == d.a.ON_DESTROY) {
            ne.j<td.t> jVar = this.e;
            td.m.a aVar2 = td.m.a;
            jVar.f(td.m.a(td.t.a));
        }
    }
}
