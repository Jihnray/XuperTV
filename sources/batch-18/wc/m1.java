package wc;

import com.titan.ranger.bean.Program;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class m1 implements Callable {
    public final /* synthetic */ n1 a;
    public final /* synthetic */ Program b;

    public /* synthetic */ m1(n1 n1Var, Program program) {
        this.a = n1Var;
        this.b = program;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return n1.ha(this.a, this.b);
    }
}
