package dc;

import com.titan.ranger.bean.Program;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class e implements b {
    private String a;
    private Program b;
    private Program c;

    @Override // dc.b
    public void e() {
        this.a = null;
        this.b = null;
    }

    @Override // dc.b
    public Program a() {
        return this.c;
    }

    @Override // dc.b
    public String b() {
        return this.a;
    }

    @Override // dc.b
    public void c(Program program) {
        k.f(program, "program");
        this.b = program;
    }

    @Override // dc.b
    public void d(String str) {
        k.f(str, "programCode");
        this.a = str;
    }
}
