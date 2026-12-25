package io.appmetrica.analytics.impl;

import android.util.SparseArray;
import java.util.Calendar;
import java.util.Collections;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class Qf {
    public static final Map a;
    public static final SparseArray b;
    public static final Map c;
    public static final Map d;

    public static j9 a(Long l, Long l2, Boolean bool) {
        j9 j9Var = new j9();
        if (l != null) {
            j9Var.a = l.longValue();
            j9Var.b = ((GregorianCalendar) Calendar.getInstance()).getTimeZone().getOffset(l.longValue() * 1000) / 1000;
        }
        if (l2 != null) {
            j9Var.c = l2.longValue();
        }
        if (bool != null) {
            j9Var.d = bool.booleanValue();
        }
        return j9Var;
    }

    static {
        HashMap map = new HashMap();
        Wk wk = Wk.FOREGROUND;
        map.put(wk, 0);
        Wk wk2 = Wk.BACKGROUND;
        map.put(wk2, 1);
        a = Collections.unmodifiableMap(map);
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, wk);
        sparseArray.put(1, wk2);
        b = sparseArray;
        HashMap map2 = new HashMap();
        cb cbVar = cb.EVENT_TYPE_INIT;
        map2.put(cbVar, 1);
        cb cbVar2 = cb.EVENT_TYPE_REGULAR;
        map2.put(cbVar2, 4);
        cb cbVar3 = cb.EVENT_TYPE_SEND_REFERRER;
        map2.put(cbVar3, 5);
        cb cbVar4 = cb.EVENT_TYPE_ALIVE;
        map2.put(cbVar4, 7);
        cb cbVar5 = cb.EVENT_TYPE_EXCEPTION_UNHANDLED_PROTOBUF;
        map2.put(cbVar5, 26);
        cb cbVar6 = cb.EVENT_TYPE_PREV_SESSION_EXCEPTION_UNHANDLED_FROM_FILE;
        map2.put(cbVar6, 26);
        cb cbVar7 = cb.EVENT_TYPE_EXCEPTION_UNHANDLED_FROM_FILE;
        map2.put(cbVar7, 26);
        cb cbVar8 = cb.EVENT_TYPE_ANR;
        map2.put(cbVar8, 25);
        cb cbVar9 = cb.EVENT_TYPE_PREV_SESSION_NATIVE_CRASH_PROTOBUF;
        map2.put(cbVar9, 26);
        cb cbVar10 = cb.EVENT_TYPE_CURRENT_SESSION_NATIVE_CRASH_PROTOBUF;
        map2.put(cbVar10, 26);
        cb cbVar11 = cb.EVENT_TYPE_EXCEPTION_USER_PROTOBUF;
        map2.put(cbVar11, 27);
        cb cbVar12 = cb.EVENT_TYPE_EXCEPTION_USER_CUSTOM_PROTOBUF;
        map2.put(cbVar12, 27);
        cb cbVar13 = cb.EVENT_TYPE_FIRST_ACTIVATION;
        map2.put(cbVar13, 13);
        cb cbVar14 = cb.EVENT_TYPE_START;
        map2.put(cbVar14, 2);
        cb cbVar15 = cb.EVENT_TYPE_APP_OPEN;
        map2.put(cbVar15, 16);
        cb cbVar16 = cb.EVENT_TYPE_APP_UPDATE;
        map2.put(cbVar16, 17);
        cb cbVar17 = cb.EVENT_TYPE_PERMISSIONS;
        map2.put(cbVar17, 18);
        cb cbVar18 = cb.EVENT_TYPE_APP_FEATURES;
        map2.put(cbVar18, 19);
        cb cbVar19 = cb.EVENT_TYPE_SEND_USER_PROFILE;
        map2.put(cbVar19, 20);
        cb cbVar20 = cb.EVENT_TYPE_SEND_REVENUE_EVENT;
        map2.put(cbVar20, 21);
        cb cbVar21 = cb.EVENT_TYPE_SEND_AD_REVENUE_EVENT;
        map2.put(cbVar21, 40);
        cb cbVar22 = cb.EVENT_TYPE_SEND_ECOMMERCE_EVENT;
        map2.put(cbVar22, 35);
        map2.put(cb.EVENT_TYPE_CLEANUP, 29);
        cb cbVar23 = cb.EVENT_TYPE_WEBVIEW_SYNC;
        map2.put(cbVar23, 38);
        cb cbVar24 = cb.EVENT_CLIENT_EXTERNAL_ATTRIBUTION;
        map2.put(cbVar24, 42);
        c = Collections.unmodifiableMap(map2);
        HashMap map3 = new HashMap();
        C0225x8 c0225x8 = new C0225x8();
        D8 d8 = new D8(new I8());
        C0247y8 c0247y8 = new C0247y8();
        d3 d3Var = new d3(new I8());
        Qn qn = new Qn(new I8());
        Mf mf = new Mf();
        U8 u8A = V8.a();
        u8A.b = mf;
        u8A.c = mf;
        V8 v8 = new V8(u8A);
        U8 u8A2 = V8.a();
        u8A2.b = d8;
        V8 v9 = new V8(u8A2);
        U8 u8A3 = V8.a();
        u8A3.b = d3Var;
        V8 v10 = new V8(u8A3);
        U8 u8A4 = V8.a();
        u8A4.b = qn;
        V8 v11 = new V8(u8A4);
        U8 u8A5 = V8.a();
        u8A5.a = c0225x8;
        V8 v12 = new V8(u8A5);
        U8 u8A6 = V8.a();
        u8A6.b = new vo(new D8());
        V8 v13 = new V8(u8A6);
        map3.put(cbVar2, v9);
        U8 u8A7 = V8.a();
        u8A7.b = new Of();
        map3.put(cbVar3, new V8(u8A7));
        U8 u8A8 = V8.a();
        u8A8.a = c0225x8;
        u8A8.b = c0247y8;
        u8A8.e = new X7();
        u8A8.f = new Y7();
        map3.put(cbVar4, new V8(u8A8));
        map3.put(cbVar9, v8);
        map3.put(cbVar10, v8);
        map3.put(cbVar11, v10);
        map3.put(cbVar12, v10);
        map3.put(cbVar5, v10);
        map3.put(cbVar6, v10);
        map3.put(cbVar7, v10);
        map3.put(cbVar8, v10);
        U8 u8A9 = V8.a();
        u8A9.a = new C0225x8();
        u8A9.b = d3Var;
        map3.put(cbVar14, new V8(u8A9));
        cb cbVar25 = cb.EVENT_TYPE_CUSTOM_EVENT;
        U8 u8A10 = V8.a();
        u8A10.d = new Pf();
        map3.put(cbVar25, new V8(u8A10));
        map3.put(cbVar15, v9);
        map3.put(cbVar17, v12);
        map3.put(cbVar18, v12);
        map3.put(cbVar19, v10);
        map3.put(cbVar20, v10);
        map3.put(cbVar21, v10);
        map3.put(cbVar22, v11);
        map3.put(cbVar, v13);
        map3.put(cbVar16, v13);
        map3.put(cbVar13, v9);
        map3.put(cbVar23, v9);
        map3.put(cbVar24, v10);
        d = Collections.unmodifiableMap(map3);
    }

    public static void a(h9 h9Var) {
        f9[] f9VarArr = h9Var.c;
        if (f9VarArr != null) {
            for (f9 f9Var : f9VarArr) {
            }
        }
    }
}
