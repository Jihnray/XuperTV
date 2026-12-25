package xd;

import ee.p;
import kotlin.jvm.internal.a0;
import kotlin.jvm.internal.k;
import td.n;
import td.t;
import wd.g;
import wd.h;
import yd.i;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
class c {

    public static final class a extends i {
        private int b;
        final /* synthetic */ p c;
        final /* synthetic */ Object d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(wd.d dVar, p pVar, Object obj) {
            super(dVar);
            this.c = pVar;
            this.d = obj;
            k.d(dVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // yd.a
        protected Object h(Object obj) {
            int i = this.b;
            if (i == 0) {
                this.b = 1;
                n.b(obj);
                k.d(this.c, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>");
                return ((p) a0.d(this.c, 2)).invoke(this.d, this);
            }
            if (i != 1) {
                throw new IllegalStateException("This coroutine had already completed".toString());
            }
            this.b = 2;
            n.b(obj);
            return obj;
        }
    }

    public static final class b extends yd.c {
        private int d;
        final /* synthetic */ p e;
        final /* synthetic */ Object f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(wd.d dVar, g gVar, p pVar, Object obj) {
            super(dVar, gVar);
            this.e = pVar;
            this.f = obj;
            k.d(dVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // yd.a
        protected Object h(Object obj) {
            int i = this.d;
            if (i == 0) {
                this.d = 1;
                n.b(obj);
                k.d(this.e, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>");
                return ((p) a0.d(this.e, 2)).invoke(this.f, this);
            }
            if (i != 1) {
                throw new IllegalStateException("This coroutine had already completed".toString());
            }
            this.d = 2;
            n.b(obj);
            return obj;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <R, T> wd.d<t> a(p<? super R, ? super wd.d<? super T>, ? extends Object> pVar, R r, wd.d<? super T> dVar) {
        k.f(pVar, "<this>");
        k.f(dVar, "completion");
        wd.d<?> dVarA = yd.g.a(dVar);
        if (pVar instanceof yd.a) {
            return ((yd.a) pVar).b(r, dVarA);
        }
        g context = dVarA.getContext();
        return context == h.a ? new a(dVarA, pVar, r) : new b(dVarA, context, pVar, r);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> wd.d<T> b(wd.d<? super T> dVar) {
        wd.d<T> dVar2;
        k.f(dVar, "<this>");
        yd.c cVar = dVar instanceof yd.c ? (yd.c) dVar : null;
        return (cVar == null || (dVar2 = (wd.d<T>) cVar.k()) == null) ? dVar : dVar2;
    }
}
