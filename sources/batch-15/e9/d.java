package e9;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import h9.a;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.k;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class d<P extends h9.a> extends h implements f9.b {
    private ee.a<t> u0;
    private ee.a<t> v0;
    private P w0;
    public Map<Integer, View> x0 = new LinkedHashMap();
    private final ca.b t0 = new ca.b();

    @Override // f9.b
    public boolean T2() {
        return false;
    }

    @Override // f9.b
    public boolean U4() {
        return false;
    }

    @Override // e9.h
    public void k9() {
        this.x0.clear();
    }

    @Override // f9.b
    public Fragment t2() {
        return this;
    }

    public abstract boolean w9();

    public abstract P x9();

    private final void y9() {
        if (this.w0 == null) {
            P p = (P) x9();
            this.w0 = p;
            k.c(p);
            p.q0();
            t tVar = t.a;
        }
    }

    @Override // f9.b
    public void c5(ee.a<t> aVar) {
        k.f(aVar, "listener");
        this.u0 = aVar;
    }

    @Override // f9.b
    public void h6(ee.a<t> aVar) {
        k.f(aVar, "listener");
        this.v0 = aVar;
    }

    @Override // e9.h, kc.b
    public void i8(View view, Bundle bundle) {
        k.f(view, "view");
        super.i8(view, bundle);
        z9();
        y9();
    }

    protected final ee.a<t> t9() {
        return this.u0;
    }

    protected final ee.a<t> u9() {
        return this.v0;
    }

    protected final P v9() {
        return this.w0;
    }

    private final void z9() {
        if (w9() && !re.c.d().k(this)) {
            re.c.d().r(this);
        }
    }

    @Override // e9.h, kc.b
    public void Q7() {
        super.Q7();
        if (w9() && re.c.d().k(this)) {
            re.c.d().v(this);
        }
        P p = this.w0;
        if (p != null) {
            p.h2();
        }
        this.w0 = null;
        k9();
    }

    @Override // f9.b
    public boolean X4() {
        return f9.b.a.a(this);
    }
}
