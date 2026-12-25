package l1;

import java.io.File;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class a {
    a() {
    }

    public File b(String str) {
        return new File(str);
    }

    public boolean a(File file) {
        return file.exists();
    }

    public long c(File file) {
        return file.length();
    }
}
