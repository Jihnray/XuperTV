package io.appmetrica.analytics.impl;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import io.appmetrica.analytics.coreapi.internal.data.TempCacheStorage;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.tn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0144tn implements TempCacheStorage {
    public final InterfaceC0268z6 a;
    public final String b;
    public final SystemTimeProvider c = new SystemTimeProvider();

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class tmw3g7.w888ba$agw53h
    	at tmw3g7.w888ba.v3uzmn(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:17)
    	at k46qp3.vk34n7.mye8t4(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:3)
    	at jp2pm4.mye8t4.ur5k65(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:14)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.xp45qt(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:102)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.k9tktj(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:74)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.sy8xg2(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:21)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.agw53h(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:1)
    	at bnppd2.aq9rv5.apply(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:44)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.aq9rv5(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:32)
     */
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final List<TempCacheStorage.Entry> get(String str, int i) {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseA;
        C0191vn c0191vn;
        ArrayList arrayList = new ArrayList();
        SQLiteDatabase sQLiteDatabase = null;
        Cursor cursor = null;
        try {
            sQLiteDatabaseA = this.a.a();
            if (sQLiteDatabaseA != null) {
                try {
                    cursorQuery = sQLiteDatabaseA.query(false, this.b, null, "scope=?", new String[]{str}, null, null, "id", String.valueOf(i));
                    if (cursorQuery != null) {
                        while (cursorQuery.moveToNext()) {
                            try {
                                try {
                                    c0191vn = new C0191vn(cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("id")), cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("scope")), cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("timestamp")), cursorQuery.getBlob(cursorQuery.getColumnIndexOrThrow("data")));
                                } catch (Throwable unused) {
                                    c0191vn = null;
                                }
                                if (c0191vn != null) {
                                    arrayList.add(c0191vn);
                                }
                            } catch (Throwable unused2) {
                                sQLiteDatabase = sQLiteDatabaseA;
                                sQLiteDatabaseA = sQLiteDatabase;
                            }
                        }
                    }
                } catch (Throwable unused3) {
                    cursorQuery = null;
                }
                cursor = cursorQuery;
            }
        } catch (Throwable unused4) {
            cursorQuery = null;
        }
        mo.a(cursor);
        this.a.a(sQLiteDatabaseA);
        return arrayList;
    }

    public final long put(String str, long j, byte[] bArr) {
        SQLiteDatabase sQLiteDatabaseA;
        SQLiteDatabase sQLiteDatabase = null;
        try {
            sQLiteDatabaseA = this.a.a();
            if (sQLiteDatabaseA != null) {
                try {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("scope", str);
                    contentValues.put("timestamp", Long.valueOf(j));
                    contentValues.put("data", bArr);
                    long jInsertOrThrow = sQLiteDatabaseA.insertOrThrow(this.b, null, contentValues);
                    this.a.a(sQLiteDatabaseA);
                    return jInsertOrThrow;
                } catch (Throwable unused) {
                    sQLiteDatabase = sQLiteDatabaseA;
                    sQLiteDatabaseA = sQLiteDatabase;
                    this.a.a(sQLiteDatabaseA);
                    return -1L;
                }
            }
        } catch (Throwable unused2) {
        }
        this.a.a(sQLiteDatabaseA);
        return -1L;
    }

    public final TempCacheStorage.Entry get(String str) {
        return (TempCacheStorage.Entry) ud.j.B(get(str, 1));
    }

    public final void removeOlderThan(String str, long j) {
        a("scope=? AND timestamp<?", new String[]{str, String.valueOf(this.c.currentTimeMillis() - j)});
    }

    public C0144tn(InterfaceC0268z6 interfaceC0268z6, String str) {
        this.a = interfaceC0268z6;
        this.b = str;
    }

    public final void remove(long j) {
        a("id=?", new String[]{String.valueOf(j)});
    }

    public final void a(String str, String[] strArr) {
        SQLiteDatabase sQLiteDatabaseA;
        try {
            sQLiteDatabaseA = this.a.a();
            if (sQLiteDatabaseA != null) {
                try {
                    sQLiteDatabaseA.delete(this.b, str, strArr);
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable unused2) {
            sQLiteDatabaseA = null;
        }
        this.a.a(sQLiteDatabaseA);
    }
}
