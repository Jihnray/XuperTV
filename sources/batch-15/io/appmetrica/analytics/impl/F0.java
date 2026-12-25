package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.ModuleEvent;
import io.appmetrica.analytics.ModulesFacade;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class F0 {
    public final Cb a = new Cb(c4.l().d());
    public final Db b = new Db();
    public final Fb c = new Fb();

    public final void a(String str, String str2, String str3) {
        Cb cb = this.a;
        if (cb.c.a((Void) null).a && cb.d.a(str).a && cb.e.a(str2).a && cb.f.a(str3).a) {
            this.b.getClass();
            ((A9) c4.l().c.a()).b.post(new cp(this, str, str2, str3));
            return;
        }
        String str4 = "Failed report event from sender: " + str + " with name = " + str2 + " and payload = " + str3;
        PublicLogger.Companion.getAnonymousInstance().warning("[AppMetricaLibraryAdapterProxy]" + str4, new Object[0]);
    }

    public static final void a(F0 f0, String str, String str2, String str3) {
        List list;
        Context contextA;
        Fb fb2 = f0.c;
        fb2.getClass();
        td.l[] lVarArr = new td.l[3];
        if (str == null) {
            str = "null";
        }
        lVarArr[0] = td.q.a("sender", str);
        if (str2 == null) {
            str2 = "null";
        }
        lVarArr[1] = td.q.a("event", str2);
        if (str3 == null) {
            str3 = "null";
        }
        lVarArr[2] = td.q.a("payload", str3);
        Map<String, Object> mapG = ud.z.g(lVarArr);
        ModuleEvent.Builder builderWithName = ModuleEvent.newBuilder(4).withName("appmetrica_system_event_42");
        synchronized (fb2) {
            if (fb2.a == null && (contextA = c4.l().g.a()) != null) {
                fb2.a = ud.j.h(new t[]{new Qd(), new gn(contextA), new Ko()});
            }
            list = fb2.a;
        }
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((t) it.next()).a(mapG);
            }
        }
        ModulesFacade.reportEvent(builderWithName.withAttributes(mapG).build());
    }
}
