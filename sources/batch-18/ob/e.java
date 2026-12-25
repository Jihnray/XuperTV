package ob;

import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class e implements Runnable {
    private final Runnable a;
    private final String b;
    private final ee.a<t> c;

    public e(Runnable runnable, String str, ee.a<t> aVar) {
        kotlin.jvm.internal.k.f(runnable, "r");
        kotlin.jvm.internal.k.f(str, "trace");
        kotlin.jvm.internal.k.f(aVar, "block");
        this.a = runnable;
        this.b = str;
        this.c = aVar;
    }

    public final Runnable a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.a.run();
        } finally {
            this.c.invoke();
        }
    }
}
