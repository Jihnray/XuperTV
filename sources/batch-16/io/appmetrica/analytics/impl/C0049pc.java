package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.pc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0049pc implements lg {
    public final /* synthetic */ C0071qc a;

    public C0049pc(C0071qc c0071qc) {
        this.a = c0071qc;
    }

    @Override // io.appmetrica.analytics.impl.lg
    public final void a(C0031og c0031og) {
        if (c0031og == null) {
            return;
        }
        Q5 q5 = new Q5("", "", 0);
        q5.setValueBytes(c0031og.a());
        cb cbVar = cb.EVENT_TYPE_UNDEFINED;
        q5.d = 4097;
        this.a.a(q5);
    }
}
