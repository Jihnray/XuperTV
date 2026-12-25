package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.z7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0269z7 {
    public final Ja a;
    public String b = "";

    public final void a(String str, boolean z) {
        if (str != null) {
            if ((str.length() > 0 ? str : null) == null || kotlin.jvm.internal.k.a(this.b, str)) {
                return;
            }
            this.b = str;
            this.a.a(str, z);
        }
    }

    public C0269z7(Ja ja) {
        this.a = ja;
    }
}
