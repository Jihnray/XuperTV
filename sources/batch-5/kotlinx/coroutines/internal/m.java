package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class m<E> {
    private static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(m.class, Object.class, "_cur");
    private volatile /* synthetic */ Object _cur;

    public final boolean a(E e) {
        while (true) {
            n nVar = (n) this._cur;
            int iA = nVar.a(e);
            if (iA == 0) {
                return true;
            }
            if (iA == 1) {
                androidx.concurrent.futures.b.a(a, this, nVar, nVar.i());
            } else if (iA == 2) {
                return false;
            }
        }
    }

    public final void b() {
        while (true) {
            n nVar = (n) this._cur;
            if (nVar.d()) {
                return;
            } else {
                androidx.concurrent.futures.b.a(a, this, nVar, nVar.i());
            }
        }
    }

    public final int c() {
        return ((n) this._cur).f();
    }

    public final E d() {
        while (true) {
            n nVar = (n) this._cur;
            E e = (E) nVar.j();
            if (e != n.f217h) {
                return e;
            }
            androidx.concurrent.futures.b.a(a, this, nVar, nVar.i());
        }
    }

    public m(boolean z) {
        this._cur = new n(8, z);
    }
}
