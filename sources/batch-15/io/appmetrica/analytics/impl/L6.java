package io.appmetrica.analytics.impl;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import io.appmetrica.analytics.coreapi.internal.executors.InterruptionSafeThread;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class L6 extends InterruptionSafeThread {
    public final Y4 a;
    public final /* synthetic */ M6 b;

    public final synchronized void a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ContentValues contentValues = (ContentValues) it.next();
            this.b.getClass();
            arrayList2.add(Integer.valueOf(contentValues.getAsInteger("type").intValue()));
        }
        Iterator it2 = this.b.j.iterator();
        while (it2.hasNext()) {
            ((T8) it2.next()).a(arrayList2);
        }
        ((l5) this.a.p).e();
    }

    public L6(M6 m6, Y4 y4) {
        this.b = m6;
        this.a = y4;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        ArrayList<ContentValues> arrayList;
        while (isRunning()) {
            try {
                synchronized (this) {
                    try {
                        if (M6.a(this.b)) {
                            wait();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable unused) {
                stopRunning();
            }
            synchronized (this.b.e) {
                arrayList = new ArrayList(this.b.f);
                this.b.f.clear();
            }
            M6 m6 = this.b;
            m6.getClass();
            if (!arrayList.isEmpty()) {
                m6.b.lock();
                SQLiteDatabase sQLiteDatabase = null;
                try {
                    try {
                        SQLiteDatabase writableDatabase = m6.c.getWritableDatabase();
                        if (writableDatabase != null) {
                            try {
                                writableDatabase.beginTransaction();
                                for (ContentValues contentValues : arrayList) {
                                    writableDatabase.insertOrThrow("events", null, contentValues);
                                    m6.i.incrementAndGet();
                                    m6.a(contentValues, "Event saved to db");
                                }
                                writableDatabase.setTransactionSuccessful();
                                m6.i.get();
                            } catch (Throwable unused2) {
                                sQLiteDatabase = writableDatabase;
                                if (sQLiteDatabase != null) {
                                    sQLiteDatabase.endTransaction();
                                }
                            }
                        }
                        if (writableDatabase != null) {
                            writableDatabase.endTransaction();
                        }
                    } catch (Throwable unused3) {
                    }
                } catch (Throwable unused4) {
                }
                m6.b.unlock();
            }
            a(arrayList);
        }
    }
}
