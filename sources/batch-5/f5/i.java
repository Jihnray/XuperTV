package f5;

import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;
import z3.c0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class i {
    private final d a;
    private final e5.h b;
    private final String c;
    private final a d = new a(false);
    private final a e = new a(true);
    private final AtomicMarkableReference<String> f = new AtomicMarkableReference<>(null, false);

    /* JADX INFO: Access modifiers changed from: private */
    class a {
        final AtomicMarkableReference<b> a;
        private final AtomicReference<Callable<Void>> b = new AtomicReference<>(null);
        private final boolean c;

        private void e() throws Throwable {
            Map<String, String> mapA;
            synchronized (this) {
                if (this.a.isMarked()) {
                    mapA = this.a.getReference().a();
                    AtomicMarkableReference<b> atomicMarkableReference = this.a;
                    atomicMarkableReference.set(atomicMarkableReference.getReference(), false);
                } else {
                    mapA = null;
                }
            }
            if (mapA != null) {
                i.this.a.l(i.this.c, mapA, this.c);
            }
        }

        public boolean f(String str, String str2) {
            synchronized (this) {
                if (!this.a.getReference().d(str, str2)) {
                    return false;
                }
                AtomicMarkableReference<b> atomicMarkableReference = this.a;
                atomicMarkableReference.set(atomicMarkableReference.getReference(), true);
                d();
                return true;
            }
        }

        public a(boolean z) {
            this.c = z;
            this.a = new AtomicMarkableReference<>(new b(64, z ? 8192 : 1024), false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Void c() throws Throwable {
            this.b.set(null);
            e();
            return null;
        }

        private void d() {
            Callable callable = new Callable() { // from class: f5.h
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.a.c();
                }
            };
            if (c0.a(this.b, null, callable)) {
                i.this.b.h(callable);
            }
        }

        public Map<String, String> b() {
            return this.a.getReference().a();
        }
    }

    public static i i(String str, j5.f fVar, e5.h hVar) {
        d dVar = new d(fVar);
        i iVar = new i(str, fVar, hVar);
        iVar.d.a.getReference().e(dVar.g(str, false));
        iVar.e.a.getReference().e(dVar.g(str, true));
        iVar.f.set(dVar.h(str), false);
        return iVar;
    }

    public static String j(String str, j5.f fVar) {
        return new d(fVar).h(str);
    }

    private void k() throws Throwable {
        boolean z;
        String strG;
        synchronized (this.f) {
            z = false;
            if (this.f.isMarked()) {
                strG = g();
                this.f.set(strG, false);
                z = true;
            } else {
                strG = null;
            }
        }
        if (z) {
            this.a.m(this.c, strG);
        }
    }

    public Map<String, String> e() {
        return this.d.b();
    }

    public Map<String, String> f() {
        return this.e.b();
    }

    public String g() {
        return this.f.getReference();
    }

    public boolean l(String str, String str2) {
        return this.d.f(str, str2);
    }

    public void m(String str) {
        String strC = b.c(str, 1024);
        synchronized (this.f) {
            if (e5.g.A(strC, this.f.getReference())) {
                return;
            }
            this.f.set(strC, true);
            this.b.h(new Callable() { // from class: f5.g
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.a.h();
                }
            });
        }
    }

    public i(String str, j5.f fVar, e5.h hVar) {
        this.c = str;
        this.a = new d(fVar);
        this.b = hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object h() throws Throwable {
        k();
        return null;
    }
}
