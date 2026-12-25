package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.io.FileUtils;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.PrintWriter;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.o6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0022o6 {
    public final ba a;
    public final g6 b;
    public final Context c;
    public final aa d;

    public C0022o6(Context context) {
        this(context, new ba(), new g6(), aa.a(context));
    }

    /* JADX WARN: Code duplicated, block: B:30:0x009c */
    public final void a(C0209wh c0209wh) {
        boolean zMkdir;
        String str;
        C0248y9 c0248y9B;
        PrintWriter printWriter;
        aa aaVar;
        File crashesDirectory = FileUtils.getCrashesDirectory(this.c);
        this.b.getClass();
        if (crashesDirectory == null) {
            return;
        }
        try {
            try {
                if (crashesDirectory.exists()) {
                    if (!crashesDirectory.isDirectory()) {
                        if (!crashesDirectory.delete()) {
                            return;
                        } else {
                            zMkdir = crashesDirectory.mkdir();
                        }
                    }
                    Cf cf = ((I3) c0209wh.e).a;
                    str = cf.a.getAsInteger("PROCESS_CFG_PROCESS_ID") + "-" + cf.a.getAsString("PROCESS_CFG_PROCESS_SESSION_ID");
                    c0248y9B = this.d.b(str);
                    try {
                        c0248y9B.a.lock();
                        c0248y9B.b.a();
                        this.a.getClass();
                        printWriter = new PrintWriter(new BufferedOutputStream(new FileOutputStream(new File(crashesDirectory, str))));
                        try {
                            printWriter.write(new kb(c0209wh.a, c0209wh.e, c0209wh.d).k());
                            mo.a((Closeable) printWriter);
                            c0248y9B.c();
                            aaVar = this.d;
                            synchronized (aaVar) {
                                aaVar.b.remove(str);
                            }
                            return;
                        } catch (Throwable unused) {
                            mo.a((Closeable) printWriter);
                            c0248y9B.c();
                            this.d.a(str);
                            return;
                        }
                    } catch (Throwable unused2) {
                        printWriter = null;
                    }
                } else {
                    zMkdir = crashesDirectory.mkdir();
                }
                printWriter.write(new kb(c0209wh.a, c0209wh.e, c0209wh.d).k());
                mo.a((Closeable) printWriter);
                c0248y9B.c();
                aaVar = this.d;
                synchronized (aaVar) {
                    aaVar.b.remove(str);
                    return;
                }
            } catch (Throwable unused3) {
                mo.a((Closeable) printWriter);
                c0248y9B.c();
                this.d.a(str);
                return;
            }
            c0248y9B.a.lock();
            c0248y9B.b.a();
            this.a.getClass();
            printWriter = new PrintWriter(new BufferedOutputStream(new FileOutputStream(new File(crashesDirectory, str))));
        } catch (Throwable unused4) {
            printWriter = null;
        }
        if (!zMkdir) {
            return;
        }
        Cf cf2 = ((I3) c0209wh.e).a;
        str = cf2.a.getAsInteger("PROCESS_CFG_PROCESS_ID") + "-" + cf2.a.getAsString("PROCESS_CFG_PROCESS_SESSION_ID");
        c0248y9B = this.d.b(str);
    }

    public C0022o6(Context context, ba baVar, g6 g6Var, aa aaVar) {
        this.c = context;
        this.a = baVar;
        this.b = g6Var;
        this.d = aaVar;
    }
}
