package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class c7 implements ProtobufConverter {
    public final me a;
    public final k7 b;

    public c7() {
        this(null, null, 3, null);
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final n7 fromModel(e7 e7Var) {
        n7 n7Var = new n7();
        Integer num = e7Var.a;
        if (num != null) {
            n7Var.a = num.intValue();
        }
        String str = e7Var.b;
        if (str != null) {
            n7Var.b = StringUtils.correctIllFormedString(str);
        }
        String str2 = e7Var.c;
        if (str2 != null) {
            n7Var.c = StringUtils.correctIllFormedString(str2);
        }
        Long l = e7Var.d;
        if (l != null) {
            n7Var.d = l.longValue();
        }
        j7 j7Var = e7Var.e;
        if (j7Var != null) {
            n7Var.e = this.b.fromModel(j7Var);
        }
        String str3 = e7Var.f;
        if (str3 != null) {
            n7Var.f = str3;
        }
        String str4 = e7Var.g;
        if (str4 != null) {
            n7Var.g = str4;
        }
        Long l2 = e7Var.h;
        if (l2 != null) {
            n7Var.h = l2.longValue();
        }
        Integer num2 = e7Var.i;
        if (num2 != null) {
            n7Var.i = num2.intValue();
        }
        Integer num3 = e7Var.j;
        if (num3 != null) {
            n7Var.j = num3.intValue();
        }
        String str5 = e7Var.k;
        if (str5 != null) {
            n7Var.k = str5;
        }
        J8 j8 = e7Var.l;
        if (j8 != null) {
            n7Var.l = j8.a;
        }
        String str6 = e7Var.m;
        if (str6 != null) {
            n7Var.m = str6;
        }
        ea eaVar = e7Var.n;
        if (eaVar != null) {
            n7Var.n = eaVar.a;
        }
        n9 n9Var = e7Var.o;
        if (n9Var != null) {
            n7Var.o = n9Var.a;
        }
        Boolean bool = e7Var.p;
        if (bool != null) {
            n7Var.p = this.a.fromModel(Boolean.valueOf(bool.booleanValue())).intValue();
        }
        Integer num4 = e7Var.q;
        if (num4 != null) {
            n7Var.q = num4.intValue();
        }
        byte[] bArr = e7Var.r;
        if (bArr != null) {
            n7Var.r = bArr;
        }
        return n7Var;
    }

    public c7(me meVar, k7 k7Var) {
        this.a = meVar;
        this.b = k7Var;
    }

    public /* synthetic */ c7(me meVar, k7 k7Var, int i, kotlin.jvm.internal.g gVar) {
        this((i & 1) != 0 ? new me() : meVar, (i & 2) != 0 ? new k7(null, 1, null) : k7Var);
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final e7 toModel(n7 n7Var) {
        n9 n9Var;
        n7 n7Var2 = new n7();
        Integer numValueOf = Integer.valueOf(n7Var.a);
        Integer num = numValueOf.intValue() != n7Var2.a ? numValueOf : null;
        String str = n7Var.b;
        String str2 = kotlin.jvm.internal.k.a(str, n7Var2.b) ^ true ? str : null;
        String str3 = n7Var.c;
        String str4 = kotlin.jvm.internal.k.a(str3, n7Var2.c) ^ true ? str3 : null;
        Long lValueOf = Long.valueOf(n7Var.d);
        Long l = lValueOf.longValue() != n7Var2.d ? lValueOf : null;
        j7 model = this.b.toModel(n7Var.e);
        String str5 = n7Var.f;
        String str6 = kotlin.jvm.internal.k.a(str5, n7Var2.f) ^ true ? str5 : null;
        String str7 = n7Var.g;
        String str8 = kotlin.jvm.internal.k.a(str7, n7Var2.g) ^ true ? str7 : null;
        Long lValueOf2 = Long.valueOf(n7Var.h);
        if (lValueOf2.longValue() == n7Var2.h) {
            lValueOf2 = null;
        }
        Integer numValueOf2 = Integer.valueOf(n7Var.i);
        Integer num2 = numValueOf2.intValue() != n7Var2.i ? numValueOf2 : null;
        Integer numValueOf3 = Integer.valueOf(n7Var.j);
        Integer num3 = numValueOf3.intValue() != n7Var2.j ? numValueOf3 : null;
        String str9 = n7Var.k;
        String str10 = kotlin.jvm.internal.k.a(str9, n7Var2.k) ^ true ? str9 : null;
        Integer numValueOf4 = Integer.valueOf(n7Var.l);
        if (numValueOf4.intValue() == n7Var2.l) {
            numValueOf4 = null;
        }
        J8 j8A = numValueOf4 != null ? J8.a(Integer.valueOf(numValueOf4.intValue())) : null;
        String str11 = n7Var.m;
        String str12 = kotlin.jvm.internal.k.a(str11, n7Var2.m) ^ true ? str11 : null;
        Integer numValueOf5 = Integer.valueOf(n7Var.n);
        if (numValueOf5.intValue() == n7Var2.n) {
            numValueOf5 = null;
        }
        ea eaVarA = numValueOf5 != null ? ea.a(Integer.valueOf(numValueOf5.intValue())) : null;
        Integer numValueOf6 = Integer.valueOf(n7Var.o);
        if (numValueOf6.intValue() == n7Var2.o) {
            numValueOf6 = null;
        }
        if (numValueOf6 != null) {
            int iIntValue = numValueOf6.intValue();
            n9[] n9VarArrValues = n9.values();
            int length = n9VarArrValues.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    n9 n9Var2 = n9VarArrValues[i];
                    n9[] n9VarArr = n9VarArrValues;
                    if (n9Var2.a == iIntValue) {
                        n9Var = n9Var2;
                        break;
                    }
                    i++;
                    n9VarArrValues = n9VarArr;
                } else {
                    n9Var = n9.NATIVE;
                    break;
                }
            }
        } else {
            n9Var = null;
        }
        Boolean boolA = this.a.a(n7Var.p);
        Integer numValueOf7 = Integer.valueOf(n7Var.q);
        Integer num4 = numValueOf7.intValue() != n7Var2.q ? numValueOf7 : null;
        byte[] bArr = n7Var.r;
        return new e7(num, str2, str4, l, model, str6, str8, lValueOf2, num2, num3, str10, j8A, str12, eaVarA, n9Var, boolA, num4, Arrays.equals(bArr, n7Var2.r) ^ true ? bArr : null);
    }
}
