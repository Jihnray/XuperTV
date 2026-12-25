package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import java.util.Objects;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.sc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0113sc extends d5 {
    public C0113sc(Context context, R4 r4, C0044p4 c0044p4, W4 w4, gm gmVar, ih ihVar, ICommonExecutor iCommonExecutor, int i, lk lkVar, Gb gb, InterfaceC0131t9 interfaceC0131t9) {
        super(context, r4, c0044p4, w4, gmVar, ihVar, iCommonExecutor, i, gb, interfaceC0131t9);
    }

    public final C0075qg a(C0071qc c0071qc) {
        le leVar = new le(c0071qc);
        Objects.requireNonNull(c0071qc);
        return new C0075qg(leVar, new C0049pc(c0071qc), c0071qc);
    }

    @Override // io.appmetrica.analytics.impl.d5
    public final InterfaceC0092r9 a(InterfaceC0201w9 interfaceC0201w9, M6 m6, Rg rg, C0044p4 c0044p4, R4 r4, Xe xe) {
        return this.l.a(interfaceC0201w9, m6, rg, c0044p4, r4, xe).a();
    }
}
