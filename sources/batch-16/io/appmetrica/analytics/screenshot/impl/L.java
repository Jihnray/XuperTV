package io.appmetrica.analytics.screenshot.impl;

import io.appmetrica.analytics.coreapi.internal.data.JsonParser;
import io.appmetrica.analytics.coreutils.internal.parsing.JsonUtils;
import io.appmetrica.analytics.coreutils.internal.parsing.RemoteConfigJsonUtils;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class L implements JsonParser {
    public final Y a;
    public final X b;

    public L() {
        this(null, null, 3, null);
    }

    public L(Y y, X x) {
        this.a = y;
        this.b = x;
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final J parse(JSONObject jSONObject) {
        N n;
        P p;
        Q q;
        boolean zExtractFeature = RemoteConfigJsonUtils.extractFeature(jSONObject, "screenshot", AbstractC0299o.a);
        Y y = this.a;
        X x = this.b;
        x.getClass();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("screenshot");
        if (jSONObjectOptJSONObject == null) {
            q = new Q();
            q.a = new N();
            q.b = new P();
            O o = new O();
            o.c = AbstractC0299o.b;
            q.c = o;
        } else {
            Q q2 = new Q();
            x.a.getClass();
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("api_captor_config");
            O o2 = null;
            if (jSONObjectOptJSONObject2 == null) {
                n = null;
            } else {
                n = new N();
                Boolean boolOptBooleanOrNull = JsonUtils.optBooleanOrNull(jSONObjectOptJSONObject2, "enabled");
                if (boolOptBooleanOrNull != null) {
                    n.a = boolOptBooleanOrNull.booleanValue();
                }
            }
            if (n != null) {
                q2.a = n;
            }
            x.b.getClass();
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("service_captor_config");
            if (jSONObjectOptJSONObject3 == null) {
                p = null;
            } else {
                p = new P();
                Boolean boolOptBooleanOrNull2 = JsonUtils.optBooleanOrNull(jSONObjectOptJSONObject3, "enabled");
                if (boolOptBooleanOrNull2 != null) {
                    p.a = boolOptBooleanOrNull2.booleanValue();
                }
                Long lOptLongOrNull = JsonUtils.optLongOrNull(jSONObjectOptJSONObject3, "delay_seconds");
                if (lOptLongOrNull != null) {
                    p.b = lOptLongOrNull.longValue();
                }
            }
            if (p != null) {
                q2.b = p;
            }
            x.c.getClass();
            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject.optJSONObject("content_observer_captor_config");
            if (jSONObjectOptJSONObject4 != null) {
                o2 = new O();
                Boolean boolOptBooleanOrNull3 = JsonUtils.optBooleanOrNull(jSONObjectOptJSONObject4, "enabled");
                if (boolOptBooleanOrNull3 != null) {
                    o2.a = boolOptBooleanOrNull3.booleanValue();
                }
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject4.optJSONArray("media_store_column_names");
                if (jSONArrayOptJSONArray != null) {
                    je.c cVarH = je.d.h(0, jSONArrayOptJSONArray.length());
                    ArrayList arrayList = new ArrayList(ud.j.m(cVarH, 10));
                    Iterator it = cVarH.iterator();
                    while (it.hasNext()) {
                        arrayList.add(jSONArrayOptJSONArray.getString(((ud.y) it).a()));
                    }
                    Object[] array = arrayList.toArray(new String[0]);
                    if (array == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                    }
                    o2.c = (String[]) array;
                }
                Long lOptLongOrNull2 = JsonUtils.optLongOrNull(jSONObjectOptJSONObject4, "detect_window_seconds");
                if (lOptLongOrNull2 != null) {
                    o2.b = lOptLongOrNull2.longValue();
                }
            }
            if (o2 != null) {
                q2.c = o2;
            }
            q = q2;
        }
        return new J(zExtractFeature, y.toModel(q));
    }

    public final Object parseOrNull(Object obj) {
        return (J) JsonParser.DefaultImpls.parseOrNull(this, (JSONObject) obj);
    }

    public final J b(JSONObject jSONObject) {
        return (J) JsonParser.DefaultImpls.parseOrNull(this, jSONObject);
    }

    public /* synthetic */ L(Y y, X x, int i, kotlin.jvm.internal.g gVar) {
        this((i & 1) != 0 ? new Y(null, null, null, 7, null) : y, (i & 2) != 0 ? new X() : x);
    }
}
