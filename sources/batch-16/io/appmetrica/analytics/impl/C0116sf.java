package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import org.json.JSONObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.sf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0116sf implements ProtobufConverter {
    public final C0074qf a = new C0074qf();

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final mf fromModel(C0097rf c0097rf) {
        mf mfVar = new mf();
        if (!TextUtils.isEmpty(c0097rf.a)) {
            mfVar.a = c0097rf.a;
        }
        mfVar.b = c0097rf.b.toString();
        mfVar.c = c0097rf.c;
        mfVar.d = c0097rf.d;
        mfVar.e = this.a.fromModel(c0097rf.e).intValue();
        return mfVar;
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final C0097rf toModel(mf mfVar) {
        JSONObject jSONObject;
        String str = mfVar.a;
        String str2 = mfVar.b;
        if (!TextUtils.isEmpty(str2)) {
            try {
                jSONObject = new JSONObject(str2);
            } catch (Throwable unused) {
                jSONObject = new JSONObject();
            }
        } else {
            jSONObject = new JSONObject();
        }
        return new C0097rf(str, jSONObject, mfVar.c, mfVar.d, this.a.toModel(Integer.valueOf(mfVar.e)));
    }
}
