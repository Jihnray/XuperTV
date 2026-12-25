package g9;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.e;
import h9.a;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class d<P extends h9.a> extends e9.c {
    public Activity u0;
    public P v0;
    private View w0;
    public Map<Integer, View> x0 = new LinkedHashMap();
    private final String s0 = getClass().getSimpleName();
    private final ca.b t0 = new ca.b();

    @Override // e9.c, kc.b
    public /* synthetic */ void Q7() {
        super.Q7();
        k9();
    }

    @Override // e9.c
    public void k9() {
        this.x0.clear();
    }

    public abstract boolean v9();

    public abstract P w9();

    public abstract int y9();

    public final void B9(Activity activity) {
        k.f(activity, "<set-?>");
        this.u0 = activity;
    }

    public final void C9(P p) {
        k.f(p, "<set-?>");
        this.v0 = p;
    }

    protected final void D9(View view) {
        this.w0 = view;
    }

    public void G7(Context context) {
        k.f(context, "context");
        super.G7(context);
        e eVarZ6 = z6();
        k.c(eVarZ6);
        B9(eVarZ6);
    }

    public View N7(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        k.f(layoutInflater, "inflater");
        if (this.w0 == null) {
            this.w0 = layoutInflater.inflate(y9(), viewGroup, false);
        }
        return this.w0;
    }

    @Override // e9.c, kc.b
    public void i8(View view, Bundle bundle) {
        k.f(view, "view");
        super.i8(view, bundle);
        A9();
    }

    @Override // e9.c
    public void m9() {
        if (this.v0 == null) {
            C9(w9());
        }
        u9().q0();
    }

    protected final ca.b t9() {
        return this.t0;
    }

    public final P u9() {
        P p = this.v0;
        if (p != null) {
            return p;
        }
        k.u("mPresenter");
        return null;
    }

    protected final View x9() {
        return this.w0;
    }

    public final boolean z9() {
        return this.v0 != null;
    }

    private final void A9() {
        if (v9() && !re.c.d().k(this)) {
            re.c.d().r(this);
        }
    }

    @Override // kc.b
    public void J7(Bundle bundle) {
        super.J7(bundle);
    }

    @Override // kc.b
    public void O7() {
        if (v9() && re.c.d().k(this)) {
            re.c.d().v(this);
        }
        if (this.v0 != null) {
            u9().h2();
        }
        super.O7();
    }
}
