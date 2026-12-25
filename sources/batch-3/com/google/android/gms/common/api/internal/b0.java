package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class b0 extends LifecycleCallback implements DialogInterface.OnCancelListener {
    protected volatile boolean b;
    protected final AtomicReference c;
    private final Handler d;
    protected final x3.i e;

    private static final int p(y yVar) {
        if (yVar == null) {
            return -1;
        }
        return yVar.a();
    }

    protected abstract void m(x3.b bVar, int i);

    protected abstract void n();

    /* JADX INFO: Access modifiers changed from: private */
    public final void l(x3.b bVar, int i) {
        this.c.set(null);
        m(bVar, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o() {
        this.c.set(null);
        n();
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void e(int i, int i2, Intent intent) {
        y yVar = (y) this.c.get();
        if (i != 1) {
            if (i == 2) {
                int iG = this.e.g(b());
                if (iG == 0) {
                    o();
                    return;
                } else {
                    if (yVar == null) {
                        return;
                    }
                    if (yVar.b().f() == 18 && iG == 18) {
                        return;
                    }
                }
            }
        } else if (i2 == -1) {
            o();
            return;
        } else if (i2 == 0) {
            if (yVar == null) {
                return;
            }
            l(new x3.b(intent != null ? intent.getIntExtra("<<ResolutionFailureErrorDetail>>", 13) : 13, null, yVar.b().toString()), p(yVar));
            return;
        }
        if (yVar != null) {
            l(yVar.b(), yVar.a());
        }
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        l(new x3.b(13, null), p((y) this.c.get()));
    }

    public final void s(x3.b bVar, int i) {
        y yVar = new y(bVar, i);
        AtomicReference atomicReference = this.c;
        while (!z3.c0.a(atomicReference, null, yVar)) {
            if (atomicReference.get() != null) {
                return;
            }
        }
        this.d.post(new a0(this, yVar));
    }

    b0(z3.e eVar, x3.i iVar) {
        super(eVar);
        this.c = new AtomicReference(null);
        this.d = new l4.k(Looper.getMainLooper());
        this.e = iVar;
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void f(Bundle bundle) {
        y yVar;
        super.f(bundle);
        if (bundle != null) {
            AtomicReference atomicReference = this.c;
            if (bundle.getBoolean("resolving_error", false)) {
                yVar = new y(new x3.b(bundle.getInt("failed_status"), (PendingIntent) bundle.getParcelable("failed_resolution")), bundle.getInt("failed_client_id", -1));
            } else {
                yVar = null;
            }
            atomicReference.set(yVar);
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void i(Bundle bundle) {
        super.i(bundle);
        y yVar = (y) this.c.get();
        if (yVar == null) {
            return;
        }
        bundle.putBoolean("resolving_error", true);
        bundle.putInt("failed_client_id", yVar.a());
        bundle.putInt("failed_status", yVar.b().f());
        bundle.putParcelable("failed_resolution", yVar.b().i());
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public void j() {
        super.j();
        this.b = true;
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public void k() {
        super.k();
        this.b = false;
    }
}
