package i0;

import android.os.Bundle;
import androidx.savedstate.Recreator;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b {
    public static final a d = new a(null);
    private final c a;
    private final androidx.savedstate.a b;
    private boolean c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final b a(c owner) {
            k.f(owner, "owner");
            return new b(owner, null);
        }
    }

    public /* synthetic */ b(c cVar, g gVar) {
        this(cVar);
    }

    public static final b a(c cVar) {
        return d.a(cVar);
    }

    private b(c cVar) {
        this.a = cVar;
        this.b = new androidx.savedstate.a();
    }

    public final androidx.savedstate.a b() {
        return this.b;
    }

    public final void c() {
        androidx.lifecycle.d dVarQ0 = this.a.q0();
        if (!(dVarQ0.b() == androidx.lifecycle.d.b.b)) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage".toString());
        }
        dVarQ0.a(new Recreator(this.a));
        this.b.d(dVarQ0);
        this.c = true;
    }

    public final void d(Bundle bundle) {
        if (!this.c) {
            c();
        }
        androidx.lifecycle.d dVarQ0 = this.a.q0();
        if (!dVarQ0.b().e(androidx.lifecycle.d.b.d)) {
            this.b.e(bundle);
            return;
        }
        throw new IllegalStateException(("performRestore cannot be called when owner is " + dVarQ0.b()).toString());
    }

    public final void e(Bundle outBundle) {
        k.f(outBundle, "outBundle");
        this.b.f(outBundle);
    }
}
