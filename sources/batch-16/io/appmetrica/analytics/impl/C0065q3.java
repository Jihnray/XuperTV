package io.appmetrica.analytics.impl;

import android.content.ContentValues;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.q3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0065q3 implements InterfaceC0267z5 {
    @Override // io.appmetrica.analytics.impl.InterfaceC0267z5
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final Map<String, String> invoke(ContentValues contentValues) {
        String asString = contentValues.getAsString("clids");
        HashMap mapC = hb.c(asString);
        if (Gm.a(mapC)) {
            return mapC;
        }
        gj.a("Passed clids (" + asString + ") are invalid.", new Object[0]);
        return null;
    }
}
