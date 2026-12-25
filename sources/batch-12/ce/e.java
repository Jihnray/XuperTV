package ce;

import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class e extends IOException {
    private final File a;
    private final File b;
    private final String c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(File file, File file2, String str) {
        super(c.b(file, file2, str));
        kotlin.jvm.internal.k.f(file, "file");
        this.a = file;
        this.b = file2;
        this.c = str;
    }
}
