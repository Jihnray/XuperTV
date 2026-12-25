package le;

import java.util.Iterator;
import java.util.NoSuchElementException;
import td.m;
import td.n;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class c<T> extends d<T> implements Iterator<T>, wd.d<t>, fe.a {
    private int a;
    private T b;
    private Iterator<? extends T> c;
    private wd.d<? super t> d;

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    private final Throwable e() {
        int i = this.a;
        if (i == 4) {
            return new NoSuchElementException();
        }
        if (i == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.a);
    }

    @Override // le.d
    public Object a(T t, wd.d<? super t> dVar) {
        this.b = t;
        this.a = 3;
        this.d = dVar;
        Object objC = xd.b.c();
        if (objC == xd.b.c()) {
            yd.g.c(dVar);
        }
        return objC == xd.b.c() ? objC : t.a;
    }

    public wd.g getContext() {
        return wd.h.a;
    }

    public final void h(wd.d<? super t> dVar) {
        this.d = dVar;
    }

    @Override // java.util.Iterator
    public boolean hasNext() throws Throwable {
        while (true) {
            int i = this.a;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2 || i == 3) {
                        return true;
                    }
                    if (i == 4) {
                        return false;
                    }
                    throw e();
                }
                Iterator<? extends T> it = this.c;
                kotlin.jvm.internal.k.c(it);
                if (it.hasNext()) {
                    this.a = 2;
                    return true;
                }
                this.c = null;
            }
            this.a = 5;
            wd.d<? super t> dVar = this.d;
            kotlin.jvm.internal.k.c(dVar);
            this.d = null;
            m.a aVar = m.a;
            dVar.f(m.a(t.a));
        }
    }

    @Override // java.util.Iterator
    public T next() throws Throwable {
        int i = this.a;
        if (i == 0 || i == 1) {
            return g();
        }
        if (i == 2) {
            this.a = 1;
            Iterator<? extends T> it = this.c;
            kotlin.jvm.internal.k.c(it);
            return it.next();
        }
        if (i != 3) {
            throw e();
        }
        this.a = 0;
        T t = this.b;
        this.b = null;
        return t;
    }

    private final T g() {
        if (hasNext()) {
            return next();
        }
        throw new NoSuchElementException();
    }

    @Override // le.d
    public Object c(Iterator<? extends T> it, wd.d<? super t> dVar) {
        if (!it.hasNext()) {
            return t.a;
        }
        this.c = it;
        this.a = 2;
        this.d = dVar;
        Object objC = xd.b.c();
        if (objC == xd.b.c()) {
            yd.g.c(dVar);
        }
        if (objC == xd.b.c()) {
            return objC;
        }
        return t.a;
    }

    public void f(Object obj) {
        n.b(obj);
        this.a = 4;
    }
}
