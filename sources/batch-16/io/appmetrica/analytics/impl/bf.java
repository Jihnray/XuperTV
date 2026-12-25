package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class bf implements ProtobufConverter {
    public final C0074qf a;

    public bf() {
        this(new C0074qf());
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final C0006nf fromModel(df dfVar) {
        C0006nf c0006nf = new C0006nf();
        if (!TextUtils.isEmpty(dfVar.a)) {
            c0006nf.a = dfVar.a;
        }
        c0006nf.b = dfVar.b.toString();
        c0006nf.c = this.a.fromModel(dfVar.c).intValue();
        return c0006nf;
    }

    public bf(C0074qf c0074qf) {
        this.a = c0074qf;
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final df toModel(C0006nf c0006nf) {
        JSONObject jSONObject;
        String str = c0006nf.a;
        String str2 = c0006nf.b;
        if (!TextUtils.isEmpty(str2)) {
            try {
                jSONObject = new JSONObject(str2);
            } catch (Throwable unused) {
                jSONObject = new JSONObject();
            }
        } else {
            jSONObject = new JSONObject();
        }
        return new df(str, jSONObject, this.a.toModel(Integer.valueOf(c0006nf.c)));
    }
}
