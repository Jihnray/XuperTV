package io.appmetrica.analytics.impl;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import io.appmetrica.analytics.coreapi.internal.db.DatabaseScript;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.io.Closeable;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Z6 extends SQLiteOpenHelper implements Closeable {
    public final String a;
    public final PublicLogger b;
    public final jn c;

    public Z6(Context context, String str, jn jnVar, PublicLogger publicLogger) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, AbstractC0222x5.b);
        this.c = jnVar;
        this.a = str;
        this.b = publicLogger;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            this.c.a.runScript(sQLiteDatabase);
        } catch (Throwable unused) {
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        jn jnVar = this.c;
        if (i <= i2) {
            jnVar.getClass();
            return;
        }
        try {
            jnVar.b.runScript(sQLiteDatabase);
        } catch (Throwable unused) {
        }
        try {
            jnVar.a.runScript(sQLiteDatabase);
        } catch (Throwable unused2) {
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        boolean z;
        jn jnVar = this.c;
        jnVar.getClass();
        if (i2 > i) {
            for (int i3 = i + 1; i3 <= i2; i3++) {
                try {
                    Collection collection = (Collection) jnVar.c.a.get(Integer.valueOf(i3));
                    if (collection != null) {
                        Iterator it = collection.iterator();
                        while (it.hasNext()) {
                            ((DatabaseScript) it.next()).runScript(sQLiteDatabase);
                        }
                    }
                } catch (Throwable unused) {
                }
            }
            z = false;
        } else {
            z = true;
        }
        if (z || (!jnVar.d.a(sQLiteDatabase))) {
            try {
                jnVar.b.runScript(sQLiteDatabase);
            } catch (Throwable unused2) {
            }
            try {
                jnVar.a.runScript(sQLiteDatabase);
            } catch (Throwable unused3) {
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final SQLiteDatabase getReadableDatabase() {
        try {
            return super.getReadableDatabase();
        } catch (Throwable th) {
            this.b.error(th, "Could not get readable database %s due to an exception. AppMetrica SDK may behave unexpectedly.", this.a);
            Rj rj = AbstractC0056pj.a;
            rj.getClass();
            rj.a(new C0078qj("db_read_error", th));
            return null;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final SQLiteDatabase getWritableDatabase() {
        try {
            return super.getWritableDatabase();
        } catch (Throwable th) {
            this.b.error(th, "Could not get writable database %s due to an exception. AppMetrica SDK may behave unexpectedly.", this.a);
            Rj rj = AbstractC0056pj.a;
            rj.getClass();
            rj.a(new C0078qj("db_write_error", th));
            return null;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        super.onOpen(sQLiteDatabase);
        jn jnVar = this.c;
        jnVar.getClass();
        try {
            kn knVar = jnVar.d;
            if (knVar != null && !knVar.a(sQLiteDatabase)) {
                try {
                    jnVar.b.runScript(sQLiteDatabase);
                } catch (Throwable unused) {
                }
                jnVar.a.runScript(sQLiteDatabase);
            }
        } catch (Throwable unused2) {
        }
    }
}
