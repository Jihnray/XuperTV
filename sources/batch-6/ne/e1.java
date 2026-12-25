package ne;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e1 extends CancellationException {
    public final transient d1 a;

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof e1) {
                e1 e1Var = (e1) obj;
                if (!kotlin.jvm.internal.k.a(e1Var.getMessage(), getMessage()) || !kotlin.jvm.internal.k.a(e1Var.a, this.a) || !kotlin.jvm.internal.k.a(e1Var.getCause(), getCause())) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return super.toString() + "; job=" + this.a;
    }

    public e1(String str, Throwable th, d1 d1Var) {
        super(str);
        this.a = d1Var;
        if (th != null) {
            initCause(th);
        }
    }

    public int hashCode() {
        int iHashCode;
        String message = getMessage();
        kotlin.jvm.internal.k.c(message);
        int iHashCode2 = ((message.hashCode() * 31) + this.a.hashCode()) * 31;
        Throwable cause = getCause();
        if (cause != null) {
            iHashCode = cause.hashCode();
        } else {
            iHashCode = 0;
        }
        return iHashCode2 + iHashCode;
    }
}
