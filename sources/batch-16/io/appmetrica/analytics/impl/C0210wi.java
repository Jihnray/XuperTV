package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.wi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0210wi extends mn {
    public final RunnableC0186vi d;
    public final ICommonExecutor e;

    @Override // io.appmetrica.analytics.impl.mn
    public final void a() {
        this.e.remove(this.d);
    }

    @Override // io.appmetrica.analytics.impl.mn
    public final void f() {
        this.b.a();
        lh lhVar = (lh) ((Y4) this.a).k.a();
        if (lhVar.k.a(lhVar.j)) {
            String str = lhVar.m;
            if (TextUtils.isEmpty(str) || "-1".equals(str)) {
                return;
            }
            try {
                a(Wd.a((Y4) this.a));
            } catch (Throwable unused) {
            }
        }
    }

    @Override // io.appmetrica.analytics.impl.mn
    public final void g() {
        this.e.executeDelayed(this.d, TimeUnit.SECONDS.toMillis(1L));
    }

    public final void h() {
        if (this.c.get()) {
            return;
        }
        this.e.remove(this.d);
        if (((lh) ((Y4) this.a).k.a()).g > 0) {
            this.e.executeDelayed(this.d, TimeUnit.SECONDS.toMillis(((lh) ((Y4) this.a).k.a()).g));
        }
    }

    public C0210wi(Y4 y4, Ll ll, ICommonExecutor iCommonExecutor) {
        super(y4, ll);
        this.d = new RunnableC0186vi(this);
        this.e = iCommonExecutor;
    }
}
