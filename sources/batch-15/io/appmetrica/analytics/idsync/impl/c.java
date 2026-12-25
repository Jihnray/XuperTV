package io.appmetrica.analytics.idsync.impl;

import io.appmetrica.analytics.coreapi.internal.data.JsonParser;
import io.appmetrica.analytics.coreutils.internal.parsing.RemoteConfigJsonUtils;
import io.appmetrica.analytics.idsync.internal.model.IdSyncConfig;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class c implements JsonParser {
    public final e a;
    public final String b = "id_sync";
    public final String c = "id_sync";
    public final String d = "launch_delay_seconds";
    public final String e = "requests";
    public final String f = "type";
    public final String g = "url";
    public final String h = "headers";
    public final String i = "resend_interval_for_valid_response";
    public final String j = "resend_interval_for_invalid_response";
    public final String k = "valid_response_codes";
    public final String l = "preconditions";
    public final String m = "network";
    public final String n = "cell";

    @Override // io.appmetrica.analytics.coreapi.internal.data.Parser
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final IdSyncConfig parse(JSONObject jSONObject) {
        m[] mVarArr;
        JSONArray jSONArray;
        int i;
        k[] kVarArr;
        int i2;
        JSONObject jSONObject2;
        byte[][] bArr;
        int[] iArr;
        int[] iArrR;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(this.c);
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        o oVar = new o();
        oVar.a = RemoteConfigJsonUtils.extractFeature(jSONObject, this.b, oVar.a);
        n nVar = new n();
        nVar.a = RemoteConfigJsonUtils.extractMillisFromSecondsOrDefault(jSONObjectOptJSONObject, this.d, nVar.a);
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray(this.e);
        int i3 = 0;
        if (jSONArrayOptJSONArray == null) {
            mVarArr = new m[0];
        } else {
            int length = jSONArrayOptJSONArray.length();
            m[] mVarArr2 = new m[length];
            int i4 = 0;
            while (i4 < length) {
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i4);
                m mVar = new m();
                if (jSONObjectOptJSONObject2 == null) {
                    jSONArray = jSONArrayOptJSONArray;
                    i = length;
                } else {
                    String strOptString = jSONObjectOptJSONObject2.optString(this.f);
                    Charset charset = me.d.b;
                    mVar.a = strOptString.getBytes(charset);
                    JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(this.l);
                    l lVar = new l();
                    if (jSONObjectOptJSONObject3 != null && kotlin.jvm.internal.k.a(jSONObjectOptJSONObject3.optString(this.m), this.n)) {
                        lVar.a = 1;
                    }
                    mVar.b = lVar;
                    mVar.c = jSONObjectOptJSONObject2.optString(this.g).getBytes(charset);
                    JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject2.optJSONObject(this.h);
                    if (jSONObjectOptJSONObject4 == null) {
                        kVarArr = new k[i3];
                        jSONArray = jSONArrayOptJSONArray;
                        i = length;
                    } else {
                        ArrayList arrayList = new ArrayList();
                        Iterator<String> itKeys = jSONObjectOptJSONObject4.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            k kVar = new k();
                            kVar.a = next.getBytes(me.d.b);
                            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject4.optJSONArray(next);
                            if (jSONArrayOptJSONArray2 == null) {
                                bArr = new byte[i3][];
                                i2 = length;
                                jSONObject2 = jSONObjectOptJSONObject4;
                            } else {
                                int length2 = jSONArrayOptJSONArray2.length();
                                byte[][] bArr2 = new byte[length2][];
                                int i5 = 0;
                                while (i5 < length2) {
                                    bArr2[i5] = jSONArrayOptJSONArray2.optString(i5).getBytes(me.d.b);
                                    i5++;
                                    length = length;
                                    jSONObjectOptJSONObject4 = jSONObjectOptJSONObject4;
                                }
                                i2 = length;
                                jSONObject2 = jSONObjectOptJSONObject4;
                                bArr = bArr2;
                            }
                            kVar.b = bArr;
                            arrayList.add(kVar);
                            jSONArrayOptJSONArray = jSONArrayOptJSONArray;
                            length = i2;
                            jSONObjectOptJSONObject4 = jSONObject2;
                            i3 = 0;
                        }
                        jSONArray = jSONArrayOptJSONArray;
                        i = length;
                        Object[] array = arrayList.toArray(new k[0]);
                        if (array == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                        }
                        kVarArr = (k[]) array;
                    }
                    mVar.d = kVarArr;
                    mVar.e = RemoteConfigJsonUtils.extractMillisFromSecondsOrDefault(jSONObjectOptJSONObject2, this.i, mVar.e);
                    mVar.f = RemoteConfigJsonUtils.extractMillisFromSecondsOrDefault(jSONObjectOptJSONObject2, this.j, mVar.f);
                    JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject2.optJSONArray(this.k);
                    if (jSONArrayOptJSONArray3 == null) {
                        i3 = 0;
                        iArr = new int[0];
                    } else {
                        i3 = 0;
                        int length3 = jSONArrayOptJSONArray3.length();
                        int[] iArr2 = new int[length3];
                        for (int i6 = 0; i6 < length3; i6++) {
                            iArr2[i6] = jSONArrayOptJSONArray3.optInt(i6);
                        }
                        iArr = iArr2;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (int i7 : iArr) {
                        if (i7 != 0) {
                            arrayList2.add(Integer.valueOf(i7));
                        }
                    }
                    if (!(!arrayList2.isEmpty())) {
                        arrayList2 = null;
                    }
                    if (arrayList2 == null || (iArrR = ud.j.R(arrayList2)) == null) {
                        iArrR = new int[]{200};
                    }
                    mVar.g = iArrR;
                }
                mVarArr2[i4] = mVar;
                i4++;
                jSONArrayOptJSONArray = jSONArray;
                length = i;
            }
            mVarArr = mVarArr2;
        }
        nVar.b = mVarArr;
        oVar.b = nVar;
        return this.a.toModel(oVar);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Parser
    public final Object parseOrNull(JSONObject jSONObject) {
        return (IdSyncConfig) JsonParser.DefaultImpls.parseOrNull(this, jSONObject);
    }

    public c(e eVar) {
        this.a = eVar;
    }

    public final IdSyncConfig b(JSONObject jSONObject) {
        return (IdSyncConfig) JsonParser.DefaultImpls.parseOrNull(this, jSONObject);
    }
}
