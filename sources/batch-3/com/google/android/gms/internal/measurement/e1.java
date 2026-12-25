package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e1 {
    final v3 a;
    w4 b;
    final c c;
    private final bf d;

    public final c a() {
        return this.c;
    }

    public e1() {
        v3 v3Var = new v3();
        this.a = v3Var;
        this.b = v3Var.b.a();
        this.c = new c();
        this.d = new bf();
        v3Var.d.a("internal.registerCallback", new Callable() { // from class: com.google.android.gms.internal.measurement.a
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.b();
            }
        });
        v3Var.d.a("internal.eventLogger", new Callable() { // from class: com.google.android.gms.internal.measurement.b0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return new b9(this.a.c);
            }
        });
    }

    final /* synthetic */ j b() {
        return new xe(this.d);
    }

    public final void c(p5 p5Var) throws a2 {
        j jVar;
        try {
            this.b = this.a.b.a();
            if (this.a.a(this.b, (u5[]) p5Var.A().toArray(new u5[0])) instanceof h) {
                throw new IllegalStateException("Program loading failed");
            }
            for (n5 n5Var : p5Var.y().B()) {
                List listA = n5Var.A();
                String strZ = n5Var.z();
                Iterator it = listA.iterator();
                while (it.hasNext()) {
                    q qVarA = this.a.a(this.b, (u5) it.next());
                    if (!(qVarA instanceof n)) {
                        throw new IllegalArgumentException("Invalid rule definition");
                    }
                    w4 w4Var = this.b;
                    if (w4Var.h(strZ)) {
                        q qVarD = w4Var.d(strZ);
                        if (!(qVarD instanceof j)) {
                            throw new IllegalStateException("Invalid function name: ".concat(String.valueOf(strZ)));
                        }
                        jVar = (j) qVarD;
                    } else {
                        jVar = null;
                    }
                    if (jVar == null) {
                        throw new IllegalStateException("Rule function is undefined: ".concat(String.valueOf(strZ)));
                    }
                    jVar.b(this.b, Collections.singletonList(qVarA));
                }
            }
        } catch (Throwable th) {
            throw new a2(th);
        }
    }

    public final void d(String str, Callable callable) {
        this.a.d.a(str, callable);
    }

    public final boolean e(b bVar) throws a2 {
        try {
            this.c.d(bVar);
            this.a.c.g("runtime.counter", new i(Double.valueOf(0.0d)));
            this.d.b(this.b.a(), this.c);
            return g() || f();
        } catch (Throwable th) {
            throw new a2(th);
        }
    }

    public final boolean f() {
        return !this.c.c().isEmpty();
    }

    public final boolean g() {
        c cVar = this.c;
        return !cVar.b().equals(cVar.a());
    }
}
