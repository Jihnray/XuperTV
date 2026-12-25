package com.google.firebase.crashlytics.ndk;

import android.content.Context;
import g5.c0;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Charset f226d = Charset.forName("UTF-8");
    private final Context a;
    private final e b;
    private final j5.f c;

    private static void j(File file, String str) throws Throwable {
        Throwable th;
        BufferedWriter bufferedWriter = null;
        try {
            BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), f226d));
            try {
                bufferedWriter2.write(str);
                e5.g.e(bufferedWriter2, "Failed to close " + file);
            } catch (IOException unused) {
                bufferedWriter = bufferedWriter2;
                e5.g.e(bufferedWriter, "Failed to close " + file);
            } catch (Throwable th2) {
                th = th2;
                bufferedWriter = bufferedWriter2;
                e5.g.e(bufferedWriter, "Failed to close " + file);
                throw th;
            }
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public f a(String str) {
        File fileI = this.c.i(str);
        File file = new File(fileI, "pending");
        b5.f.f().i("Minidump directory: " + file.getAbsolutePath());
        File fileB = b(file, ".dmp");
        b5.f fVarF = b5.f.f();
        StringBuilder sb = new StringBuilder();
        sb.append("Minidump file ");
        sb.append((fileB == null || !fileB.exists()) ? "does not exist" : "exists");
        fVarF.i(sb.toString());
        f.b bVar = new f.b();
        if (fileI != null && fileI.exists() && file.exists()) {
            bVar.l(b(file, ".dmp")).k(b(fileI, ".device_info")).n(new File(fileI, "session.json")).h(new File(fileI, "app.json")).j(new File(fileI, "device.json")).m(new File(fileI, "os.json"));
        }
        return bVar.i();
    }

    public boolean d(String str, String str2, long j, c0 c0Var) throws Throwable {
        File fileI = this.c.i(str);
        if (fileI == null) {
            return false;
        }
        try {
            if (!this.b.a(fileI.getCanonicalPath(), this.a.getAssets())) {
                return false;
            }
            e(str, str2, j);
            f(str, c0Var.a());
            i(str, c0Var.d());
            g(str, c0Var.c());
            return true;
        } catch (IOException e8) {
            b5.f.f().e("Error initializing Crashlytics NDK", e8);
            return false;
        }
    }

    a(Context context, e eVar, j5.f fVar) {
        this.a = context;
        this.b = eVar;
        this.c = fVar;
    }

    private static File b(File file, String str) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return null;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.getName().endsWith(str)) {
                return file2;
            }
        }
        return null;
    }

    private static void h(j5.f fVar, String str, String str2, String str3) throws Throwable {
        j(new File(fVar.i(str), str3), str2);
    }

    public boolean c(String str) {
        File file = a(str).a;
        if (file != null && file.exists()) {
            return true;
        }
        return false;
    }

    public void e(String str, String str2, long j) throws Throwable {
        h(this.c, str, h.b(str, str2, j), "session.json");
    }

    public void f(String str, c0.a aVar) throws Throwable {
        h(this.c, str, h.c(aVar.a(), aVar.f(), aVar.g(), aVar.e(), aVar.c(), aVar.d().d(), aVar.d().e()), "app.json");
    }

    public void g(String str, c0.b bVar) throws Throwable {
        h(this.c, str, h.d(bVar.a(), bVar.g(), bVar.b(), bVar.j(), bVar.d(), bVar.e(), bVar.i(), bVar.f(), bVar.h()), "device.json");
    }

    public void i(String str, c0.c cVar) throws Throwable {
        h(this.c, str, h.e(cVar.d(), cVar.c(), cVar.b()), "os.json");
    }
}
