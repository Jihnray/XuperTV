package io.appmetrica.analytics.impl;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.io.Closeable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ac implements InterfaceC0268z6 {
    public final Context a;
    public final String b;
    public final jn c;
    public final Z9 d;
    public Z6 e;

    public ac(Context context, String str, jn jnVar) {
        this(context, str, new Z9(str), jnVar);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0268z6
    public final synchronized SQLiteDatabase a() {
        Z6 z6;
        try {
            this.d.a();
            z6 = new Z6(this.a, this.b, this.c, PublicLogger.getAnonymousInstance());
            this.e = z6;
        } catch (Throwable unused) {
            return null;
        }
        return z6.getWritableDatabase();
    }

    public ac(Context context, String str, Z9 z9, jn jnVar) {
        this.a = context;
        this.b = str;
        this.d = z9;
        this.c = jnVar;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0268z6
    public final synchronized void a(SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase != null) {
            try {
                sQLiteDatabase.close();
            } catch (Throwable unused) {
            }
        }
        mo.a((Closeable) this.e);
        this.d.b();
        this.e = null;
    }
}
