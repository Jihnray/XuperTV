package k1;

import java.io.IOException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e extends IOException {
    private final int a;

    public e(int i8) {
        this("Http request failed", i8);
    }

    public e(String str, int i8) {
        this(str, i8, null);
    }

    public e(String str, int i8, Throwable th) {
        super(str + ", status code: " + i8, th);
        this.a = i8;
    }
}
