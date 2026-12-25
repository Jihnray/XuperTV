package io.appmetrica.analytics.impl;

import java.util.Collection;
import org.json.JSONArray;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0145u implements InterfaceC0192w {
    public final String a = "yandex";

    public final String a() {
        try {
            return new JSONArray((Collection) ud.j.J(ud.j.b(this.a), c4.l().m().d)).toString();
        } catch (Throwable unused) {
            return null;
        }
    }
}
