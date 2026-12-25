package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.w7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0199w7 implements ProtobufConverter {
    public final BigDecimal a(h8 h8Var) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final h8 fromModel(BigDecimal bigDecimal) {
        BigInteger bigInteger = AbstractC0246y7.a;
        int i = -bigDecimal.scale();
        BigInteger bigIntegerUnscaledValue = bigDecimal.unscaledValue();
        while (true) {
            if (bigIntegerUnscaledValue.compareTo(AbstractC0246y7.a) <= 0 && bigIntegerUnscaledValue.compareTo(AbstractC0246y7.b) >= 0) {
                td.l lVarA = td.q.a(Long.valueOf(bigIntegerUnscaledValue.longValue()), Integer.valueOf(i));
                C0224x7 c0224x7 = new C0224x7(((Number) lVarA.c()).longValue(), ((Number) lVarA.d()).intValue());
                h8 h8Var = new h8();
                h8Var.a = c0224x7.a;
                h8Var.b = c0224x7.b;
                return h8Var;
            }
            bigIntegerUnscaledValue = bigIntegerUnscaledValue.divide(BigInteger.TEN);
            i++;
        }
    }

    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }
}
