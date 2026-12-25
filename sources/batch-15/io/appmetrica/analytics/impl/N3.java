package io.appmetrica.analytics.impl;

import android.util.Base64;
import android.util.Pair;
import io.appmetrica.analytics.AppMetricaDefaultValues;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class N3 extends Q5 {
    public HashMap q;
    public Ym r;
    public Vm s;
    public Vm t;
    public a3 u;
    public Ym v;

    public N3(PublicLogger publicLogger) {
        this.q = new HashMap();
        a(publicLogger);
    }

    public final void a(String str, String str2, M3 m3) {
        if (!StringUtils.equalsNullSafety(str, str2)) {
            this.q.put(m3, Integer.valueOf(StringUtils.getUTF8Bytes(str).length - StringUtils.getUTF8Bytes(str2).length));
        } else {
            this.q.remove(m3);
        }
        Iterator it = this.q.values().iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += ((Integer) it.next()).intValue();
        }
        this.g = iIntValue;
    }

    public static Q5 b(String str, String str2) {
        Q5 q5 = new Q5("", 0);
        cb cbVar = cb.c;
        q5.d = 5376;
        q5.a(str, str2);
        return q5;
    }

    public static Q5 n() {
        Q5 q5 = new Q5("", 0);
        cb cbVar = cb.c;
        q5.d = 5632;
        return q5;
    }

    public static Q5 o() {
        Q5 q5 = new Q5("", 0);
        cb cbVar = cb.c;
        q5.d = 40961;
        return q5;
    }

    @Override // io.appmetrica.analytics.impl.Q5
    public final void c(String str) {
        Ym ym = this.v;
        ym.getClass();
        this.h = ym.a(str);
    }

    public final String d(String str) {
        Ym ym = this.r;
        ym.getClass();
        String strA = ym.a(str);
        a(str, strA, M3.NAME);
        return strA;
    }

    public final String e(String str) {
        Vm vm = this.s;
        vm.getClass();
        String strA = vm.a(str);
        a(str, strA, M3.VALUE);
        return strA;
    }

    public final N3 f(String str) {
        Vm vm = this.t;
        vm.getClass();
        String strA = vm.a(str);
        a(str, strA, M3.VALUE);
        this.b = strA;
        return this;
    }

    public final HashMap<M3, Integer> p() {
        return this.q;
    }

    @Override // io.appmetrica.analytics.impl.Q5, io.appmetrica.analytics.coreapi.internal.event.CounterReportApi
    public final void setName(String str) {
        this.a = d(str);
    }

    @Override // io.appmetrica.analytics.impl.Q5, io.appmetrica.analytics.coreapi.internal.event.CounterReportApi
    public final void setValue(String str) {
        this.b = e(str);
    }

    @Override // io.appmetrica.analytics.impl.Q5, io.appmetrica.analytics.coreapi.internal.event.CounterReportApi
    public final void setValueBytes(byte[] bArr) {
        a(bArr);
    }

    public N3(String str, int i, PublicLogger publicLogger) {
        this("", str, i, publicLogger);
    }

    public N3(String str, String str2, int i, PublicLogger publicLogger) {
        this(str, str2, i, 0, publicLogger);
    }

    public N3(String str, String str2, int i, int i2, PublicLogger publicLogger) {
        this.q = new HashMap();
        a(publicLogger);
        this.b = e(str);
        this.a = d(str2);
        setType(i);
        setCustomType(i2);
    }

    public final N3 a(HashMap<M3, Integer> map) {
        this.q = map;
        return this;
    }

    public final void a(PublicLogger publicLogger) {
        this.r = new Ym(AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_IN_DATABASE_COUNT, "event name", publicLogger);
        this.s = new Vm(245760, "event value", publicLogger);
        this.t = new Vm(1024000, "event extended value", publicLogger);
        this.u = new a3(245760, "event value bytes", publicLogger);
        this.v = new Ym(200, "user profile id", publicLogger);
    }

    public N3(byte[] bArr, String str, int i, PublicLogger publicLogger) {
        this.q = new HashMap();
        a(publicLogger);
        a(bArr);
        this.a = d(str);
        setType(i);
    }

    public final void a(byte[] bArr) {
        a3 a3Var = this.u;
        a3Var.getClass();
        byte[] bArrA = a3Var.a(bArr);
        M3 m3 = M3.VALUE;
        if (bArr.length != bArrA.length) {
            this.q.put(m3, Integer.valueOf(bArr.length - bArrA.length));
        } else {
            this.q.remove(m3);
        }
        Iterator it = this.q.values().iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += ((Integer) it.next()).intValue();
        }
        this.g = iIntValue;
        super.setValueBytes(bArrA);
    }

    public static Q5 a(jo joVar) {
        Q5 q5O = o();
        q5O.setValue(new String(Base64.encode(MessageNano.toByteArray(joVar), 0)));
        return q5O;
    }

    public static N3 a(PublicLogger publicLogger, Pi pi) {
        int length;
        N3 n3 = new N3(publicLogger);
        cb cbVar = cb.c;
        n3.d = 40976;
        Ni ni = new Ni();
        ni.b = pi.a.currency.getCurrencyCode().getBytes();
        ni.f = pi.a.priceMicros;
        ni.c = StringUtils.stringToBytesForProtobuf(new Ym(200, "revenue productID", pi.e).a(pi.a.productID));
        ni.a = ((Integer) WrapUtils.getOrDefault(pi.a.quantity, 1)).intValue();
        Vm vm = pi.b;
        String str = pi.a.payload;
        vm.getClass();
        ni.d = StringUtils.stringToBytesForProtobuf(vm.a(str));
        if (mo.a(pi.a.receipt)) {
            Ii ii = new Ii();
            String str2 = (String) pi.c.a(pi.a.receipt.data);
            length = true ^ StringUtils.equalsNullSafety(pi.a.receipt.data, str2) ? pi.a.receipt.data.length() : 0;
            String str3 = (String) pi.d.a(pi.a.receipt.signature);
            ii.a = StringUtils.stringToBytesForProtobuf(str2);
            ii.b = StringUtils.stringToBytesForProtobuf(str3);
            ni.e = ii;
        } else {
            length = 0;
        }
        Pair pair = new Pair(MessageNano.toByteArray(ni), Integer.valueOf(length));
        n3.b = n3.e(new String(Base64.encode((byte[]) pair.first, 0)));
        n3.g = ((Integer) pair.second).intValue();
        return n3;
    }

    public static N3 a(PublicLogger publicLogger, E e) {
        N3 n3 = new N3(publicLogger);
        cb cbVar = cb.c;
        n3.d = 40977;
        td.l lVarA = e.a();
        n3.b = n3.e(new String(Base64.encode((byte[]) lVarA.c(), 0)));
        n3.g = ((Integer) lVarA.d()).intValue();
        return n3;
    }
}
