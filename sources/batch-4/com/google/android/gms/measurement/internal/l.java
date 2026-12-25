package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.ce;
import com.google.android.gms.internal.measurement.uc;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class l extends w8 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String[] f92f = {"last_bundled_timestamp", "ALTER TABLE events ADD COLUMN last_bundled_timestamp INTEGER;", "last_bundled_day", "ALTER TABLE events ADD COLUMN last_bundled_day INTEGER;", "last_sampled_complex_event_id", "ALTER TABLE events ADD COLUMN last_sampled_complex_event_id INTEGER;", "last_sampling_rate", "ALTER TABLE events ADD COLUMN last_sampling_rate INTEGER;", "last_exempt_from_sampling", "ALTER TABLE events ADD COLUMN last_exempt_from_sampling INTEGER;", "current_session_count", "ALTER TABLE events ADD COLUMN current_session_count INTEGER;"};
    private static final String[] g = {"origin", "ALTER TABLE user_attributes ADD COLUMN origin TEXT;"};
    private static final String[] h = {"app_version", "ALTER TABLE apps ADD COLUMN app_version TEXT;", "app_store", "ALTER TABLE apps ADD COLUMN app_store TEXT;", "gmp_version", "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;", "dev_cert_hash", "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;", "measurement_enabled", "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;", "last_bundle_start_timestamp", "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;", "day", "ALTER TABLE apps ADD COLUMN day INTEGER;", "daily_public_events_count", "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;", "daily_events_count", "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;", "daily_conversions_count", "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;", "remote_config", "ALTER TABLE apps ADD COLUMN remote_config BLOB;", "config_fetched_time", "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;", "failed_config_fetch_time", "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;", "app_version_int", "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;", "firebase_instance_id", "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;", "daily_error_events_count", "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;", "daily_realtime_events_count", "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;", "health_monitor_sample", "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;", "android_id", "ALTER TABLE apps ADD COLUMN android_id INTEGER;", "adid_reporting_enabled", "ALTER TABLE apps ADD COLUMN adid_reporting_enabled INTEGER;", "ssaid_reporting_enabled", "ALTER TABLE apps ADD COLUMN ssaid_reporting_enabled INTEGER;", "admob_app_id", "ALTER TABLE apps ADD COLUMN admob_app_id TEXT;", "linked_admob_app_id", "ALTER TABLE apps ADD COLUMN linked_admob_app_id TEXT;", "dynamite_version", "ALTER TABLE apps ADD COLUMN dynamite_version INTEGER;", "safelisted_events", "ALTER TABLE apps ADD COLUMN safelisted_events TEXT;", "ga_app_id", "ALTER TABLE apps ADD COLUMN ga_app_id TEXT;", "config_last_modified_time", "ALTER TABLE apps ADD COLUMN config_last_modified_time TEXT;", "e_tag", "ALTER TABLE apps ADD COLUMN e_tag TEXT;", "session_stitching_token", "ALTER TABLE apps ADD COLUMN session_stitching_token TEXT;"};
    private static final String[] i = {"realtime", "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;"};
    private static final String[] j = {"has_realtime", "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;", "retry_count", "ALTER TABLE queue ADD COLUMN retry_count INTEGER;"};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String[] f93k = {"session_scoped", "ALTER TABLE event_filters ADD COLUMN session_scoped BOOLEAN;"};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String[] f94l = {"session_scoped", "ALTER TABLE property_filters ADD COLUMN session_scoped BOOLEAN;"};
    private static final String[] m = {"previous_install_count", "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;"};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final k f95d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final s8 f96e;

    protected final long L(String str, String str2) {
        SQLiteException e8;
        a4.n.e(str);
        a4.n.e("first_open_count");
        h();
        i();
        SQLiteDatabase sQLiteDatabaseP = P();
        sQLiteDatabaseP.beginTransaction();
        long j2 = 0;
        try {
            try {
                long jK = K("select first_open_count from app2 where app_id=?", new String[]{str}, -1L);
                if (jK == -1) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("app_id", str);
                    contentValues.put("first_open_count", (Integer) 0);
                    contentValues.put("previous_install_count", (Integer) 0);
                    if (sQLiteDatabaseP.insertWithOnConflict("app2", null, contentValues, 5) == -1) {
                        ((j5) this).a.b().r().c("Failed to insert column (got -1). appId", m3.z(str), "first_open_count");
                        return -1L;
                    }
                    jK = 0;
                    ((j5) this).a.b().r().d("Error inserting column. appId", m3.z(str), "first_open_count", e8);
                    return j2;
                }
                try {
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("app_id", str);
                    contentValues2.put("first_open_count", Long.valueOf(1 + jK));
                    if (sQLiteDatabaseP.update("app2", contentValues2, "app_id = ?", new String[]{str}) == 0) {
                        ((j5) this).a.b().r().c("Failed to update column (got 0). appId", m3.z(str), "first_open_count");
                        return -1L;
                    }
                    sQLiteDatabaseP.setTransactionSuccessful();
                    return jK;
                } catch (SQLiteException e9) {
                    e8 = e9;
                    j2 = jK;
                }
            } finally {
                sQLiteDatabaseP.endTransaction();
            }
        } catch (SQLiteException e10) {
            e8 = e10;
        }
    }

    public final long M() {
        return K("select max(bundle_end_timestamp) from queue", null, 0L);
    }

    public final long N() {
        return K("select max(timestamp) from raw_events", null, 0L);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00ab */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x00a8: MOVE (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]) (LINE:162), block:B:28:0x00a8 */
    public final m9 X(String str, String str2) throws Throwable {
        Throwable th;
        SQLiteException e8;
        Cursor cursorQuery;
        Cursor cursor;
        a4.n.e(str);
        a4.n.e(str2);
        h();
        i();
        Cursor cursor2 = null;
        try {
            try {
                cursorQuery = P().query("user_attributes", new String[]{"set_timestamp", "value", "origin"}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    long j2 = cursorQuery.getLong(0);
                    Object objY = Y(cursorQuery, 1);
                    if (objY == null) {
                        cursorQuery.close();
                        return null;
                    }
                    m9 m9Var = new m9(str, cursorQuery.getString(2), str2, j2, objY);
                    if (cursorQuery.moveToNext()) {
                        ((j5) this).a.b().r().b("Got multiple records for user property, expected one. appId", m3.z(str));
                    }
                    cursorQuery.close();
                    return m9Var;
                } catch (SQLiteException e9) {
                    e8 = e9;
                    ((j5) this).a.b().r().d("Error querying user property. appId", m3.z(str), ((j5) this).a.D().f(str2), e8);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                cursor2 = cursor;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (SQLiteException e10) {
            e8 = e10;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (cursor2 != null) {
                cursor2.close();
            }
            throw th;
        }
    }

    @Override // com.google.android.gms.measurement.internal.w8
    protected final boolean l() {
        return false;
    }

    static final void H(ContentValues contentValues, String str, Object obj) {
        a4.n.e("value");
        a4.n.i(obj);
        if (obj instanceof String) {
            contentValues.put("value", (String) obj);
        } else if (obj instanceof Long) {
            contentValues.put("value", (Long) obj);
        } else {
            if (!(obj instanceof Double)) {
                throw new IllegalArgumentException("Invalid value type");
            }
            contentValues.put("value", (Double) obj);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0248: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]) (LINE:559), block:B:101:0x0248 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r4v3, types: [boolean] */
    public final void G(String str, long j2, long j3, e9 e9Var) throws Throwable {
        Throwable th;
        SQLiteException e8;
        ?? IsEmpty;
        ?? r6;
        Cursor cursorRawQuery;
        String string;
        String str2;
        String[] strArr;
        a4.n.i(e9Var);
        h();
        i();
        ?? r3 = 0;
        string = null;
        string = null;
        String string2 = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseP = P();
                IsEmpty = TextUtils.isEmpty(null);
                try {
                    if (IsEmpty != 0) {
                        cursorRawQuery = sQLiteDatabaseP.rawQuery("select app_id, metadata_fingerprint from raw_events where " + (j3 != -1 ? "rowid <= ? and " : "") + "app_id in (select app_id from apps where config_fetched_time >= ?) order by rowid limit 1;", j3 != -1 ? new String[]{String.valueOf(j3), String.valueOf(j2)} : new String[]{String.valueOf(j2)});
                        if (!cursorRawQuery.moveToFirst()) {
                            cursorRawQuery.close();
                            return;
                        } else {
                            string2 = cursorRawQuery.getString(0);
                            string = cursorRawQuery.getString(1);
                            cursorRawQuery.close();
                        }
                    } else {
                        cursorRawQuery = sQLiteDatabaseP.rawQuery("select metadata_fingerprint from raw_events where app_id = ?" + (j3 != -1 ? " and rowid <= ?" : "") + " order by rowid limit 1;", j3 != -1 ? new String[]{null, String.valueOf(j3)} : new String[]{null});
                        if (!cursorRawQuery.moveToFirst()) {
                            cursorRawQuery.close();
                            return;
                        } else {
                            string = cursorRawQuery.getString(0);
                            cursorRawQuery.close();
                        }
                    }
                    Cursor cursor = cursorRawQuery;
                    String str3 = string;
                    try {
                        String str4 = str3;
                        Cursor cursorQuery = sQLiteDatabaseP.query("raw_events_metadata", new String[]{"metadata"}, "app_id = ? and metadata_fingerprint = ?", new String[]{string2, str3}, null, null, "rowid", "2");
                        try {
                            if (!cursorQuery.moveToFirst()) {
                                ((j5) this).a.b().r().b("Raw event metadata record is missing. appId", m3.z(string2));
                                cursorQuery.close();
                                return;
                            }
                            try {
                                try {
                                    com.google.android.gms.internal.measurement.z4 z4Var = (com.google.android.gms.internal.measurement.z4) ((com.google.android.gms.internal.measurement.y4) j9.C(com.google.android.gms.internal.measurement.z4.L1(), cursorQuery.getBlob(0))).n();
                                    if (cursorQuery.moveToNext()) {
                                        ((j5) this).a.b().w().b("Get multiple raw event metadata records, expected one. appId", m3.z(string2));
                                    }
                                    cursorQuery.close();
                                    a4.n.i(z4Var);
                                    e9Var.a = z4Var;
                                    if (j3 != -1) {
                                        str2 = "app_id = ? and metadata_fingerprint = ? and rowid <= ?";
                                        strArr = new String[]{string2, str4, String.valueOf(j3)};
                                    } else {
                                        str2 = "app_id = ? and metadata_fingerprint = ?";
                                        strArr = new String[]{string2, str4};
                                    }
                                    Cursor cursorQuery2 = sQLiteDatabaseP.query("raw_events", new String[]{"rowid", "name", "timestamp", "data"}, str2, strArr, null, null, "rowid", null);
                                    if (!cursorQuery2.moveToFirst()) {
                                        ((j5) this).a.b().w().b("Raw event data disappeared while in transaction. appId", m3.z(string2));
                                        cursorQuery2.close();
                                        return;
                                    }
                                    do {
                                        long j4 = cursorQuery2.getLong(0);
                                        try {
                                            com.google.android.gms.internal.measurement.n4 n4Var = (com.google.android.gms.internal.measurement.n4) j9.C(com.google.android.gms.internal.measurement.o4.C(), cursorQuery2.getBlob(3));
                                            n4Var.B(cursorQuery2.getString(1));
                                            n4Var.G(cursorQuery2.getLong(2));
                                            if (!e9Var.a(j4, (com.google.android.gms.internal.measurement.o4) n4Var.n())) {
                                                cursorQuery2.close();
                                                return;
                                            }
                                        } catch (IOException e9) {
                                            ((j5) this).a.b().r().c("Data loss. Failed to merge raw event. appId", m3.z(string2), e9);
                                        }
                                    } while (cursorQuery2.moveToNext());
                                    cursorQuery2.close();
                                } catch (IOException e10) {
                                    ((j5) this).a.b().r().c("Data loss. Failed to merge raw event metadata. appId", m3.z(string2), e10);
                                    cursorQuery.close();
                                }
                            } catch (SQLiteException e11) {
                                e8 = e11;
                                IsEmpty = str4;
                                ((j5) this).a.b().r().c("Data loss. Error selecting raw event. appId", m3.z(string2), e8);
                                if (IsEmpty != 0) {
                                    IsEmpty.close();
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                r3 = str4;
                                if (r3 != 0) {
                                    r3.close();
                                }
                                throw th;
                            }
                        } catch (SQLiteException e12) {
                            e8 = e12;
                            str4 = cursorQuery;
                        } catch (Throwable th3) {
                            th = th3;
                            str4 = cursorQuery;
                        }
                    } catch (SQLiteException e13) {
                        e8 = e13;
                        IsEmpty = cursor;
                    } catch (Throwable th4) {
                        th = th4;
                        r3 = cursor;
                    }
                } catch (SQLiteException e14) {
                    e8 = e14;
                }
            } catch (Throwable th5) {
                th = th5;
                r3 = r6;
            }
        } catch (SQLiteException e15) {
            e8 = e15;
            IsEmpty = 0;
        } catch (Throwable th6) {
            th = th6;
        }
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0292 */
    public final m5 R(String str) throws Throwable {
        Throwable th;
        SQLiteException e8;
        Cursor cursorQuery;
        a4.n.e(str);
        h();
        i();
        Cursor cursor = null;
        try {
            try {
                cursorQuery = P().query("apps", new String[]{"app_instance_id", "gmp_app_id", "resettable_device_id_hash", "last_bundle_index", "last_bundle_start_timestamp", "last_bundle_end_timestamp", "app_version", "app_store", "gmp_version", "dev_cert_hash", "measurement_enabled", "day", "daily_public_events_count", "daily_events_count", "daily_conversions_count", "config_fetched_time", "failed_config_fetch_time", "app_version_int", "firebase_instance_id", "daily_error_events_count", "daily_realtime_events_count", "health_monitor_sample", "android_id", "adid_reporting_enabled", "admob_app_id", "dynamite_version", "safelisted_events", "ga_app_id", "session_stitching_token"}, "app_id=?", new String[]{str}, null, null, null);
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    try {
                        m5 m5Var = new m5(this.b.c0(), str);
                        m5Var.h(cursorQuery.getString(0));
                        m5Var.w(cursorQuery.getString(1));
                        m5Var.F(cursorQuery.getString(2));
                        m5Var.B(cursorQuery.getLong(3));
                        m5Var.C(cursorQuery.getLong(4));
                        m5Var.z(cursorQuery.getLong(5));
                        m5Var.j(cursorQuery.getString(6));
                        m5Var.i(cursorQuery.getString(7));
                        m5Var.x(cursorQuery.getLong(8));
                        m5Var.s(cursorQuery.getLong(9));
                        m5Var.D(cursorQuery.isNull(10) || cursorQuery.getInt(10) != 0);
                        m5Var.r(cursorQuery.getLong(11));
                        m5Var.p(cursorQuery.getLong(12));
                        m5Var.o(cursorQuery.getLong(13));
                        m5Var.m(cursorQuery.getLong(14));
                        m5Var.l(cursorQuery.getLong(15));
                        m5Var.u(cursorQuery.getLong(16));
                        m5Var.k(cursorQuery.isNull(17) ? -2147483648L : cursorQuery.getInt(17));
                        m5Var.v(cursorQuery.getString(18));
                        m5Var.n(cursorQuery.getLong(19));
                        m5Var.q(cursorQuery.getLong(20));
                        m5Var.y(cursorQuery.getString(21));
                        m5Var.g(cursorQuery.isNull(23) || cursorQuery.getInt(23) != 0);
                        m5Var.f(cursorQuery.getString(24));
                        m5Var.t(cursorQuery.isNull(25) ? 0L : cursorQuery.getLong(25));
                        if (!cursorQuery.isNull(26)) {
                            m5Var.G(Arrays.asList(cursorQuery.getString(26).split(",", -1)));
                        }
                        ce.c();
                        if (((j5) this).a.z().B(null, c3.t0)) {
                            m5Var.H(cursorQuery.getString(28));
                        }
                        m5Var.d();
                        if (cursorQuery.moveToNext()) {
                            ((j5) this).a.b().r().b("Got multiple records for app, expected one. appId", m3.z(str));
                        }
                        cursorQuery.close();
                        return m5Var;
                    } catch (SQLiteException e9) {
                        e8 = e9;
                    }
                } catch (SQLiteException e10) {
                    e8 = e10;
                }
            } catch (Throwable th2) {
                th = th2;
                cursor = cursorQuery;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e11) {
            e8 = e11;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        ((j5) this).a.b().r().c("Error querying app. appId", m3.z(str), e8);
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0166 */
    public final d S(String str, String str2) throws Throwable {
        Throwable th;
        SQLiteException e8;
        Cursor cursorQuery;
        a4.n.e(str);
        a4.n.e(str2);
        h();
        i();
        Cursor cursor = null;
        try {
            try {
                cursorQuery = P().query("conditional_properties", new String[]{"origin", "value", "active", "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    String string = cursorQuery.getString(0);
                    if (string == null) {
                        string = "";
                    }
                    String str3 = string;
                    Object objY = Y(cursorQuery, 1);
                    boolean z = cursorQuery.getInt(2) != 0;
                    String string2 = cursorQuery.getString(3);
                    long j2 = cursorQuery.getLong(4);
                    j9 j9VarG0 = this.b.g0();
                    byte[] blob = cursorQuery.getBlob(5);
                    Parcelable.Creator<v> creator = v.CREATOR;
                    d dVar = new d(str, str3, new k9(str2, cursorQuery.getLong(8), objY, str3), cursorQuery.getLong(6), z, string2, (v) j9VarG0.z(blob, creator), j2, (v) this.b.g0().z(cursorQuery.getBlob(7), creator), cursorQuery.getLong(9), (v) this.b.g0().z(cursorQuery.getBlob(10), creator));
                    if (cursorQuery.moveToNext()) {
                        ((j5) this).a.b().r().c("Got multiple records for conditional property, expected one", m3.z(str), ((j5) this).a.D().f(str2));
                    }
                    cursorQuery.close();
                    return dVar;
                } catch (SQLiteException e9) {
                    e8 = e9;
                    ((j5) this).a.b().r().d("Error querying conditional property", m3.z(str), ((j5) this).a.D().f(str2), e8);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                cursor = cursorQuery;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e10) {
            e8 = e10;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    public final j T(long j2, String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        return U(j2, str, 1L, false, false, z3, false, z5);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0147 */
    public final j U(long j2, String str, long j3, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) throws Throwable {
        Throwable th;
        Cursor cursor;
        SQLiteException e8;
        a4.n.e(str);
        h();
        i();
        String[] strArr = {str};
        j jVar = new j();
        try {
            SQLiteDatabase sQLiteDatabaseP = P();
            Cursor cursorQuery = sQLiteDatabaseP.query("apps", new String[]{"day", "daily_events_count", "daily_public_events_count", "daily_conversions_count", "daily_error_events_count", "daily_realtime_events_count"}, "app_id=?", new String[]{str}, null, null, null);
            try {
                if (!cursorQuery.moveToFirst()) {
                    ((j5) this).a.b().w().b("Not updating daily counts, app is not known. appId", m3.z(str));
                    cursorQuery.close();
                    return jVar;
                }
                if (cursorQuery.getLong(0) == j2) {
                    jVar.b = cursorQuery.getLong(1);
                    jVar.a = cursorQuery.getLong(2);
                    jVar.c = cursorQuery.getLong(3);
                    jVar.f72d = cursorQuery.getLong(4);
                    jVar.f73e = cursorQuery.getLong(5);
                }
                if (z) {
                    jVar.b += j3;
                }
                if (z2) {
                    jVar.a += j3;
                }
                if (z3) {
                    jVar.c += j3;
                }
                if (z4) {
                    jVar.f72d += j3;
                }
                if (z5) {
                    jVar.f73e += j3;
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("day", Long.valueOf(j2));
                contentValues.put("daily_public_events_count", Long.valueOf(jVar.a));
                contentValues.put("daily_events_count", Long.valueOf(jVar.b));
                contentValues.put("daily_conversions_count", Long.valueOf(jVar.c));
                contentValues.put("daily_error_events_count", Long.valueOf(jVar.f72d));
                contentValues.put("daily_realtime_events_count", Long.valueOf(jVar.f73e));
                sQLiteDatabaseP.update("apps", contentValues, "app_id=?", strArr);
                cursorQuery.close();
                return jVar;
            } catch (SQLiteException e9) {
                e8 = e9;
                cursor = cursorQuery;
                try {
                    ((j5) this).a.b().r().c("Error updating daily counts. appId", m3.z(str), e8);
                    if (cursor != null) {
                        cursor.close();
                    }
                    return jVar;
                } catch (Throwable th2) {
                    th = th2;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                cursor = cursorQuery;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e10) {
            e8 = e10;
            cursor = null;
        } catch (Throwable th4) {
            th = th4;
            cursor = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0140 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r3v5, types: [android.database.Cursor] */
    public final r V(String str, String str2) throws Throwable {
        Throwable th;
        SQLiteException e8;
        Boolean boolValueOf;
        a4.n.e(str);
        a4.n.e(str2);
        h();
        i();
        ?? Query = "current_bundle_count";
        ?? r2 = 0;
        try {
            try {
                Query = P().query("events", (String[]) new ArrayList(Arrays.asList("lifetime_count", "current_bundle_count", "last_fire_timestamp", "last_bundled_timestamp", "last_bundled_day", "last_sampled_complex_event_id", "last_sampling_rate", "last_exempt_from_sampling", "current_session_count")).toArray(new String[0]), "app_id=? and name=?", new String[]{str, str2}, null, null, null);
                try {
                    if (!Query.moveToFirst()) {
                        Query.close();
                        return null;
                    }
                    long j2 = Query.getLong(0);
                    long j3 = Query.getLong(1);
                    long j4 = Query.getLong(2);
                    long j5 = Query.isNull(3) ? 0L : Query.getLong(3);
                    Long lValueOf = Query.isNull(4) ? null : Long.valueOf(Query.getLong(4));
                    Long lValueOf2 = Query.isNull(5) ? null : Long.valueOf(Query.getLong(5));
                    Long lValueOf3 = Query.isNull(6) ? null : Long.valueOf(Query.getLong(6));
                    if (Query.isNull(7)) {
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(Query.getLong(7) == 1);
                    }
                    r rVar = new r(str, str2, j2, j3, Query.isNull(8) ? 0L : Query.getLong(8), j4, j5, lValueOf, lValueOf2, lValueOf3, boolValueOf);
                    if (Query.moveToNext()) {
                        ((j5) this).a.b().r().b("Got multiple records for event aggregates, expected one. appId", m3.z(str));
                    }
                    Query.close();
                    return rVar;
                } catch (SQLiteException e9) {
                    e8 = e9;
                    ((j5) this).a.b().r().d("Error querying events. appId", m3.z(str), ((j5) this).a.D().d(str2), e8);
                    if (Query != 0) {
                        Query.close();
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                r2 = Query;
                if (r2 != 0) {
                    r2.close();
                }
                throw th;
            }
        } catch (SQLiteException e10) {
            e8 = e10;
            Query = 0;
        } catch (Throwable th3) {
            th = th3;
            if (r2 != 0) {
                r2.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x019e */
    public final List b0(String str, String[] strArr) throws Throwable {
        Throwable th;
        Cursor cursor;
        SQLiteException e8;
        int i2;
        boolean z;
        h();
        i();
        ArrayList arrayList = new ArrayList();
        try {
            ((j5) this).a.z();
            int i3 = 4;
            Cursor cursorQuery = P().query("conditional_properties", new String[]{"app_id", "origin", "name", "value", "active", "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"}, str, strArr, null, null, "rowid", "1001");
            try {
                if (!cursorQuery.moveToFirst()) {
                    cursorQuery.close();
                    return arrayList;
                }
                while (true) {
                    int size = arrayList.size();
                    ((j5) this).a.z();
                    if (size >= 1000) {
                        k3 k3VarR = ((j5) this).a.b().r();
                        ((j5) this).a.z();
                        k3VarR.b("Read more than the max allowed conditional properties, ignoring extra", 1000);
                        break;
                    }
                    String string = cursorQuery.getString(0);
                    String string2 = cursorQuery.getString(1);
                    String string3 = cursorQuery.getString(2);
                    Object objY = Y(cursorQuery, 3);
                    if (cursorQuery.getInt(i3) != 0) {
                        i2 = 5;
                        z = true;
                    } else {
                        i2 = 5;
                        z = false;
                    }
                    String string4 = cursorQuery.getString(i2);
                    long j2 = cursorQuery.getLong(6);
                    j9 j9VarG0 = this.b.g0();
                    byte[] blob = cursorQuery.getBlob(7);
                    Parcelable.Creator<v> creator = v.CREATOR;
                    v vVar = (v) j9VarG0.z(blob, creator);
                    arrayList.add(new d(string, string2, new k9(string3, cursorQuery.getLong(10), objY, string2), cursorQuery.getLong(8), z, string4, vVar, j2, (v) this.b.g0().z(cursorQuery.getBlob(9), creator), cursorQuery.getLong(11), (v) this.b.g0().z(cursorQuery.getBlob(12), creator)));
                    if (!cursorQuery.moveToNext()) {
                        break;
                    }
                    i3 = 4;
                }
                cursorQuery.close();
                return arrayList;
            } catch (SQLiteException e9) {
                e8 = e9;
                cursor = cursorQuery;
                try {
                    ((j5) this).a.b().r().b("Error querying conditional user property value", e8);
                    List listEmptyList = Collections.emptyList();
                    if (cursor != null) {
                        cursor.close();
                    }
                    return listEmptyList;
                } catch (Throwable th2) {
                    th = th2;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                cursor = cursorQuery;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e10) {
            e8 = e10;
            cursor = null;
        } catch (Throwable th4) {
            th = th4;
            cursor = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00ba */
    public final List c0(String str) {
        a4.n.e(str);
        h();
        i();
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                ((j5) this).a.z();
                cursorQuery = P().query("user_attributes", new String[]{"name", "origin", "set_timestamp", "value"}, "app_id=?", new String[]{str}, null, null, "rowid", "1000");
                if (!cursorQuery.moveToFirst()) {
                    cursorQuery.close();
                    return arrayList;
                }
                do {
                    String string = cursorQuery.getString(0);
                    String string2 = cursorQuery.getString(1);
                    if (string2 == null) {
                        string2 = "";
                    }
                    String str2 = string2;
                    long j2 = cursorQuery.getLong(2);
                    Object objY = Y(cursorQuery, 3);
                    if (objY == null) {
                        ((j5) this).a.b().r().b("Read invalid user property value, ignoring it. appId", m3.z(str));
                    } else {
                        arrayList.add(new m9(str, str2, string, j2, objY));
                    }
                } while (cursorQuery.moveToNext());
                cursorQuery.close();
                return arrayList;
            } catch (SQLiteException e8) {
                ((j5) this).a.b().r().c("Error querying user properties. appId", m3.z(str), e8);
                List listEmptyList = Collections.emptyList();
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return listEmptyList;
            }
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        throw th;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x014d */
    /* JADX WARN: Code duplicated, block: B:50:0x0154 */
    public final List d0(String str, String str2, String str3) throws Throwable {
        SQLiteException e8;
        Throwable th;
        Cursor cursor;
        String string;
        a4.n.e(str);
        h();
        i();
        ArrayList arrayList = new ArrayList();
        try {
            try {
                ArrayList arrayList2 = new ArrayList(3);
                try {
                    arrayList2.add(str);
                    StringBuilder sb = new StringBuilder("app_id=?");
                    try {
                        if (TextUtils.isEmpty(str2)) {
                            string = str2;
                        } else {
                            string = str2;
                            arrayList2.add(string);
                            sb.append(" and origin=?");
                        }
                        if (!TextUtils.isEmpty(str3)) {
                            arrayList2.add(str3 + "*");
                            sb.append(" and name glob ?");
                        }
                        String[] strArr = (String[]) arrayList2.toArray(new String[arrayList2.size()]);
                        String string2 = sb.toString();
                        ((j5) this).a.z();
                        Cursor cursorQuery = P().query("user_attributes", new String[]{"name", "set_timestamp", "value", "origin"}, string2, strArr, null, null, "rowid", "1001");
                        try {
                            if (!cursorQuery.moveToFirst()) {
                                cursorQuery.close();
                                return arrayList;
                            }
                            do {
                                int size = arrayList.size();
                                ((j5) this).a.z();
                                if (size >= 1000) {
                                    k3 k3VarR = ((j5) this).a.b().r();
                                    ((j5) this).a.z();
                                    k3VarR.b("Read more than the max allowed user properties, ignoring excess", 1000);
                                    break;
                                }
                                String string3 = cursorQuery.getString(0);
                                long j2 = cursorQuery.getLong(1);
                                Object objY = Y(cursorQuery, 2);
                                string = cursorQuery.getString(3);
                                if (objY == null) {
                                    ((j5) this).a.b().r().d("(2)Read invalid user property value, ignoring it", m3.z(str), string, str3);
                                } else {
                                    arrayList.add(new m9(str, string, string3, j2, objY));
                                }
                            } while (cursorQuery.moveToNext());
                            cursorQuery.close();
                            return arrayList;
                        } catch (SQLiteException e9) {
                            e8 = e9;
                            cursor = cursorQuery;
                            try {
                                ((j5) this).a.b().r().d("(2)Error querying user properties", m3.z(str), string, e8);
                                List listEmptyList = Collections.emptyList();
                                if (cursor != null) {
                                    cursor.close();
                                }
                                return listEmptyList;
                            } catch (Throwable th2) {
                                th = th2;
                                if (cursor != null) {
                                    cursor.close();
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            cursor = cursorQuery;
                            if (cursor != null) {
                                cursor.close();
                            }
                            throw th;
                        }
                    } catch (SQLiteException e10) {
                        e8 = e10;
                        cursor = null;
                        try {
                            ((j5) this).a.b().r().d("(2)Error querying user properties", m3.z(str), string, e8);
                            List listEmptyList2 = Collections.emptyList();
                            if (cursor != null) {
                                cursor.close();
                            }
                            return listEmptyList2;
                        } catch (Throwable th4) {
                            th = th4;
                            if (cursor != null) {
                                cursor.close();
                            }
                            throw th;
                        }
                    }
                } catch (SQLiteException e11) {
                    e8 = e11;
                    string = str2;
                    cursor = null;
                    try {
                        ((j5) this).a.b().r().d("(2)Error querying user properties", m3.z(str), string, e8);
                        List listEmptyList3 = Collections.emptyList();
                        if (cursor != null) {
                            cursor.close();
                        }
                        return listEmptyList3;
                    } catch (Throwable th5) {
                        th = th5;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                }
            } catch (Throwable th6) {
                th = th6;
                cursor = null;
            }
        } catch (SQLiteException e12) {
            e8 = e12;
        }
    }

    final void n(String str, List list) {
        Iterator it;
        String str2;
        String str3;
        com.google.android.gms.internal.measurement.b3 b3Var;
        boolean z;
        String str4 = "app_id=? and audience_id=?";
        a4.n.i(list);
        int i2 = 0;
        while (i2 < list.size()) {
            com.google.android.gms.internal.measurement.b3 b3Var2 = (com.google.android.gms.internal.measurement.b3) ((com.google.android.gms.internal.measurement.c3) list.get(i2)).u();
            if (b3Var2.q() != 0) {
                b3Var = b3Var2;
                int i3 = 0;
                while (i3 < b3Var.q()) {
                    com.google.android.gms.internal.measurement.d3 d3Var = (com.google.android.gms.internal.measurement.d3) b3Var.v(i3).u();
                    com.google.android.gms.internal.measurement.d3 d3Var2 = (com.google.android.gms.internal.measurement.d3) d3Var.k();
                    String strB = r4.q.b(d3Var.v());
                    if (strB != null) {
                        d3Var2.s(strB);
                        z = true;
                    } else {
                        z = false;
                    }
                    int i4 = 0;
                    while (i4 < d3Var.q()) {
                        com.google.android.gms.internal.measurement.g3 g3VarU = d3Var.u(i4);
                        com.google.android.gms.internal.measurement.d3 d3Var3 = d3Var;
                        String str5 = str4;
                        String strA = r4.x.a(g3VarU.C(), r4.r.a, r4.r.b);
                        if (strA != null) {
                            com.google.android.gms.internal.measurement.f3 f3Var = (com.google.android.gms.internal.measurement.f3) g3VarU.u();
                            f3Var.q(strA);
                            d3Var2.t(i4, (com.google.android.gms.internal.measurement.g3) f3Var.n());
                            z = true;
                        }
                        i4++;
                        d3Var = d3Var3;
                        str4 = str5;
                    }
                    String str6 = str4;
                    if (z) {
                        b3Var.t(i3, d3Var2);
                        list.set(i2, (com.google.android.gms.internal.measurement.c3) b3Var2.n());
                        b3Var = b3Var2;
                    }
                    i3++;
                    str4 = str6;
                }
                str3 = str4;
            } else {
                str3 = str4;
                b3Var = b3Var2;
            }
            if (b3Var.s() != 0) {
                for (int i5 = 0; i5 < b3Var.s(); i5++) {
                    com.google.android.gms.internal.measurement.n3 n3VarY = b3Var.y(i5);
                    String strA2 = r4.x.a(n3VarY.C(), r4.s.a, r4.s.b);
                    if (strA2 != null) {
                        com.google.android.gms.internal.measurement.m3 m3Var = (com.google.android.gms.internal.measurement.m3) n3VarY.u();
                        m3Var.q(strA2);
                        b3Var.u(i5, m3Var);
                        list.set(i2, (com.google.android.gms.internal.measurement.c3) b3Var2.n());
                        b3Var = b3Var2;
                    }
                }
            }
            i2++;
            str4 = str3;
        }
        String str7 = str4;
        i();
        h();
        a4.n.e(str);
        a4.n.i(list);
        SQLiteDatabase sQLiteDatabaseP = P();
        sQLiteDatabaseP.beginTransaction();
        try {
            i();
            h();
            a4.n.e(str);
            SQLiteDatabase sQLiteDatabaseP2 = P();
            sQLiteDatabaseP2.delete("property_filters", "app_id=?", new String[]{str});
            sQLiteDatabaseP2.delete("event_filters", "app_id=?", new String[]{str});
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                com.google.android.gms.internal.measurement.c3 c3Var = (com.google.android.gms.internal.measurement.c3) it2.next();
                i();
                h();
                a4.n.e(str);
                a4.n.i(c3Var);
                if (c3Var.J()) {
                    int iY = c3Var.y();
                    Iterator it3 = c3Var.F().iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            if (!((com.google.android.gms.internal.measurement.e3) it3.next()).N()) {
                                ((j5) this).a.b().w().c("Event filter with no ID. Audience definition ignored. appId, audienceId", m3.z(str), Integer.valueOf(iY));
                                break;
                            }
                        } else {
                            Iterator it4 = c3Var.G().iterator();
                            while (true) {
                                if (!it4.hasNext()) {
                                    Iterator it5 = c3Var.F().iterator();
                                    while (true) {
                                        if (!it5.hasNext()) {
                                            it = it2;
                                            str2 = str;
                                            Iterator it6 = c3Var.G().iterator();
                                            while (true) {
                                                if (!it6.hasNext()) {
                                                    it2 = it;
                                                    break;
                                                }
                                                com.google.android.gms.internal.measurement.n3 n3Var = (com.google.android.gms.internal.measurement.n3) it6.next();
                                                i();
                                                h();
                                                a4.n.e(str);
                                                a4.n.i(n3Var);
                                                if (n3Var.C().isEmpty()) {
                                                    ((j5) this).a.b().w().d("Property filter had no property name. Audience definition ignored. appId, audienceId, filterId", m3.z(str), Integer.valueOf(iY), String.valueOf(n3Var.I() ? Integer.valueOf(n3Var.y()) : null));
                                                } else {
                                                    byte[] bArrJ = n3Var.j();
                                                    ContentValues contentValues = new ContentValues();
                                                    contentValues.put("app_id", str2);
                                                    contentValues.put("audience_id", Integer.valueOf(iY));
                                                    contentValues.put("filter_id", n3Var.I() ? Integer.valueOf(n3Var.y()) : null);
                                                    Iterator it7 = it6;
                                                    contentValues.put("property_name", n3Var.C());
                                                    contentValues.put("session_scoped", n3Var.J() ? Boolean.valueOf(n3Var.H()) : null);
                                                    contentValues.put("data", bArrJ);
                                                    try {
                                                        if (P().insertWithOnConflict("property_filters", null, contentValues, 5) == -1) {
                                                            ((j5) this).a.b().r().b("Failed to insert property filter (got -1). appId", m3.z(str));
                                                        } else {
                                                            it6 = it7;
                                                        }
                                                    } catch (SQLiteException e8) {
                                                        ((j5) this).a.b().r().c("Error storing property filter. appId", m3.z(str), e8);
                                                    }
                                                }
                                            }
                                        } else {
                                            com.google.android.gms.internal.measurement.e3 e3Var = (com.google.android.gms.internal.measurement.e3) it5.next();
                                            i();
                                            h();
                                            a4.n.e(str);
                                            a4.n.i(e3Var);
                                            if (!e3Var.F().isEmpty()) {
                                                byte[] bArrJ2 = e3Var.j();
                                                ContentValues contentValues2 = new ContentValues();
                                                it = it2;
                                                str2 = str;
                                                contentValues2.put("app_id", str2);
                                                contentValues2.put("audience_id", Integer.valueOf(iY));
                                                contentValues2.put("filter_id", e3Var.N() ? Integer.valueOf(e3Var.z()) : null);
                                                contentValues2.put("event_name", e3Var.F());
                                                contentValues2.put("session_scoped", e3Var.O() ? Boolean.valueOf(e3Var.L()) : null);
                                                contentValues2.put("data", bArrJ2);
                                                try {
                                                    if (P().insertWithOnConflict("event_filters", null, contentValues2, 5) == -1) {
                                                        ((j5) this).a.b().r().b("Failed to insert event filter (got -1). appId", m3.z(str));
                                                    }
                                                    it2 = it;
                                                } catch (SQLiteException e9) {
                                                    ((j5) this).a.b().r().c("Error storing event filter. appId", m3.z(str), e9);
                                                    i();
                                                    h();
                                                    a4.n.e(str);
                                                    SQLiteDatabase sQLiteDatabaseP3 = P();
                                                    String str8 = str7;
                                                    sQLiteDatabaseP3.delete("property_filters", str8, new String[]{str2, String.valueOf(iY)});
                                                    sQLiteDatabaseP3.delete("event_filters", str8, new String[]{str2, String.valueOf(iY)});
                                                    str7 = str8;
                                                    it2 = it;
                                                    break;
                                                }
                                            } else {
                                                ((j5) this).a.b().w().d("Event filter had no event name. Audience definition ignored. appId, audienceId, filterId", m3.z(str), Integer.valueOf(iY), String.valueOf(e3Var.N() ? Integer.valueOf(e3Var.z()) : null));
                                                it = it2;
                                                str2 = str;
                                            }
                                        }
                                        i();
                                        h();
                                        a4.n.e(str);
                                        SQLiteDatabase sQLiteDatabaseP4 = P();
                                        String str9 = str7;
                                        sQLiteDatabaseP4.delete("property_filters", str9, new String[]{str2, String.valueOf(iY)});
                                        sQLiteDatabaseP4.delete("event_filters", str9, new String[]{str2, String.valueOf(iY)});
                                        str7 = str9;
                                        it2 = it;
                                        break;
                                    }
                                }
                                if (!((com.google.android.gms.internal.measurement.n3) it4.next()).I()) {
                                    ((j5) this).a.b().w().c("Property filter with no ID. Audience definition ignored. appId, audienceId", m3.z(str), Integer.valueOf(iY));
                                    break;
                                }
                            }
                        }
                    }
                } else {
                    ((j5) this).a.b().w().b("Audience with no ID. appId", m3.z(str));
                }
            }
            ArrayList arrayList = new ArrayList();
            Iterator it8 = list.iterator();
            while (it8.hasNext()) {
                com.google.android.gms.internal.measurement.c3 c3Var2 = (com.google.android.gms.internal.measurement.c3) it8.next();
                arrayList.add(c3Var2.J() ? Integer.valueOf(c3Var2.y()) : null);
            }
            a4.n.e(str);
            i();
            h();
            SQLiteDatabase sQLiteDatabaseP5 = P();
            try {
                long jI = I("select count(1) from audience_filter_values where app_id=?", new String[]{str});
                int iMax = Math.max(0, Math.min(2000, ((j5) this).a.z().o(str, c3.G)));
                if (jI > iMax) {
                    ArrayList arrayList2 = new ArrayList();
                    int i6 = 0;
                    while (true) {
                        if (i6 >= arrayList.size()) {
                            String strJoin = TextUtils.join(",", arrayList2);
                            StringBuilder sb = new StringBuilder();
                            sb.append("audience_id in (select audience_id from audience_filter_values where app_id=? and audience_id not in ");
                            sb.append("(" + strJoin + ")");
                            sb.append(" order by rowid desc limit -1 offset ?)");
                            sQLiteDatabaseP5.delete("audience_filter_values", sb.toString(), new String[]{str, Integer.toString(iMax)});
                            break;
                        }
                        Integer num = (Integer) arrayList.get(i6);
                        if (num == null) {
                            break;
                        }
                        arrayList2.add(Integer.toString(num.intValue()));
                        i6++;
                    }
                }
            } catch (SQLiteException e10) {
                ((j5) this).a.b().r().c("Database error querying filters. appId", m3.z(str), e10);
            }
            sQLiteDatabaseP.setTransactionSuccessful();
            sQLiteDatabaseP.endTransaction();
        } catch (Throwable th) {
            sQLiteDatabaseP.endTransaction();
            throw th;
        }
    }

    public final void p(m5 m5Var) {
        a4.n.i(m5Var);
        h();
        i();
        String strD0 = m5Var.d0();
        a4.n.i(strD0);
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", strD0);
        contentValues.put("app_instance_id", m5Var.e0());
        contentValues.put("gmp_app_id", m5Var.i0());
        contentValues.put("resettable_device_id_hash", m5Var.a());
        contentValues.put("last_bundle_index", Long.valueOf(m5Var.Y()));
        contentValues.put("last_bundle_start_timestamp", Long.valueOf(m5Var.Z()));
        contentValues.put("last_bundle_end_timestamp", Long.valueOf(m5Var.X()));
        contentValues.put("app_version", m5Var.g0());
        contentValues.put("app_store", m5Var.f0());
        contentValues.put("gmp_version", Long.valueOf(m5Var.W()));
        contentValues.put("dev_cert_hash", Long.valueOf(m5Var.T()));
        contentValues.put("measurement_enabled", Boolean.valueOf(m5Var.J()));
        contentValues.put("day", Long.valueOf(m5Var.S()));
        contentValues.put("daily_public_events_count", Long.valueOf(m5Var.Q()));
        contentValues.put("daily_events_count", Long.valueOf(m5Var.P()));
        contentValues.put("daily_conversions_count", Long.valueOf(m5Var.N()));
        contentValues.put("config_fetched_time", Long.valueOf(m5Var.M()));
        contentValues.put("failed_config_fetch_time", Long.valueOf(m5Var.V()));
        contentValues.put("app_version_int", Long.valueOf(m5Var.L()));
        contentValues.put("firebase_instance_id", m5Var.h0());
        contentValues.put("daily_error_events_count", Long.valueOf(m5Var.O()));
        contentValues.put("daily_realtime_events_count", Long.valueOf(m5Var.R()));
        contentValues.put("health_monitor_sample", m5Var.j0());
        m5Var.A();
        contentValues.put("android_id", (Long) 0L);
        contentValues.put("adid_reporting_enabled", Boolean.valueOf(m5Var.I()));
        contentValues.put("admob_app_id", m5Var.b0());
        contentValues.put("dynamite_version", Long.valueOf(m5Var.U()));
        contentValues.put("session_stitching_token", m5Var.b());
        List listC = m5Var.c();
        if (listC != null) {
            if (listC.isEmpty()) {
                ((j5) this).a.b().w().b("Safelisted events should not be an empty list. appId", strD0);
            } else {
                contentValues.put("safelisted_events", TextUtils.join(",", listC));
            }
        }
        uc.c();
        if (((j5) this).a.z().B(null, c3.k0) && !contentValues.containsKey("safelisted_events")) {
            contentValues.put("safelisted_events", (String) null);
        }
        try {
            SQLiteDatabase sQLiteDatabaseP = P();
            if (sQLiteDatabaseP.update("apps", contentValues, "app_id = ?", new String[]{strD0}) == 0 && sQLiteDatabaseP.insertWithOnConflict("apps", null, contentValues, 5) == -1) {
                ((j5) this).a.b().r().b("Failed to insert/update app (got -1). appId", m3.z(strD0));
            }
        } catch (SQLiteException e8) {
            ((j5) this).a.b().r().c("Error storing app. appId", m3.z(strD0), e8);
        }
    }

    public final boolean r() {
        return I("select count(1) > 0 from raw_events", null) != 0;
    }

    public final boolean s() {
        return I("select count(1) > 0 from queue where has_realtime = 1", null) != 0;
    }

    public final boolean t() {
        return I("select count(1) > 0 from raw_events where realtime = 1", null) != 0;
    }

    protected final boolean u() {
        Context contextF = ((j5) this).a.f();
        ((j5) this).a.z();
        return contextF.getDatabasePath("google_app_measurement.db").exists();
    }

    l(g9 g9Var) {
        super(g9Var);
        this.f96e = new s8(((j5) this).a.c());
        ((j5) this).a.z();
        this.f95d = new k(this, ((j5) this).a.f(), "google_app_measurement.db");
    }

    private final long I(String str, String[] strArr) {
        Cursor cursor = null;
        try {
            try {
                Cursor cursorRawQuery = P().rawQuery(str, strArr);
                if (cursorRawQuery.moveToFirst()) {
                    long j2 = cursorRawQuery.getLong(0);
                    cursorRawQuery.close();
                    return j2;
                }
                throw new SQLiteException("Database returned empty set");
            } catch (SQLiteException e8) {
                ((j5) this).a.b().r().c("Database error", str, e8);
                throw e8;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    private final long K(String str, String[] strArr, long j2) {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = P().rawQuery(str, strArr);
                if (cursorRawQuery.moveToFirst()) {
                    long j3 = cursorRawQuery.getLong(0);
                    cursorRawQuery.close();
                    return j3;
                }
                cursorRawQuery.close();
                return j2;
            } catch (SQLiteException e8) {
                ((j5) this).a.b().r().c("Database error", str, e8);
                throw e8;
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    public final int J(String str, String str2) {
        a4.n.e(str);
        a4.n.e(str2);
        h();
        i();
        try {
            return P().delete("conditional_properties", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e8) {
            ((j5) this).a.b().r().d("Error deleting conditional property", m3.z(str), ((j5) this).a.D().f(str2), e8);
            return 0;
        }
    }

    public final long O(String str) {
        a4.n.e(str);
        return K("select count(1) from events where app_id=? and name not like '!_%' escape '!'", new String[]{str}, 0L);
    }

    final SQLiteDatabase P() {
        h();
        try {
            return this.f95d.getWritableDatabase();
        } catch (SQLiteException e8) {
            ((j5) this).a.b().w().b("Error opening database", e8);
            throw e8;
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00dc */
    /* JADX WARN: Not initialized variable reg: 1, insn: 0x00d9: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]) (LINE:214), block:B:45:0x00d9 */
    public final Bundle Q(String str) throws Throwable {
        Throwable th;
        SQLiteException e8;
        Cursor cursorRawQuery;
        Cursor cursor;
        h();
        i();
        Cursor cursor2 = null;
        try {
            try {
                cursorRawQuery = P().rawQuery("select parameters from default_event_params where app_id=?", new String[]{str});
                try {
                    if (!cursorRawQuery.moveToFirst()) {
                        ((j5) this).a.b().v().a("Default event parameters not found");
                        cursorRawQuery.close();
                        return null;
                    }
                    try {
                        com.google.android.gms.internal.measurement.o4 o4Var = (com.google.android.gms.internal.measurement.o4) ((com.google.android.gms.internal.measurement.n4) j9.C(com.google.android.gms.internal.measurement.o4.C(), cursorRawQuery.getBlob(0))).n();
                        this.b.g0();
                        List<com.google.android.gms.internal.measurement.s4> listH = o4Var.H();
                        Bundle bundle = new Bundle();
                        for (com.google.android.gms.internal.measurement.s4 s4Var : listH) {
                            String strF = s4Var.F();
                            if (s4Var.T()) {
                                bundle.putDouble(strF, s4Var.y());
                            } else if (s4Var.U()) {
                                bundle.putFloat(strF, s4Var.z());
                            } else if (s4Var.X()) {
                                bundle.putString(strF, s4Var.G());
                            } else if (s4Var.V()) {
                                bundle.putLong(strF, s4Var.B());
                            }
                        }
                        cursorRawQuery.close();
                        return bundle;
                    } catch (IOException e9) {
                        ((j5) this).a.b().r().c("Failed to retrieve default event parameters. appId", m3.z(str), e9);
                        cursorRawQuery.close();
                        return null;
                    }
                } catch (SQLiteException e10) {
                    e8 = e10;
                    ((j5) this).a.b().r().b("Error selecting default event parameters", e8);
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                cursor2 = cursor;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (SQLiteException e11) {
            e8 = e11;
            cursorRawQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (cursor2 != null) {
                cursor2.close();
            }
            throw th;
        }
    }

    final Object Y(Cursor cursor, int i2) {
        int type = cursor.getType(i2);
        if (type != 0) {
            if (type != 1) {
                if (type != 2) {
                    if (type != 3) {
                        if (type != 4) {
                            ((j5) this).a.b().r().b("Loaded invalid unknown value type, ignoring it", Integer.valueOf(type));
                            return null;
                        }
                        ((j5) this).a.b().r().a("Loaded invalid blob type value, ignoring it");
                        return null;
                    }
                    return cursor.getString(i2);
                }
                return Double.valueOf(cursor.getDouble(i2));
            }
            return Long.valueOf(cursor.getLong(i2));
        }
        ((j5) this).a.b().r().a("Loaded invalid null value from database");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0042 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v8, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v3 */
    public final String Z() throws Throwable {
        Throwable th;
        SQLiteException e8;
        ?? P = P();
        ?? r1 = 0;
        try {
            try {
                P = P.rawQuery("select app_id from queue order by has_realtime desc, rowid asc limit 1;", null);
                try {
                    if (P.moveToFirst()) {
                        String string = P.getString(0);
                        P.close();
                        return string;
                    }
                    P.close();
                    return null;
                } catch (SQLiteException e9) {
                    e8 = e9;
                    ((j5) this).a.b().r().b("Database error getting next bundle app id", e8);
                    if (P != 0) {
                        P.close();
                    }
                    return null;
                }
            } catch (Throwable th2) {
                r1 = P;
                th = th2;
                if (r1 != 0) {
                    r1.close();
                }
                throw th;
            }
        } catch (SQLiteException e10) {
            e8 = e10;
            P = 0;
        } catch (Throwable th3) {
            th = th3;
            if (r1 != 0) {
                r1.close();
            }
            throw th;
        }
    }

    public final List a0(String str, String str2, String str3) {
        a4.n.e(str);
        h();
        i();
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(str);
        StringBuilder sb = new StringBuilder("app_id=?");
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str2);
            sb.append(" and origin=?");
        }
        if (!TextUtils.isEmpty(str3)) {
            arrayList.add(String.valueOf(str3).concat("*"));
            sb.append(" and name glob ?");
        }
        return b0(sb.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    public final void e0() {
        i();
        P().beginTransaction();
    }

    public final void f0() {
        i();
        P().endTransaction();
    }

    final void g0(List list) {
        h();
        i();
        a4.n.i(list);
        a4.n.k(list.size());
        if (!u()) {
            return;
        }
        String str = "(" + TextUtils.join(",", list) + ")";
        if (I("SELECT COUNT(1) FROM queue WHERE rowid IN " + str + " AND retry_count =  2147483647 LIMIT 1", null) > 0) {
            ((j5) this).a.b().w().a("The number of upload retries exceeds the limit. Will remain unchanged.");
        }
        try {
            P().execSQL("UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN " + str + " AND (retry_count IS NULL OR retry_count < 2147483647)");
        } catch (SQLiteException e8) {
            ((j5) this).a.b().r().b("Error incrementing retry count. error", e8);
        }
    }

    final void h0() {
        h();
        i();
        if (u()) {
            long jA = this.b.e0().f54e.a();
            long jElapsedRealtime = ((j5) this).a.c().elapsedRealtime();
            long jAbs = Math.abs(jElapsedRealtime - jA);
            ((j5) this).a.z();
            if (jAbs > ((Long) c3.z.a(null)).longValue()) {
                this.b.e0().f54e.b(jElapsedRealtime);
                h();
                i();
                if (u()) {
                    SQLiteDatabase sQLiteDatabaseP = P();
                    String strValueOf = String.valueOf(((j5) this).a.c().currentTimeMillis());
                    ((j5) this).a.z();
                    int iDelete = sQLiteDatabaseP.delete("queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", new String[]{strValueOf, String.valueOf(h.i())});
                    if (iDelete > 0) {
                        ((j5) this).a.b().v().b("Deleted stale rows. rowsDeleted", Integer.valueOf(iDelete));
                    }
                }
            }
        }
    }

    public final void m(String str, String str2) {
        a4.n.e(str);
        a4.n.e(str2);
        h();
        i();
        try {
            P().delete("user_attributes", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e8) {
            ((j5) this).a.b().r().d("Error deleting user property. appId", m3.z(str), ((j5) this).a.D().f(str2), e8);
        }
    }

    public final void o() {
        i();
        P().setTransactionSuccessful();
    }

    public final void q(r rVar) {
        Long l2;
        a4.n.i(rVar);
        h();
        i();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", rVar.a);
        contentValues.put("name", rVar.b);
        contentValues.put("lifetime_count", Long.valueOf(rVar.c));
        contentValues.put("current_bundle_count", Long.valueOf(rVar.f158d));
        contentValues.put("last_fire_timestamp", Long.valueOf(rVar.f160f));
        contentValues.put("last_bundled_timestamp", Long.valueOf(rVar.g));
        contentValues.put("last_bundled_day", rVar.h);
        contentValues.put("last_sampled_complex_event_id", rVar.i);
        contentValues.put("last_sampling_rate", rVar.j);
        contentValues.put("current_session_count", Long.valueOf(rVar.f159e));
        Boolean bool = rVar.f161k;
        if (bool != null && bool.booleanValue()) {
            l2 = 1L;
        } else {
            l2 = null;
        }
        contentValues.put("last_exempt_from_sampling", l2);
        try {
            if (P().insertWithOnConflict("events", null, contentValues, 5) == -1) {
                ((j5) this).a.b().r().b("Failed to insert/update event aggregates (got -1). appId", m3.z(rVar.a));
            }
        } catch (SQLiteException e8) {
            ((j5) this).a.b().r().c("Error storing event aggregates. appId", m3.z(rVar.a), e8);
        }
    }

    public final boolean v(String str, Long l2, long j2, com.google.android.gms.internal.measurement.o4 o4Var) {
        h();
        i();
        a4.n.i(o4Var);
        a4.n.e(str);
        a4.n.i(l2);
        byte[] bArrJ = o4Var.j();
        ((j5) this).a.b().v().c("Saving complex main event, appId, data size", ((j5) this).a.D().d(str), Integer.valueOf(bArrJ.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("event_id", l2);
        contentValues.put("children_to_process", Long.valueOf(j2));
        contentValues.put("main_event", bArrJ);
        try {
            if (P().insertWithOnConflict("main_event_params", null, contentValues, 5) == -1) {
                ((j5) this).a.b().r().b("Failed to insert complex main event (got -1). appId", m3.z(str));
                return false;
            }
            return true;
        } catch (SQLiteException e8) {
            ((j5) this).a.b().r().c("Error storing complex main event. appId", m3.z(str), e8);
            return false;
        }
    }

    public final boolean w(d dVar) {
        a4.n.i(dVar);
        h();
        i();
        String str = dVar.a;
        a4.n.i(str);
        if (X(str, dVar.c.b) == null) {
            long jI = I("SELECT COUNT(1) FROM conditional_properties WHERE app_id=?", new String[]{str});
            ((j5) this).a.z();
            if (jI >= 1000) {
                return false;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("origin", dVar.b);
        contentValues.put("name", dVar.c.b);
        H(contentValues, "value", a4.n.i(dVar.c.f()));
        contentValues.put("active", Boolean.valueOf(dVar.f49e));
        contentValues.put("trigger_event_name", dVar.f50f);
        contentValues.put("trigger_timeout", Long.valueOf(dVar.h));
        contentValues.put("timed_out_event", ((j5) this).a.N().c0(dVar.g));
        contentValues.put("creation_timestamp", Long.valueOf(dVar.f48d));
        contentValues.put("triggered_event", ((j5) this).a.N().c0(dVar.i));
        contentValues.put("triggered_timestamp", Long.valueOf(dVar.c.c));
        contentValues.put("time_to_live", Long.valueOf(dVar.j));
        contentValues.put("expired_event", ((j5) this).a.N().c0(dVar.f51k));
        try {
            if (P().insertWithOnConflict("conditional_properties", null, contentValues, 5) == -1) {
                ((j5) this).a.b().r().b("Failed to insert/update conditional user property (got -1)", m3.z(str));
                return true;
            }
            return true;
        } catch (SQLiteException e8) {
            ((j5) this).a.b().r().c("Error storing conditional user property", m3.z(str), e8);
            return true;
        }
    }

    public final boolean x(m9 m9Var) {
        a4.n.i(m9Var);
        h();
        i();
        if (X(m9Var.a, m9Var.c) == null) {
            if (o9.X(m9Var.c)) {
                if (I("select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'", new String[]{m9Var.a}) >= ((j5) this).a.z().p(m9Var.a, c3.H, 25, 100)) {
                    return false;
                }
            } else if (!"_npa".equals(m9Var.c)) {
                long jI = I("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", new String[]{m9Var.a, m9Var.b});
                ((j5) this).a.z();
                if (jI >= 25) {
                    return false;
                }
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", m9Var.a);
        contentValues.put("origin", m9Var.b);
        contentValues.put("name", m9Var.c);
        contentValues.put("set_timestamp", Long.valueOf(m9Var.f110d));
        H(contentValues, "value", m9Var.f111e);
        try {
            if (P().insertWithOnConflict("user_attributes", null, contentValues, 5) == -1) {
                ((j5) this).a.b().r().b("Failed to insert/update user property (got -1). appId", m3.z(m9Var.a));
                return true;
            }
            return true;
        } catch (SQLiteException e8) {
            ((j5) this).a.b().r().c("Error storing user property. appId", m3.z(m9Var.a), e8);
            return true;
        }
    }
}
