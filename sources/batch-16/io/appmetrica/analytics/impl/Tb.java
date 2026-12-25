package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.control.Toggle;
import io.appmetrica.analytics.coreapi.internal.control.ToggleObserver;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.locationapi.internal.LocationControllerObserver;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Tb implements Qb, ToggleObserver {
    public final ArrayList a = new ArrayList();
    public final IHandlerExecutor b = C0026oa.k().w().b();
    public Ln c;
    public boolean d;

    public final void a(Toggle toggle) {
        Ln ln = new Ln(toggle);
        this.c = ln;
        ln.c.registerObserver(this, true);
    }

    public final void b(Object obj) {
        Ln ln = this.c;
        if (ln == null) {
            kotlin.jvm.internal.k.u("togglesHolder");
            ln = null;
        }
        ln.b.b(obj);
    }

    public final void onStateChanged(final boolean z) {
        this.b.execute(new Runnable() { // from class: io.appmetrica.analytics.impl.tp
            @Override // java.lang.Runnable
            public final void run() {
                Tb.a(this.a, z);
            }
        });
    }

    public final void a(final LocationControllerObserver locationControllerObserver, final boolean z) {
        this.b.execute(new Runnable() { // from class: io.appmetrica.analytics.impl.up
            @Override // java.lang.Runnable
            public final void run() {
                Tb.a(this.a, locationControllerObserver, z);
            }
        });
    }

    public static final void a(Tb tb, LocationControllerObserver locationControllerObserver, boolean z) {
        tb.a.add(locationControllerObserver);
        if (z) {
            if (tb.d) {
                locationControllerObserver.startLocationTracking();
            } else {
                locationControllerObserver.stopLocationTracking();
            }
        }
    }

    public static final void a(Tb tb, boolean z) {
        if (tb.d != z) {
            tb.d = z;
            ee.l lVar = z ? Rb.a : Sb.a;
            Iterator it = tb.a.iterator();
            while (it.hasNext()) {
                lVar.invoke((LocationControllerObserver) it.next());
            }
        }
    }

    public final void a(Object obj) {
        Ln ln = this.c;
        if (ln == null) {
            kotlin.jvm.internal.k.u("togglesHolder");
            ln = null;
        }
        ln.b.a(obj);
    }

    public final void a(boolean z) {
        Ln ln = this.c;
        if (ln == null) {
            kotlin.jvm.internal.k.u("togglesHolder");
            ln = null;
        }
        ln.a.a(z);
    }
}
