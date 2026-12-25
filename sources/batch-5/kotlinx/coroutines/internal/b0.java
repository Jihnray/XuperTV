package kotlinx.coroutines.internal;

import java.lang.Comparable;
import java.util.Arrays;
import kotlinx.coroutines.internal.c0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class b0<T extends c0 & Comparable<? super T>> {
    private volatile /* synthetic */ int _size = 0;
    private T[] a;

    public final T e() {
        T t;
        synchronized (this) {
            t = (T) b();
        }
        return t;
    }

    public final boolean g(T t) {
        boolean z;
        synchronized (this) {
            if (t.f() == null) {
                z = false;
            } else {
                h(t.h());
                z = true;
            }
        }
        return z;
    }

    public final T i() {
        T t;
        synchronized (this) {
            t = c() > 0 ? (T) h(0) : null;
        }
        return t;
    }

    private final T[] f() {
        T[] tArr = this.a;
        if (tArr == null) {
            T[] tArr2 = (T[]) new c0[4];
            this.a = tArr2;
            return tArr2;
        }
        if (c() < tArr.length) {
            return tArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(tArr, c() * 2);
        kotlin.jvm.internal.k.e(objArrCopyOf, "copyOf(this, newSize)");
        T[] tArr3 = (T[]) ((c0[]) objArrCopyOf);
        this.a = tArr3;
        return tArr3;
    }

    private final void j(int i8) {
        this._size = i8;
    }

    private final void k(int i8) {
        while (true) {
            int i9 = (i8 * 2) + 1;
            if (i9 >= c()) {
                return;
            }
            T[] tArr = this.a;
            kotlin.jvm.internal.k.c(tArr);
            int i10 = i9 + 1;
            if (i10 < c()) {
                T t = tArr[i10];
                kotlin.jvm.internal.k.c(t);
                T t2 = tArr[i9];
                kotlin.jvm.internal.k.c(t2);
                if (((Comparable) t).compareTo(t2) < 0) {
                    i9 = i10;
                }
            }
            T t3 = tArr[i8];
            kotlin.jvm.internal.k.c(t3);
            T t4 = tArr[i9];
            kotlin.jvm.internal.k.c(t4);
            if (((Comparable) t3).compareTo(t4) <= 0) {
                return;
            }
            m(i8, i9);
            i8 = i9;
        }
    }

    private final void l(int i8) {
        while (i8 > 0) {
            T[] tArr = this.a;
            kotlin.jvm.internal.k.c(tArr);
            int i9 = (i8 - 1) / 2;
            T t = tArr[i9];
            kotlin.jvm.internal.k.c(t);
            T t2 = tArr[i8];
            kotlin.jvm.internal.k.c(t2);
            if (((Comparable) t).compareTo(t2) <= 0) {
                return;
            }
            m(i8, i9);
            i8 = i9;
        }
    }

    private final void m(int i8, int i9) {
        T[] tArr = this.a;
        kotlin.jvm.internal.k.c(tArr);
        T t = tArr[i9];
        kotlin.jvm.internal.k.c(t);
        T t2 = tArr[i8];
        kotlin.jvm.internal.k.c(t2);
        tArr[i8] = t;
        tArr[i9] = t2;
        t.g(i8);
        t2.g(i9);
    }

    public final T b() {
        T[] tArr = this.a;
        if (tArr != null) {
            return tArr[0];
        }
        return null;
    }

    public final int c() {
        return this._size;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x003a */
    public final T h(int i8) {
        T[] tArr = this.a;
        kotlin.jvm.internal.k.c(tArr);
        j(c() - 1);
        if (i8 < c()) {
            m(i8, c());
            int i9 = (i8 - 1) / 2;
            if (i8 > 0) {
                T t = tArr[i8];
                kotlin.jvm.internal.k.c(t);
                T t2 = tArr[i9];
                kotlin.jvm.internal.k.c(t2);
                if (((Comparable) t).compareTo(t2) < 0) {
                    m(i8, i9);
                    l(i9);
                } else {
                    k(i8);
                }
            } else {
                k(i8);
            }
        }
        T t3 = tArr[c()];
        kotlin.jvm.internal.k.c(t3);
        t3.a(null);
        t3.g(-1);
        tArr[c()] = null;
        return t3;
    }

    public final void a(T t) {
        t.a(this);
        c0[] c0VarArrF = f();
        int iC = c();
        j(iC + 1);
        c0VarArrF[iC] = t;
        t.g(iC);
        l(iC);
    }

    public final boolean d() {
        if (c() == 0) {
            return true;
        }
        return false;
    }
}
