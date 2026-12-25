package e9;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import h9.a;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class g<P extends h9.a> extends f<P> {
    private boolean B0;
    private boolean C0;
    public Map<Integer, View> D0 = new LinkedHashMap();

    public void I9() {
    }

    public void L9() {
    }

    @Override // e9.f, g9.d, e9.c
    public void k9() {
        this.D0.clear();
    }

    @Override // e9.c
    protected void o9() {
    }

    @Override // e9.c
    protected void p9() {
    }

    @Override // e9.c
    protected void q9() {
    }

    private final void K9() {
        if (this.B0) {
            I9();
        } else {
            o9();
            this.B0 = true;
        }
    }

    public final boolean H9() {
        return this.B0 && this.C0;
    }

    @Override // g9.d, e9.c, kc.b
    public void i8(View view, Bundle bundle) {
        k.f(view, "view");
        super.i8(view, bundle);
        l9();
        m9();
    }

    private final void J9() {
        L9();
    }

    @Override // e9.f, g9.d, e9.c, kc.b
    public void Q7() {
        ViewParent parent;
        super.Q7();
        View viewX9 = x9();
        if (viewX9 != null) {
            parent = viewX9.getParent();
        } else {
            parent = null;
        }
        ViewGroup viewGroup = (ViewGroup) parent;
        if (viewGroup != null) {
            viewGroup.removeView(x9());
        }
        D9(null);
        s9(false);
        r9(true);
        this.B0 = false;
        this.C0 = false;
        k9();
    }

    @Override // kc.b
    public void Z7() {
        super.Z7();
        this.C0 = false;
        J9();
    }

    @Override // kc.b
    public void e8() {
        super.e8();
        this.C0 = true;
        K9();
    }
}
