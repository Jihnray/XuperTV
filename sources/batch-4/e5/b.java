package e5;

import java.io.File;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class b extends p {
    private final g5.a0 a;
    private final String b;
    private final File c;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.a.equals(pVar.b()) && this.b.equals(pVar.d()) && this.c.equals(pVar.c());
    }

    @Override // e5.p
    public g5.a0 b() {
        return this.a;
    }

    @Override // e5.p
    public File c() {
        return this.c;
    }

    @Override // e5.p
    public String d() {
        return this.b;
    }

    public int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode();
    }

    public String toString() {
        return "CrashlyticsReportWithSessionId{report=" + this.a + ", sessionId=" + this.b + ", reportFile=" + this.c + "}";
    }

    b(g5.a0 a0Var, String str, File file) {
        if (a0Var != null) {
            this.a = a0Var;
            if (str != null) {
                this.b = str;
                if (file != null) {
                    this.c = file;
                    return;
                }
                throw new NullPointerException("Null reportFile");
            }
            throw new NullPointerException("Null sessionId");
        }
        throw new NullPointerException("Null report");
    }
}
