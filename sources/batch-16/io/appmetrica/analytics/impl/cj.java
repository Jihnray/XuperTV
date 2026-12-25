package io.appmetrica.analytics.impl;

import android.app.Activity;
import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.model.ScreenInfo;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class cj implements l {
    public We a;
    public ScreenInfo b;
    public boolean c;
    public boolean d;
    public final bj e = new bj();
    public WeakReference f = new WeakReference(null);

    public final synchronized void a(Activity activity) {
        this.f = new WeakReference(activity);
        if (!this.d) {
            this.b = a((Context) activity).p();
            this.c = a((Context) activity).t();
            this.d = true;
        }
        if (this.b == null) {
            c(activity);
        }
    }

    public final synchronized ScreenInfo b(Context context) {
        if (!this.d) {
            this.b = a(context).p();
            this.c = a(context).t();
            this.d = true;
        }
        c((Context) this.f.get());
        if (this.b == null) {
            if (!AndroidUtils.isApiAchieved(30)) {
                c(context);
            } else if (!this.c) {
                c(context);
                this.c = true;
                a(context).v();
            }
        }
        return this.b;
    }

    public final void c(Context context) {
        if (context != null) {
            this.e.getClass();
            ScreenInfo screenInfoA = bj.a(context);
            if (screenInfoA == null || kotlin.jvm.internal.k.a(screenInfoA, this.b)) {
                return;
            }
            this.b = screenInfoA;
            a(context).a(this.b);
        }
    }

    public final We a(Context context) {
        if (this.a == null) {
            this.a = new We(c4.l().c(context).a(context));
        }
        We we = this.a;
        kotlin.jvm.internal.k.c(we);
        return we;
    }

    public final void a(We we) {
        this.a = we;
    }
}
