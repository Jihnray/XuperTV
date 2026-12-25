package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.sh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0117sh implements InterfaceC0082qn {
    public final /* synthetic */ k9 a;
    public final /* synthetic */ C0185vh b;

    public C0117sh(C0185vh c0185vh, k9 k9Var) {
        this.b = c0185vh;
        this.a = k9Var;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0082qn
    public final void a(Object obj) {
        List list = (List) obj;
        k9 k9Var = this.a;
        if (mo.a((Collection) list)) {
            return;
        }
        k9Var.d = new i9[list.size()];
        for (int i = 0; i < list.size(); i++) {
            jl jlVar = (jl) list.get(i);
            i9[] i9VarArr = k9Var.d;
            Map map = Qf.a;
            i9 i9Var = new i9();
            Integer num = jlVar.a;
            if (num != null) {
                i9Var.a = num.intValue();
            }
            Integer num2 = jlVar.b;
            if (num2 != null) {
                i9Var.b = num2.intValue();
            }
            if (!TextUtils.isEmpty(jlVar.d)) {
                i9Var.c = jlVar.d;
            }
            i9Var.d = jlVar.c;
            i9VarArr[i] = i9Var;
            this.b.g += CodedOutputByteBufferNano.computeMessageSizeNoTag(k9Var.d[i]);
            this.b.g += CodedOutputByteBufferNano.computeTagSize(10);
        }
    }
}
