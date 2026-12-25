package td;

import java.io.Serializable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class p<T> implements f<T>, Serializable {
    private ee.a<? extends T> a;
    private volatile Object b;
    private final Object c;

    public p(ee.a<? extends T> aVar, Object obj) {
        kotlin.jvm.internal.k.f(aVar, "initializer");
        this.a = aVar;
        this.b = r.a;
        this.c = obj == null ? this : obj;
    }

    public boolean a() {
        return this.b != r.a;
    }

    @Override // td.f
    public T getValue() {
        T t;
        T t2 = (T) this.b;
        r rVar = r.a;
        if (t2 != rVar) {
            return t2;
        }
        synchronized (this.c) {
            t = (T) this.b;
            if (t == rVar) {
                ee.a<? extends T> aVar = this.a;
                kotlin.jvm.internal.k.c(aVar);
                t = (T) aVar.invoke();
                this.b = t;
                this.a = null;
            }
        }
        return t;
    }

    public String toString() {
        if (a()) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }

    public /* synthetic */ p(ee.a aVar, Object obj, int i, kotlin.jvm.internal.g gVar) {
        this(aVar, (i & 2) != 0 ? null : obj);
    }
}
