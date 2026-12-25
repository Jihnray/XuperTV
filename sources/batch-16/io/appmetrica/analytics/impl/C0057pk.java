package io.appmetrica.analytics.impl;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import io.appmetrica.analytics.coreutils.internal.encryption.AESEncrypter;
import io.appmetrica.analytics.coreutils.internal.io.CloseableUtilsKt;
import io.appmetrica.analytics.coreutils.internal.parsing.JsonUtils;
import io.appmetrica.analytics.protobuf.nano.MessageNano;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.pk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0057pk implements Jc {
    public final xo a;
    public final String b = "startup_state";
    public final AESEncrypter c;

    public static void a(xo xoVar, jm jmVar, Bb bb) {
        String strOptStringOrNull;
        synchronized (xoVar) {
            strOptStringOrNull = JsonUtils.optStringOrNull(xoVar.a.a(), "device_id");
        }
        if (TextUtils.isEmpty(strOptStringOrNull)) {
            if (!TextUtils.isEmpty(bb.d)) {
                xoVar.a(bb.d);
            }
            if (!TextUtils.isEmpty(bb.e)) {
                xoVar.b(bb.e);
            }
            if (TextUtils.isEmpty(bb.a)) {
                return;
            }
            jmVar.a = bb.a;
        }
    }

    public C0057pk(xo xoVar) {
        this.a = xoVar;
        a aVar = new a(C0026oa.k().g());
        this.c = new AESEncrypter("AES/CBC/PKCS5Padding", aVar.b(), aVar.a());
    }

    public final void a(Context context) {
        SQLiteDatabase readableDatabase = C0026oa.I.B().f(context).getReadableDatabase();
        if (readableDatabase != null) {
            try {
                Bb bbA = a(readableDatabase);
                jm jmVar = new jm(new m4(new k4()));
                if (bbA != null) {
                    a(this.a, jmVar, bbA);
                    jmVar.p = bbA.c;
                    jmVar.r = bbA.b;
                }
                km kmVar = new km(jmVar);
                Sm sm = (Sm) Qm.a(km.class);
                sm.a(context, sm.b(context)).save(kmVar);
            } catch (Throwable unused) {
            }
        }
    }

    public final Bb a(SQLiteDatabase sQLiteDatabase) {
        Cursor cursorQuery;
        try {
            cursorQuery = sQLiteDatabase.query("binary_data", new String[]{"value"}, "data_key = ?", new String[]{this.b}, null, null, null);
            try {
                if (cursorQuery != null && cursorQuery.getCount() == 1 && cursorQuery.moveToFirst()) {
                    Bb bb = (Bb) MessageNano.mergeFrom(new Bb(), this.c.decrypt(cursorQuery.getBlob(cursorQuery.getColumnIndexOrThrow("value"))));
                    CloseableUtilsKt.closeSafely(cursorQuery);
                    return bb;
                }
                if (cursorQuery != null) {
                    cursorQuery.getCount();
                }
                CloseableUtilsKt.closeSafely(cursorQuery);
                return null;
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            cursorQuery = null;
        }
    }
}
