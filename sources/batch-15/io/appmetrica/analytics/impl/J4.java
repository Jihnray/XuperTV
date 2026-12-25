package io.appmetrica.analytics.impl;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import io.appmetrica.analytics.coreapi.internal.db.DatabaseScript;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class J4 extends DatabaseScript {
    public final int a = 2000;
    public final String b = "number";
    public final String c = "global_number";
    public final String d = "number_of_type";
    public final String e = "name";
    public final String f = "value";
    public final String g = "type";
    public final String h = "time";
    public final String i = "session_id";
    public final String j = "error_environment";
    public final String k = "session_type";
    public final String l = "app_environment";
    public final String m = "app_environment_revision";
    public final String n = "truncated";
    public final String o = "custom_type";
    public final String p = "encrypting_mode";
    public final String q = "profile_id";
    public final String r = "first_occurrence_status";
    public final String s = "source";
    public final String t = "attribution_id_changed";
    public final String u = "open_id";
    public final String v = "extras";
    public final String w = "reports";
    public final g7 x = new g7(null, 1, null);

    public static boolean a(f7 f7Var) {
        Long l;
        cb cbVar;
        Long l2;
        Long l3;
        Long l4;
        Integer num;
        Long l5 = f7Var.a;
        return (l5 == null || l5.longValue() < 10000000000L || f7Var.b == null || (l = f7Var.c) == null || l.longValue() < 0 || (cbVar = f7Var.d) == null || cbVar == cb.c || (l2 = f7Var.e) == null || l2.longValue() < 0 || (l3 = f7Var.f) == null || l3.longValue() < 0 || ((l4 = f7Var.g.d) != null && l4.longValue() < 0) || ((num = f7Var.g.i) != null && num.intValue() < 0)) ? false : true;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.db.DatabaseScript
    public final void runScript(SQLiteDatabase sQLiteDatabase) {
        Cursor cursorQuery;
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS events (id INTEGER PRIMARY KEY,session_id INTEGER,session_type INTEGER,number_in_session INTEGER,type INTEGER,global_number INTEGER,time INTEGER,event_description BLOB )");
        Cursor cursor = null;
        try {
            cursorQuery = sQLiteDatabase.query(this.w, null, null, null, null, null, null, String.valueOf(this.a));
            while (cursorQuery.moveToNext()) {
                try {
                    f7 f7VarA = a(cursorQuery);
                    if (f7VarA != null && a(f7VarA)) {
                        try {
                            sQLiteDatabase.insertOrThrow("events", null, this.x.a(f7VarA));
                        } catch (Throwable unused) {
                        }
                    }
                } catch (Throwable unused2) {
                    cursor = cursorQuery;
                    if (cursor != null) {
                        cursorQuery = cursor;
                    }
                    sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + this.w);
                }
            }
        } catch (Throwable unused3) {
        }
        cursorQuery.close();
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + this.w);
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0164 */
    public final f7 a(Cursor cursor) {
        Wk wk;
        J8 j8;
        ea eaVar;
        ea eaVar2;
        n9 n9Var;
        boolean z;
        int i;
        try {
            Long lValueOf = Long.valueOf(cursor.getLong(cursor.getColumnIndexOrThrow(this.i)));
            Integer numValueOf = Integer.valueOf(cursor.getInt(cursor.getColumnIndexOrThrow(this.k)));
            Wk wk2 = Wk.b;
            if (numValueOf != null && numValueOf.intValue() == 0) {
                wk = wk2;
            } else {
                wk2 = Wk.c;
                if (numValueOf != null && numValueOf.intValue() == 1) {
                    wk = wk2;
                } else {
                    wk = null;
                }
            }
            Long lValueOf2 = Long.valueOf(cursor.getLong(cursor.getColumnIndexOrThrow(this.b)));
            cb cbVarA = cb.a(cursor.getInt(cursor.getColumnIndexOrThrow(this.g)));
            Long lValueOf3 = Long.valueOf(cursor.getLong(cursor.getColumnIndexOrThrow(this.c)));
            Long lValueOf4 = Long.valueOf(cursor.getLong(cursor.getColumnIndexOrThrow(this.h)));
            Integer numValueOf2 = Integer.valueOf(cursor.getInt(cursor.getColumnIndexOrThrow(this.o)));
            String string = cursor.getString(cursor.getColumnIndexOrThrow(this.e));
            String string2 = cursor.getString(cursor.getColumnIndexOrThrow(this.f));
            Long lValueOf5 = Long.valueOf(cursor.getLong(cursor.getColumnIndexOrThrow(this.d)));
            String string3 = cursor.getString(cursor.getColumnIndexOrThrow(this.j));
            String string4 = cursor.getString(cursor.getColumnIndexOrThrow(this.l));
            Long lValueOf6 = Long.valueOf(cursor.getLong(cursor.getColumnIndexOrThrow(this.m)));
            Integer numValueOf3 = Integer.valueOf(cursor.getInt(cursor.getColumnIndexOrThrow(this.n)));
            Integer numValueOf4 = Integer.valueOf(cursor.getInt(cursor.getColumnIndexOrThrow(this.p)));
            J8 j9 = J8.NONE;
            if (numValueOf4 != null && numValueOf4.intValue() == 0) {
                j8 = j9;
            } else {
                j9 = J8.AES_VALUE_ENCRYPTION;
                if (numValueOf4 != null && numValueOf4.intValue() == 2) {
                    j8 = j9;
                } else {
                    j8 = (numValueOf4 != null && numValueOf4.intValue() == 1) ? J8.EXTERNALLY_ENCRYPTED_EVENT_CRYPTER : null;
                }
            }
            String string5 = cursor.getString(cursor.getColumnIndexOrThrow(this.q));
            try {
                Integer numValueOf5 = Integer.valueOf(cursor.getInt(cursor.getColumnIndexOrThrow(this.r)));
                ea eaVar3 = ea.c;
                if (numValueOf5 != null && numValueOf5.intValue() == 1) {
                    eaVar2 = eaVar3;
                } else {
                    eaVar3 = ea.d;
                    if (numValueOf5 != null && numValueOf5.intValue() == 2) {
                        eaVar2 = eaVar3;
                    } else {
                        eaVar = ea.b;
                        eaVar2 = eaVar;
                    }
                }
            } catch (Throwable unused) {
                eaVar = ea.b;
            }
            try {
                Integer numValueOf6 = Integer.valueOf(cursor.getInt(cursor.getColumnIndexOrThrow(this.s)));
                n9 n9Var2 = n9.b;
                if (numValueOf6 != null && numValueOf6.intValue() == 0) {
                    n9Var = n9Var2;
                } else {
                    n9Var2 = n9.c;
                    if (numValueOf6 != null && numValueOf6.intValue() == 1) {
                        n9Var = n9Var2;
                    } else {
                        n9Var = null;
                    }
                }
            } catch (Throwable unused2) {
                n9Var = n9.b;
            }
            try {
                z = cursor.getInt(cursor.getColumnIndexOrThrow(this.t)) == 1;
            } catch (Throwable unused3) {
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            try {
                i = cursor.getInt(cursor.getColumnIndexOrThrow(this.u));
            } catch (Throwable unused4) {
                i = -1;
            }
            Integer numValueOf7 = Integer.valueOf(i);
            int columnIndex = cursor.getColumnIndex(this.v);
            return new f7(lValueOf, wk, lValueOf2, cbVarA, lValueOf3, lValueOf4, new e7(numValueOf2, string, string2, lValueOf5, null, string3, string4, lValueOf6, numValueOf3, null, null, j8, string5, eaVar2, n9Var, boolValueOf, numValueOf7, columnIndex < 0 ? null : cursor.getBlob(columnIndex)));
        } catch (Throwable unused5) {
            return null;
        }
    }
}
