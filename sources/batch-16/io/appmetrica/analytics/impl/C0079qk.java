package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.qk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0079qk implements Jc {
    public final void a(Context context) {
        Sm sm = (Sm) Qm.a(km.class);
        ProtobufStateStorage protobufStateStorageA = sm.a(context, sm.b(context));
        km kmVar = (km) protobufStateStorageA.read();
        jm jmVarA = kmVar.a(kmVar.m);
        jmVarA.o = 0L;
        protobufStateStorageA.save(new km(jmVarA));
    }
}
