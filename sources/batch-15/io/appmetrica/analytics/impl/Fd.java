package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrashSource;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Fd implements ProtobufConverter {
    public static final Ed a = new Ed();
    public static final Map b = ud.z.f(new td.l[]{td.q.a(NativeCrashSource.UNKNOWN, 0), td.q.a(NativeCrashSource.CRASHPAD, 3)});

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final W5 fromModel(Ld ld) {
        W5 w5 = new W5();
        w5.f = 1;
        V5 v5 = new V5();
        v5.a = ld.a;
        Z5 z5 = new Z5();
        Integer num = (Integer) b.get(ld.b.a);
        if (num != null) {
            z5.a = num.intValue();
        }
        String str = ld.b.b;
        if (str == null) {
            str = "";
        }
        z5.b = str;
        v5.b = z5;
        w5.g = v5;
        return w5;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final Ld a(W5 w5) {
        throw new UnsupportedOperationException();
    }
}
