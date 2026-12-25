package td;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class o<T> implements f<T>, Serializable {
    public static final a d = new a(null);
    private static final AtomicReferenceFieldUpdater<o<?>, Object> e = AtomicReferenceFieldUpdater.newUpdater(o.class, Object.class, "b");
    private volatile ee.a<? extends T> a;
    private volatile Object b;
    private final Object c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public o(ee.a<? extends T> aVar) {
        kotlin.jvm.internal.k.f(aVar, "initializer");
        this.a = aVar;
        r rVar = r.a;
        this.b = rVar;
        this.c = rVar;
    }

    public boolean a() {
        return this.b != r.a;
    }

    @Override // td.f
    public T getValue() {
        T t = (T) this.b;
        r rVar = r.a;
        if (t != rVar) {
            return t;
        }
        ee.a<? extends T> aVar = this.a;
        if (aVar != null) {
            T t2 = (T) aVar.invoke();
            if (androidx.concurrent.futures.b.a(e, this, rVar, t2)) {
                this.a = null;
                return t2;
            }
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
