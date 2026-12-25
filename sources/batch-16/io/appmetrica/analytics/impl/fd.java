package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class fd implements Uj {
    public final InterfaceC0189vl a;
    public final String b;
    public final SystemTimeProvider c;
    public final List d;
    public final String e;
    public final long f;

    public fd(InterfaceC0189vl interfaceC0189vl, String str, SystemTimeProvider systemTimeProvider, List<cd> list) {
        this.a = interfaceC0189vl;
        this.b = str;
        this.c = systemTimeProvider;
        this.d = list;
        this.e = str.toUpperCase(Locale.ROOT) + "_STATUS";
        this.f = TimeUnit.DAYS.toMillis(1L);
    }

    public final Tj a() {
        C0158ud c0158ud;
        cd cdVar;
        if (this.d.isEmpty()) {
            return null;
        }
        List listO = ud.j.O(this.d, new ed());
        String strC = ((AbstractC0274zd) this.a).c(this.e, (String) null);
        if (strC != null) {
            try {
                JSONObject jSONObject = new JSONObject(strC);
                JSONArray jSONArray = jSONObject.getJSONArray("modulesStatus");
                je.c cVarH = je.d.h(0, jSONArray.length());
                ArrayList arrayList = new ArrayList(ud.j.m(cVarH, 10));
                Iterator it = cVarH.iterator();
                while (it.hasNext()) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(((ud.y) it).a());
                    try {
                        cdVar = new cd(jSONObject2.getString("moduleName"), jSONObject2.getBoolean("loaded"));
                    } catch (Throwable unused) {
                        cdVar = new cd("", false);
                    }
                    arrayList.add(cdVar);
                }
                c0158ud = new C0158ud(arrayList, jSONObject.getLong("lastSendTime"));
            } catch (Throwable unused2) {
                c0158ud = new C0158ud(ud.j.e(), 0L);
            }
        } else {
            c0158ud = null;
        }
        long jCurrentTimeMillis = this.c.currentTimeMillis();
        if (c0158ud != null && jCurrentTimeMillis - c0158ud.b <= this.f && kotlin.jvm.internal.k.a(listO, c0158ud.a)) {
            return null;
        }
        C0158ud c0158ud2 = new C0158ud(listO, jCurrentTimeMillis);
        InterfaceC0189vl interfaceC0189vl = this.a;
        AbstractC0274zd abstractC0274zd = (AbstractC0274zd) interfaceC0189vl;
        return new Tj(this.b + "_status", c0158ud2.a());
    }

    public /* synthetic */ fd(InterfaceC0189vl interfaceC0189vl, String str, SystemTimeProvider systemTimeProvider, List list, int i, kotlin.jvm.internal.g gVar) {
        this(interfaceC0189vl, str, (i & 4) != 0 ? new SystemTimeProvider() : systemTimeProvider, list);
    }
}
