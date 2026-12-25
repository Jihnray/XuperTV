package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.u3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0149u3 implements ProtobufConverter {
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final C0244y3 fromModel(C0125t3 c0125t3) {
        C0244y3 c0244y3 = new C0244y3();
        c0244y3.a = a(c0125t3.a);
        int size = c0125t3.b.size();
        C0173v3[] c0173v3Arr = new C0173v3[size];
        for (int i = 0; i < size; i++) {
            c0173v3Arr[i] = a((C0106s3) c0125t3.b.get(i));
        }
        c0244y3.b = c0173v3Arr;
        return c0244y3;
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final C0125t3 toModel(C0244y3 c0244y3) {
        C0173v3 c0173v3 = c0244y3.a;
        if (c0173v3 == null) {
            c0173v3 = new C0173v3();
        }
        C0106s3 c0106s3A = a(c0173v3);
        C0173v3[] c0173v3Arr = c0244y3.b;
        ArrayList arrayList = new ArrayList(c0173v3Arr.length);
        for (C0173v3 c0173v4 : c0173v3Arr) {
            arrayList.add(a(c0173v4));
        }
        return new C0125t3(c0106s3A, arrayList);
    }

    public static C0173v3 a(C0106s3 c0106s3) {
        C0220x3 c0220x3;
        C0173v3 c0173v3 = new C0173v3();
        Map map = c0106s3.a;
        int i = 0;
        if (map != null) {
            c0220x3 = new C0220x3();
            int size = map.size();
            C0196w3[] c0196w3Arr = new C0196w3[size];
            for (int i2 = 0; i2 < size; i2++) {
                c0196w3Arr[i2] = new C0196w3();
            }
            c0220x3.a = c0196w3Arr;
            int i3 = 0;
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                C0196w3 c0196w3 = c0220x3.a[i3];
                c0196w3.a = str;
                c0196w3.b = str2;
                i3++;
            }
        } else {
            c0220x3 = null;
        }
        c0173v3.a = c0220x3;
        int iOrdinal = c0106s3.b.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                i = 2;
                if (iOrdinal != 2) {
                    i = 3;
                    if (iOrdinal != 3) {
                        throw new td.k();
                    }
                }
            } else {
                i = 1;
            }
        }
        c0173v3.b = i;
        return c0173v3;
    }

    public static C0106s3 a(C0173v3 c0173v3) {
        LinkedHashMap linkedHashMap;
        T7 t7;
        C0220x3 c0220x3 = c0173v3.a;
        if (c0220x3 != null) {
            C0196w3[] c0196w3Arr = c0220x3.a;
            linkedHashMap = new LinkedHashMap(je.d.a(ud.z.a(c0196w3Arr.length), 16));
            for (C0196w3 c0196w3 : c0196w3Arr) {
                td.l lVarA = td.q.a(c0196w3.a, c0196w3.b);
                linkedHashMap.put(lVarA.c(), lVarA.d());
            }
        } else {
            linkedHashMap = null;
        }
        int i = c0173v3.b;
        if (i == 0) {
            t7 = T7.b;
        } else if (i == 1) {
            t7 = T7.c;
        } else if (i == 2) {
            t7 = T7.d;
        } else if (i != 3) {
            t7 = T7.b;
        } else {
            t7 = T7.e;
        }
        return new C0106s3(linkedHashMap, t7);
    }
}
