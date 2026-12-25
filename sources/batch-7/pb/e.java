package pb;

import java.util.HashSet;
import kotlin.jvm.internal.k;
import me.l;
import ob.i;
import ob.j;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class e {
    private final boolean a;
    private final String b;
    private final Runnable c;
    private volatile int d;
    private final HashSet<String> e;

    public e(boolean z, String str, String str2, Runnable runnable) {
        k.f(str, "taskName");
        k.f(str2, "dependsOn");
        this.a = z;
        this.b = str;
        this.c = runnable;
        this.e = new HashSet<>();
        for (String str3 : l.T(str2, new String[]{","}, false, 0, 6, null)) {
            if (!l.j(str3)) {
                this.e.add(l.f0(str3).toString());
            }
        }
        if (this.e.contains(this.b)) {
            throw new IllegalArgumentException("TheRouter::Task::The task cannot depend on himself : " + this.b);
        }
        if (!this.e.isEmpty() || k.a(this.b, "TheRouter_Initialization") || k.a(this.b, "TheRouter_Before_Initialization")) {
            return;
        }
        this.e.add("TheRouter_Initialization");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(e eVar) {
        k.f(eVar, "this$0");
        Runnable runnable = eVar.c;
        if (runnable != null) {
            runnable.run();
        }
        eVar.d = 2;
        i.a.f().j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(e eVar) {
        k.f(eVar, "this$0");
        Runnable runnable = eVar.c;
        if (runnable != null) {
            runnable.run();
        }
        eVar.d = 2;
        i.a.f().j();
    }

    public final boolean c() {
        return this.a;
    }

    public final HashSet<String> d() {
        return this.e;
    }

    protected final int e() {
        return this.d;
    }

    public final String f() {
        return this.b;
    }

    public final boolean g() {
        return this.d == 2;
    }

    public final boolean h() {
        return this.d == 0;
    }

    protected final void l(int i) {
        this.d = i;
    }

    public void k() {
        String str;
        String str2;
        if (h()) {
            synchronized (this) {
                if (h()) {
                    this.d = 1;
                    StringBuilder sb = new StringBuilder();
                    sb.append("Task ");
                    sb.append(this.b);
                    sb.append(" on ");
                    if (this.a) {
                        str = "Async";
                    } else {
                        str = "Main";
                    }
                    sb.append(str);
                    sb.append("Thread");
                    if (this.c instanceof b) {
                        str2 = " Exec " + ((b) this.c).Y() + '.';
                    } else {
                        str2 = ".";
                    }
                    sb.append(str2);
                    String string = sb.toString();
                    j.d("FlowTask", string, null, 4, null);
                    qb.e.b(new qb.c(string));
                    if (this.a) {
                        ob.l.f(new c(this));
                    } else {
                        ob.l.g(new d(this));
                    }
                }
                t tVar = t.a;
            }
        }
    }
}
