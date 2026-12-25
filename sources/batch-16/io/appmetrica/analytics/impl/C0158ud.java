package io.appmetrica.analytics.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ud, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0158ud {
    public final List a;
    public final long b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0158ud)) {
            return false;
        }
        C0158ud c0158ud = (C0158ud) obj;
        return kotlin.jvm.internal.k.a(this.a, c0158ud.a) && this.b == c0158ud.b;
    }

    public final int hashCode() {
        return p0.a.a(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ModulesStatus(modulesStatus=" + this.a + ", lastSendTime=" + this.b + ')';
    }

    public final String a() {
        JSONObject jSONObject;
        try {
            JSONObject jSONObject2 = new JSONObject();
            List<cd> list = this.a;
            ArrayList arrayList = new ArrayList(ud.j.m(list, 10));
            for (cd cdVar : list) {
                cdVar.getClass();
                try {
                    jSONObject = new JSONObject();
                    jSONObject.put("moduleName", cdVar.a);
                    jSONObject.put("loaded", cdVar.b);
                } catch (Throwable unused) {
                    jSONObject = new JSONObject();
                }
                arrayList.add(jSONObject);
            }
            jSONObject2.put("modulesStatus", new JSONArray((Collection) arrayList));
            jSONObject2.put("lastSendTime", this.b);
            return jSONObject2.toString();
        } catch (Throwable unused2) {
            return "";
        }
    }

    public C0158ud(List list, long j) {
        this.a = list;
        this.b = j;
    }
}
