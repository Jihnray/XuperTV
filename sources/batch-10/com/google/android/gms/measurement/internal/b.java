package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import com.google.android.gms.internal.measurement.ad;
import com.google.android.gms.internal.measurement.ed;
import java.io.IOException;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class b extends w8 {
    private String d;
    private Set e;
    private Map f;
    private Long g;
    private Long h;

    protected final boolean l() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02c8 */
    /* JADX WARN: Code duplicated, block: B:117:0x0308 */
    /* JADX WARN: Code duplicated, block: B:120:0x0316 */
    /* JADX WARN: Code duplicated, block: B:122:0x0332 */
    /* JADX WARN: Code duplicated, block: B:163:0x0455 */
    /* JADX WARN: Code duplicated, block: B:165:0x0459 */
    /* JADX WARN: Code duplicated, block: B:169:0x0466 */
    /* JADX WARN: Code duplicated, block: B:171:0x048b */
    /* JADX WARN: Code duplicated, block: B:177:0x04a0 */
    /* JADX WARN: Code duplicated, block: B:181:0x04ba */
    /* JADX WARN: Code duplicated, block: B:182:0x04c3 */
    /* JADX WARN: Code duplicated, block: B:186:0x04cf */
    /* JADX WARN: Code duplicated, block: B:192:0x04e4 */
    /* JADX WARN: Code duplicated, block: B:199:0x0518 */
    /* JADX WARN: Code duplicated, block: B:202:0x0521 */
    /* JADX WARN: Code duplicated, block: B:204:0x052b */
    /* JADX WARN: Code duplicated, block: B:206:0x0552 */
    /* JADX WARN: Code duplicated, block: B:207:0x0556 */
    /* JADX WARN: Code duplicated, block: B:208:0x0558 */
    /* JADX WARN: Code duplicated, block: B:212:0x0573 */
    /* JADX WARN: Code duplicated, block: B:237:0x060a */
    /* JADX WARN: Code duplicated, block: B:240:0x061f */
    /* JADX WARN: Code duplicated, block: B:244:0x0643 */
    /* JADX WARN: Code duplicated, block: B:245:0x0683 */
    /* JADX WARN: Code duplicated, block: B:248:0x06cf */
    /* JADX WARN: Code duplicated, block: B:256:0x071b */
    /* JADX WARN: Code duplicated, block: B:263:0x0743 */
    /* JADX WARN: Code duplicated, block: B:265:0x074e */
    /* JADX WARN: Code duplicated, block: B:272:0x0775 */
    /* JADX WARN: Code duplicated, block: B:275:0x077a */
    /* JADX WARN: Code duplicated, block: B:297:0x07bc */
    /* JADX WARN: Code duplicated, block: B:301:0x07c6 */
    /* JADX WARN: Code duplicated, block: B:303:0x07ca */
    /* JADX WARN: Code duplicated, block: B:307:0x07e0 */
    /* JADX WARN: Code duplicated, block: B:313:0x0815 */
    /* JADX WARN: Code duplicated, block: B:315:0x0840 */
    /* JADX WARN: Code duplicated, block: B:323:0x0873 */
    /* JADX WARN: Code duplicated, block: B:326:0x0882 */
    /* JADX WARN: Code duplicated, block: B:328:0x0895 */
    /* JADX WARN: Code duplicated, block: B:332:0x08d7 */
    /* JADX WARN: Code duplicated, block: B:337:0x08fd */
    /* JADX WARN: Code duplicated, block: B:344:0x092a */
    /* JADX WARN: Code duplicated, block: B:362:0x095e */
    /* JADX WARN: Code duplicated, block: B:364:0x0962 */
    /* JADX WARN: Code duplicated, block: B:368:0x0971 */
    /* JADX WARN: Code duplicated, block: B:371:0x0996 */
    /* JADX WARN: Code duplicated, block: B:374:0x09a7 */
    /* JADX WARN: Code duplicated, block: B:376:0x09be */
    /* JADX WARN: Code duplicated, block: B:378:0x09d2 */
    /* JADX WARN: Code duplicated, block: B:379:0x09db */
    /* JADX WARN: Code duplicated, block: B:383:0x0a10 */
    /* JADX WARN: Code duplicated, block: B:392:0x0a60 */
    /* JADX WARN: Code duplicated, block: B:393:0x0a69 */
    /* JADX WARN: Code duplicated, block: B:396:0x0a77 */
    /* JADX WARN: Code duplicated, block: B:401:0x0a9d */
    /* JADX WARN: Code duplicated, block: B:406:0x0b01 */
    /* JADX WARN: Code duplicated, block: B:418:0x0b39 */
    /* JADX WARN: Code duplicated, block: B:472:0x0987 */
    /* JADX WARN: Code duplicated, block: B:479:0x0a80 */
    /* JADX WARN: Code duplicated, block: B:482:0x0a75 */
    /* JADX WARN: Code duplicated, block: B:483:0x0a4a */
    /* JADX WARN: Code duplicated, block: B:486:0x0b2e */
    /* JADX WARN: Code duplicated, block: B:488:0x062d */
    /* JADX WARN: Code duplicated, block: B:491:0x0619 */
    /* JADX WARN: Code duplicated, block: B:493:0x0770 */
    /* JADX WARN: Code duplicated, block: B:495:0x0804 */
    /* JADX WARN: Code duplicated, block: B:496:0x07f6 */
    /* JADX WARN: Code duplicated, block: B:497:0x0857 */
    /* JADX WARN: Code duplicated, block: B:499:0x07da */
    /* JADX WARN: Code duplicated, block: B:503:0x084c */
    /* JADX WARN: Code duplicated, block: B:507:0x05d1 */
    /* JADX WARN: Code duplicated, block: B:514:0x04ac */
    /* JADX WARN: Code duplicated, block: B:516:0x049a */
    /* JADX WARN: Code duplicated, block: B:518:0x04f0 */
    /* JADX WARN: Code duplicated, block: B:522:0x04de */
    /* JADX WARN: Code duplicated, block: B:534:0x0440 */
    /* JADX WARN: Code duplicated, block: B:53:0x0185 */
    /* JADX WARN: Code duplicated, block: B:554:0x021d */
    /* JADX WARN: Code duplicated, block: B:60:0x01c3 */
    /* JADX WARN: Code duplicated, block: B:62:0x01cf */
    /* JADX WARN: Code duplicated, block: B:73:0x0223 */
    /* JADX WARN: Code duplicated, block: B:88:0x025b */
    /* JADX WARN: Code duplicated, block: B:89:0x0261 */
    /* JADX WARN: Code duplicated, block: B:91:0x026c */
    /* JADX WARN: Code duplicated, block: B:95:0x0299 */
    /* JADX WARN: Code duplicated, block: B:97:0x02aa */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v197, types: [android.content.ContentValues] */
    /* JADX WARN: Type inference failed for: r0v84, types: [com.google.android.gms.measurement.internal.l] */
    /* JADX WARN: Type inference failed for: r11v5, types: [com.google.android.gms.measurement.internal.y9, com.google.android.gms.measurement.internal.z9] */
    /* JADX WARN: Type inference failed for: r14v7, types: [com.google.android.gms.measurement.internal.w9] */
    /* JADX WARN: Type inference failed for: r23v3, types: [com.google.android.gms.measurement.internal.r] */
    /* JADX WARN: Type inference failed for: r26v1 */
    /* JADX WARN: Type inference failed for: r26v11 */
    /* JADX WARN: Type inference failed for: r26v12 */
    /* JADX WARN: Type inference failed for: r26v14 */
    /* JADX WARN: Type inference failed for: r26v15 */
    /* JADX WARN: Type inference failed for: r26v16 */
    /* JADX WARN: Type inference failed for: r26v17 */
    /* JADX WARN: Type inference failed for: r26v18 */
    /* JADX WARN: Type inference failed for: r26v19 */
    /* JADX WARN: Type inference failed for: r26v2 */
    /* JADX WARN: Type inference failed for: r26v20 */
    /* JADX WARN: Type inference failed for: r26v21 */
    /* JADX WARN: Type inference failed for: r26v22 */
    /* JADX WARN: Type inference failed for: r26v23 */
    /* JADX WARN: Type inference failed for: r26v24 */
    /* JADX WARN: Type inference failed for: r26v25 */
    /* JADX WARN: Type inference failed for: r26v26 */
    /* JADX WARN: Type inference failed for: r26v27 */
    /* JADX WARN: Type inference failed for: r26v28 */
    /* JADX WARN: Type inference failed for: r26v29 */
    /* JADX WARN: Type inference failed for: r26v3 */
    /* JADX WARN: Type inference failed for: r26v5 */
    /* JADX WARN: Type inference failed for: r26v6 */
    /* JADX WARN: Type inference failed for: r26v7 */
    /* JADX WARN: Type inference failed for: r26v8 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v32, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r4v38 */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v50 */
    /* JADX WARN: Type inference failed for: r5v51, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v52 */
    /* JADX WARN: Type inference failed for: r5v57 */
    /* JADX WARN: Type inference failed for: r5v59, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v6, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r5v63, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r5v64 */
    /* JADX WARN: Type inference failed for: r5v65, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r5v66 */
    /* JADX WARN: Type inference failed for: r5v67 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v9, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v13, types: [com.google.android.gms.measurement.internal.r] */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v50 */
    /* JADX WARN: Type inference failed for: r7v51 */
    /* JADX WARN: Type inference failed for: r7v52 */
    /* JADX WARN: Type inference failed for: r7v53 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v30 */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v32, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r9v35, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r9v36 */
    /* JADX WARN: Type inference failed for: r9v37 */
    final List m(String str, List list, List list2, Long l, Long l2) throws Throwable {
        int i;
        int i2;
        boolean z;
        ?? r5;
        ?? r4;
        Map map;
        ?? r6;
        l lVarW;
        String str2;
        Throwable th;
        ?? r7;
        SQLiteException e;
        Cursor cursorQuery;
        Map map2;
        String str3;
        Map map3;
        Iterator it;
        Map map4;
        String str4;
        String str5;
        int iIntValue;
        com.google.android.gms.internal.measurement.e5 e5Var;
        BitSet bitSet;
        BitSet bitSet2;
        l.a aVar;
        ?? r26;
        List<com.google.android.gms.internal.measurement.e3> list3;
        int i3;
        String str6;
        Long lValueOf;
        String str7;
        Map aVar2;
        ?? P;
        Throwable th2;
        SQLiteException e2;
        Cursor cursorRawQuery;
        l.a aVar3;
        Iterator it2;
        com.google.android.gms.internal.measurement.e5 e5Var2;
        List list4;
        Map map5;
        Integer numValueOf;
        List arrayList;
        x9 x9Var;
        l.a aVar4;
        Iterator it3;
        com.google.android.gms.internal.measurement.o4 o4Var;
        com.google.android.gms.internal.measurement.o4 o4VarA;
        l lVarW2;
        String str8;
        String strG;
        r rVarV;
        ?? rVar;
        long j;
        String strG2;
        Map mapEmptyMap;
        String str9;
        Iterator it4;
        int iIntValue2;
        Set set;
        Integer numValueOf2;
        boolean zK;
        ?? y9Var;
        String str10;
        l.a aVar5;
        SQLiteDatabase sQLiteDatabaseP;
        Throwable th3;
        Cursor cursor;
        SQLiteException e3;
        ?? r27;
        ?? r28;
        String[] strArr;
        String str11;
        Cursor cursorQuery2;
        ?? r29;
        Integer numValueOf3;
        List list5;
        ?? r210;
        List arrayList2;
        String str12;
        ArrayList arrayList3;
        Iterator it5;
        l lVarW3;
        String str13;
        ContentValues contentValues;
        SQLiteException e4;
        l.a aVar6;
        Iterator it6;
        String strD;
        Map mapEmptyMap2;
        Iterator it7;
        int iIntValue3;
        Set set2;
        Integer numValueOf4;
        Iterator it8;
        boolean zK2;
        com.google.android.gms.internal.measurement.n3 n3Var;
        Integer numValueOf5;
        aa aaVar;
        Integer numValueOf6;
        l lVarW4;
        String str14;
        l.a aVar7;
        ?? Query;
        Throwable th4;
        ?? r8;
        SQLiteException e5;
        ?? r9;
        Integer numValueOf7;
        List arrayList4;
        l.a aVar8;
        int i4;
        Throwable th5;
        SQLiteException e6;
        Cursor cursorQuery3;
        List arrayList5;
        String str15 = "current_results";
        a4.n.e(str);
        a4.n.i(list);
        a4.n.i(list2);
        this.d = str;
        this.e = new HashSet();
        this.f = new l.a();
        this.g = l;
        this.h = l2;
        Iterator it9 = list.iterator();
        while (true) {
            i = 0;
            i2 = 1;
            if (!it9.hasNext()) {
                z = false;
                break;
            }
            if ("_s".equals(((com.google.android.gms.internal.measurement.o4) it9.next()).G())) {
                z = true;
                break;
            }
        }
        ad.c();
        boolean zB = ((j5) this).a.z().B(this.d, c3.Y);
        ad.c();
        boolean zB2 = ((j5) this).a.z().B(this.d, c3.X);
        if (z) {
            l lVarW5 = ((v8) this).b.W();
            String str16 = this.d;
            lVarW5.i();
            lVarW5.h();
            a4.n.e(str16);
            ?? contentValues2 = new ContentValues();
            int i5 = 0;
            contentValues2.put("current_session_count", 0);
            try {
                ?? P2 = lVarW5.P();
                i5 = new String[]{str16};
                P2.update("events", contentValues2, "app_id = ?", i5);
                r4 = P2;
                r5 = i5;
            } catch (SQLiteException e7) {
                ((j5) lVarW5).a.b().r().c("Error resetting session-scoped event counts. appId", m3.z(str16), e7);
                r4 = "Error resetting session-scoped event counts. appId";
                r5 = i5;
            }
        }
        Map mapEmptyMap3 = Collections.emptyMap();
        String str17 = "Failed to merge filter. appId";
        String str18 = "Database error querying filters. appId";
        String str19 = "audience_id";
        ?? r10 = r4;
        r10 = r4;
        if (zB2 && zB) {
            l lVarW6 = ((v8) this).b.W();
            String str20 = this.d;
            a4.n.e(str20);
            l.a aVar9 = new l.a();
            try {
                try {
                    cursorQuery3 = lVarW6.P().query("event_filters", new String[]{"audience_id", "data"}, "app_id=?", new String[]{str20}, null, null, null);
                    try {
                        if (cursorQuery3.moveToFirst()) {
                            while (true) {
                                try {
                                    com.google.android.gms.internal.measurement.e3 e3Var = (com.google.android.gms.internal.measurement.e3) ((com.google.android.gms.internal.measurement.d3) j9.C(com.google.android.gms.internal.measurement.e3.A(), cursorQuery3.getBlob(i2))).n();
                                    if (e3Var.M()) {
                                        Integer numValueOf8 = Integer.valueOf(cursorQuery3.getInt(i));
                                        List list6 = (List) aVar9.get(numValueOf8);
                                        if (list6 == null) {
                                            arrayList5 = new ArrayList();
                                            aVar9.put(numValueOf8, arrayList5);
                                        } else {
                                            arrayList5 = list6;
                                        }
                                        arrayList5.add(e3Var);
                                    }
                                } catch (IOException e8) {
                                    ((j5) lVarW6).a.b().r().c("Failed to merge filter. appId", m3.z(str20), e8);
                                }
                                if (!cursorQuery3.moveToNext()) {
                                    break;
                                }
                                i = 0;
                                i2 = 1;
                            }
                            cursorQuery3.close();
                            map = aVar9;
                            r6 = aVar9;
                        } else {
                            mapEmptyMap3 = Collections.emptyMap();
                            cursorQuery3.close();
                            r10 = aVar9;
                            map = mapEmptyMap3;
                            r6 = r10;
                        }
                    } catch (SQLiteException e9) {
                        e6 = e9;
                        ((j5) lVarW6).a.b().r().c("Database error querying filters. appId", m3.z(str20), e6);
                        mapEmptyMap3 = Collections.emptyMap();
                        r10 = aVar9;
                        if (cursorQuery3 != null) {
                        }
                        map = mapEmptyMap3;
                        r6 = r10;
                        lVarW = ((v8) this).b.W();
                        str2 = this.d;
                        lVarW.i();
                        lVarW.h();
                        a4.n.e(str2);
                        try {
                            try {
                                str19 = "app_id=?";
                                cursorQuery = lVarW.P().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{str2}, null, null, null);
                                try {
                                    if (cursorQuery.moveToFirst()) {
                                        aVar8 = new l.a();
                                        while (true) {
                                            try {
                                                i4 = cursorQuery.getInt(0);
                                                try {
                                                    aVar8.put(Integer.valueOf(i4), (com.google.android.gms.internal.measurement.e5) ((com.google.android.gms.internal.measurement.d5) j9.C(com.google.android.gms.internal.measurement.e5.D(), cursorQuery.getBlob(1))).n());
                                                } catch (IOException e10) {
                                                    ((j5) lVarW).a.b().r().d("Failed to merge filter results. appId, audienceId, error", m3.z(str2), Integer.valueOf(i4), e10);
                                                }
                                                if (!cursorQuery.moveToNext()) {
                                                    break;
                                                }
                                                aVar8 = aVar8;
                                                str19 = str19;
                                            } catch (SQLiteException e11) {
                                                e = e11;
                                                ((j5) lVarW).a.b().r().c("Database error querying filter results. appId", m3.z(str2), e);
                                                Map mapEmptyMap4 = Collections.emptyMap();
                                                if (cursorQuery != null) {
                                                    cursorQuery.close();
                                                }
                                                map2 = mapEmptyMap4;
                                            }
                                        }
                                        cursorQuery.close();
                                        map2 = aVar8;
                                    } else {
                                        Map mapEmptyMap5 = Collections.emptyMap();
                                        cursorQuery.close();
                                        map2 = mapEmptyMap5;
                                        str19 = "audience_id";
                                    }
                                } catch (SQLiteException e12) {
                                    e = e12;
                                    str19 = "audience_id";
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                r7 = r6;
                                if (r7 != 0) {
                                    r7.close();
                                }
                                throw th;
                            }
                        } catch (SQLiteException e13) {
                            e = e13;
                            str19 = "audience_id";
                            cursorQuery = null;
                        } catch (Throwable th7) {
                            th = th7;
                            r7 = 0;
                            if (r7 != 0) {
                                r7.close();
                            }
                            throw th;
                        }
                        if (map2.isEmpty()) {
                            str5 = "Database error querying filters. appId";
                            str4 = "Failed to merge filter. appId";
                        } else {
                            HashSet hashSet = new HashSet(map2.keySet());
                            if (z) {
                                String str21 = this.d;
                                l lVarW7 = ((v8) this).b.W();
                                str7 = this.d;
                                lVarW7.i();
                                lVarW7.h();
                                a4.n.e(str7);
                                aVar2 = new l.a();
                                P = lVarW7.P();
                                try {
                                    try {
                                        cursorRawQuery = P.rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str7, str7});
                                        try {
                                            if (cursorRawQuery.moveToFirst()) {
                                                do {
                                                    numValueOf = Integer.valueOf(cursorRawQuery.getInt(0));
                                                    arrayList = (List) aVar2.get(numValueOf);
                                                    if (arrayList == null) {
                                                        arrayList = new ArrayList();
                                                        aVar2.put(numValueOf, arrayList);
                                                    }
                                                    arrayList.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                                                } while (cursorRawQuery.moveToNext());
                                            } else {
                                                aVar2 = Collections.emptyMap();
                                            }
                                        } catch (SQLiteException e14) {
                                            e2 = e14;
                                            ((j5) lVarW7).a.b().r().c("Database error querying scoped filters. appId", m3.z(str7), e2);
                                            aVar2 = Collections.emptyMap();
                                            if (cursorRawQuery != null) {
                                            }
                                            a4.n.e(str21);
                                            a4.n.i(map2);
                                            aVar3 = new l.a();
                                            if (!map2.isEmpty()) {
                                                it2 = map2.keySet().iterator();
                                                while (it2.hasNext()) {
                                                    int iIntValue4 = ((Integer) it2.next()).intValue();
                                                    Integer numValueOf9 = Integer.valueOf(iIntValue4);
                                                    e5Var2 = (com.google.android.gms.internal.measurement.e5) map2.get(numValueOf9);
                                                    list4 = (List) aVar2.get(numValueOf9);
                                                    if (list4 != null) {
                                                    }
                                                    map5 = aVar2;
                                                    aVar3.put(numValueOf9, e5Var2);
                                                    aVar2 = map5;
                                                    it2 = it2;
                                                    str18 = str18;
                                                }
                                            }
                                            str3 = str18;
                                            map3 = aVar3;
                                            it = hashSet.iterator();
                                            map4 = map;
                                            while (it.hasNext()) {
                                                iIntValue = ((Integer) it.next()).intValue();
                                                e5Var = (com.google.android.gms.internal.measurement.e5) map3.get(Integer.valueOf(iIntValue));
                                                bitSet = new BitSet();
                                                bitSet2 = new BitSet();
                                                aVar = new l.a();
                                                if (e5Var != null) {
                                                    for (com.google.android.gms.internal.measurement.m4 m4Var : e5Var.I()) {
                                                        if (m4Var.G()) {
                                                            Integer numValueOf10 = Integer.valueOf(m4Var.y());
                                                            if (m4Var.F()) {
                                                                lValueOf = Long.valueOf(m4Var.z());
                                                            } else {
                                                                lValueOf = null;
                                                            }
                                                            aVar.put(numValueOf10, lValueOf);
                                                        }
                                                    }
                                                }
                                                l.a aVar10 = new l.a();
                                                if (e5Var != null) {
                                                    for (com.google.android.gms.internal.measurement.g5 g5Var : e5Var.K()) {
                                                        if (!g5Var.H()) {
                                                        }
                                                    }
                                                }
                                                Map map6 = map3;
                                                if (e5Var != null) {
                                                    i3 = 0;
                                                    while (i3 < e5Var.B() * 64) {
                                                        if (j9.L(e5Var.L(), i3)) {
                                                            str6 = str17;
                                                            ((j5) this).a.b().v().c("Filter already evaluated. audience ID, filter ID", Integer.valueOf(iIntValue), Integer.valueOf(i3));
                                                            bitSet2.set(i3);
                                                            if (j9.L(e5Var.J(), i3)) {
                                                                bitSet.set(i3);
                                                            } else {
                                                                aVar.remove(Integer.valueOf(i3));
                                                            }
                                                        } else {
                                                            str6 = str17;
                                                            aVar.remove(Integer.valueOf(i3));
                                                        }
                                                        i3++;
                                                        str17 = str6;
                                                    }
                                                }
                                                String str22 = str17;
                                                Integer numValueOf11 = Integer.valueOf(iIntValue);
                                                com.google.android.gms.internal.measurement.e5 e5Var3 = (com.google.android.gms.internal.measurement.e5) map2.get(numValueOf11);
                                                if (!zB2) {
                                                }
                                                this.f.put(Integer.valueOf(iIntValue), new w9(this, this.d, e5Var3, bitSet, bitSet2, aVar, aVar10, null));
                                                str17 = str22;
                                                map4 = map4;
                                                map3 = map6;
                                                map2 = map2;
                                            }
                                            str4 = str17;
                                            str5 = str3;
                                            if (!list.isEmpty()) {
                                                x9Var = new x9(this, null);
                                                aVar4 = new l.a();
                                                it3 = list.iterator();
                                                while (it3.hasNext()) {
                                                    o4Var = (com.google.android.gms.internal.measurement.o4) it3.next();
                                                    o4VarA = x9Var.a(this.d, o4Var);
                                                    if (o4VarA != null) {
                                                        lVarW2 = ((v8) this).b.W();
                                                        str8 = this.d;
                                                        strG = o4VarA.G();
                                                        rVarV = lVarW2.V(str8, o4Var.G());
                                                        if (rVarV == null) {
                                                            ((j5) lVarW2).a.b().w().c("Event aggregate wasn't created during raw event logging. appId, event", m3.z(str8), ((j5) lVarW2).a.D().d(strG));
                                                            rVar = new r(str8, o4Var.G(), 1L, 1L, 1L, o4Var.B(), 0L, null, null, null, null);
                                                        } else {
                                                            rVar = new r(rVarV.a, rVarV.b, rVarV.c + 1, rVarV.d + 1, rVarV.e + 1, rVarV.f, rVarV.g, rVarV.h, rVarV.i, rVarV.j, rVarV.k);
                                                        }
                                                        ((v8) this).b.W().q(rVar);
                                                        j = ((r) rVar).c;
                                                        strG2 = o4VarA.G();
                                                        mapEmptyMap = (Map) aVar4.get(strG2);
                                                        if (mapEmptyMap == null) {
                                                            l lVarW8 = ((v8) this).b.W();
                                                            str10 = this.d;
                                                            lVarW8.i();
                                                            lVarW8.h();
                                                            a4.n.e(str10);
                                                            a4.n.e(strG2);
                                                            aVar5 = new l.a();
                                                            sQLiteDatabaseP = lVarW8.P();
                                                            try {
                                                                try {
                                                                    strArr = new String[2];
                                                                    str11 = str19;
                                                                    try {
                                                                        strArr[0] = str11;
                                                                        strArr[1] = "data";
                                                                        str9 = str15;
                                                                        try {
                                                                            cursorQuery2 = sQLiteDatabaseP.query("event_filters", strArr, "app_id=? AND event_name=?", new String[]{str10, strG2}, null, null, null);
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        if (cursorQuery2.moveToFirst()) {
                                                                                            str19 = str11;
                                                                                            rVar = rVar;
                                                                                            while (true) {
                                                                                                try {
                                                                                                    try {
                                                                                                        com.google.android.gms.internal.measurement.e3 e3Var2 = (com.google.android.gms.internal.measurement.e3) ((com.google.android.gms.internal.measurement.d3) j9.C(com.google.android.gms.internal.measurement.e3.A(), cursorQuery2.getBlob(1))).n();
                                                                                                        numValueOf3 = Integer.valueOf(cursorQuery2.getInt(0));
                                                                                                        list5 = (List) aVar5.get(numValueOf3);
                                                                                                        if (list5 == null) {
                                                                                                            r26 = rVar;
                                                                                                            arrayList2 = new ArrayList();
                                                                                                            aVar5.put(numValueOf3, arrayList2);
                                                                                                            r210 = r26;
                                                                                                        } else {
                                                                                                            r210 = rVar;
                                                                                                            arrayList2 = list5;
                                                                                                        }
                                                                                                        arrayList2.add(e3Var2);
                                                                                                        r29 = r210;
                                                                                                    } catch (IOException e15) {
                                                                                                        r29 = rVar;
                                                                                                        ((j5) lVarW8).a.b().r().c(str4, m3.z(str10), e15);
                                                                                                    }
                                                                                                    if (!cursorQuery2.moveToNext()) {
                                                                                                        break;
                                                                                                        break;
                                                                                                    }
                                                                                                    rVar = r29;
                                                                                                } catch (SQLiteException e16) {
                                                                                                    e3 = e16;
                                                                                                    r26 = rVar;
                                                                                                    cursor = cursorQuery2;
                                                                                                    r27 = r26;
                                                                                                    try {
                                                                                                        ((j5) lVarW8).a.b().r().c(str5, m3.z(str10), e3);
                                                                                                        mapEmptyMap = Collections.emptyMap();
                                                                                                        r28 = r27;
                                                                                                        if (cursor != null) {
                                                                                                            cursor.close();
                                                                                                            r28 = r27;
                                                                                                        }
                                                                                                    } catch (Throwable th8) {
                                                                                                        th3 = th8;
                                                                                                        if (cursor != null) {
                                                                                                            cursor.close();
                                                                                                        }
                                                                                                        throw th3;
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            cursorQuery2.close();
                                                                                            mapEmptyMap = aVar5;
                                                                                            r28 = r29;
                                                                                        } else {
                                                                                            str19 = str11;
                                                                                            r28 = rVar;
                                                                                            mapEmptyMap = Collections.emptyMap();
                                                                                            cursorQuery2.close();
                                                                                        }
                                                                                    } catch (SQLiteException e17) {
                                                                                        e3 = e17;
                                                                                        cursor = cursorQuery2;
                                                                                        r27 = r26;
                                                                                        try {
                                                                                            ((j5) lVarW8).a.b().r().c(str5, m3.z(str10), e3);
                                                                                            mapEmptyMap = Collections.emptyMap();
                                                                                            r28 = r27;
                                                                                            if (cursor != null) {
                                                                                                cursor.close();
                                                                                                r28 = r27;
                                                                                            }
                                                                                        } catch (Throwable th9) {
                                                                                            th3 = th9;
                                                                                            if (cursor != null) {
                                                                                                cursor.close();
                                                                                            }
                                                                                            throw th3;
                                                                                        }
                                                                                    }
                                                                                } catch (Throwable th10) {
                                                                                    th3 = th10;
                                                                                    cursor = cursorQuery2;
                                                                                    if (cursor != null) {
                                                                                        cursor.close();
                                                                                    }
                                                                                    throw th3;
                                                                                }
                                                                            } catch (SQLiteException e18) {
                                                                                e3 = e18;
                                                                                str19 = str11;
                                                                            }
                                                                        } catch (SQLiteException e19) {
                                                                            e3 = e19;
                                                                            str19 = str11;
                                                                            cursor = null;
                                                                            r27 = rVar;
                                                                            try {
                                                                                ((j5) lVarW8).a.b().r().c(str5, m3.z(str10), e3);
                                                                                mapEmptyMap = Collections.emptyMap();
                                                                                r28 = r27;
                                                                                if (cursor != null) {
                                                                                    cursor.close();
                                                                                    r28 = r27;
                                                                                }
                                                                                aVar4.put(strG2, mapEmptyMap);
                                                                                r26 = r28;
                                                                                it4 = mapEmptyMap.keySet().iterator();
                                                                                while (it4.hasNext()) {
                                                                                    iIntValue2 = ((Integer) it4.next()).intValue();
                                                                                    set = this.e;
                                                                                    numValueOf2 = Integer.valueOf(iIntValue2);
                                                                                    if (set.contains(numValueOf2)) {
                                                                                        ((j5) this).a.b().v().b("Skipping failed audience ID", numValueOf2);
                                                                                    } else {
                                                                                        zK = true;
                                                                                        for (com.google.android.gms.internal.measurement.e3 e3Var3 : (List) mapEmptyMap.get(numValueOf2)) {
                                                                                            y9Var = new y9(this, this.d, iIntValue2, e3Var3);
                                                                                            zK = y9Var.k(this.g, this.h, o4VarA, j, r26, o(iIntValue2, e3Var3.z()));
                                                                                            if (!zK) {
                                                                                                this.e.add(Integer.valueOf(iIntValue2));
                                                                                                break;
                                                                                            }
                                                                                            n(Integer.valueOf(iIntValue2)).c(y9Var);
                                                                                        }
                                                                                        if (!zK) {
                                                                                            this.e.add(Integer.valueOf(iIntValue2));
                                                                                        }
                                                                                    }
                                                                                }
                                                                                x9Var = x9Var;
                                                                                it3 = it3;
                                                                                str15 = str9;
                                                                            } catch (Throwable th11) {
                                                                                th3 = th11;
                                                                                if (cursor != null) {
                                                                                    cursor.close();
                                                                                }
                                                                                throw th3;
                                                                            }
                                                                        }
                                                                    } catch (SQLiteException e20) {
                                                                        e3 = e20;
                                                                        str19 = str11;
                                                                        str9 = str15;
                                                                        cursor = null;
                                                                        r27 = rVar;
                                                                        try {
                                                                            ((j5) lVarW8).a.b().r().c(str5, m3.z(str10), e3);
                                                                            mapEmptyMap = Collections.emptyMap();
                                                                            r28 = r27;
                                                                            if (cursor != null) {
                                                                                cursor.close();
                                                                                r28 = r27;
                                                                            }
                                                                            aVar4.put(strG2, mapEmptyMap);
                                                                            r26 = r28;
                                                                            it4 = mapEmptyMap.keySet().iterator();
                                                                            while (it4.hasNext()) {
                                                                                iIntValue2 = ((Integer) it4.next()).intValue();
                                                                                set = this.e;
                                                                                numValueOf2 = Integer.valueOf(iIntValue2);
                                                                                if (set.contains(numValueOf2)) {
                                                                                    ((j5) this).a.b().v().b("Skipping failed audience ID", numValueOf2);
                                                                                } else {
                                                                                    zK = true;
                                                                                    while (r5.hasNext()) {
                                                                                        y9Var = new y9(this, this.d, iIntValue2, e3Var3);
                                                                                        zK = y9Var.k(this.g, this.h, o4VarA, j, r26, o(iIntValue2, e3Var3.z()));
                                                                                        if (!zK) {
                                                                                            this.e.add(Integer.valueOf(iIntValue2));
                                                                                            break;
                                                                                        }
                                                                                        n(Integer.valueOf(iIntValue2)).c(y9Var);
                                                                                    }
                                                                                    if (!zK) {
                                                                                        this.e.add(Integer.valueOf(iIntValue2));
                                                                                    }
                                                                                }
                                                                            }
                                                                            x9Var = x9Var;
                                                                            it3 = it3;
                                                                            str15 = str9;
                                                                        } catch (Throwable th12) {
                                                                            th3 = th12;
                                                                            if (cursor != null) {
                                                                                cursor.close();
                                                                            }
                                                                            throw th3;
                                                                        }
                                                                    }
                                                                } catch (SQLiteException e21) {
                                                                    e3 = e21;
                                                                }
                                                                aVar4.put(strG2, mapEmptyMap);
                                                                r26 = r28;
                                                            } catch (Throwable th13) {
                                                                th3 = th13;
                                                                cursor = null;
                                                            }
                                                        } else {
                                                            r26 = rVar;
                                                            str9 = str15;
                                                        }
                                                        it4 = mapEmptyMap.keySet().iterator();
                                                        while (it4.hasNext()) {
                                                            iIntValue2 = ((Integer) it4.next()).intValue();
                                                            set = this.e;
                                                            numValueOf2 = Integer.valueOf(iIntValue2);
                                                            if (set.contains(numValueOf2)) {
                                                                ((j5) this).a.b().v().b("Skipping failed audience ID", numValueOf2);
                                                            } else {
                                                                zK = true;
                                                                while (r5.hasNext()) {
                                                                    y9Var = new y9(this, this.d, iIntValue2, e3Var3);
                                                                    zK = y9Var.k(this.g, this.h, o4VarA, j, r26, o(iIntValue2, e3Var3.z()));
                                                                    if (!zK) {
                                                                        this.e.add(Integer.valueOf(iIntValue2));
                                                                        break;
                                                                    }
                                                                    n(Integer.valueOf(iIntValue2)).c(y9Var);
                                                                }
                                                                if (!zK) {
                                                                    this.e.add(Integer.valueOf(iIntValue2));
                                                                }
                                                            }
                                                        }
                                                        x9Var = x9Var;
                                                        it3 = it3;
                                                        str15 = str9;
                                                    }
                                                }
                                            }
                                            str12 = str15;
                                            if (!list2.isEmpty()) {
                                                aVar6 = new l.a();
                                                it6 = list2.iterator();
                                                while (it6.hasNext()) {
                                                    com.google.android.gms.internal.measurement.i5 i5Var = (com.google.android.gms.internal.measurement.i5) it6.next();
                                                    strD = i5Var.D();
                                                    mapEmptyMap2 = (Map) aVar6.get(strD);
                                                    if (mapEmptyMap2 == null) {
                                                        lVarW4 = ((v8) this).b.W();
                                                        str14 = this.d;
                                                        lVarW4.i();
                                                        lVarW4.h();
                                                        a4.n.e(str14);
                                                        a4.n.e(strD);
                                                        aVar7 = new l.a();
                                                        Query = 2;
                                                        try {
                                                            try {
                                                                Query = lVarW4.P().query("property_filters", new String[]{str19, "data"}, "app_id=? AND property_name=?", new String[]{str14, strD}, null, null, null);
                                                                try {
                                                                    try {
                                                                        if (Query.moveToFirst()) {
                                                                            do {
                                                                                try {
                                                                                    com.google.android.gms.internal.measurement.n3 n3Var2 = (com.google.android.gms.internal.measurement.n3) ((com.google.android.gms.internal.measurement.m3) j9.C(com.google.android.gms.internal.measurement.n3.A(), Query.getBlob(1))).n();
                                                                                    numValueOf7 = Integer.valueOf(Query.getInt(0));
                                                                                    arrayList4 = (List) aVar7.get(numValueOf7);
                                                                                    if (arrayList4 == null) {
                                                                                        arrayList4 = new ArrayList();
                                                                                        aVar7.put(numValueOf7, arrayList4);
                                                                                    }
                                                                                    arrayList4.add(n3Var2);
                                                                                } catch (IOException e22) {
                                                                                    ((j5) lVarW4).a.b().r().c("Failed to merge filter", m3.z(str14), e22);
                                                                                }
                                                                            } while (Query.moveToNext());
                                                                            Query.close();
                                                                            mapEmptyMap2 = aVar7;
                                                                        } else {
                                                                            mapEmptyMap2 = Collections.emptyMap();
                                                                            r9 = Query;
                                                                            r9.close();
                                                                        }
                                                                    } catch (SQLiteException e23) {
                                                                        e5 = e23;
                                                                        ((j5) lVarW4).a.b().r().c(str5, m3.z(str14), e5);
                                                                        mapEmptyMap2 = Collections.emptyMap();
                                                                        r9 = Query;
                                                                        if (Query != 0) {
                                                                            r9.close();
                                                                        }
                                                                    }
                                                                } catch (SQLiteException e24) {
                                                                    e5 = e24;
                                                                }
                                                            } catch (Throwable th14) {
                                                                th4 = th14;
                                                                r8 = Query;
                                                                if (r8 != 0) {
                                                                    r8.close();
                                                                }
                                                                throw th4;
                                                            }
                                                        } catch (SQLiteException e25) {
                                                            e5 = e25;
                                                            Query = 0;
                                                        } catch (Throwable th15) {
                                                            th4 = th15;
                                                            r8 = 0;
                                                            if (r8 != 0) {
                                                                r8.close();
                                                            }
                                                            throw th4;
                                                        }
                                                        aVar6.put(strD, mapEmptyMap2);
                                                    }
                                                    it7 = mapEmptyMap2.keySet().iterator();
                                                    while (it7.hasNext()) {
                                                        iIntValue3 = ((Integer) it7.next()).intValue();
                                                        set2 = this.e;
                                                        numValueOf4 = Integer.valueOf(iIntValue3);
                                                        if (set2.contains(numValueOf4)) {
                                                            ((j5) this).a.b().v().b("Skipping failed audience ID", numValueOf4);
                                                            break;
                                                            break;
                                                        }
                                                        it8 = ((List) mapEmptyMap2.get(numValueOf4)).iterator();
                                                        zK2 = true;
                                                        while (true) {
                                                            if (it8.hasNext()) {
                                                                n3Var = (com.google.android.gms.internal.measurement.n3) it8.next();
                                                                if (Log.isLoggable(((j5) this).a.b().C(), 2)) {
                                                                    k3 k3VarV = ((j5) this).a.b().v();
                                                                    Integer numValueOf12 = Integer.valueOf(iIntValue3);
                                                                    if (n3Var.I()) {
                                                                        numValueOf6 = Integer.valueOf(n3Var.y());
                                                                    } else {
                                                                        numValueOf6 = null;
                                                                    }
                                                                    k3VarV.d("Evaluating filter. audience, filter, property", numValueOf12, numValueOf6, ((j5) this).a.D().f(n3Var.C()));
                                                                    ((j5) this).a.b().v().b("Filter definition", ((v8) this).b.g0().F(n3Var));
                                                                }
                                                                if (n3Var.I()) {
                                                                }
                                                                k3 k3VarW = ((j5) this).a.b().w();
                                                                Object objZ = m3.z(this.d);
                                                                if (n3Var.I()) {
                                                                    numValueOf5 = Integer.valueOf(n3Var.y());
                                                                } else {
                                                                    numValueOf5 = null;
                                                                }
                                                                k3VarW.c("Invalid property filter ID. appId, id", objZ, String.valueOf(numValueOf5));
                                                                this.e.add(Integer.valueOf(iIntValue3));
                                                            }
                                                            if (!zK2) {
                                                                this.e.add(Integer.valueOf(iIntValue3));
                                                            }
                                                            n(Integer.valueOf(iIntValue3)).c(aaVar);
                                                        }
                                                    }
                                                }
                                            }
                                            arrayList3 = new ArrayList();
                                            Set setKeySet = this.f.keySet();
                                            setKeySet.removeAll(this.e);
                                            it5 = setKeySet.iterator();
                                            while (it5.hasNext()) {
                                                int iIntValue5 = ((Integer) it5.next()).intValue();
                                                Map map7 = this.f;
                                                Integer numValueOf13 = Integer.valueOf(iIntValue5);
                                                w9 w9Var = (w9) map7.get(numValueOf13);
                                                a4.n.i(w9Var);
                                                com.google.android.gms.internal.measurement.k4 k4VarA = w9Var.a(iIntValue5);
                                                arrayList3.add(k4VarA);
                                                lVarW3 = ((v8) this).b.W();
                                                str13 = this.d;
                                                com.google.android.gms.internal.measurement.e5 e5VarB = k4VarA.B();
                                                lVarW3.i();
                                                lVarW3.h();
                                                a4.n.e(str13);
                                                a4.n.i(e5VarB);
                                                byte[] bArrJ = e5VarB.j();
                                                contentValues = new ContentValues();
                                                contentValues.put("app_id", str13);
                                                String str23 = str19;
                                                contentValues.put(str23, numValueOf13);
                                                String str24 = str12;
                                                contentValues.put(str24, bArrJ);
                                                try {
                                                    try {
                                                        if (lVarW3.P().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                                                            ((j5) lVarW3).a.b().r().b("Failed to insert filter results (got -1). appId", m3.z(str13));
                                                        }
                                                    } catch (SQLiteException e26) {
                                                        e4 = e26;
                                                        ((j5) lVarW3).a.b().r().c("Error storing filter results. appId", m3.z(str13), e4);
                                                    }
                                                } catch (SQLiteException e27) {
                                                    e4 = e27;
                                                }
                                                str12 = str24;
                                                str19 = str23;
                                            }
                                            return arrayList3;
                                        }
                                    } catch (Throwable th16) {
                                        th2 = th16;
                                        if (P != 0) {
                                            P.close();
                                        }
                                        throw th2;
                                    }
                                } catch (SQLiteException e28) {
                                    e2 = e28;
                                    cursorRawQuery = null;
                                } catch (Throwable th17) {
                                    th2 = th17;
                                    P = 0;
                                    if (P != 0) {
                                        P.close();
                                    }
                                    throw th2;
                                }
                                cursorRawQuery.close();
                                a4.n.e(str21);
                                a4.n.i(map2);
                                aVar3 = new l.a();
                                if (!map2.isEmpty()) {
                                    it2 = map2.keySet().iterator();
                                    while (it2.hasNext()) {
                                        int iIntValue6 = ((Integer) it2.next()).intValue();
                                        Integer numValueOf14 = Integer.valueOf(iIntValue6);
                                        e5Var2 = (com.google.android.gms.internal.measurement.e5) map2.get(numValueOf14);
                                        list4 = (List) aVar2.get(numValueOf14);
                                        if (list4 != null) {
                                        }
                                        map5 = aVar2;
                                        aVar3.put(numValueOf14, e5Var2);
                                        aVar2 = map5;
                                        it2 = it2;
                                        str18 = str18;
                                    }
                                }
                                str3 = str18;
                                map3 = aVar3;
                            } else {
                                str3 = "Database error querying filters. appId";
                                map3 = map2;
                            }
                            it = hashSet.iterator();
                            map4 = map;
                            while (it.hasNext()) {
                                iIntValue = ((Integer) it.next()).intValue();
                                e5Var = (com.google.android.gms.internal.measurement.e5) map3.get(Integer.valueOf(iIntValue));
                                bitSet = new BitSet();
                                bitSet2 = new BitSet();
                                aVar = new l.a();
                                if (e5Var != null) {
                                    while (r2.hasNext()) {
                                        if (m4Var.G()) {
                                            Integer numValueOf15 = Integer.valueOf(m4Var.y());
                                            if (m4Var.F()) {
                                                lValueOf = Long.valueOf(m4Var.z());
                                            } else {
                                                lValueOf = null;
                                            }
                                            aVar.put(numValueOf15, lValueOf);
                                        }
                                    }
                                }
                                l.a aVar11 = new l.a();
                                if (e5Var != null) {
                                    while (r2.hasNext()) {
                                        if (!g5Var.H()) {
                                        }
                                    }
                                }
                                Map map8 = map3;
                                if (e5Var != null) {
                                    i3 = 0;
                                    while (i3 < e5Var.B() * 64) {
                                        if (j9.L(e5Var.L(), i3)) {
                                            str6 = str17;
                                            ((j5) this).a.b().v().c("Filter already evaluated. audience ID, filter ID", Integer.valueOf(iIntValue), Integer.valueOf(i3));
                                            bitSet2.set(i3);
                                            if (j9.L(e5Var.J(), i3)) {
                                                bitSet.set(i3);
                                            } else {
                                                aVar.remove(Integer.valueOf(i3));
                                            }
                                        } else {
                                            str6 = str17;
                                            aVar.remove(Integer.valueOf(i3));
                                        }
                                        i3++;
                                        str17 = str6;
                                    }
                                }
                                String str25 = str17;
                                Integer numValueOf16 = Integer.valueOf(iIntValue);
                                com.google.android.gms.internal.measurement.e5 e5Var4 = (com.google.android.gms.internal.measurement.e5) map2.get(numValueOf16);
                                if (!zB2) {
                                }
                                this.f.put(Integer.valueOf(iIntValue), new w9(this, this.d, e5Var4, bitSet, bitSet2, aVar, aVar11, null));
                                str17 = str25;
                                map4 = map4;
                                map3 = map8;
                                map2 = map2;
                            }
                            str4 = str17;
                            str5 = str3;
                        }
                        if (!list.isEmpty()) {
                            x9Var = new x9(this, null);
                            aVar4 = new l.a();
                            it3 = list.iterator();
                            while (it3.hasNext()) {
                                o4Var = (com.google.android.gms.internal.measurement.o4) it3.next();
                                o4VarA = x9Var.a(this.d, o4Var);
                                if (o4VarA != null) {
                                    lVarW2 = ((v8) this).b.W();
                                    str8 = this.d;
                                    strG = o4VarA.G();
                                    rVarV = lVarW2.V(str8, o4Var.G());
                                    if (rVarV == null) {
                                        ((j5) lVarW2).a.b().w().c("Event aggregate wasn't created during raw event logging. appId, event", m3.z(str8), ((j5) lVarW2).a.D().d(strG));
                                        rVar = new r(str8, o4Var.G(), 1L, 1L, 1L, o4Var.B(), 0L, null, null, null, null);
                                    } else {
                                        rVar = new r(rVarV.a, rVarV.b, rVarV.c + 1, rVarV.d + 1, rVarV.e + 1, rVarV.f, rVarV.g, rVarV.h, rVarV.i, rVarV.j, rVarV.k);
                                    }
                                    ((v8) this).b.W().q(rVar);
                                    j = ((r) rVar).c;
                                    strG2 = o4VarA.G();
                                    mapEmptyMap = (Map) aVar4.get(strG2);
                                    if (mapEmptyMap == null) {
                                        l lVarW9 = ((v8) this).b.W();
                                        str10 = this.d;
                                        lVarW9.i();
                                        lVarW9.h();
                                        a4.n.e(str10);
                                        a4.n.e(strG2);
                                        aVar5 = new l.a();
                                        sQLiteDatabaseP = lVarW9.P();
                                        try {
                                            try {
                                                strArr = new String[2];
                                                str11 = str19;
                                                try {
                                                    strArr[0] = str11;
                                                    strArr[1] = "data";
                                                    str9 = str15;
                                                    try {
                                                        cursorQuery2 = sQLiteDatabaseP.query("event_filters", strArr, "app_id=? AND event_name=?", new String[]{str10, strG2}, null, null, null);
                                                        try {
                                                            try {
                                                                try {
                                                                    if (cursorQuery2.moveToFirst()) {
                                                                        str19 = str11;
                                                                        rVar = rVar;
                                                                        while (true) {
                                                                            try {
                                                                                try {
                                                                                    com.google.android.gms.internal.measurement.e3 e3Var4 = (com.google.android.gms.internal.measurement.e3) ((com.google.android.gms.internal.measurement.d3) j9.C(com.google.android.gms.internal.measurement.e3.A(), cursorQuery2.getBlob(1))).n();
                                                                                    numValueOf3 = Integer.valueOf(cursorQuery2.getInt(0));
                                                                                    list5 = (List) aVar5.get(numValueOf3);
                                                                                    if (list5 == null) {
                                                                                        r26 = rVar;
                                                                                        arrayList2 = new ArrayList();
                                                                                        aVar5.put(numValueOf3, arrayList2);
                                                                                        r210 = r26;
                                                                                    } else {
                                                                                        r210 = rVar;
                                                                                        arrayList2 = list5;
                                                                                    }
                                                                                    arrayList2.add(e3Var4);
                                                                                    r29 = r210;
                                                                                } catch (IOException e110) {
                                                                                    r29 = rVar;
                                                                                    ((j5) lVarW9).a.b().r().c(str4, m3.z(str10), e110);
                                                                                }
                                                                                if (!cursorQuery2.moveToNext()) {
                                                                                    break;
                                                                                    break;
                                                                                }
                                                                                rVar = r29;
                                                                            } catch (SQLiteException e111) {
                                                                                e3 = e111;
                                                                                r26 = rVar;
                                                                                cursor = cursorQuery2;
                                                                                r27 = r26;
                                                                                try {
                                                                                    ((j5) lVarW9).a.b().r().c(str5, m3.z(str10), e3);
                                                                                    mapEmptyMap = Collections.emptyMap();
                                                                                    r28 = r27;
                                                                                    if (cursor != null) {
                                                                                        cursor.close();
                                                                                        r28 = r27;
                                                                                    }
                                                                                } catch (Throwable th18) {
                                                                                    th3 = th18;
                                                                                    if (cursor != null) {
                                                                                        cursor.close();
                                                                                    }
                                                                                    throw th3;
                                                                                }
                                                                            }
                                                                        }
                                                                        cursorQuery2.close();
                                                                        mapEmptyMap = aVar5;
                                                                        r28 = r29;
                                                                    } else {
                                                                        str19 = str11;
                                                                        r28 = rVar;
                                                                        mapEmptyMap = Collections.emptyMap();
                                                                        cursorQuery2.close();
                                                                    }
                                                                } catch (SQLiteException e112) {
                                                                    e3 = e112;
                                                                    cursor = cursorQuery2;
                                                                    r27 = r26;
                                                                    try {
                                                                        ((j5) lVarW9).a.b().r().c(str5, m3.z(str10), e3);
                                                                        mapEmptyMap = Collections.emptyMap();
                                                                        r28 = r27;
                                                                        if (cursor != null) {
                                                                            cursor.close();
                                                                            r28 = r27;
                                                                        }
                                                                    } catch (Throwable th19) {
                                                                        th3 = th19;
                                                                        if (cursor != null) {
                                                                            cursor.close();
                                                                        }
                                                                        throw th3;
                                                                    }
                                                                }
                                                            } catch (Throwable th110) {
                                                                th3 = th110;
                                                                cursor = cursorQuery2;
                                                                if (cursor != null) {
                                                                    cursor.close();
                                                                }
                                                                throw th3;
                                                            }
                                                        } catch (SQLiteException e113) {
                                                            e3 = e113;
                                                            str19 = str11;
                                                        }
                                                    } catch (SQLiteException e114) {
                                                        e3 = e114;
                                                        str19 = str11;
                                                        cursor = null;
                                                        r27 = rVar;
                                                        try {
                                                            ((j5) lVarW9).a.b().r().c(str5, m3.z(str10), e3);
                                                            mapEmptyMap = Collections.emptyMap();
                                                            r28 = r27;
                                                            if (cursor != null) {
                                                                cursor.close();
                                                                r28 = r27;
                                                            }
                                                            aVar4.put(strG2, mapEmptyMap);
                                                            r26 = r28;
                                                            it4 = mapEmptyMap.keySet().iterator();
                                                            while (it4.hasNext()) {
                                                                iIntValue2 = ((Integer) it4.next()).intValue();
                                                                set = this.e;
                                                                numValueOf2 = Integer.valueOf(iIntValue2);
                                                                if (set.contains(numValueOf2)) {
                                                                    ((j5) this).a.b().v().b("Skipping failed audience ID", numValueOf2);
                                                                } else {
                                                                    zK = true;
                                                                    for (com.google.android.gms.internal.measurement.e3 e3Var5 : (List) mapEmptyMap.get(numValueOf2)) {
                                                                        y9Var = new y9(this, this.d, iIntValue2, e3Var5);
                                                                        zK = y9Var.k(this.g, this.h, o4VarA, j, r26, o(iIntValue2, e3Var5.z()));
                                                                        if (!zK) {
                                                                            this.e.add(Integer.valueOf(iIntValue2));
                                                                            break;
                                                                        }
                                                                        n(Integer.valueOf(iIntValue2)).c(y9Var);
                                                                    }
                                                                    if (!zK) {
                                                                        this.e.add(Integer.valueOf(iIntValue2));
                                                                    }
                                                                }
                                                            }
                                                            x9Var = x9Var;
                                                            it3 = it3;
                                                            str15 = str9;
                                                        } catch (Throwable th111) {
                                                            th3 = th111;
                                                            if (cursor != null) {
                                                                cursor.close();
                                                            }
                                                            throw th3;
                                                        }
                                                    }
                                                } catch (SQLiteException e29) {
                                                    e3 = e29;
                                                    str19 = str11;
                                                    str9 = str15;
                                                    cursor = null;
                                                    r27 = rVar;
                                                    try {
                                                        ((j5) lVarW9).a.b().r().c(str5, m3.z(str10), e3);
                                                        mapEmptyMap = Collections.emptyMap();
                                                        r28 = r27;
                                                        if (cursor != null) {
                                                            cursor.close();
                                                            r28 = r27;
                                                        }
                                                        aVar4.put(strG2, mapEmptyMap);
                                                        r26 = r28;
                                                        it4 = mapEmptyMap.keySet().iterator();
                                                        while (it4.hasNext()) {
                                                            iIntValue2 = ((Integer) it4.next()).intValue();
                                                            set = this.e;
                                                            numValueOf2 = Integer.valueOf(iIntValue2);
                                                            if (set.contains(numValueOf2)) {
                                                                ((j5) this).a.b().v().b("Skipping failed audience ID", numValueOf2);
                                                            } else {
                                                                zK = true;
                                                                while (r5.hasNext()) {
                                                                    y9Var = new y9(this, this.d, iIntValue2, e3Var5);
                                                                    zK = y9Var.k(this.g, this.h, o4VarA, j, r26, o(iIntValue2, e3Var5.z()));
                                                                    if (!zK) {
                                                                        this.e.add(Integer.valueOf(iIntValue2));
                                                                        break;
                                                                    }
                                                                    n(Integer.valueOf(iIntValue2)).c(y9Var);
                                                                }
                                                                if (!zK) {
                                                                    this.e.add(Integer.valueOf(iIntValue2));
                                                                }
                                                            }
                                                        }
                                                        x9Var = x9Var;
                                                        it3 = it3;
                                                        str15 = str9;
                                                    } catch (Throwable th112) {
                                                        th3 = th112;
                                                        if (cursor != null) {
                                                            cursor.close();
                                                        }
                                                        throw th3;
                                                    }
                                                }
                                            } catch (SQLiteException e210) {
                                                e3 = e210;
                                            }
                                            aVar4.put(strG2, mapEmptyMap);
                                            r26 = r28;
                                        } catch (Throwable th113) {
                                            th3 = th113;
                                            cursor = null;
                                        }
                                    } else {
                                        r26 = rVar;
                                        str9 = str15;
                                    }
                                    it4 = mapEmptyMap.keySet().iterator();
                                    while (it4.hasNext()) {
                                        iIntValue2 = ((Integer) it4.next()).intValue();
                                        set = this.e;
                                        numValueOf2 = Integer.valueOf(iIntValue2);
                                        if (set.contains(numValueOf2)) {
                                            ((j5) this).a.b().v().b("Skipping failed audience ID", numValueOf2);
                                        } else {
                                            zK = true;
                                            while (r5.hasNext()) {
                                                y9Var = new y9(this, this.d, iIntValue2, e3Var5);
                                                zK = y9Var.k(this.g, this.h, o4VarA, j, r26, o(iIntValue2, e3Var5.z()));
                                                if (!zK) {
                                                    this.e.add(Integer.valueOf(iIntValue2));
                                                    break;
                                                }
                                                n(Integer.valueOf(iIntValue2)).c(y9Var);
                                            }
                                            if (!zK) {
                                                this.e.add(Integer.valueOf(iIntValue2));
                                            }
                                        }
                                    }
                                    x9Var = x9Var;
                                    it3 = it3;
                                    str15 = str9;
                                }
                            }
                        }
                        str12 = str15;
                        if (!list2.isEmpty()) {
                            aVar6 = new l.a();
                            it6 = list2.iterator();
                            while (it6.hasNext()) {
                                com.google.android.gms.internal.measurement.i5 i5Var2 = (com.google.android.gms.internal.measurement.i5) it6.next();
                                strD = i5Var2.D();
                                mapEmptyMap2 = (Map) aVar6.get(strD);
                                if (mapEmptyMap2 == null) {
                                    lVarW4 = ((v8) this).b.W();
                                    str14 = this.d;
                                    lVarW4.i();
                                    lVarW4.h();
                                    a4.n.e(str14);
                                    a4.n.e(strD);
                                    aVar7 = new l.a();
                                    Query = 2;
                                    try {
                                        try {
                                            Query = lVarW4.P().query("property_filters", new String[]{str19, "data"}, "app_id=? AND property_name=?", new String[]{str14, strD}, null, null, null);
                                            try {
                                                try {
                                                    if (Query.moveToFirst()) {
                                                        do {
                                                            try {
                                                                com.google.android.gms.internal.measurement.n3 n3Var3 = (com.google.android.gms.internal.measurement.n3) ((com.google.android.gms.internal.measurement.m3) j9.C(com.google.android.gms.internal.measurement.n3.A(), Query.getBlob(1))).n();
                                                                numValueOf7 = Integer.valueOf(Query.getInt(0));
                                                                arrayList4 = (List) aVar7.get(numValueOf7);
                                                                if (arrayList4 == null) {
                                                                    arrayList4 = new ArrayList();
                                                                    aVar7.put(numValueOf7, arrayList4);
                                                                }
                                                                arrayList4.add(n3Var3);
                                                            } catch (IOException e211) {
                                                                ((j5) lVarW4).a.b().r().c("Failed to merge filter", m3.z(str14), e211);
                                                            }
                                                        } while (Query.moveToNext());
                                                        Query.close();
                                                        mapEmptyMap2 = aVar7;
                                                    } else {
                                                        mapEmptyMap2 = Collections.emptyMap();
                                                        r9 = Query;
                                                        r9.close();
                                                    }
                                                } catch (SQLiteException e212) {
                                                    e5 = e212;
                                                    ((j5) lVarW4).a.b().r().c(str5, m3.z(str14), e5);
                                                    mapEmptyMap2 = Collections.emptyMap();
                                                    r9 = Query;
                                                    if (Query != 0) {
                                                        r9.close();
                                                    }
                                                }
                                            } catch (SQLiteException e213) {
                                                e5 = e213;
                                            }
                                        } catch (Throwable th114) {
                                            th4 = th114;
                                            r8 = Query;
                                            if (r8 != 0) {
                                                r8.close();
                                            }
                                            throw th4;
                                        }
                                    } catch (SQLiteException e214) {
                                        e5 = e214;
                                        Query = 0;
                                    } catch (Throwable th115) {
                                        th4 = th115;
                                        r8 = 0;
                                        if (r8 != 0) {
                                            r8.close();
                                        }
                                        throw th4;
                                    }
                                    aVar6.put(strD, mapEmptyMap2);
                                }
                                it7 = mapEmptyMap2.keySet().iterator();
                                while (it7.hasNext()) {
                                    iIntValue3 = ((Integer) it7.next()).intValue();
                                    set2 = this.e;
                                    numValueOf4 = Integer.valueOf(iIntValue3);
                                    if (set2.contains(numValueOf4)) {
                                        ((j5) this).a.b().v().b("Skipping failed audience ID", numValueOf4);
                                        break;
                                        break;
                                    }
                                    it8 = ((List) mapEmptyMap2.get(numValueOf4)).iterator();
                                    zK2 = true;
                                    while (true) {
                                        if (it8.hasNext()) {
                                            n3Var = (com.google.android.gms.internal.measurement.n3) it8.next();
                                            if (Log.isLoggable(((j5) this).a.b().C(), 2)) {
                                                k3 k3VarV2 = ((j5) this).a.b().v();
                                                Integer numValueOf17 = Integer.valueOf(iIntValue3);
                                                if (n3Var.I()) {
                                                    numValueOf6 = Integer.valueOf(n3Var.y());
                                                } else {
                                                    numValueOf6 = null;
                                                }
                                                k3VarV2.d("Evaluating filter. audience, filter, property", numValueOf17, numValueOf6, ((j5) this).a.D().f(n3Var.C()));
                                                ((j5) this).a.b().v().b("Filter definition", ((v8) this).b.g0().F(n3Var));
                                            }
                                            if (n3Var.I()) {
                                            }
                                            k3 k3VarW2 = ((j5) this).a.b().w();
                                            Object objZ2 = m3.z(this.d);
                                            if (n3Var.I()) {
                                                numValueOf5 = Integer.valueOf(n3Var.y());
                                            } else {
                                                numValueOf5 = null;
                                            }
                                            k3VarW2.c("Invalid property filter ID. appId, id", objZ2, String.valueOf(numValueOf5));
                                            this.e.add(Integer.valueOf(iIntValue3));
                                        }
                                        if (!zK2) {
                                            this.e.add(Integer.valueOf(iIntValue3));
                                        }
                                        n(Integer.valueOf(iIntValue3)).c(aaVar);
                                    }
                                }
                            }
                        }
                        arrayList3 = new ArrayList();
                        Set setKeySet2 = this.f.keySet();
                        setKeySet2.removeAll(this.e);
                        it5 = setKeySet2.iterator();
                        while (it5.hasNext()) {
                            int iIntValue7 = ((Integer) it5.next()).intValue();
                            Map map9 = this.f;
                            Integer numValueOf18 = Integer.valueOf(iIntValue7);
                            w9 w9Var2 = (w9) map9.get(numValueOf18);
                            a4.n.i(w9Var2);
                            com.google.android.gms.internal.measurement.k4 k4VarA2 = w9Var2.a(iIntValue7);
                            arrayList3.add(k4VarA2);
                            lVarW3 = ((v8) this).b.W();
                            str13 = this.d;
                            com.google.android.gms.internal.measurement.e5 e5VarB2 = k4VarA2.B();
                            lVarW3.i();
                            lVarW3.h();
                            a4.n.e(str13);
                            a4.n.i(e5VarB2);
                            byte[] bArrJ2 = e5VarB2.j();
                            contentValues = new ContentValues();
                            contentValues.put("app_id", str13);
                            String str26 = str19;
                            contentValues.put(str26, numValueOf18);
                            String str27 = str12;
                            contentValues.put(str27, bArrJ2);
                            try {
                                try {
                                    if (lVarW3.P().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                                        ((j5) lVarW3).a.b().r().b("Failed to insert filter results (got -1). appId", m3.z(str13));
                                    }
                                } catch (SQLiteException e215) {
                                    e4 = e215;
                                    ((j5) lVarW3).a.b().r().c("Error storing filter results. appId", m3.z(str13), e4);
                                }
                            } catch (SQLiteException e216) {
                                e4 = e216;
                            }
                            str12 = str27;
                            str19 = str26;
                        }
                        return arrayList3;
                    }
                } catch (Throwable th20) {
                    th5 = th20;
                    if (r5 != 0) {
                        r5.close();
                    }
                    throw th5;
                }
            } catch (SQLiteException e30) {
                e6 = e30;
                cursorQuery3 = null;
            } catch (Throwable th21) {
                th5 = th21;
                r5 = 0;
                if (r5 != 0) {
                    r5.close();
                }
                throw th5;
            }
        } else {
            map = mapEmptyMap3;
            r6 = r10;
        }
        lVarW = ((v8) this).b.W();
        str2 = this.d;
        lVarW.i();
        lVarW.h();
        a4.n.e(str2);
        try {
            try {
                str19 = "app_id=?";
                cursorQuery = lVarW.P().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{str2}, null, null, null);
                try {
                    if (cursorQuery.moveToFirst()) {
                        Map mapEmptyMap6 = Collections.emptyMap();
                        cursorQuery.close();
                        map2 = mapEmptyMap6;
                        str19 = "audience_id";
                    } else {
                        aVar8 = new l.a();
                        while (true) {
                            try {
                                i4 = cursorQuery.getInt(0);
                                try {
                                    aVar8.put(Integer.valueOf(i4), (com.google.android.gms.internal.measurement.e5) ((com.google.android.gms.internal.measurement.d5) j9.C(com.google.android.gms.internal.measurement.e5.D(), cursorQuery.getBlob(1))).n());
                                } catch (IOException e115) {
                                    ((j5) lVarW).a.b().r().d("Failed to merge filter results. appId, audienceId, error", m3.z(str2), Integer.valueOf(i4), e115);
                                }
                                if (!cursorQuery.moveToNext()) {
                                    break;
                                    break;
                                }
                                aVar8 = aVar8;
                                str19 = str19;
                            } catch (SQLiteException e116) {
                                e = e116;
                                ((j5) lVarW).a.b().r().c("Database error querying filter results. appId", m3.z(str2), e);
                                Map mapEmptyMap7 = Collections.emptyMap();
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                                map2 = mapEmptyMap7;
                            }
                        }
                        cursorQuery.close();
                        map2 = aVar8;
                    }
                } catch (SQLiteException e117) {
                    e = e117;
                    str19 = "audience_id";
                }
            } catch (Throwable th22) {
                th = th22;
                r7 = r6;
                if (r7 != 0) {
                    r7.close();
                }
                throw th;
            }
        } catch (SQLiteException e118) {
            e = e118;
            str19 = "audience_id";
            cursorQuery = null;
        } catch (Throwable th23) {
            th = th23;
            r7 = 0;
            if (r7 != 0) {
                r7.close();
            }
            throw th;
        }
        if (map2.isEmpty()) {
            str5 = "Database error querying filters. appId";
            str4 = "Failed to merge filter. appId";
        } else {
            HashSet hashSet2 = new HashSet(map2.keySet());
            if (z) {
                String str28 = this.d;
                l lVarW10 = ((v8) this).b.W();
                str7 = this.d;
                lVarW10.i();
                lVarW10.h();
                a4.n.e(str7);
                aVar2 = new l.a();
                P = lVarW10.P();
                try {
                    try {
                        cursorRawQuery = P.rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str7, str7});
                        try {
                            if (cursorRawQuery.moveToFirst()) {
                                do {
                                    numValueOf = Integer.valueOf(cursorRawQuery.getInt(0));
                                    arrayList = (List) aVar2.get(numValueOf);
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                        aVar2.put(numValueOf, arrayList);
                                    }
                                    arrayList.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                                } while (cursorRawQuery.moveToNext());
                            } else {
                                aVar2 = Collections.emptyMap();
                            }
                        } catch (SQLiteException e119) {
                            e2 = e119;
                            ((j5) lVarW10).a.b().r().c("Database error querying scoped filters. appId", m3.z(str7), e2);
                            aVar2 = Collections.emptyMap();
                            if (cursorRawQuery != null) {
                            }
                            a4.n.e(str28);
                            a4.n.i(map2);
                            aVar3 = new l.a();
                            if (!map2.isEmpty()) {
                                it2 = map2.keySet().iterator();
                                while (it2.hasNext()) {
                                    int iIntValue8 = ((Integer) it2.next()).intValue();
                                    Integer numValueOf19 = Integer.valueOf(iIntValue8);
                                    e5Var2 = (com.google.android.gms.internal.measurement.e5) map2.get(numValueOf19);
                                    list4 = (List) aVar2.get(numValueOf19);
                                    if (list4 != null) {
                                    }
                                    map5 = aVar2;
                                    aVar3.put(numValueOf19, e5Var2);
                                    aVar2 = map5;
                                    it2 = it2;
                                    str18 = str18;
                                }
                            }
                            str3 = str18;
                            map3 = aVar3;
                            it = hashSet2.iterator();
                            map4 = map;
                            while (it.hasNext()) {
                                iIntValue = ((Integer) it.next()).intValue();
                                e5Var = (com.google.android.gms.internal.measurement.e5) map3.get(Integer.valueOf(iIntValue));
                                bitSet = new BitSet();
                                bitSet2 = new BitSet();
                                aVar = new l.a();
                                if (e5Var != null) {
                                    for (com.google.android.gms.internal.measurement.m4 m4Var2 : e5Var.I()) {
                                        if (m4Var2.G()) {
                                            Integer numValueOf110 = Integer.valueOf(m4Var2.y());
                                            if (m4Var2.F()) {
                                                lValueOf = Long.valueOf(m4Var2.z());
                                            } else {
                                                lValueOf = null;
                                            }
                                            aVar.put(numValueOf110, lValueOf);
                                        }
                                    }
                                }
                                l.a aVar12 = new l.a();
                                if (e5Var != null) {
                                    for (com.google.android.gms.internal.measurement.g5 g5Var2 : e5Var.K()) {
                                        if (!g5Var2.H()) {
                                        }
                                    }
                                }
                                Map map10 = map3;
                                if (e5Var != null) {
                                    i3 = 0;
                                    while (i3 < e5Var.B() * 64) {
                                        if (j9.L(e5Var.L(), i3)) {
                                            str6 = str17;
                                            ((j5) this).a.b().v().c("Filter already evaluated. audience ID, filter ID", Integer.valueOf(iIntValue), Integer.valueOf(i3));
                                            bitSet2.set(i3);
                                            if (j9.L(e5Var.J(), i3)) {
                                                bitSet.set(i3);
                                            } else {
                                                aVar.remove(Integer.valueOf(i3));
                                            }
                                        } else {
                                            str6 = str17;
                                            aVar.remove(Integer.valueOf(i3));
                                        }
                                        i3++;
                                        str17 = str6;
                                    }
                                }
                                String str29 = str17;
                                Integer numValueOf111 = Integer.valueOf(iIntValue);
                                com.google.android.gms.internal.measurement.e5 e5Var5 = (com.google.android.gms.internal.measurement.e5) map2.get(numValueOf111);
                                if (!zB2) {
                                }
                                this.f.put(Integer.valueOf(iIntValue), new w9(this, this.d, e5Var5, bitSet, bitSet2, aVar, aVar12, null));
                                str17 = str29;
                                map4 = map4;
                                map3 = map10;
                                map2 = map2;
                            }
                            str4 = str17;
                            str5 = str3;
                            if (!list.isEmpty()) {
                                x9Var = new x9(this, null);
                                aVar4 = new l.a();
                                it3 = list.iterator();
                                while (it3.hasNext()) {
                                    o4Var = (com.google.android.gms.internal.measurement.o4) it3.next();
                                    o4VarA = x9Var.a(this.d, o4Var);
                                    if (o4VarA != null) {
                                        lVarW2 = ((v8) this).b.W();
                                        str8 = this.d;
                                        strG = o4VarA.G();
                                        rVarV = lVarW2.V(str8, o4Var.G());
                                        if (rVarV == null) {
                                            ((j5) lVarW2).a.b().w().c("Event aggregate wasn't created during raw event logging. appId, event", m3.z(str8), ((j5) lVarW2).a.D().d(strG));
                                            rVar = new r(str8, o4Var.G(), 1L, 1L, 1L, o4Var.B(), 0L, null, null, null, null);
                                        } else {
                                            rVar = new r(rVarV.a, rVarV.b, rVarV.c + 1, rVarV.d + 1, rVarV.e + 1, rVarV.f, rVarV.g, rVarV.h, rVarV.i, rVarV.j, rVarV.k);
                                        }
                                        ((v8) this).b.W().q(rVar);
                                        j = ((r) rVar).c;
                                        strG2 = o4VarA.G();
                                        mapEmptyMap = (Map) aVar4.get(strG2);
                                        if (mapEmptyMap == null) {
                                            l lVarW11 = ((v8) this).b.W();
                                            str10 = this.d;
                                            lVarW11.i();
                                            lVarW11.h();
                                            a4.n.e(str10);
                                            a4.n.e(strG2);
                                            aVar5 = new l.a();
                                            sQLiteDatabaseP = lVarW11.P();
                                            try {
                                                try {
                                                    strArr = new String[2];
                                                    str11 = str19;
                                                    try {
                                                        strArr[0] = str11;
                                                        strArr[1] = "data";
                                                        str9 = str15;
                                                        try {
                                                            cursorQuery2 = sQLiteDatabaseP.query("event_filters", strArr, "app_id=? AND event_name=?", new String[]{str10, strG2}, null, null, null);
                                                            try {
                                                                try {
                                                                    try {
                                                                        if (cursorQuery2.moveToFirst()) {
                                                                            str19 = str11;
                                                                            rVar = rVar;
                                                                            while (true) {
                                                                                try {
                                                                                    try {
                                                                                        com.google.android.gms.internal.measurement.e3 e3Var6 = (com.google.android.gms.internal.measurement.e3) ((com.google.android.gms.internal.measurement.d3) j9.C(com.google.android.gms.internal.measurement.e3.A(), cursorQuery2.getBlob(1))).n();
                                                                                        numValueOf3 = Integer.valueOf(cursorQuery2.getInt(0));
                                                                                        list5 = (List) aVar5.get(numValueOf3);
                                                                                        if (list5 == null) {
                                                                                            r26 = rVar;
                                                                                            arrayList2 = new ArrayList();
                                                                                            aVar5.put(numValueOf3, arrayList2);
                                                                                            r210 = r26;
                                                                                        } else {
                                                                                            r210 = rVar;
                                                                                            arrayList2 = list5;
                                                                                        }
                                                                                        arrayList2.add(e3Var6);
                                                                                        r29 = r210;
                                                                                    } catch (IOException e1110) {
                                                                                        r29 = rVar;
                                                                                        ((j5) lVarW11).a.b().r().c(str4, m3.z(str10), e1110);
                                                                                    }
                                                                                    if (!cursorQuery2.moveToNext()) {
                                                                                        break;
                                                                                        break;
                                                                                    }
                                                                                    rVar = r29;
                                                                                } catch (SQLiteException e1111) {
                                                                                    e3 = e1111;
                                                                                    r26 = rVar;
                                                                                    cursor = cursorQuery2;
                                                                                    r27 = r26;
                                                                                    try {
                                                                                        ((j5) lVarW11).a.b().r().c(str5, m3.z(str10), e3);
                                                                                        mapEmptyMap = Collections.emptyMap();
                                                                                        r28 = r27;
                                                                                        if (cursor != null) {
                                                                                            cursor.close();
                                                                                            r28 = r27;
                                                                                        }
                                                                                    } catch (Throwable th116) {
                                                                                        th3 = th116;
                                                                                        if (cursor != null) {
                                                                                            cursor.close();
                                                                                        }
                                                                                        throw th3;
                                                                                    }
                                                                                }
                                                                            }
                                                                            cursorQuery2.close();
                                                                            mapEmptyMap = aVar5;
                                                                            r28 = r29;
                                                                        } else {
                                                                            str19 = str11;
                                                                            r28 = rVar;
                                                                            mapEmptyMap = Collections.emptyMap();
                                                                            cursorQuery2.close();
                                                                        }
                                                                    } catch (SQLiteException e1112) {
                                                                        e3 = e1112;
                                                                        cursor = cursorQuery2;
                                                                        r27 = r26;
                                                                        try {
                                                                            ((j5) lVarW11).a.b().r().c(str5, m3.z(str10), e3);
                                                                            mapEmptyMap = Collections.emptyMap();
                                                                            r28 = r27;
                                                                            if (cursor != null) {
                                                                                cursor.close();
                                                                                r28 = r27;
                                                                            }
                                                                        } catch (Throwable th117) {
                                                                            th3 = th117;
                                                                            if (cursor != null) {
                                                                                cursor.close();
                                                                            }
                                                                            throw th3;
                                                                        }
                                                                    }
                                                                } catch (Throwable th118) {
                                                                    th3 = th118;
                                                                    cursor = cursorQuery2;
                                                                    if (cursor != null) {
                                                                        cursor.close();
                                                                    }
                                                                    throw th3;
                                                                }
                                                            } catch (SQLiteException e1113) {
                                                                e3 = e1113;
                                                                str19 = str11;
                                                            }
                                                        } catch (SQLiteException e1114) {
                                                            e3 = e1114;
                                                            str19 = str11;
                                                            cursor = null;
                                                            r27 = rVar;
                                                            try {
                                                                ((j5) lVarW11).a.b().r().c(str5, m3.z(str10), e3);
                                                                mapEmptyMap = Collections.emptyMap();
                                                                r28 = r27;
                                                                if (cursor != null) {
                                                                    cursor.close();
                                                                    r28 = r27;
                                                                }
                                                                aVar4.put(strG2, mapEmptyMap);
                                                                r26 = r28;
                                                                it4 = mapEmptyMap.keySet().iterator();
                                                                while (it4.hasNext()) {
                                                                    iIntValue2 = ((Integer) it4.next()).intValue();
                                                                    set = this.e;
                                                                    numValueOf2 = Integer.valueOf(iIntValue2);
                                                                    if (set.contains(numValueOf2)) {
                                                                        ((j5) this).a.b().v().b("Skipping failed audience ID", numValueOf2);
                                                                    } else {
                                                                        zK = true;
                                                                        for (com.google.android.gms.internal.measurement.e3 e3Var7 : (List) mapEmptyMap.get(numValueOf2)) {
                                                                            y9Var = new y9(this, this.d, iIntValue2, e3Var7);
                                                                            zK = y9Var.k(this.g, this.h, o4VarA, j, r26, o(iIntValue2, e3Var7.z()));
                                                                            if (!zK) {
                                                                                this.e.add(Integer.valueOf(iIntValue2));
                                                                                break;
                                                                            }
                                                                            n(Integer.valueOf(iIntValue2)).c(y9Var);
                                                                        }
                                                                        if (!zK) {
                                                                            this.e.add(Integer.valueOf(iIntValue2));
                                                                        }
                                                                    }
                                                                }
                                                                x9Var = x9Var;
                                                                it3 = it3;
                                                                str15 = str9;
                                                            } catch (Throwable th119) {
                                                                th3 = th119;
                                                                if (cursor != null) {
                                                                    cursor.close();
                                                                }
                                                                throw th3;
                                                            }
                                                        }
                                                    } catch (SQLiteException e217) {
                                                        e3 = e217;
                                                        str19 = str11;
                                                        str9 = str15;
                                                        cursor = null;
                                                        r27 = rVar;
                                                        try {
                                                            ((j5) lVarW11).a.b().r().c(str5, m3.z(str10), e3);
                                                            mapEmptyMap = Collections.emptyMap();
                                                            r28 = r27;
                                                            if (cursor != null) {
                                                                cursor.close();
                                                                r28 = r27;
                                                            }
                                                            aVar4.put(strG2, mapEmptyMap);
                                                            r26 = r28;
                                                            it4 = mapEmptyMap.keySet().iterator();
                                                            while (it4.hasNext()) {
                                                                iIntValue2 = ((Integer) it4.next()).intValue();
                                                                set = this.e;
                                                                numValueOf2 = Integer.valueOf(iIntValue2);
                                                                if (set.contains(numValueOf2)) {
                                                                    ((j5) this).a.b().v().b("Skipping failed audience ID", numValueOf2);
                                                                } else {
                                                                    zK = true;
                                                                    while (r5.hasNext()) {
                                                                        y9Var = new y9(this, this.d, iIntValue2, e3Var7);
                                                                        zK = y9Var.k(this.g, this.h, o4VarA, j, r26, o(iIntValue2, e3Var7.z()));
                                                                        if (!zK) {
                                                                            this.e.add(Integer.valueOf(iIntValue2));
                                                                            break;
                                                                        }
                                                                        n(Integer.valueOf(iIntValue2)).c(y9Var);
                                                                    }
                                                                    if (!zK) {
                                                                        this.e.add(Integer.valueOf(iIntValue2));
                                                                    }
                                                                }
                                                            }
                                                            x9Var = x9Var;
                                                            it3 = it3;
                                                            str15 = str9;
                                                        } catch (Throwable th1110) {
                                                            th3 = th1110;
                                                            if (cursor != null) {
                                                                cursor.close();
                                                            }
                                                            throw th3;
                                                        }
                                                    }
                                                } catch (SQLiteException e218) {
                                                    e3 = e218;
                                                }
                                                aVar4.put(strG2, mapEmptyMap);
                                                r26 = r28;
                                            } catch (Throwable th1111) {
                                                th3 = th1111;
                                                cursor = null;
                                            }
                                        } else {
                                            r26 = rVar;
                                            str9 = str15;
                                        }
                                        it4 = mapEmptyMap.keySet().iterator();
                                        while (it4.hasNext()) {
                                            iIntValue2 = ((Integer) it4.next()).intValue();
                                            set = this.e;
                                            numValueOf2 = Integer.valueOf(iIntValue2);
                                            if (set.contains(numValueOf2)) {
                                                ((j5) this).a.b().v().b("Skipping failed audience ID", numValueOf2);
                                            } else {
                                                zK = true;
                                                while (r5.hasNext()) {
                                                    y9Var = new y9(this, this.d, iIntValue2, e3Var7);
                                                    zK = y9Var.k(this.g, this.h, o4VarA, j, r26, o(iIntValue2, e3Var7.z()));
                                                    if (!zK) {
                                                        this.e.add(Integer.valueOf(iIntValue2));
                                                        break;
                                                    }
                                                    n(Integer.valueOf(iIntValue2)).c(y9Var);
                                                }
                                                if (!zK) {
                                                    this.e.add(Integer.valueOf(iIntValue2));
                                                }
                                            }
                                        }
                                        x9Var = x9Var;
                                        it3 = it3;
                                        str15 = str9;
                                    }
                                }
                            }
                            str12 = str15;
                            if (!list2.isEmpty()) {
                                aVar6 = new l.a();
                                it6 = list2.iterator();
                                while (it6.hasNext()) {
                                    com.google.android.gms.internal.measurement.i5 i5Var3 = (com.google.android.gms.internal.measurement.i5) it6.next();
                                    strD = i5Var3.D();
                                    mapEmptyMap2 = (Map) aVar6.get(strD);
                                    if (mapEmptyMap2 == null) {
                                        lVarW4 = ((v8) this).b.W();
                                        str14 = this.d;
                                        lVarW4.i();
                                        lVarW4.h();
                                        a4.n.e(str14);
                                        a4.n.e(strD);
                                        aVar7 = new l.a();
                                        Query = 2;
                                        try {
                                            try {
                                                Query = lVarW4.P().query("property_filters", new String[]{str19, "data"}, "app_id=? AND property_name=?", new String[]{str14, strD}, null, null, null);
                                                try {
                                                    try {
                                                        if (Query.moveToFirst()) {
                                                            do {
                                                                try {
                                                                    com.google.android.gms.internal.measurement.n3 n3Var4 = (com.google.android.gms.internal.measurement.n3) ((com.google.android.gms.internal.measurement.m3) j9.C(com.google.android.gms.internal.measurement.n3.A(), Query.getBlob(1))).n();
                                                                    numValueOf7 = Integer.valueOf(Query.getInt(0));
                                                                    arrayList4 = (List) aVar7.get(numValueOf7);
                                                                    if (arrayList4 == null) {
                                                                        arrayList4 = new ArrayList();
                                                                        aVar7.put(numValueOf7, arrayList4);
                                                                    }
                                                                    arrayList4.add(n3Var4);
                                                                } catch (IOException e219) {
                                                                    ((j5) lVarW4).a.b().r().c("Failed to merge filter", m3.z(str14), e219);
                                                                }
                                                            } while (Query.moveToNext());
                                                            Query.close();
                                                            mapEmptyMap2 = aVar7;
                                                        } else {
                                                            mapEmptyMap2 = Collections.emptyMap();
                                                            r9 = Query;
                                                            r9.close();
                                                        }
                                                    } catch (SQLiteException e2110) {
                                                        e5 = e2110;
                                                        ((j5) lVarW4).a.b().r().c(str5, m3.z(str14), e5);
                                                        mapEmptyMap2 = Collections.emptyMap();
                                                        r9 = Query;
                                                        if (Query != 0) {
                                                            r9.close();
                                                        }
                                                    }
                                                } catch (SQLiteException e2111) {
                                                    e5 = e2111;
                                                }
                                            } catch (Throwable th1112) {
                                                th4 = th1112;
                                                r8 = Query;
                                                if (r8 != 0) {
                                                    r8.close();
                                                }
                                                throw th4;
                                            }
                                        } catch (SQLiteException e2112) {
                                            e5 = e2112;
                                            Query = 0;
                                        } catch (Throwable th1113) {
                                            th4 = th1113;
                                            r8 = 0;
                                            if (r8 != 0) {
                                                r8.close();
                                            }
                                            throw th4;
                                        }
                                        aVar6.put(strD, mapEmptyMap2);
                                    }
                                    it7 = mapEmptyMap2.keySet().iterator();
                                    while (it7.hasNext()) {
                                        iIntValue3 = ((Integer) it7.next()).intValue();
                                        set2 = this.e;
                                        numValueOf4 = Integer.valueOf(iIntValue3);
                                        if (set2.contains(numValueOf4)) {
                                            ((j5) this).a.b().v().b("Skipping failed audience ID", numValueOf4);
                                            break;
                                            break;
                                        }
                                        it8 = ((List) mapEmptyMap2.get(numValueOf4)).iterator();
                                        zK2 = true;
                                        while (true) {
                                            if (it8.hasNext()) {
                                                n3Var = (com.google.android.gms.internal.measurement.n3) it8.next();
                                                if (Log.isLoggable(((j5) this).a.b().C(), 2)) {
                                                    k3 k3VarV3 = ((j5) this).a.b().v();
                                                    Integer numValueOf112 = Integer.valueOf(iIntValue3);
                                                    if (n3Var.I()) {
                                                        numValueOf6 = Integer.valueOf(n3Var.y());
                                                    } else {
                                                        numValueOf6 = null;
                                                    }
                                                    k3VarV3.d("Evaluating filter. audience, filter, property", numValueOf112, numValueOf6, ((j5) this).a.D().f(n3Var.C()));
                                                    ((j5) this).a.b().v().b("Filter definition", ((v8) this).b.g0().F(n3Var));
                                                }
                                                if (n3Var.I()) {
                                                }
                                                k3 k3VarW3 = ((j5) this).a.b().w();
                                                Object objZ3 = m3.z(this.d);
                                                if (n3Var.I()) {
                                                    numValueOf5 = Integer.valueOf(n3Var.y());
                                                } else {
                                                    numValueOf5 = null;
                                                }
                                                k3VarW3.c("Invalid property filter ID. appId, id", objZ3, String.valueOf(numValueOf5));
                                                this.e.add(Integer.valueOf(iIntValue3));
                                            }
                                            if (!zK2) {
                                                this.e.add(Integer.valueOf(iIntValue3));
                                            }
                                            n(Integer.valueOf(iIntValue3)).c(aaVar);
                                        }
                                    }
                                }
                            }
                            arrayList3 = new ArrayList();
                            Set setKeySet3 = this.f.keySet();
                            setKeySet3.removeAll(this.e);
                            it5 = setKeySet3.iterator();
                            while (it5.hasNext()) {
                                int iIntValue9 = ((Integer) it5.next()).intValue();
                                Map map11 = this.f;
                                Integer numValueOf113 = Integer.valueOf(iIntValue9);
                                w9 w9Var3 = (w9) map11.get(numValueOf113);
                                a4.n.i(w9Var3);
                                com.google.android.gms.internal.measurement.k4 k4VarA3 = w9Var3.a(iIntValue9);
                                arrayList3.add(k4VarA3);
                                lVarW3 = ((v8) this).b.W();
                                str13 = this.d;
                                com.google.android.gms.internal.measurement.e5 e5VarB3 = k4VarA3.B();
                                lVarW3.i();
                                lVarW3.h();
                                a4.n.e(str13);
                                a4.n.i(e5VarB3);
                                byte[] bArrJ3 = e5VarB3.j();
                                contentValues = new ContentValues();
                                contentValues.put("app_id", str13);
                                String str210 = str19;
                                contentValues.put(str210, numValueOf113);
                                String str211 = str12;
                                contentValues.put(str211, bArrJ3);
                                try {
                                    try {
                                        if (lVarW3.P().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                                            ((j5) lVarW3).a.b().r().b("Failed to insert filter results (got -1). appId", m3.z(str13));
                                        }
                                    } catch (SQLiteException e2113) {
                                        e4 = e2113;
                                        ((j5) lVarW3).a.b().r().c("Error storing filter results. appId", m3.z(str13), e4);
                                    }
                                } catch (SQLiteException e2114) {
                                    e4 = e2114;
                                }
                                str12 = str211;
                                str19 = str210;
                            }
                            return arrayList3;
                        }
                    } catch (Throwable th120) {
                        th2 = th120;
                        if (P != 0) {
                            P.close();
                        }
                        throw th2;
                    }
                } catch (SQLiteException e220) {
                    e2 = e220;
                    cursorRawQuery = null;
                } catch (Throwable th121) {
                    th2 = th121;
                    P = 0;
                    if (P != 0) {
                        P.close();
                    }
                    throw th2;
                }
                cursorRawQuery.close();
                a4.n.e(str28);
                a4.n.i(map2);
                aVar3 = new l.a();
                if (!map2.isEmpty()) {
                    it2 = map2.keySet().iterator();
                    while (it2.hasNext()) {
                        int iIntValue10 = ((Integer) it2.next()).intValue();
                        Integer numValueOf114 = Integer.valueOf(iIntValue10);
                        e5Var2 = (com.google.android.gms.internal.measurement.e5) map2.get(numValueOf114);
                        list4 = (List) aVar2.get(numValueOf114);
                        if (list4 != null || list4.isEmpty()) {
                            map5 = aVar2;
                            aVar3.put(numValueOf114, e5Var2);
                            aVar2 = map5;
                            it2 = it2;
                            str18 = str18;
                        } else {
                            map5 = aVar2;
                            List listG = ((v8) this).b.g0().G(e5Var2.J(), list4);
                            if (listG.isEmpty()) {
                                aVar2 = map5;
                            } else {
                                com.google.android.gms.internal.measurement.d5 d5Var = (com.google.android.gms.internal.measurement.d5) e5Var2.u();
                                d5Var.y();
                                d5Var.s(listG);
                                List listG2 = ((v8) this).b.g0().G(e5Var2.L(), list4);
                                d5Var.A();
                                d5Var.u(listG2);
                                ed.c();
                                if (((j5) this).a.z().B(null, c3.C0)) {
                                    ArrayList arrayList6 = new ArrayList();
                                    Iterator it10 = e5Var2.I().iterator();
                                    while (it10.hasNext()) {
                                        com.google.android.gms.internal.measurement.m4 m4Var3 = (com.google.android.gms.internal.measurement.m4) it10.next();
                                        Iterator it11 = it10;
                                        if (!list4.contains(Integer.valueOf(m4Var3.y()))) {
                                            arrayList6.add(m4Var3);
                                        }
                                        it10 = it11;
                                    }
                                    d5Var.v();
                                    d5Var.q(arrayList6);
                                    ArrayList arrayList7 = new ArrayList();
                                    for (com.google.android.gms.internal.measurement.g5 g5Var3 : e5Var2.K()) {
                                        if (!list4.contains(Integer.valueOf(g5Var3.z()))) {
                                            arrayList7.add(g5Var3);
                                        }
                                    }
                                    d5Var.z();
                                    d5Var.t(arrayList7);
                                } else {
                                    for (int i6 = 0; i6 < e5Var2.y(); i6++) {
                                        if (list4.contains(Integer.valueOf(e5Var2.C(i6).y()))) {
                                            d5Var.B(i6);
                                        }
                                    }
                                    for (int i7 = 0; i7 < e5Var2.A(); i7++) {
                                        if (list4.contains(Integer.valueOf(e5Var2.H(i7).z()))) {
                                            d5Var.C(i7);
                                        }
                                    }
                                }
                                aVar3.put(Integer.valueOf(iIntValue10), (com.google.android.gms.internal.measurement.e5) d5Var.n());
                                aVar2 = map5;
                                it2 = it2;
                                str18 = str18;
                            }
                        }
                    }
                }
                str3 = str18;
                map3 = aVar3;
            } else {
                str3 = "Database error querying filters. appId";
                map3 = map2;
            }
            it = hashSet2.iterator();
            map4 = map;
            while (it.hasNext()) {
                iIntValue = ((Integer) it.next()).intValue();
                e5Var = (com.google.android.gms.internal.measurement.e5) map3.get(Integer.valueOf(iIntValue));
                bitSet = new BitSet();
                bitSet2 = new BitSet();
                aVar = new l.a();
                if (e5Var != null && e5Var.y() != 0) {
                    while (r2.hasNext()) {
                        if (m4Var2.G()) {
                            Integer numValueOf115 = Integer.valueOf(m4Var2.y());
                            if (m4Var2.F()) {
                                lValueOf = Long.valueOf(m4Var2.z());
                            } else {
                                lValueOf = null;
                            }
                            aVar.put(numValueOf115, lValueOf);
                        }
                    }
                }
                l.a aVar13 = new l.a();
                if (e5Var != null && e5Var.A() != 0) {
                    while (r2.hasNext()) {
                        if (!g5Var2.H() && g5Var2.y() > 0) {
                            aVar13.put(Integer.valueOf(g5Var2.z()), Long.valueOf(g5Var2.A(g5Var2.y() - 1)));
                            map3 = map3;
                        }
                    }
                }
                Map map12 = map3;
                if (e5Var != null) {
                    i3 = 0;
                    while (i3 < e5Var.B() * 64) {
                        if (j9.L(e5Var.L(), i3)) {
                            str6 = str17;
                            ((j5) this).a.b().v().c("Filter already evaluated. audience ID, filter ID", Integer.valueOf(iIntValue), Integer.valueOf(i3));
                            bitSet2.set(i3);
                            if (j9.L(e5Var.J(), i3)) {
                                bitSet.set(i3);
                            } else {
                                aVar.remove(Integer.valueOf(i3));
                            }
                        } else {
                            str6 = str17;
                            aVar.remove(Integer.valueOf(i3));
                        }
                        i3++;
                        str17 = str6;
                    }
                }
                String str212 = str17;
                Integer numValueOf116 = Integer.valueOf(iIntValue);
                com.google.android.gms.internal.measurement.e5 e5Var6 = (com.google.android.gms.internal.measurement.e5) map2.get(numValueOf116);
                if (!zB2 && zB && (list3 = (List) map4.get(numValueOf116)) != null && this.h != null && this.g != null) {
                    for (com.google.android.gms.internal.measurement.e3 e3Var8 : list3) {
                        int iZ = e3Var8.z();
                        r26 = 1000;
                        long jLongValue = this.h.longValue() / 1000;
                        if (e3Var8.K()) {
                            jLongValue = this.g.longValue() / 1000;
                        }
                        Integer numValueOf20 = Integer.valueOf(iZ);
                        if (aVar.containsKey(numValueOf20)) {
                            aVar.put(numValueOf20, Long.valueOf(jLongValue));
                        }
                        if (aVar13.containsKey(numValueOf20)) {
                            aVar13.put(numValueOf20, Long.valueOf(jLongValue));
                        }
                    }
                }
                this.f.put(Integer.valueOf(iIntValue), new w9(this, this.d, e5Var6, bitSet, bitSet2, aVar, aVar13, null));
                str17 = str212;
                map4 = map4;
                map3 = map12;
                map2 = map2;
            }
            str4 = str17;
            str5 = str3;
        }
        if (!list.isEmpty()) {
            x9Var = new x9(this, null);
            aVar4 = new l.a();
            it3 = list.iterator();
            while (it3.hasNext()) {
                o4Var = (com.google.android.gms.internal.measurement.o4) it3.next();
                o4VarA = x9Var.a(this.d, o4Var);
                if (o4VarA != null) {
                    lVarW2 = ((v8) this).b.W();
                    str8 = this.d;
                    strG = o4VarA.G();
                    rVarV = lVarW2.V(str8, o4Var.G());
                    if (rVarV == null) {
                        ((j5) lVarW2).a.b().w().c("Event aggregate wasn't created during raw event logging. appId, event", m3.z(str8), ((j5) lVarW2).a.D().d(strG));
                        rVar = new r(str8, o4Var.G(), 1L, 1L, 1L, o4Var.B(), 0L, null, null, null, null);
                    } else {
                        rVar = new r(rVarV.a, rVarV.b, rVarV.c + 1, rVarV.d + 1, rVarV.e + 1, rVarV.f, rVarV.g, rVarV.h, rVarV.i, rVarV.j, rVarV.k);
                    }
                    ((v8) this).b.W().q(rVar);
                    j = ((r) rVar).c;
                    strG2 = o4VarA.G();
                    mapEmptyMap = (Map) aVar4.get(strG2);
                    if (mapEmptyMap == null) {
                        l lVarW12 = ((v8) this).b.W();
                        str10 = this.d;
                        lVarW12.i();
                        lVarW12.h();
                        a4.n.e(str10);
                        a4.n.e(strG2);
                        aVar5 = new l.a();
                        sQLiteDatabaseP = lVarW12.P();
                        try {
                            try {
                                strArr = new String[2];
                                str11 = str19;
                                try {
                                    strArr[0] = str11;
                                    strArr[1] = "data";
                                    str9 = str15;
                                    try {
                                        cursorQuery2 = sQLiteDatabaseP.query("event_filters", strArr, "app_id=? AND event_name=?", new String[]{str10, strG2}, null, null, null);
                                        try {
                                            try {
                                                try {
                                                    if (cursorQuery2.moveToFirst()) {
                                                        str19 = str11;
                                                        rVar = rVar;
                                                        while (true) {
                                                            try {
                                                                try {
                                                                    com.google.android.gms.internal.measurement.e3 e3Var9 = (com.google.android.gms.internal.measurement.e3) ((com.google.android.gms.internal.measurement.d3) j9.C(com.google.android.gms.internal.measurement.e3.A(), cursorQuery2.getBlob(1))).n();
                                                                    numValueOf3 = Integer.valueOf(cursorQuery2.getInt(0));
                                                                    list5 = (List) aVar5.get(numValueOf3);
                                                                    if (list5 == null) {
                                                                        r26 = rVar;
                                                                        arrayList2 = new ArrayList();
                                                                        aVar5.put(numValueOf3, arrayList2);
                                                                        r210 = r26;
                                                                    } else {
                                                                        r210 = rVar;
                                                                        arrayList2 = list5;
                                                                    }
                                                                    arrayList2.add(e3Var9);
                                                                    r29 = r210;
                                                                } catch (IOException e1115) {
                                                                    r29 = rVar;
                                                                    ((j5) lVarW12).a.b().r().c(str4, m3.z(str10), e1115);
                                                                }
                                                                if (!cursorQuery2.moveToNext()) {
                                                                    break;
                                                                    break;
                                                                }
                                                                rVar = r29;
                                                            } catch (SQLiteException e1116) {
                                                                e3 = e1116;
                                                                r26 = rVar;
                                                                cursor = cursorQuery2;
                                                                r27 = r26;
                                                                try {
                                                                    ((j5) lVarW12).a.b().r().c(str5, m3.z(str10), e3);
                                                                    mapEmptyMap = Collections.emptyMap();
                                                                    r28 = r27;
                                                                    if (cursor != null) {
                                                                        cursor.close();
                                                                        r28 = r27;
                                                                    }
                                                                } catch (Throwable th1114) {
                                                                    th3 = th1114;
                                                                    if (cursor != null) {
                                                                        cursor.close();
                                                                    }
                                                                    throw th3;
                                                                }
                                                            }
                                                        }
                                                        cursorQuery2.close();
                                                        mapEmptyMap = aVar5;
                                                        r28 = r29;
                                                    } else {
                                                        str19 = str11;
                                                        r28 = rVar;
                                                        mapEmptyMap = Collections.emptyMap();
                                                        cursorQuery2.close();
                                                    }
                                                } catch (SQLiteException e1117) {
                                                    e3 = e1117;
                                                    cursor = cursorQuery2;
                                                    r27 = r26;
                                                    try {
                                                        ((j5) lVarW12).a.b().r().c(str5, m3.z(str10), e3);
                                                        mapEmptyMap = Collections.emptyMap();
                                                        r28 = r27;
                                                        if (cursor != null) {
                                                            cursor.close();
                                                            r28 = r27;
                                                        }
                                                    } catch (Throwable th1115) {
                                                        th3 = th1115;
                                                        if (cursor != null) {
                                                            cursor.close();
                                                        }
                                                        throw th3;
                                                    }
                                                }
                                            } catch (Throwable th1116) {
                                                th3 = th1116;
                                                cursor = cursorQuery2;
                                                if (cursor != null) {
                                                    cursor.close();
                                                }
                                                throw th3;
                                            }
                                        } catch (SQLiteException e1118) {
                                            e3 = e1118;
                                            str19 = str11;
                                        }
                                    } catch (SQLiteException e1119) {
                                        e3 = e1119;
                                        str19 = str11;
                                        cursor = null;
                                        r27 = rVar;
                                        try {
                                            ((j5) lVarW12).a.b().r().c(str5, m3.z(str10), e3);
                                            mapEmptyMap = Collections.emptyMap();
                                            r28 = r27;
                                            if (cursor != null) {
                                                cursor.close();
                                                r28 = r27;
                                            }
                                            aVar4.put(strG2, mapEmptyMap);
                                            r26 = r28;
                                            it4 = mapEmptyMap.keySet().iterator();
                                            while (it4.hasNext()) {
                                                iIntValue2 = ((Integer) it4.next()).intValue();
                                                set = this.e;
                                                numValueOf2 = Integer.valueOf(iIntValue2);
                                                if (set.contains(numValueOf2)) {
                                                    ((j5) this).a.b().v().b("Skipping failed audience ID", numValueOf2);
                                                } else {
                                                    zK = true;
                                                    for (com.google.android.gms.internal.measurement.e3 e3Var10 : (List) mapEmptyMap.get(numValueOf2)) {
                                                        y9Var = new y9(this, this.d, iIntValue2, e3Var10);
                                                        zK = y9Var.k(this.g, this.h, o4VarA, j, r26, o(iIntValue2, e3Var10.z()));
                                                        if (!zK) {
                                                            this.e.add(Integer.valueOf(iIntValue2));
                                                            break;
                                                        }
                                                        n(Integer.valueOf(iIntValue2)).c(y9Var);
                                                    }
                                                    if (!zK) {
                                                        this.e.add(Integer.valueOf(iIntValue2));
                                                    }
                                                }
                                            }
                                            x9Var = x9Var;
                                            it3 = it3;
                                            str15 = str9;
                                        } catch (Throwable th1117) {
                                            th3 = th1117;
                                            if (cursor != null) {
                                                cursor.close();
                                            }
                                            throw th3;
                                        }
                                    }
                                } catch (SQLiteException e2115) {
                                    e3 = e2115;
                                    str19 = str11;
                                    str9 = str15;
                                    cursor = null;
                                    r27 = rVar;
                                    try {
                                        ((j5) lVarW12).a.b().r().c(str5, m3.z(str10), e3);
                                        mapEmptyMap = Collections.emptyMap();
                                        r28 = r27;
                                        if (cursor != null) {
                                            cursor.close();
                                            r28 = r27;
                                        }
                                        aVar4.put(strG2, mapEmptyMap);
                                        r26 = r28;
                                        it4 = mapEmptyMap.keySet().iterator();
                                        while (it4.hasNext()) {
                                            iIntValue2 = ((Integer) it4.next()).intValue();
                                            set = this.e;
                                            numValueOf2 = Integer.valueOf(iIntValue2);
                                            if (set.contains(numValueOf2)) {
                                                ((j5) this).a.b().v().b("Skipping failed audience ID", numValueOf2);
                                            } else {
                                                zK = true;
                                                while (r5.hasNext()) {
                                                    y9Var = new y9(this, this.d, iIntValue2, e3Var10);
                                                    zK = y9Var.k(this.g, this.h, o4VarA, j, r26, o(iIntValue2, e3Var10.z()));
                                                    if (!zK) {
                                                        this.e.add(Integer.valueOf(iIntValue2));
                                                        break;
                                                    }
                                                    n(Integer.valueOf(iIntValue2)).c(y9Var);
                                                }
                                                if (!zK) {
                                                    this.e.add(Integer.valueOf(iIntValue2));
                                                }
                                            }
                                        }
                                        x9Var = x9Var;
                                        it3 = it3;
                                        str15 = str9;
                                    } catch (Throwable th1118) {
                                        th3 = th1118;
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        throw th3;
                                    }
                                }
                            } catch (SQLiteException e2116) {
                                e3 = e2116;
                            }
                            aVar4.put(strG2, mapEmptyMap);
                            r26 = r28;
                        } catch (Throwable th1119) {
                            th3 = th1119;
                            cursor = null;
                        }
                    } else {
                        r26 = rVar;
                        str9 = str15;
                    }
                    it4 = mapEmptyMap.keySet().iterator();
                    while (it4.hasNext()) {
                        iIntValue2 = ((Integer) it4.next()).intValue();
                        set = this.e;
                        numValueOf2 = Integer.valueOf(iIntValue2);
                        if (set.contains(numValueOf2)) {
                            ((j5) this).a.b().v().b("Skipping failed audience ID", numValueOf2);
                        } else {
                            zK = true;
                            while (r5.hasNext()) {
                                y9Var = new y9(this, this.d, iIntValue2, e3Var10);
                                zK = y9Var.k(this.g, this.h, o4VarA, j, r26, o(iIntValue2, e3Var10.z()));
                                if (!zK) {
                                    this.e.add(Integer.valueOf(iIntValue2));
                                    break;
                                }
                                n(Integer.valueOf(iIntValue2)).c(y9Var);
                            }
                            if (!zK) {
                                this.e.add(Integer.valueOf(iIntValue2));
                            }
                        }
                    }
                    x9Var = x9Var;
                    it3 = it3;
                    str15 = str9;
                }
            }
        }
        str12 = str15;
        if (!list2.isEmpty()) {
            aVar6 = new l.a();
            it6 = list2.iterator();
            while (it6.hasNext()) {
                com.google.android.gms.internal.measurement.i5 i5Var4 = (com.google.android.gms.internal.measurement.i5) it6.next();
                strD = i5Var4.D();
                mapEmptyMap2 = (Map) aVar6.get(strD);
                if (mapEmptyMap2 == null) {
                    lVarW4 = ((v8) this).b.W();
                    str14 = this.d;
                    lVarW4.i();
                    lVarW4.h();
                    a4.n.e(str14);
                    a4.n.e(strD);
                    aVar7 = new l.a();
                    Query = 2;
                    try {
                        try {
                            Query = lVarW4.P().query("property_filters", new String[]{str19, "data"}, "app_id=? AND property_name=?", new String[]{str14, strD}, null, null, null);
                            try {
                                try {
                                    if (Query.moveToFirst()) {
                                        do {
                                            try {
                                                com.google.android.gms.internal.measurement.n3 n3Var5 = (com.google.android.gms.internal.measurement.n3) ((com.google.android.gms.internal.measurement.m3) j9.C(com.google.android.gms.internal.measurement.n3.A(), Query.getBlob(1))).n();
                                                numValueOf7 = Integer.valueOf(Query.getInt(0));
                                                arrayList4 = (List) aVar7.get(numValueOf7);
                                                if (arrayList4 == null) {
                                                    arrayList4 = new ArrayList();
                                                    aVar7.put(numValueOf7, arrayList4);
                                                }
                                                arrayList4.add(n3Var5);
                                            } catch (IOException e2117) {
                                                ((j5) lVarW4).a.b().r().c("Failed to merge filter", m3.z(str14), e2117);
                                            }
                                        } while (Query.moveToNext());
                                        Query.close();
                                        mapEmptyMap2 = aVar7;
                                    } else {
                                        mapEmptyMap2 = Collections.emptyMap();
                                        r9 = Query;
                                        r9.close();
                                    }
                                } catch (SQLiteException e2118) {
                                    e5 = e2118;
                                    ((j5) lVarW4).a.b().r().c(str5, m3.z(str14), e5);
                                    mapEmptyMap2 = Collections.emptyMap();
                                    r9 = Query;
                                    if (Query != 0) {
                                        r9.close();
                                    }
                                }
                            } catch (SQLiteException e2119) {
                                e5 = e2119;
                            }
                        } catch (Throwable th11110) {
                            th4 = th11110;
                            r8 = Query;
                            if (r8 != 0) {
                                r8.close();
                            }
                            throw th4;
                        }
                    } catch (SQLiteException e21110) {
                        e5 = e21110;
                        Query = 0;
                    } catch (Throwable th11111) {
                        th4 = th11111;
                        r8 = 0;
                        if (r8 != 0) {
                            r8.close();
                        }
                        throw th4;
                    }
                    aVar6.put(strD, mapEmptyMap2);
                }
                it7 = mapEmptyMap2.keySet().iterator();
                while (it7.hasNext()) {
                    iIntValue3 = ((Integer) it7.next()).intValue();
                    set2 = this.e;
                    numValueOf4 = Integer.valueOf(iIntValue3);
                    if (set2.contains(numValueOf4)) {
                        ((j5) this).a.b().v().b("Skipping failed audience ID", numValueOf4);
                        break;
                        break;
                    }
                    it8 = ((List) mapEmptyMap2.get(numValueOf4)).iterator();
                    zK2 = true;
                    while (true) {
                        if (it8.hasNext()) {
                            n3Var = (com.google.android.gms.internal.measurement.n3) it8.next();
                            if (Log.isLoggable(((j5) this).a.b().C(), 2)) {
                                k3 k3VarV4 = ((j5) this).a.b().v();
                                Integer numValueOf117 = Integer.valueOf(iIntValue3);
                                if (n3Var.I()) {
                                    numValueOf6 = Integer.valueOf(n3Var.y());
                                } else {
                                    numValueOf6 = null;
                                }
                                k3VarV4.d("Evaluating filter. audience, filter, property", numValueOf117, numValueOf6, ((j5) this).a.D().f(n3Var.C()));
                                ((j5) this).a.b().v().b("Filter definition", ((v8) this).b.g0().F(n3Var));
                            }
                            if (n3Var.I() || n3Var.y() > 256) {
                                k3 k3VarW4 = ((j5) this).a.b().w();
                                Object objZ4 = m3.z(this.d);
                                if (n3Var.I()) {
                                    numValueOf5 = Integer.valueOf(n3Var.y());
                                } else {
                                    numValueOf5 = null;
                                }
                                k3VarW4.c("Invalid property filter ID. appId, id", objZ4, String.valueOf(numValueOf5));
                                this.e.add(Integer.valueOf(iIntValue3));
                            } else {
                                aaVar = new aa(this, this.d, iIntValue3, n3Var);
                                zK2 = aaVar.k(this.g, this.h, i5Var4, o(iIntValue3, n3Var.y()));
                                if (zK2) {
                                    n(Integer.valueOf(iIntValue3)).c(aaVar);
                                } else {
                                    this.e.add(Integer.valueOf(iIntValue3));
                                }
                            }
                        }
                        if (!zK2) {
                            this.e.add(Integer.valueOf(iIntValue3));
                        }
                    }
                }
            }
        }
        arrayList3 = new ArrayList();
        Set setKeySet4 = this.f.keySet();
        setKeySet4.removeAll(this.e);
        it5 = setKeySet4.iterator();
        while (it5.hasNext()) {
            int iIntValue11 = ((Integer) it5.next()).intValue();
            Map map13 = this.f;
            Integer numValueOf118 = Integer.valueOf(iIntValue11);
            w9 w9Var4 = (w9) map13.get(numValueOf118);
            a4.n.i(w9Var4);
            com.google.android.gms.internal.measurement.k4 k4VarA4 = w9Var4.a(iIntValue11);
            arrayList3.add(k4VarA4);
            lVarW3 = ((v8) this).b.W();
            str13 = this.d;
            com.google.android.gms.internal.measurement.e5 e5VarB4 = k4VarA4.B();
            lVarW3.i();
            lVarW3.h();
            a4.n.e(str13);
            a4.n.i(e5VarB4);
            byte[] bArrJ4 = e5VarB4.j();
            contentValues = new ContentValues();
            contentValues.put("app_id", str13);
            String str213 = str19;
            contentValues.put(str213, numValueOf118);
            String str214 = str12;
            contentValues.put(str214, bArrJ4);
            try {
                try {
                    if (lVarW3.P().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                        ((j5) lVarW3).a.b().r().b("Failed to insert filter results (got -1). appId", m3.z(str13));
                    }
                } catch (SQLiteException e21111) {
                    e4 = e21111;
                    ((j5) lVarW3).a.b().r().c("Error storing filter results. appId", m3.z(str13), e4);
                }
            } catch (SQLiteException e21112) {
                e4 = e21112;
            }
            str12 = str214;
            str19 = str213;
        }
        return arrayList3;
    }

    private final w9 n(Integer num) {
        if (this.f.containsKey(num)) {
            return (w9) this.f.get(num);
        }
        w9 w9Var = new w9(this, this.d, null);
        this.f.put(num, w9Var);
        return w9Var;
    }

    private final boolean o(int i, int i2) {
        w9 w9Var = (w9) this.f.get(Integer.valueOf(i));
        if (w9Var == null) {
            return false;
        }
        return w9.b(w9Var).get(i2);
    }

    b(g9 g9Var) {
        super(g9Var);
    }
}
