package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AdRevenue;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class E {
    public final AdRevenue a;
    public final boolean b;
    public final t c;
    public final Ym d;
    public final Vm e;

    public final td.l a() {
        Map linkedHashMap;
        s sVar = new s();
        int length = 0;
        for (td.l lVar : ud.j.h(new td.l[]{td.q.a(this.a.adNetwork, new x(sVar)), td.q.a(this.a.adPlacementId, new y(sVar)), td.q.a(this.a.adPlacementName, new z(sVar)), td.q.a(this.a.adUnitId, new A(sVar)), td.q.a(this.a.adUnitName, new B(sVar)), td.q.a(this.a.precision, new C(sVar)), td.q.a(this.a.currency.getCurrencyCode(), new D(sVar))})) {
            String str = (String) lVar.c();
            ee.l lVar2 = (ee.l) lVar.d();
            Ym ym = this.d;
            ym.getClass();
            String strA = ym.a(str);
            byte[] bArrStringToBytesForProtobuf = StringUtils.stringToBytesForProtobuf(str);
            byte[] bArrStringToBytesForProtobuf2 = StringUtils.stringToBytesForProtobuf(strA);
            lVar2.invoke(bArrStringToBytesForProtobuf2);
            length += bArrStringToBytesForProtobuf.length - bArrStringToBytesForProtobuf2.length;
        }
        Integer num = (Integer) F.a.get(this.a.adType);
        sVar.d = num != null ? num.intValue() : 0;
        r rVar = new r();
        BigDecimal bigDecimal = this.a.adRevenue;
        BigInteger bigInteger = y7.a;
        int i = -bigDecimal.scale();
        BigInteger bigIntegerUnscaledValue = bigDecimal.unscaledValue();
        while (true) {
            if (bigIntegerUnscaledValue.compareTo(y7.a) <= 0 && bigIntegerUnscaledValue.compareTo(y7.b) >= 0) {
                break;
            }
            bigIntegerUnscaledValue = bigIntegerUnscaledValue.divide(BigInteger.TEN);
            i++;
        }
        td.l lVarA = td.q.a(Long.valueOf(bigIntegerUnscaledValue.longValue()), Integer.valueOf(i));
        long jLongValue = ((Number) lVarA.c()).longValue();
        int iIntValue = ((Number) lVarA.d()).intValue();
        rVar.a = jLongValue;
        rVar.b = iIntValue;
        sVar.b = rVar;
        Map<String, String> map = this.a.payload;
        t tVar = this.c;
        if (map == null || (linkedHashMap = ud.z.p(map)) == null) {
            linkedHashMap = new LinkedHashMap();
        }
        String strB = hb.b(tVar.a(linkedHashMap));
        Vm vm = this.e;
        vm.getClass();
        byte[] bArrStringToBytesForProtobuf3 = StringUtils.stringToBytesForProtobuf(vm.a(strB));
        sVar.k = bArrStringToBytesForProtobuf3;
        int length2 = (StringUtils.stringToBytesForProtobuf(strB).length - bArrStringToBytesForProtobuf3.length) + length;
        if (this.b) {
            sVar.a = "autocollected".getBytes(me.d.b);
        }
        return td.q.a(MessageNano.toByteArray(sVar), Integer.valueOf(length2));
    }

    public E(AdRevenue adRevenue, boolean z, gn gnVar, PublicLogger publicLogger) {
        this.a = adRevenue;
        this.b = z;
        this.c = gnVar;
        this.d = new Ym(100, "ad revenue strings", publicLogger);
        this.e = new Vm(30720, "ad revenue payload", publicLogger);
    }
}
