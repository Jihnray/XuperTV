package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class oo implements La {
    public final String a(Context context) {
        km kmVar;
        try {
            Rm rmA = Qm.a(km.class);
            if (rmA != null) {
                Sm sm = (Sm) rmA;
                ProtobufStateStorage protobufStateStorageA = sm.a(context, sm.a(context));
                if (protobufStateStorageA != null && (kmVar = (km) protobufStateStorageA.read()) != null) {
                    return kmVar.a;
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }
}
