package e9;

import android.os.Bundle;
import android.view.View;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class c extends kc.b {
    private boolean p0;
    public Map<Integer, View> r0 = new LinkedHashMap();
    private boolean q0 = true;

    public void k9() {
        this.r0.clear();
    }

    public abstract void l9();

    public abstract void m9();

    protected abstract void o9();

    protected void p9() {
    }

    @Override // kc.b
    public void i8(View view, Bundle bundle) {
        k.f(view, "view");
        super.i8(view, bundle);
        this.p0 = true;
        q9();
    }

    protected final boolean n9() {
        return this.p0;
    }

    protected void q9() {
        if (this.p0 && k7()) {
            if (!this.q0) {
                o9();
                return;
            }
            l9();
            m9();
            this.q0 = false;
        }
    }

    protected final void r9(boolean z) {
        this.q0 = z;
    }

    protected final void s9(boolean z) {
        this.p0 = z;
    }

    @Override // kc.b
    public void Q7() {
        super.Q7();
        this.p0 = false;
        k9();
    }

    public void e9(boolean z) {
        super.e9(z);
        if (k7()) {
            q9();
        } else {
            p9();
        }
    }
}
