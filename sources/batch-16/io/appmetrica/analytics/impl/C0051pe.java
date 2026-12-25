package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.pe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0051pe implements c8 {
    public final C0136te a;
    public final k3 b;
    public final C0132ta c;
    public final Kf d;

    public C0051pe() {
        this(new C0136te(), new k3(), new C0132ta(100), new Kf());
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final List<Ei> fromModel(C0029oe c0029oe) {
        Ei eiFromModel;
        C0178v8 c0178v8 = new C0178v8();
        c0178v8.a = c0029oe.a;
        c0178v8.f = new k8();
        C0073qe c0073qe = c0029oe.b;
        i8 i8Var = new i8();
        i8Var.a = StringUtils.getUTF8Bytes(c0073qe.a);
        Nn nnA = this.c.a(c0073qe.b);
        i8Var.b = StringUtils.getUTF8Bytes((String) nnA.a);
        i8Var.e = c0073qe.c.size();
        Map<String, String> map = c0073qe.d;
        if (map != null) {
            eiFromModel = this.a.fromModel(map);
            i8Var.c = (m8) eiFromModel.a;
        } else {
            eiFromModel = null;
        }
        c0178v8.f.a = i8Var;
        b3 b3Var = new b3(b3.b(nnA, eiFromModel));
        List list = c0073qe.c;
        ArrayList arrayList = new ArrayList();
        this.d.getClass();
        int iComputeInt32Size = c0178v8.a != new C0178v8().a ? CodedOutputByteBufferNano.computeInt32Size(1, c0178v8.a) : 0;
        C0154u8 c0154u8 = c0178v8.b;
        if (c0154u8 != null) {
            iComputeInt32Size += CodedOutputByteBufferNano.computeMessageSize(2, c0154u8);
        }
        C0110s8 c0110s8 = c0178v8.c;
        if (c0110s8 != null) {
            iComputeInt32Size += CodedOutputByteBufferNano.computeMessageSize(3, c0110s8);
        }
        C0130t8 c0130t8 = c0178v8.d;
        int i = 4;
        if (c0130t8 != null) {
            iComputeInt32Size += CodedOutputByteBufferNano.computeMessageSize(4, c0130t8);
        }
        e8 e8Var = c0178v8.e;
        if (e8Var != null) {
            iComputeInt32Size += CodedOutputByteBufferNano.computeMessageSize(5, e8Var);
        }
        k8 k8Var = c0178v8.f;
        if (k8Var != null) {
            iComputeInt32Size += CodedOutputByteBufferNano.computeMessageSize(6, k8Var);
        }
        ArrayList arrayList2 = new ArrayList();
        C0178v8 c0178v9 = new C0178v8();
        c0178v9.a = c0178v8.a;
        k8 k8Var2 = new k8();
        c0178v9.f = k8Var2;
        k8Var2.a = new i8();
        i8 i8Var2 = c0178v9.f.a;
        i8 i8Var3 = c0178v8.f.a;
        i8Var2.b = i8Var3.b;
        i8Var2.a = i8Var3.a;
        i8Var2.e = i8Var3.e;
        i8Var2.c = i8Var3.c;
        b3 b3Var2 = b3Var;
        int i2 = iComputeInt32Size;
        int i3 = 0;
        while (i3 < list.size()) {
            l3 l3Var = (l3) list.get(i3);
            j8 j8Var = new j8();
            j8Var.a = i3;
            Ei eiFromModel2 = this.b.fromModel(l3Var);
            j8Var.b = (f8) eiFromModel2.a;
            eiFromModel2.b.getBytesTruncated();
            Ei ei = new Ei(j8Var, eiFromModel2);
            Kf kf = this.d;
            j8 j8Var2 = (j8) ei.a;
            kf.getClass();
            int iComputeTagSize = CodedOutputByteBufferNano.computeTagSize(i);
            int iComputeMessageSizeNoTag = CodedOutputByteBufferNano.computeMessageSizeNoTag(j8Var2);
            int iComputeRawVarint32Size = iComputeTagSize + iComputeMessageSizeNoTag + ((iComputeMessageSizeNoTag & (-128)) == 0 ? 0 : CodedOutputByteBufferNano.computeRawVarint32Size(iComputeMessageSizeNoTag));
            if (arrayList2.size() != 0 && i2 + iComputeRawVarint32Size > 204800) {
                c0178v9.f.a.d = (j8[]) arrayList2.toArray(new j8[arrayList2.size()]);
                ArrayList arrayList3 = new ArrayList();
                arrayList.add(new Ei(c0178v9, b3Var2));
                C0178v8 c0178v10 = new C0178v8();
                c0178v10.a = c0178v8.a;
                k8 k8Var3 = new k8();
                c0178v10.f = k8Var3;
                k8Var3.a = new i8();
                i8 i8Var4 = c0178v10.f.a;
                i8 i8Var5 = c0178v8.f.a;
                i8Var4.b = i8Var5.b;
                i8Var4.a = i8Var5.a;
                i8Var4.e = i8Var5.e;
                i8Var4.c = i8Var5.c;
                b3Var2 = b3Var;
                i2 = iComputeInt32Size;
                c0178v9 = c0178v10;
                arrayList2 = arrayList3;
            }
            arrayList2.add((j8) ei.a);
            b3Var2 = new b3(b3.b(b3Var2, ei.b));
            i2 += iComputeRawVarint32Size;
            i3++;
            i = 4;
        }
        c0178v9.f.a.d = (j8[]) arrayList2.toArray(new j8[arrayList2.size()]);
        arrayList.add(new Ei(c0178v9, b3Var2));
        return arrayList;
    }

    public C0051pe(C0136te c0136te, k3 k3Var, C0132ta c0132ta, Kf kf) {
        this.a = c0136te;
        this.b = k3Var;
        this.c = c0132ta;
        this.d = kf;
    }

    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final C0029oe a(List<Ei> list) {
        throw new UnsupportedOperationException();
    }
}
