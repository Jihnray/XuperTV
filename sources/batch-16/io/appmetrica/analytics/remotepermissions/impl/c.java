package io.appmetrica.analytics.remotepermissions.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import ud.f0;
import ud.j;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class c implements ProtobufConverter {
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final f fromModel(a aVar) {
        f fVar = new f();
        Set set = aVar.a;
        ArrayList arrayList = new ArrayList(j.m(set, 10));
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(((String) it.next()).getBytes(me.d.b));
        }
        Object[] array = arrayList.toArray(new byte[0][]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
        fVar.a = (byte[][]) array;
        return fVar;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0023 */
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final a toModel(f fVar) {
        Set setB;
        byte[][] bArr = fVar.a;
        if (bArr != null) {
            ArrayList arrayList = new ArrayList(bArr.length);
            for (byte[] bArr2 : bArr) {
                arrayList.add(new String(bArr2, me.d.b));
            }
            setB = j.W(arrayList);
            if (setB == null) {
                setB = f0.b();
            }
        } else {
            setB = f0.b();
        }
        return new a(setB);
    }
}
