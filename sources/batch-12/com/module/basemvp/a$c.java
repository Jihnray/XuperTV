package com.module.basemvp;

import androidx.fragment.app.o;
import com.module.event.RemoteLoginEvent;
import kotlin.jvm.internal.k;
import ob.i;
import va.u0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a$c implements u0 {
    final /* synthetic */ a<P> a;
    final /* synthetic */ RemoteLoginEvent b;

    a$c(a<P> aVar, RemoteLoginEvent remoteLoginEvent) {
        this.a = aVar;
        this.b = remoteLoginEvent;
    }

    @Override // va.u0
    public void c(String str) {
        k.f(str, "errCode");
        aa.a aVar = (aa.a) i.e(aa.a.class, new Object[0]);
        if (aVar != null) {
            o oVarA4 = this.a.a4();
            k.e(oVarA4, "supportFragmentManager");
            aVar.a(oVarA4, this.b.getMsg());
        }
    }
}
