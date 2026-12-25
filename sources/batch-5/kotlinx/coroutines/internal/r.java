package kotlinx.coroutines.internal;

import ne.j0;
import ne.m1;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class r extends m1 implements j0 {
    private final Throwable c;
    private final String d;

    @Override // ne.m1
    public m1 k0() {
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0027 */
    private final Void n0() {
        String str;
        if (this.c == null) {
            q.d();
            throw new td.d();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Module with the Main dispatcher had failed to initialize");
        String str2 = this.d;
        if (str2 != null) {
            str = ". " + str2;
            if (str == null) {
                str = "";
            }
        } else {
            str = "";
        }
        sb.append(str);
        throw new IllegalStateException(sb.toString(), this.c);
    }

    @Override // ne.m1, ne.y
    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("Dispatchers.Main[missing");
        if (this.c != null) {
            str = ", cause=" + this.c;
        } else {
            str = "";
        }
        sb.append(str);
        sb.append(']');
        return sb.toString();
    }

    public r(Throwable th, String str) {
        this.c = th;
        this.d = str;
    }

    @Override // ne.y
    public boolean i0(wd.g gVar) {
        n0();
        throw new td.d();
    }

    @Override // ne.y
    /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
    public Void h0(wd.g gVar, Runnable runnable) {
        n0();
        throw new td.d();
    }
}
