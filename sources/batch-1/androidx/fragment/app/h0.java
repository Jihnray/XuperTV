package androidx.fragment.app;

import android.util.Log;
import java.io.Writer;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class h0 extends Writer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f1565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private StringBuilder f1566b = new StringBuilder(128);

    @Override // java.io.Writer
    public void write(char[] cArr, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            char c2 = cArr[i + i3];
            if (c2 == '\n') {
                a();
            } else {
                this.f1566b.append(c2);
            }
        }
    }

    private void a() {
        if (this.f1566b.length() > 0) {
            Log.d(this.f1565a, this.f1566b.toString());
            StringBuilder sb = this.f1566b;
            sb.delete(0, sb.length());
        }
    }

    h0(String str) {
        this.f1565a = str;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        a();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        a();
    }
}
