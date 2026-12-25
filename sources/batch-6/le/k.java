package le;

import ee.l;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k<T, R> implements b<R> {
    private final b<T> a;
    private final l<T, R> b;

    public static final class a implements Iterator<R>, fe.a {
        private final Iterator<T> a;
        final /* synthetic */ k<T, R> b;

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        a(k<T, R> kVar) {
            this.b = kVar;
            this.a = ((k) kVar).a.iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a.hasNext();
        }

        @Override // java.util.Iterator
        public R next() {
            return (R) ((k) this.b).b.invoke(this.a.next());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public k(b<? extends T> bVar, l<? super T, ? extends R> lVar) {
        kotlin.jvm.internal.k.f(bVar, "sequence");
        kotlin.jvm.internal.k.f(lVar, "transformer");
        this.a = bVar;
        this.b = lVar;
    }

    public Iterator<R> iterator() {
        return new a(this);
    }
}
