package io.appmetrica.analytics.impl;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.tk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0141tk implements Jc {
    public static final boolean a(SQLiteDatabase sQLiteDatabase) {
        return true;
    }

    public static void b(Context context) {
        Z6 z6;
        C0120sk c0120sk = new C0120sk();
        C0102rk c0102rk = new C0102rk();
        jn jnVar = new jn(c0102rk, c0102rk, new qa(false), new kn() { // from class: io.appmetrica.analytics.impl.dr
            @Override // io.appmetrica.analytics.impl.kn
            public final boolean a(SQLiteDatabase sQLiteDatabase) {
                return C0141tk.a(sQLiteDatabase);
            }
        });
        C0281zk c0281zkB = C0026oa.I.B();
        synchronized (c0281zkB) {
            b7 b7Var = c0281zkB.a;
            z6 = new Z6(context, new a7(b7Var.a, b7Var.b, false).a(context, c0120sk), jnVar, PublicLogger.getAnonymousInstance());
        }
        byte[] bArr = new T2(new rl(z6), "binary_data").get("auto_inapp_collecting_info_data");
        if (bArr != null) {
            C0026oa.I.B().c(context).insert("auto_inapp_collecting_info_data", bArr);
        }
    }

    public final void a(Context context) {
        Sm sm = (Sm) Qm.a(km.class);
        ProtobufStateStorage protobufStateStorageA = sm.a(context, sm.b(context));
        km kmVar = (km) protobufStateStorageA.read();
        jm jmVarA = kmVar.a(kmVar.m);
        jmVarA.o = 0L;
        protobufStateStorageA.save(new km(jmVarA));
        b(context);
    }
}
