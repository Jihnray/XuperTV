package com.google.android.gms.measurement.internal;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import android.util.Pair;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class x9 {
    private com.google.android.gms.internal.measurement.o4 a;
    private Long b;
    private long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ b f209d;

    /* synthetic */ x9(b bVar, r4.g0 g0Var) {
        this.f209d = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0069 */
    /* JADX WARN: Code duplicated, block: B:20:0x0095 */
    /* JADX WARN: Code duplicated, block: B:21:0x00a6 */
    /* JADX WARN: Code duplicated, block: B:39:0x0100 */
    /* JADX WARN: Code duplicated, block: B:66:0x01e2 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r8v10, types: [long] */
    final com.google.android.gms.internal.measurement.o4 a(String str, com.google.android.gms.internal.measurement.o4 o4Var) throws Throwable {
        l lVarW;
        Throwable th;
        SQLiteException e8;
        Cursor cursorRawQuery;
        Pair pairCreate;
        Object obj;
        String strG = o4Var.G();
        List listH = o4Var.H();
        this.f209d.b.g0();
        Long l2 = (Long) j9.o(o4Var, "_eid");
        if (l2 != null) {
            if (strG.equals("_ep")) {
                a4.n.i(l2);
                this.f209d.b.g0();
                strG = (String) j9.o(o4Var, "_en");
                ?? r7 = 0;
                if (TextUtils.isEmpty(strG)) {
                    ((j5) this.f209d).a.b().t().b("Extra parameter without an event name. eventId", l2);
                    return null;
                }
                if (this.a != null && this.b != null) {
                    ?? LongValue = l2.longValue();
                    if (LongValue != this.b.longValue()) {
                        lVarW = this.f209d.b.W();
                        lVarW.h();
                        lVarW.i();
                        try {
                            try {
                                cursorRawQuery = lVarW.P().rawQuery("select main_event, children_to_process from main_event_params where app_id=? and event_id=?", new String[]{str, l2.toString()});
                                try {
                                    if (!cursorRawQuery.moveToFirst()) {
                                        ((j5) lVarW).a.b().v().a("Main event not found");
                                        cursorRawQuery.close();
                                        pairCreate = null;
                                    } else {
                                        try {
                                            pairCreate = Pair.create((com.google.android.gms.internal.measurement.o4) ((com.google.android.gms.internal.measurement.n4) j9.C(com.google.android.gms.internal.measurement.o4.C(), cursorRawQuery.getBlob(0))).n(), Long.valueOf(cursorRawQuery.getLong(1)));
                                            cursorRawQuery.close();
                                        } catch (IOException e9) {
                                            ((j5) lVarW).a.b().r().d("Failed to merge main event. appId, eventId", m3.z(str), l2, e9);
                                            cursorRawQuery.close();
                                            pairCreate = null;
                                        }
                                    }
                                } catch (SQLiteException e10) {
                                    e8 = e10;
                                    ((j5) lVarW).a.b().r().b("Error selecting main event", e8);
                                    if (cursorRawQuery != null) {
                                    }
                                    pairCreate = null;
                                    if (pairCreate == null) {
                                    }
                                    ((j5) this.f209d).a.b().t().c("Extra parameter without existing main event. eventName, eventId", strG, l2);
                                    return null;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                r7 = LongValue;
                                if (r7 != 0) {
                                    r7.close();
                                }
                                throw th;
                            }
                        } catch (SQLiteException e11) {
                            e8 = e11;
                            cursorRawQuery = null;
                        } catch (Throwable th3) {
                            th = th3;
                            if (r7 != 0) {
                                r7.close();
                            }
                            throw th;
                        }
                        if (pairCreate == null) {
                        }
                        ((j5) this.f209d).a.b().t().c("Extra parameter without existing main event. eventName, eventId", strG, l2);
                        return null;
                    }
                } else {
                    lVarW = this.f209d.b.W();
                    lVarW.h();
                    lVarW.i();
                    try {
                        try {
                            cursorRawQuery = lVarW.P().rawQuery("select main_event, children_to_process from main_event_params where app_id=? and event_id=?", new String[]{str, l2.toString()});
                            try {
                                if (!cursorRawQuery.moveToFirst()) {
                                    ((j5) lVarW).a.b().v().a("Main event not found");
                                    cursorRawQuery.close();
                                    pairCreate = null;
                                } else {
                                    try {
                                        pairCreate = Pair.create((com.google.android.gms.internal.measurement.o4) ((com.google.android.gms.internal.measurement.n4) j9.C(com.google.android.gms.internal.measurement.o4.C(), cursorRawQuery.getBlob(0))).n(), Long.valueOf(cursorRawQuery.getLong(1)));
                                        cursorRawQuery.close();
                                    } catch (IOException e12) {
                                        ((j5) lVarW).a.b().r().d("Failed to merge main event. appId, eventId", m3.z(str), l2, e12);
                                        cursorRawQuery.close();
                                        pairCreate = null;
                                    }
                                }
                            } catch (SQLiteException e13) {
                                e8 = e13;
                                ((j5) lVarW).a.b().r().b("Error selecting main event", e8);
                                if (cursorRawQuery != null) {
                                }
                                pairCreate = null;
                                if (pairCreate == null) {
                                }
                                ((j5) this.f209d).a.b().t().c("Extra parameter without existing main event. eventName, eventId", strG, l2);
                                return null;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            r7 = LongValue;
                            if (r7 != 0) {
                                r7.close();
                            }
                            throw th;
                        }
                    } catch (SQLiteException e14) {
                        e8 = e14;
                        cursorRawQuery = null;
                    } catch (Throwable th5) {
                        th = th5;
                        if (r7 != 0) {
                            r7.close();
                        }
                        throw th;
                    }
                    if (pairCreate == null && (obj = pairCreate.first) != null) {
                        this.a = (com.google.android.gms.internal.measurement.o4) obj;
                        this.c = ((Long) pairCreate.second).longValue();
                        this.f209d.b.g0();
                        this.b = (Long) j9.o(this.a, "_eid");
                    } else {
                        ((j5) this.f209d).a.b().t().c("Extra parameter without existing main event. eventName, eventId", strG, l2);
                        return null;
                    }
                }
                long j = this.c - 1;
                this.c = j;
                if (j <= 0) {
                    l lVarW2 = this.f209d.b.W();
                    lVarW2.h();
                    ((j5) lVarW2).a.b().v().b("Clearing complex main event info. appId", str);
                    try {
                        lVarW2.P().execSQL("delete from main_event_params where app_id=?", new String[]{str});
                    } catch (SQLiteException e15) {
                        ((j5) lVarW2).a.b().r().b("Error clearing complex main event", e15);
                    }
                } else {
                    this.f209d.b.W().v(str, l2, this.c, this.a);
                }
                ArrayList arrayList = new ArrayList();
                for (com.google.android.gms.internal.measurement.s4 s4Var : this.a.H()) {
                    this.f209d.b.g0();
                    if (j9.n(o4Var, s4Var.F()) == null) {
                        arrayList.add(s4Var);
                    }
                }
                if (!arrayList.isEmpty()) {
                    arrayList.addAll(listH);
                    listH = arrayList;
                } else {
                    ((j5) this.f209d).a.b().t().b("No unique parameters in main event. eventName", strG);
                }
            } else {
                this.b = l2;
                this.a = o4Var;
                this.f209d.b.g0();
                Object obj2 = 0L;
                Object objO = j9.o(o4Var, "_epc");
                if (objO != null) {
                    obj2 = objO;
                }
                long jLongValue = ((Long) obj2).longValue();
                this.c = jLongValue;
                if (jLongValue <= 0) {
                    ((j5) this.f209d).a.b().t().b("Complex event with zero extra param count. eventName", strG);
                } else {
                    this.f209d.b.W().v(str, (Long) a4.n.i(l2), this.c, o4Var);
                }
            }
        }
        com.google.android.gms.internal.measurement.n4 n4Var = (com.google.android.gms.internal.measurement.n4) o4Var.u();
        n4Var.B(strG);
        n4Var.z();
        n4Var.u(listH);
        return (com.google.android.gms.internal.measurement.o4) n4Var.n();
    }
}
