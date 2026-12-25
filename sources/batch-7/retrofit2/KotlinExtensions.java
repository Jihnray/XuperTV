package retrofit2;

import java.lang.reflect.Method;
import ne.o0;
import td.m;
import td.n;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class KotlinExtensions {
    public static final <T> Object a(Call<T> call, wd.d<? super T> dVar) {
        final ne.k kVar = new ne.k(xd.b.b(dVar), 1);
        kVar.i(new KotlinExtensions$await$$inlined$suspendCancellableCoroutine$lambda$1(call));
        call.w(new Callback<T>() { // from class: retrofit2.KotlinExtensions$await$2$2
            public void a(Call<T> call2, Throwable th) {
                kotlin.jvm.internal.k.g(call2, "call");
                kotlin.jvm.internal.k.g(th, "t");
                ne.j jVar = kVar;
                m.a aVar = m.a;
                jVar.f(m.a(n.a(th)));
            }

            public void b(Call<T> call2, Response<T> response) {
                kotlin.jvm.internal.k.g(call2, "call");
                kotlin.jvm.internal.k.g(response, "response");
                if (!response.d()) {
                    ne.j jVar = kVar;
                    HttpException httpException = new HttpException(response);
                    m.a aVar = m.a;
                    jVar.f(m.a(n.a(httpException)));
                    return;
                }
                T tA = response.a();
                if (tA != null) {
                    kVar.f(m.a(tA));
                    return;
                }
                Object objTag = call2.request().tag(Invocation.class);
                if (objTag == null) {
                    kotlin.jvm.internal.k.o();
                }
                kotlin.jvm.internal.k.b(objTag, "call.request().tag(Invocation::class.java)!!");
                Method methodA = ((Invocation) objTag).a();
                StringBuilder sb = new StringBuilder();
                sb.append("Response from ");
                kotlin.jvm.internal.k.b(methodA, "method");
                Class<?> declaringClass = methodA.getDeclaringClass();
                kotlin.jvm.internal.k.b(declaringClass, "method.declaringClass");
                sb.append(declaringClass.getName());
                sb.append('.');
                sb.append(methodA.getName());
                sb.append(" was null but response body type was declared as non-null");
                td.e eVar = new td.e(sb.toString());
                ne.j jVar2 = kVar;
                m.a aVar2 = m.a;
                jVar2.f(m.a(n.a(eVar)));
            }
        });
        Object objT = kVar.t();
        if (objT == xd.b.c()) {
            yd.g.c(dVar);
        }
        return objT;
    }

    public static final <T> Object b(Call<T> call, wd.d<? super T> dVar) {
        final ne.k kVar = new ne.k(xd.b.b(dVar), 1);
        kVar.i(new KotlinExtensions$await$$inlined$suspendCancellableCoroutine$lambda$2(call));
        call.w(new Callback<T>() { // from class: retrofit2.KotlinExtensions$await$4$2
            public void a(Call<T> call2, Throwable th) {
                kotlin.jvm.internal.k.g(call2, "call");
                kotlin.jvm.internal.k.g(th, "t");
                ne.j jVar = kVar;
                m.a aVar = m.a;
                jVar.f(m.a(n.a(th)));
            }

            public void b(Call<T> call2, Response<T> response) {
                kotlin.jvm.internal.k.g(call2, "call");
                kotlin.jvm.internal.k.g(response, "response");
                if (response.d()) {
                    kVar.f(m.a(response.a()));
                    return;
                }
                ne.j jVar = kVar;
                HttpException httpException = new HttpException(response);
                m.a aVar = m.a;
                jVar.f(m.a(n.a(httpException)));
            }
        });
        Object objT = kVar.t();
        if (objT == xd.b.c()) {
            yd.g.c(dVar);
        }
        return objT;
    }

    public static final <T> Object c(Call<T> call, wd.d<? super Response<T>> dVar) {
        final ne.k kVar = new ne.k(xd.b.b(dVar), 1);
        kVar.i(new KotlinExtensions$awaitResponse$$inlined$suspendCancellableCoroutine$lambda$1(call));
        call.w(new Callback<T>() { // from class: retrofit2.KotlinExtensions$awaitResponse$2$2
            public void a(Call<T> call2, Throwable th) {
                kotlin.jvm.internal.k.g(call2, "call");
                kotlin.jvm.internal.k.g(th, "t");
                ne.j jVar = kVar;
                m.a aVar = m.a;
                jVar.f(m.a(n.a(th)));
            }

            public void b(Call<T> call2, Response<T> response) {
                kotlin.jvm.internal.k.g(call2, "call");
                kotlin.jvm.internal.k.g(response, "response");
                kVar.f(m.a(response));
            }
        });
        Object objT = kVar.t();
        if (objT == xd.b.c()) {
            yd.g.c(dVar);
        }
        return objT;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public static final Object d(final Exception exc, wd.d<?> dVar) throws Throwable {
        final KotlinExtensions$suspendAndThrow$1 kotlinExtensions$suspendAndThrow$1;
        if (dVar instanceof KotlinExtensions$suspendAndThrow$1) {
            kotlinExtensions$suspendAndThrow$1 = (KotlinExtensions$suspendAndThrow$1) dVar;
            int i = kotlinExtensions$suspendAndThrow$1.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                kotlinExtensions$suspendAndThrow$1.e = i - Integer.MIN_VALUE;
            } else {
                kotlinExtensions$suspendAndThrow$1 = new KotlinExtensions$suspendAndThrow$1(dVar);
            }
        } else {
            kotlinExtensions$suspendAndThrow$1 = new KotlinExtensions$suspendAndThrow$1(dVar);
        }
        Object obj = kotlinExtensions$suspendAndThrow$1.d;
        Object objC = xd.b.c();
        int i2 = kotlinExtensions$suspendAndThrow$1.e;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            if (obj instanceof m.b) {
                throw ((m.b) obj).a;
            }
        } else {
            if (obj instanceof m.b) {
                throw ((m.b) obj).a;
            }
            kotlinExtensions$suspendAndThrow$1.f = exc;
            kotlinExtensions$suspendAndThrow$1.e = 1;
            o0.a().h0(kotlinExtensions$suspendAndThrow$1.getContext(), new Runnable() { // from class: retrofit2.KotlinExtensions$suspendAndThrow$$inlined$suspendCoroutineUninterceptedOrReturn$lambda$1
                @Override // java.lang.Runnable
                public final void run() {
                    wd.d dVarB = xd.b.b(kotlinExtensions$suspendAndThrow$1);
                    Exception exc2 = exc;
                    m.a aVar = m.a;
                    dVarB.f(m.a(n.a(exc2)));
                }
            });
            Object objC2 = xd.b.c();
            if (objC2 == xd.b.c()) {
                yd.g.c(kotlinExtensions$suspendAndThrow$1);
            }
            if (objC2 == objC) {
                return objC;
            }
        }
        return t.a;
    }
}
