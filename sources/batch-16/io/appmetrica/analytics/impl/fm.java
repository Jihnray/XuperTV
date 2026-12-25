package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class fm {
    public final ProtobufStateStorage a;
    public final xo b;

    public fm(ProtobufStateStorage protobufStateStorage, xo xoVar) {
        this.a = protobufStateStorage;
        this.b = xoVar;
    }

    public fm(Context context) {
        this(((Sm) Qm.a(km.class)).create(context), C0026oa.k().D().a());
    }
}
