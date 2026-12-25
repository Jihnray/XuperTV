package okhttp3.internal.cache;

import java.io.EOFException;
import java.io.IOException;
import okio.c;
import okio.g;
import okio.r;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class FaultHidingSink extends g {
    private boolean hasErrors;

    protected void onException(IOException iOException) {
    }

    @Override // okio.g, okio.r, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.hasErrors) {
            return;
        }
        try {
            super.close();
        } catch (IOException e) {
            this.hasErrors = true;
            onException(e);
        }
    }

    @Override // okio.g, okio.r, java.io.Flushable
    public void flush() {
        if (this.hasErrors) {
            return;
        }
        try {
            super.flush();
        } catch (IOException e) {
            this.hasErrors = true;
            onException(e);
        }
    }

    @Override // okio.g, okio.r
    public void write(c cVar, long j) throws EOFException {
        if (this.hasErrors) {
            cVar.f(j);
            return;
        }
        try {
            super.write(cVar, j);
        } catch (IOException e) {
            this.hasErrors = true;
            onException(e);
        }
    }

    FaultHidingSink(r rVar) {
        super(rVar);
    }
}
