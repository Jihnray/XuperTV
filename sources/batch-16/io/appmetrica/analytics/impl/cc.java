package io.appmetrica.analytics.impl;

import android.os.Bundle;
import android.text.TextUtils;
import io.appmetrica.analytics.coreutils.internal.services.FrameworkDetector;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class cc extends kotlin.jvm.internal.l implements ee.a {
    public final /* synthetic */ dc a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cc(dc dcVar) {
        super(0);
        this.a = dcVar;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003a */
    public final Object invoke() {
        vc le;
        dc dcVar = this.a;
        C0204wc c0204wc = dcVar.f;
        InterfaceC0111s9 interfaceC0111s9 = dcVar.b;
        Rg rg = dcVar.a;
        C0044p4 c0044p4 = dcVar.c;
        Xe xe = dcVar.d;
        c0204wc.getClass();
        if (FrameworkDetector.isNative()) {
            N9 n9I = C0026oa.I.i();
            Bundle applicationMetaData = n9I.d.getApplicationMetaData(n9I.a);
            if (TextUtils.isEmpty(applicationMetaData != null ? applicationMetaData.getString("io.appmetrica.analytics.plugin_id") : null)) {
                le = new Rd();
            } else {
                le = new Le(interfaceC0111s9, rg, c0044p4, xe);
            }
        } else {
            le = new Le(interfaceC0111s9, rg, c0044p4, xe);
        }
        return le.a();
    }
}
