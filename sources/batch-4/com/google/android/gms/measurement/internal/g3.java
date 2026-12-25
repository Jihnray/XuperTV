package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.os.Parcel;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class g3 extends x3 {
    private final f3 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f64d;

    protected final boolean n() {
        return false;
    }

    public final boolean r() {
        return x(3, new byte[0]);
    }

    /* JADX WARN: Code duplicated, block: B:71:0x011f */
    /* JADX WARN: Code duplicated, block: B:77:0x012d */
    /* JADX WARN: Code duplicated, block: B:79:0x0132 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9, types: [long] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v7, types: [android.database.Cursor] */
    private final boolean x(int i, byte[] bArr) throws Throwable {
        Throwable th;
        SQLiteDatabase sQLiteDatabaseO;
        SQLiteException e8;
        ?? RawQuery;
        SQLiteFullException e9;
        h();
        ?? r2 = 0;
        if (this.f64d) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("type", Integer.valueOf(i));
        contentValues.put("entry", bArr);
        ((j5) this).a.z();
        int i2 = 0;
        int i3 = 5;
        for (int i4 = 5; i2 < i4; i4 = 5) {
            ?? r8 = 0;
             = 0;
            ?? r9 = 0;
            sQLiteDatabase = null;
            sQLiteDatabase = null;
            r8 = 0;
            SQLiteDatabase sQLiteDatabase = null;
            try {
                try {
                    try {
                        sQLiteDatabaseO = o();
                        try {
                            if (sQLiteDatabaseO == null) {
                                this.f64d = true;
                                return r2;
                            }
                            sQLiteDatabaseO.beginTransaction();
                            RawQuery = sQLiteDatabaseO.rawQuery("select count(1) from messages", null);
                            long j = 0;
                            try {
                                if (RawQuery != 0 && RawQuery.moveToFirst()) {
                                    j = RawQuery.getLong(r2);
                                }
                                if (j >= 100000) {
                                    ((j5) this).a.b().r().a("Data loss, local db full");
                                    long j2 = (100000 - j) + 1;
                                    String[] strArr = new String[1];
                                    strArr[r2] = Long.toString(j2);
                                    long jDelete = sQLiteDatabaseO.delete("messages", "rowid in (select rowid from messages order by rowid asc limit ?)", strArr);
                                    if (jDelete != j2) {
                                        ((j5) this).a.b().r().d("Different delete count than expected in local db. expected, received, difference", Long.valueOf(j2), Long.valueOf(jDelete), Long.valueOf(j2 - jDelete));
                                    }
                                }
                                sQLiteDatabaseO.insertOrThrow("messages", null, contentValues);
                                sQLiteDatabaseO.setTransactionSuccessful();
                                sQLiteDatabaseO.endTransaction();
                                if (RawQuery != 0) {
                                    RawQuery.close();
                                }
                                sQLiteDatabaseO.close();
                                return true;
                            } catch (SQLiteDatabaseLockedException unused) {
                                r9 = RawQuery;
                                RawQuery = i3;
                                SystemClock.sleep(RawQuery);
                                i3 += 20;
                                if (r9 != 0) {
                                    r9.close();
                                }
                                if (sQLiteDatabaseO != null) {
                                    sQLiteDatabaseO.close();
                                }
                                i2++;
                                r2 = 0;
                            } catch (SQLiteFullException e10) {
                                e9 = e10;
                                sQLiteDatabase = sQLiteDatabaseO;
                                RawQuery = RawQuery;
                                ((j5) this).a.b().r().b("Error writing entry; local database full", e9);
                                this.f64d = true;
                                if (RawQuery != 0) {
                                    RawQuery.close();
                                }
                                if (sQLiteDatabase != null) {
                                    sQLiteDatabase.close();
                                }
                                i2++;
                                r2 = 0;
                            } catch (SQLiteException e11) {
                                e8 = e11;
                                sQLiteDatabase = sQLiteDatabaseO;
                                RawQuery = RawQuery;
                                if (sQLiteDatabase != null && sQLiteDatabase.inTransaction()) {
                                    sQLiteDatabase.endTransaction();
                                }
                                ((j5) this).a.b().r().b("Error writing entry to local database", e8);
                                this.f64d = true;
                                if (RawQuery != 0) {
                                    RawQuery.close();
                                }
                                if (sQLiteDatabase != null) {
                                    sQLiteDatabase.close();
                                }
                                i2++;
                                r2 = 0;
                            } catch (Throwable th2) {
                                th = th2;
                                r8 = RawQuery;
                                if (r8 != 0) {
                                    r8.close();
                                }
                                if (sQLiteDatabaseO != null) {
                                    sQLiteDatabaseO.close();
                                }
                                throw th;
                            }
                        } catch (SQLiteDatabaseLockedException unused2) {
                        } catch (SQLiteFullException e12) {
                            e9 = e12;
                            RawQuery = 0;
                        } catch (SQLiteException e13) {
                            e8 = e13;
                            RawQuery = 0;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        sQLiteDatabaseO = sQLiteDatabase;
                    }
                } catch (SQLiteDatabaseLockedException unused3) {
                    sQLiteDatabaseO = null;
                } catch (SQLiteFullException e14) {
                    e9 = e14;
                    RawQuery = 0;
                } catch (SQLiteException e15) {
                    e8 = e15;
                    RawQuery = 0;
                } catch (Throwable th4) {
                    th = th4;
                    sQLiteDatabaseO = null;
                    if (r8 != 0) {
                        r8.close();
                    }
                    if (sQLiteDatabaseO != null) {
                        sQLiteDatabaseO.close();
                    }
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }
        ((j5) this).a.b().v().a("Failed to write entry to local database");
        return false;
    }

    final SQLiteDatabase o() {
        if (this.f64d) {
            return null;
        }
        SQLiteDatabase writableDatabase = this.c.getWritableDatabase();
        if (writableDatabase != null) {
            return writableDatabase;
        }
        this.f64d = true;
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x01f9 */
    /* JADX WARN: Code duplicated, block: B:137:0x021e */
    /* JADX WARN: Code duplicated, block: B:142:0x0238 */
    /* JADX WARN: Code duplicated, block: B:150:0x0248 */
    /* JADX WARN: Code duplicated, block: B:152:0x024d */
    /* JADX WARN: Code duplicated, block: B:157:0x0265 */
    /* JADX WARN: Code duplicated, block: B:164:0x0274 */
    /* JADX WARN: Code duplicated, block: B:166:0x0279 */
    /* JADX WARN: Code duplicated, block: B:202:0x026b */
    /* JADX WARN: Code duplicated, block: B:203:0x026b */
    /* JADX WARN: Code duplicated, block: B:205:0x026b */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v17, types: [android.os.Parcel] */
    /* JADX WARN: Type inference failed for: r12v19, types: [android.os.Parcel] */
    /* JADX WARN: Type inference failed for: r12v8, types: [int] */
    public final List p(int i) {
        Throwable th;
        SQLiteDatabase sQLiteDatabase;
        SQLiteException e8;
        Cursor cursorQuery;
        SQLiteFullException e9;
        Throwable th2;
        Cursor cursorQuery2;
        long j;
        String str;
        String[] strArr;
        d dVarCreateFromParcel;
        k9 k9VarCreateFromParcel;
        h();
        Cursor cursor = null;
        if (this.f64d) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (!s()) {
            return arrayList;
        }
        int i2 = 0;
        int i3 = 5;
        for (int i4 = 5; i2 < i4; i4 = 5) {
            try {
                try {
                    SQLiteDatabase sQLiteDatabaseO = o();
                    try {
                        if (sQLiteDatabaseO == null) {
                            this.f64d = true;
                            return null;
                        }
                        sQLiteDatabaseO.beginTransaction();
                        try {
                            try {
                                cursorQuery2 = sQLiteDatabaseO.query("messages", new String[]{"rowid"}, "type=?", new String[]{"3"}, null, null, "rowid desc", "1");
                                try {
                                    long j2 = -1;
                                    try {
                                        if (cursorQuery2.moveToFirst()) {
                                            j = cursorQuery2.getLong(0);
                                            cursorQuery2.close();
                                        } else {
                                            cursorQuery2.close();
                                            j = -1;
                                        }
                                        if (j != -1) {
                                            str = "rowid<?";
                                            strArr = new String[]{String.valueOf(j)};
                                        } else {
                                            str = null;
                                            strArr = null;
                                        }
                                        cursorQuery = sQLiteDatabaseO.query("messages", new String[]{"rowid", "type", "entry"}, str, strArr, null, null, "rowid asc", Integer.toString(100));
                                        while (cursorQuery.moveToNext()) {
                                            try {
                                                j2 = cursorQuery.getLong(0);
                                                Parcel parcelObtain = cursorQuery.getInt(1);
                                                byte[] blob = cursorQuery.getBlob(2);
                                                if (parcelObtain == 0) {
                                                    try {
                                                        parcelObtain = Parcel.obtain();
                                                        try {
                                                            parcelObtain.unmarshall(blob, 0, blob.length);
                                                            parcelObtain.setDataPosition(0);
                                                            v vVarCreateFromParcel = v.CREATOR.createFromParcel(parcelObtain);
                                                            parcelObtain.recycle();
                                                            if (vVarCreateFromParcel != null) {
                                                                arrayList.add(vVarCreateFromParcel);
                                                            }
                                                        } catch (b4.b.a unused) {
                                                            ((j5) this).a.b().r().a("Failed to load event from local database");
                                                            parcelObtain.recycle();
                                                        }
                                                    } catch (Throwable th3) {
                                                        parcelObtain.recycle();
                                                        throw th3;
                                                    }
                                                } else if (parcelObtain == 1) {
                                                    try {
                                                        parcelObtain = Parcel.obtain();
                                                        try {
                                                            parcelObtain.unmarshall(blob, 0, blob.length);
                                                            parcelObtain.setDataPosition(0);
                                                            k9VarCreateFromParcel = k9.CREATOR.createFromParcel(parcelObtain);
                                                            parcelObtain.recycle();
                                                        } catch (b4.b.a unused2) {
                                                            ((j5) this).a.b().r().a("Failed to load user property from local database");
                                                            parcelObtain.recycle();
                                                            k9VarCreateFromParcel = null;
                                                        }
                                                        if (k9VarCreateFromParcel != null) {
                                                            arrayList.add(k9VarCreateFromParcel);
                                                        }
                                                    } catch (Throwable th4) {
                                                        parcelObtain.recycle();
                                                        throw th4;
                                                    }
                                                } else if (parcelObtain == 2) {
                                                    Parcel parcelObtain2 = Parcel.obtain();
                                                    try {
                                                        try {
                                                            parcelObtain2.unmarshall(blob, 0, blob.length);
                                                            parcelObtain2.setDataPosition(0);
                                                            dVarCreateFromParcel = d.CREATOR.createFromParcel(parcelObtain2);
                                                            parcelObtain2.recycle();
                                                        } catch (Throwable th5) {
                                                            parcelObtain2.recycle();
                                                            throw th5;
                                                        }
                                                    } catch (b4.b.a unused3) {
                                                        ((j5) this).a.b().r().a("Failed to load conditional user property from local database");
                                                        parcelObtain2.recycle();
                                                        dVarCreateFromParcel = null;
                                                    }
                                                    if (dVarCreateFromParcel != null) {
                                                        arrayList.add(dVarCreateFromParcel);
                                                    }
                                                } else if (parcelObtain == 3) {
                                                    ((j5) this).a.b().w().a("Skipping app launch break");
                                                } else {
                                                    ((j5) this).a.b().r().a("Unknown record type in local database");
                                                }
                                            } catch (SQLiteDatabaseLockedException unused4) {
                                                sQLiteDatabaseO = sQLiteDatabaseO;
                                            } catch (SQLiteFullException e10) {
                                                e9 = e10;
                                                sQLiteDatabaseO = sQLiteDatabaseO;
                                            } catch (SQLiteException e11) {
                                                e8 = e11;
                                                sQLiteDatabaseO = sQLiteDatabaseO;
                                            } catch (Throwable th6) {
                                                th = th6;
                                                sQLiteDatabaseO = sQLiteDatabaseO;
                                            }
                                        }
                                        sQLiteDatabaseO = sQLiteDatabaseO;
                                        try {
                                            if (sQLiteDatabaseO.delete("messages", "rowid <= ?", new String[]{Long.toString(j2)}) < arrayList.size()) {
                                                ((j5) this).a.b().r().a("Fewer entries removed from local database than expected");
                                            }
                                            sQLiteDatabaseO.setTransactionSuccessful();
                                            sQLiteDatabaseO.endTransaction();
                                            cursorQuery.close();
                                            sQLiteDatabaseO.close();
                                            return arrayList;
                                        } catch (SQLiteDatabaseLockedException unused5) {
                                            sQLiteDatabase = sQLiteDatabaseO;
                                            SystemClock.sleep(i3);
                                            i3 += 20;
                                            if (cursorQuery != null) {
                                                cursorQuery.close();
                                            }
                                            if (sQLiteDatabase != null) {
                                                sQLiteDatabase.close();
                                            }
                                            i2++;
                                        } catch (SQLiteFullException e12) {
                                            e9 = e12;
                                            sQLiteDatabase = sQLiteDatabaseO;
                                            ((j5) this).a.b().r().b("Error reading entries from local database", e9);
                                            this.f64d = true;
                                            if (cursorQuery != null) {
                                                cursorQuery.close();
                                            }
                                            if (sQLiteDatabase != null) {
                                                sQLiteDatabase.close();
                                            }
                                            i2++;
                                        } catch (SQLiteException e13) {
                                            e8 = e13;
                                            sQLiteDatabase = sQLiteDatabaseO;
                                            if (sQLiteDatabase != null && sQLiteDatabase.inTransaction()) {
                                                sQLiteDatabase.endTransaction();
                                            }
                                            ((j5) this).a.b().r().b("Error reading entries from local database", e8);
                                            this.f64d = true;
                                            if (cursorQuery != null) {
                                                cursorQuery.close();
                                            }
                                            if (sQLiteDatabase != null) {
                                                sQLiteDatabase.close();
                                            }
                                            i2++;
                                        } catch (Throwable th7) {
                                            th = th7;
                                            cursor = cursorQuery;
                                            sQLiteDatabase = sQLiteDatabaseO;
                                            if (cursor != null) {
                                                cursor.close();
                                            }
                                            if (sQLiteDatabase != null) {
                                                sQLiteDatabase.close();
                                            }
                                            throw th;
                                        }
                                    } catch (SQLiteDatabaseLockedException unused6) {
                                        sQLiteDatabaseO = sQLiteDatabaseO;
                                        cursorQuery = null;
                                        sQLiteDatabase = sQLiteDatabaseO;
                                        SystemClock.sleep(i3);
                                        i3 += 20;
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        if (sQLiteDatabase != null) {
                                            sQLiteDatabase.close();
                                        }
                                        i2++;
                                    } catch (SQLiteFullException e14) {
                                        e9 = e14;
                                        sQLiteDatabaseO = sQLiteDatabaseO;
                                        cursorQuery = null;
                                        sQLiteDatabase = sQLiteDatabaseO;
                                        ((j5) this).a.b().r().b("Error reading entries from local database", e9);
                                        this.f64d = true;
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        if (sQLiteDatabase != null) {
                                            sQLiteDatabase.close();
                                        }
                                        i2++;
                                    } catch (SQLiteException e15) {
                                        e8 = e15;
                                        sQLiteDatabaseO = sQLiteDatabaseO;
                                        cursorQuery = null;
                                        sQLiteDatabase = sQLiteDatabaseO;
                                        if (sQLiteDatabase != null) {
                                            sQLiteDatabase.endTransaction();
                                        }
                                        ((j5) this).a.b().r().b("Error reading entries from local database", e8);
                                        this.f64d = true;
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        if (sQLiteDatabase != null) {
                                            sQLiteDatabase.close();
                                        }
                                        i2++;
                                    } catch (Throwable th8) {
                                        th = th8;
                                        sQLiteDatabaseO = sQLiteDatabaseO;
                                    }
                                } catch (Throwable th9) {
                                    th2 = th9;
                                    sQLiteDatabaseO = sQLiteDatabaseO;
                                    try {
                                        if (cursorQuery2 != null) {
                                            cursorQuery2.close();
                                        }
                                        throw th2;
                                    } catch (SQLiteDatabaseLockedException unused7) {
                                        cursorQuery = null;
                                        sQLiteDatabase = sQLiteDatabaseO;
                                        SystemClock.sleep(i3);
                                        i3 += 20;
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        if (sQLiteDatabase != null) {
                                            sQLiteDatabase.close();
                                        }
                                        i2++;
                                    } catch (SQLiteFullException e16) {
                                        e9 = e16;
                                        cursorQuery = null;
                                        sQLiteDatabase = sQLiteDatabaseO;
                                        ((j5) this).a.b().r().b("Error reading entries from local database", e9);
                                        this.f64d = true;
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        if (sQLiteDatabase != null) {
                                            sQLiteDatabase.close();
                                        }
                                        i2++;
                                    } catch (SQLiteException e17) {
                                        e8 = e17;
                                        cursorQuery = null;
                                        sQLiteDatabase = sQLiteDatabaseO;
                                        if (sQLiteDatabase != null) {
                                            sQLiteDatabase.endTransaction();
                                        }
                                        ((j5) this).a.b().r().b("Error reading entries from local database", e8);
                                        this.f64d = true;
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        if (sQLiteDatabase != null) {
                                            sQLiteDatabase.close();
                                        }
                                        i2++;
                                    } catch (Throwable th10) {
                                        th = th10;
                                        sQLiteDatabase = sQLiteDatabaseO;
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        if (sQLiteDatabase != null) {
                                            sQLiteDatabase.close();
                                        }
                                        throw th;
                                    }
                                }
                            } catch (Throwable th11) {
                                th2 = th11;
                                cursorQuery2 = null;
                                try {
                                    if (cursorQuery2 != null) {
                                        cursorQuery2.close();
                                    }
                                    throw th2;
                                } catch (SQLiteDatabaseLockedException unused8) {
                                    cursorQuery = null;
                                    sQLiteDatabase = sQLiteDatabaseO;
                                    SystemClock.sleep(i3);
                                    i3 += 20;
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                    if (sQLiteDatabase != null) {
                                        sQLiteDatabase.close();
                                    }
                                    i2++;
                                } catch (SQLiteFullException e18) {
                                    e9 = e18;
                                    cursorQuery = null;
                                    sQLiteDatabase = sQLiteDatabaseO;
                                    ((j5) this).a.b().r().b("Error reading entries from local database", e9);
                                    this.f64d = true;
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                    if (sQLiteDatabase != null) {
                                        sQLiteDatabase.close();
                                    }
                                    i2++;
                                } catch (SQLiteException e19) {
                                    e8 = e19;
                                    cursorQuery = null;
                                    sQLiteDatabase = sQLiteDatabaseO;
                                    if (sQLiteDatabase != null) {
                                        sQLiteDatabase.endTransaction();
                                    }
                                    ((j5) this).a.b().r().b("Error reading entries from local database", e8);
                                    this.f64d = true;
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                    if (sQLiteDatabase != null) {
                                        sQLiteDatabase.close();
                                    }
                                    i2++;
                                } catch (Throwable th12) {
                                    th = th12;
                                    sQLiteDatabase = sQLiteDatabaseO;
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    if (sQLiteDatabase != null) {
                                        sQLiteDatabase.close();
                                    }
                                    throw th;
                                }
                            }
                        } catch (Throwable th13) {
                            th2 = th13;
                        }
                    } catch (SQLiteDatabaseLockedException unused9) {
                        sQLiteDatabaseO = sQLiteDatabaseO;
                    } catch (SQLiteFullException e20) {
                        e9 = e20;
                        sQLiteDatabaseO = sQLiteDatabaseO;
                    } catch (SQLiteException e21) {
                        e8 = e21;
                        sQLiteDatabaseO = sQLiteDatabaseO;
                    } catch (Throwable th14) {
                        th = th14;
                        sQLiteDatabaseO = sQLiteDatabaseO;
                    }
                } catch (Throwable th15) {
                    th = th15;
                    cursor = cursorQuery;
                }
            } catch (SQLiteDatabaseLockedException unused10) {
                cursorQuery = null;
                sQLiteDatabase = null;
            } catch (SQLiteFullException e22) {
                e9 = e22;
                cursorQuery = null;
                sQLiteDatabase = null;
            } catch (SQLiteException e23) {
                e8 = e23;
                cursorQuery = null;
                sQLiteDatabase = null;
            } catch (Throwable th16) {
                th = th16;
                sQLiteDatabase = null;
            }
        }
        ((j5) this).a.b().w().a("Failed to read events from database in reasonable time");
        return null;
    }

    final boolean s() {
        Context contextF = ((j5) this).a.f();
        ((j5) this).a.z();
        return contextF.getDatabasePath("google_app_measurement_local.db").exists();
    }

    /* JADX WARN: Code duplicated, block: B:33:0x006c */
    public final boolean t() {
        h();
        if (!this.f64d && s()) {
            int i = 5;
            for (int i2 = 0; i2 < 5; i2++) {
                SQLiteDatabase sQLiteDatabase = null;
                try {
                    try {
                        try {
                            try {
                                SQLiteDatabase sQLiteDatabaseO = o();
                                if (sQLiteDatabaseO == null) {
                                    this.f64d = true;
                                    return false;
                                }
                                sQLiteDatabaseO.beginTransaction();
                                sQLiteDatabaseO.delete("messages", "type == ?", new String[]{Integer.toString(3)});
                                sQLiteDatabaseO.setTransactionSuccessful();
                                sQLiteDatabaseO.endTransaction();
                                sQLiteDatabaseO.close();
                                return true;
                            } catch (SQLiteException e8) {
                                if (0 != 0 && sQLiteDatabase.inTransaction()) {
                                    sQLiteDatabase.endTransaction();
                                }
                                ((j5) this).a.b().r().b("Error deleting app launch break from local database", e8);
                                this.f64d = true;
                                if (0 != 0) {
                                    sQLiteDatabase.close();
                                }
                            }
                        } catch (SQLiteDatabaseLockedException unused) {
                            SystemClock.sleep(i);
                            i += 20;
                            if (0 != 0) {
                                sQLiteDatabase.close();
                            }
                        }
                    } catch (SQLiteFullException e9) {
                        ((j5) this).a.b().r().b("Error deleting app launch break from local database", e9);
                        this.f64d = true;
                        if (0 != 0) {
                            sQLiteDatabase.close();
                        }
                    }
                } catch (Throwable th) {
                    if (0 != 0) {
                        sQLiteDatabase.close();
                    }
                    throw th;
                }
            }
            ((j5) this).a.b().w().a("Error deleting app launch break from local database in reasonable time");
        }
        return false;
    }

    public final boolean u(d dVar) {
        byte[] bArrC0 = ((j5) this).a.N().c0(dVar);
        if (bArrC0.length <= 131072) {
            return x(2, bArrC0);
        }
        ((j5) this).a.b().t().a("Conditional user property too long for local database. Sending directly to service");
        return false;
    }

    g3(q4 q4Var) {
        super(q4Var);
        Context contextF = ((j5) this).a.f();
        ((j5) this).a.z();
        this.c = new f3(this, contextF, "google_app_measurement_local.db");
    }

    public final void q() {
        int iDelete;
        h();
        try {
            SQLiteDatabase sQLiteDatabaseO = o();
            if (sQLiteDatabaseO != null && (iDelete = sQLiteDatabaseO.delete("messages", null, null)) > 0) {
                ((j5) this).a.b().v().b("Reset local analytics data. records", Integer.valueOf(iDelete));
            }
        } catch (SQLiteException e8) {
            ((j5) this).a.b().r().b("Error resetting local analytics data. error", e8);
        }
    }

    public final boolean v(v vVar) {
        Parcel parcelObtain = Parcel.obtain();
        w.a(vVar, parcelObtain, 0);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        if (bArrMarshall.length > 131072) {
            ((j5) this).a.b().t().a("Event is too long for local database. Sending event directly to service");
            return false;
        }
        return x(0, bArrMarshall);
    }

    public final boolean w(k9 k9Var) {
        Parcel parcelObtain = Parcel.obtain();
        l9.a(k9Var, parcelObtain, 0);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        if (bArrMarshall.length > 131072) {
            ((j5) this).a.b().t().a("User property too long for local database. Sending directly to service");
            return false;
        }
        return x(1, bArrMarshall);
    }
}
