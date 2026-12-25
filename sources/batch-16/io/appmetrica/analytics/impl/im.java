package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;
import io.appmetrica.analytics.coreutils.internal.parsing.JsonUtils;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class im implements lm {
    public volatile gm a;
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();

    public final void a(gm gmVar) {
        this.a = gmVar;
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((lm) it.next()).a(gmVar);
        }
    }

    public final gm b() {
        gm gmVar = this.a;
        if (gmVar != null) {
            return gmVar;
        }
        kotlin.jvm.internal.k.u("startupState");
        return null;
    }

    public final void b(lm lmVar) {
        this.b.remove(lmVar);
    }

    public final void a(lm lmVar) {
        this.b.add(lmVar);
        if (this.a != null) {
            gm gmVar = this.a;
            if (gmVar == null) {
                kotlin.jvm.internal.k.u("startupState");
                gmVar = null;
            }
            lmVar.a(gmVar);
        }
    }

    public final void a(Context context) {
        String strOptStringOrNull;
        ProtobufStateStorage protobufStateStorageCreate = ((Sm) Qm.a(km.class)).create(context);
        xo xoVarA = C0026oa.k().D().a();
        synchronized (xoVarA) {
            strOptStringOrNull = JsonUtils.optStringOrNull(xoVarA.a.a(), "device_id");
        }
        a(new gm(strOptStringOrNull, xoVarA.a(), (km) protobufStateStorageCreate.read()));
    }
}
