package e9;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.k;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class h extends kc.b {
    private boolean p0;
    private View q0;
    public Map<Integer, View> s0 = new LinkedHashMap();
    private boolean r0 = true;

    public void k9() {
        this.s0.clear();
    }

    public abstract void l9();

    public abstract void m9();

    public abstract int n9();

    public abstract void o9();

    public void p9() {
    }

    public void q9() {
    }

    public void s9() {
    }

    public View N7(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        k.f(layoutInflater, "inflater");
        if (this.q0 == null) {
            this.q0 = layoutInflater.inflate(n9(), viewGroup, false);
            t tVar = t.a;
        }
        return this.q0;
    }

    @Override // kc.b
    public void i8(View view, Bundle bundle) {
        k.f(view, "view");
        super.i8(view, bundle);
        m9();
        l9();
    }

    protected final void r9(boolean z) {
        this.r0 = z;
    }

    @Override // kc.b
    public void Q7() {
        super.Q7();
        if (this.r0) {
            this.q0 = null;
        }
        s9();
        this.p0 = false;
        k9();
    }

    @Override // kc.b
    public void Z7() {
        super.Z7();
        p9();
    }

    @Override // kc.b
    public void e8() {
        super.e8();
        if (!this.p0) {
            this.p0 = true;
            o9();
        } else {
            q9();
        }
    }
}
