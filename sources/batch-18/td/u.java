package td;

import java.io.Serializable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class u<T> implements f<T>, Serializable {
    private ee.a<? extends T> a;
    private Object b;

    public u(ee.a<? extends T> aVar) {
        kotlin.jvm.internal.k.f(aVar, "initializer");
        this.a = aVar;
        this.b = r.a;
    }

    public boolean a() {
        return this.b != r.a;
    }

    @Override // td.f
    public T getValue() {
        if (this.b == r.a) {
            ee.a<? extends T> aVar = this.a;
            kotlin.jvm.internal.k.c(aVar);
            this.b = aVar.invoke();
            this.a = null;
        }
        return (T) this.b;
    }

    public String toString() {
        if (a()) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }
}
