package io.appmetrica.analytics.impl;

import android.os.Bundle;
import io.appmetrica.analytics.coreutils.internal.services.FrameworkDetector;
import io.appmetrica.analytics.modulesapi.internal.client.adrevenue.AdRevenueConstants;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.uc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0157uc implements G8 {
    public final Rg a;
    public final Xe b;
    public final String c = "activation_unlock_event_sending";
    public final AtomicBoolean d;

    public final void a(String str) {
        try {
            Rj rj = AbstractC0056pj.a;
            String str2 = this.c;
            JSONObject jSONObjectPut = new JSONObject().put(AdRevenueConstants.SOURCE_KEY, str).put("framework", FrameworkDetector.framework());
            N9 n9I = C0026oa.I.i();
            Bundle applicationMetaData = n9I.d.getApplicationMetaData(n9I.a);
            JSONObject jSONObjectPut2 = jSONObjectPut.put("appmetrica_plugin_id", applicationMetaData != null ? applicationMetaData.getString("io.appmetrica.analytics.plugin_id") : null);
            C0011nk c0011nk = C0026oa.I.D;
            String string = jSONObjectPut2.put("activation_offset", TimeUnit.SECONDS.convert(c0011nk.a.currentTimeMillis() - c0011nk.b, TimeUnit.MILLISECONDS)).toString();
            rj.getClass();
            rj.a(new Pj(str2, string));
        } catch (Throwable unused) {
        }
    }

    public final boolean b() {
        String str;
        if (!this.d.get() && (str = ((lh) this.a.a()).m) != null && !kotlin.jvm.internal.k.a(str, "629a824d-c717-4ba5-bc0f-3f3968554d01") && this.d.compareAndSet(false, true)) {
            this.b.b(true);
            a("activation");
        }
        return this.d.get();
    }

    public C0157uc(Rg rg, C0044p4 c0044p4, Xe xe) {
        this.a = rg;
        this.b = xe;
        this.d = new AtomicBoolean(xe.a(false) || a(c0044p4));
    }

    public final void a() {
        if (this.d.compareAndSet(false, true)) {
            this.b.b(true);
            a("timer");
        }
    }

    public static boolean a(C0044p4 c0044p4) {
        String str = c0044p4.a;
        return (str == null || kotlin.jvm.internal.k.a(str, "629a824d-c717-4ba5-bc0f-3f3968554d01")) ? false : true;
    }
}
