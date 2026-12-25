package io.appmetrica.analytics.impl;

import android.content.Context;
import java.util.Iterator;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.w1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class RunnableC0194w1 implements Runnable {
    public final /* synthetic */ Context a;

    public RunnableC0194w1(Context context) {
        this.a = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Rj rj = AbstractC0056pj.a;
        Context context = this.a;
        synchronized (rj) {
            if (rj.b == null) {
                rj.b = AbstractC0033oi.a.a(context, "20799a27-fa80-4b36-b2db-0f8141f24180");
                Iterator it = rj.a.iterator();
                while (it.hasNext()) {
                    ((Ra) it.next()).a(rj.b);
                }
                rj.a.clear();
            }
        }
    }
}
