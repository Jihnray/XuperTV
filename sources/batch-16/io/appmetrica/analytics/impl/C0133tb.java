package io.appmetrica.analytics.impl;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import io.appmetrica.analytics.coreutils.internal.parsing.ParseUtils;
import java.io.Closeable;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.tb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0133tb implements Ia, Closeable {
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();
    public final String c = "preferences";
    public final C0112sb d;
    public volatile boolean e;
    public final InterfaceC0268z6 f;

    /* JADX WARN: Code duplicated, block: B:17:0x0062 */
    public static void a(C0133tb c0133tb) {
        Cursor cursor;
        SQLiteDatabase sQLiteDatabaseA;
        Object obj;
        c0133tb.getClass();
        try {
            sQLiteDatabaseA = c0133tb.f.a();
            if (sQLiteDatabaseA != null) {
                try {
                    Cursor cursorQuery = sQLiteDatabaseA.query(c0133tb.c, new String[]{"key", "value", "type"}, null, null, null, null, null);
                    while (cursorQuery.moveToNext()) {
                        try {
                            String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("key"));
                            String string2 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("value"));
                            int i = cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("type"));
                            if (!TextUtils.isEmpty(string)) {
                                if (i != 1) {
                                    if (i == 2) {
                                        obj = ParseUtils.parseInt(string2);
                                    } else if (i != 3) {
                                        obj = string2;
                                        if (i != 4) {
                                            if (i != 5) {
                                                obj = null;
                                            } else {
                                                obj = ParseUtils.parseFloat(string2);
                                            }
                                        }
                                    } else {
                                        obj = ParseUtils.parseLong(string2);
                                    }
                                } else if ("true".equals(string2)) {
                                    obj = Boolean.TRUE;
                                } else if ("false".equals(string2)) {
                                    obj = Boolean.FALSE;
                                } else {
                                    obj = null;
                                }
                                if (obj != null) {
                                    c0133tb.a.put(string, obj);
                                }
                            }
                        } catch (Throwable unused) {
                        }
                    }
                    cursor = cursorQuery;
                } catch (Throwable unused2) {
                    cursor = null;
                }
            } else {
                cursor = null;
            }
        } catch (Throwable unused3) {
            cursor = null;
            sQLiteDatabaseA = null;
        }
        mo.a(cursor);
        c0133tb.f.a(sQLiteDatabaseA);
    }

    public final void b() {
        synchronized (this.d) {
            this.d.notifyAll();
        }
    }

    public final void c() {
        if (this.e) {
            return;
        }
        try {
            this.a.wait();
        } catch (InterruptedException unused) {
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.d.isRunning()) {
            this.d.stopRunning();
        }
    }

    public final Ia remove(String str) {
        synchronized (this.a) {
            c();
            this.a.remove(str);
        }
        synchronized (this.d) {
            this.b.put(str, this);
            this.d.notifyAll();
        }
        return this;
    }

    public C0133tb(InterfaceC0268z6 interfaceC0268z6) {
        this.f = interfaceC0268z6;
        C0112sb c0112sb = new C0112sb(this, String.format(Locale.US, "IAA-DW-%s", Integer.valueOf(Ad.a())));
        this.d = c0112sb;
        c0112sb.start();
    }

    public final boolean getBoolean(String str, boolean z) {
        Object objB = b(str);
        if (objB instanceof Boolean) {
            return ((Boolean) objB).booleanValue();
        }
        return z;
    }

    public final int getInt(String str, int i) {
        Object objB = b(str);
        if (objB instanceof Integer) {
            return ((Integer) objB).intValue();
        }
        return i;
    }

    public final long getLong(String str, long j) {
        Object objB = b(str);
        if (objB instanceof Long) {
            return ((Long) objB).longValue();
        }
        return j;
    }

    public final String getString(String str, String str2) {
        Object objB = b(str);
        if (objB instanceof String) {
            return (String) objB;
        }
        return str2;
    }

    public final Object b(String str) {
        Object obj;
        synchronized (this.a) {
            c();
            obj = this.a.get(str);
        }
        return obj;
    }

    public static void a(C0133tb c0133tb, HashMap map) {
        SQLiteDatabase sQLiteDatabaseA;
        c0133tb.getClass();
        int size = map.size();
        ContentValues[] contentValuesArr = new ContentValues[size];
        int i = 0;
        for (Map.Entry entry : map.entrySet()) {
            ContentValues contentValues = new ContentValues();
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            contentValues.put("key", str);
            if (value == c0133tb) {
                contentValues.putNull("value");
            } else if (value instanceof String) {
                contentValues.put("value", (String) value);
                contentValues.put("type", (Integer) 4);
            } else if (value instanceof Long) {
                contentValues.put("value", (Long) value);
                contentValues.put("type", (Integer) 3);
            } else if (value instanceof Integer) {
                contentValues.put("value", (Integer) value);
                contentValues.put("type", (Integer) 2);
            } else if (value instanceof Boolean) {
                contentValues.put("value", String.valueOf(((Boolean) value).booleanValue()));
                contentValues.put("type", (Integer) 1);
            } else if (value instanceof Float) {
                contentValues.put("value", (Float) value);
                contentValues.put("type", (Integer) 5);
            }
            contentValuesArr[i] = contentValues;
            i++;
        }
        SQLiteDatabase sQLiteDatabase = null;
        try {
            sQLiteDatabaseA = c0133tb.f.a();
            if (sQLiteDatabaseA != null) {
                try {
                    sQLiteDatabaseA.beginTransaction();
                    for (int i2 = 0; i2 < size; i2++) {
                        ContentValues contentValues2 = contentValuesArr[i2];
                        if (contentValues2.getAsString("value") == null) {
                            sQLiteDatabaseA.delete(c0133tb.c, "key = ?", new String[]{contentValues2.getAsString("key")});
                        } else {
                            sQLiteDatabaseA.insertWithOnConflict(c0133tb.c, null, contentValues2, 5);
                        }
                    }
                    sQLiteDatabaseA.setTransactionSuccessful();
                } catch (Throwable unused) {
                    sQLiteDatabase = sQLiteDatabaseA;
                    if (sQLiteDatabase != null) {
                        try {
                            sQLiteDatabase.endTransaction();
                        } catch (Throwable unused2) {
                        }
                    }
                    sQLiteDatabaseA = sQLiteDatabase;
                }
            }
            if (sQLiteDatabaseA != null) {
                try {
                    sQLiteDatabaseA.endTransaction();
                } catch (Throwable unused3) {
                }
            }
        } catch (Throwable unused4) {
        }
        c0133tb.f.a(sQLiteDatabaseA);
    }

    public final synchronized Ia a(String str, String str2) {
        a(str, (Object) str2);
        return this;
    }

    public final Ia a(String str, long j) {
        a(str, Long.valueOf(j));
        return this;
    }

    public final synchronized Ia a(int i, String str) {
        a(str, Integer.valueOf(i));
        return this;
    }

    public final Ia a(String str, boolean z) {
        a(str, Boolean.valueOf(z));
        return this;
    }

    public final Ia a(String str, float f) {
        a(str, Float.valueOf(f));
        return this;
    }

    public final boolean a(String str) {
        boolean zContainsKey;
        synchronized (this.a) {
            c();
            zContainsKey = this.a.containsKey(str);
        }
        return zContainsKey;
    }

    public final Set a() {
        HashSet hashSet;
        synchronized (this.a) {
            hashSet = new HashSet(this.a.keySet());
        }
        return hashSet;
    }

    public final void a(String str, Object obj) {
        synchronized (this.a) {
            c();
            this.a.put(str, obj);
        }
        synchronized (this.d) {
            this.b.put(str, obj);
            this.d.notifyAll();
        }
    }
}
