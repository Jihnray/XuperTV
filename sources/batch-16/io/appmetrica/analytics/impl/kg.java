package io.appmetrica.analytics.impl;

import android.os.Bundle;
import android.os.Handler;
import io.appmetrica.analytics.DeferredDeeplinkListener;
import io.appmetrica.analytics.DeferredDeeplinkParametersListener;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class kg implements gg {
    public final boolean a;
    public final C0234xi b;
    public final We c;
    public final M7 d;
    public final sg e;
    public final Handler f;

    public kg(C0234xi c0234xi, We we, Handler handler) {
        this(c0234xi, we, handler, we.s());
    }

    public final void a() {
        if (this.a) {
            return;
        }
        C0234xi c0234xi = this.b;
        ResultReceiverC0161ug resultReceiverC0161ug = new ResultReceiverC0161ug(this.f, this);
        c0234xi.getClass();
        Bundle bundle = new Bundle();
        bundle.putParcelable("io.appmetrica.analytics.impl.referrer.common.ReferrerResultReceiver", resultReceiverC0161ug);
        PublicLogger anonymousInstance = PublicLogger.getAnonymousInstance();
        Set set = AbstractC0226x9.a;
        cb cbVar = cb.EVENT_TYPE_UNDEFINED;
        N3 n3 = new N3("", "", 4098, 0, anonymousInstance);
        ((Q5) n3).m = bundle;
        G4 g4 = c0234xi.a;
        c0234xi.a(C0234xi.a(n3, g4), g4, 1, (Map) null);
    }

    public kg(C0234xi c0234xi, We we, Handler handler, boolean z) {
        this(c0234xi, we, handler, z, new M7(z), new sg());
    }

    public kg(C0234xi c0234xi, We we, Handler handler, boolean z, M7 m7, sg sgVar) {
        this.b = c0234xi;
        this.c = we;
        this.a = z;
        this.d = m7;
        this.e = sgVar;
        this.f = handler;
    }

    @Override // io.appmetrica.analytics.impl.gg
    public final void a(C0031og c0031og) {
        String str = c0031og == null ? null : c0031og.a;
        if (!this.a) {
            synchronized (this) {
                M7 m7 = this.d;
                this.e.getClass();
                m7.d = sg.a(str);
                m7.a();
            }
        }
    }

    public final synchronized void a(DeferredDeeplinkParametersListener deferredDeeplinkParametersListener) {
        try {
            M7 m7 = this.d;
            m7.c = deferredDeeplinkParametersListener;
            if (m7.a) {
                m7.a(1);
            } else {
                m7.a();
            }
            this.c.u();
        } catch (Throwable th) {
            this.c.u();
            throw th;
        }
    }

    public final synchronized void a(DeferredDeeplinkListener deferredDeeplinkListener) {
        try {
            M7 m7 = this.d;
            m7.b = deferredDeeplinkListener;
            if (m7.a) {
                m7.a(1);
            } else {
                m7.a();
            }
            this.c.u();
        } catch (Throwable th) {
            this.c.u();
            throw th;
        }
    }
}
