package oe;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.k;
import ne.g1;
import ne.o0;
import wd.g;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c extends d {
    private volatile c _immediate;
    private final Handler c;
    private final String d;
    private final boolean e;
    private final c f;

    private c(Handler handler, String str, boolean z) {
        super(null);
        this.c = handler;
        this.d = str;
        this.e = z;
        this._immediate = z ? this : null;
        c cVar = this._immediate;
        if (cVar == null) {
            cVar = new c(handler, str, true);
            this._immediate = cVar;
        }
        this.f = cVar;
    }

    private final void m0(g gVar, Runnable runnable) {
        g1.a(gVar, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        o0.b().h0(gVar, runnable);
    }

    public boolean equals(Object obj) {
        return (obj instanceof c) && ((c) obj).c == this.c;
    }

    public void h0(g gVar, Runnable runnable) {
        if (this.c.post(runnable)) {
            return;
        }
        m0(gVar, runnable);
    }

    public int hashCode() {
        return System.identityHashCode(this.c);
    }

    public boolean i0(g gVar) {
        return (this.e && k.a(Looper.myLooper(), this.c.getLooper())) ? false : true;
    }

    /* JADX INFO: renamed from: n0, reason: from bridge method before code generation */
    public c k0() {
        return this.f;
    }

    public String toString() {
        String strL0 = l0();
        if (strL0 == null) {
            String string = this.d;
            if (string == null) {
                string = this.c.toString();
            }
            if (this.e) {
                return string + ".immediate";
            }
            return string;
        }
        return strL0;
    }

    public /* synthetic */ c(Handler handler, String str, int i, kotlin.jvm.internal.g gVar) {
        this(handler, (i & 2) != 0 ? null : str);
    }

    public c(Handler handler, String str) {
        this(handler, str, false);
    }
}
