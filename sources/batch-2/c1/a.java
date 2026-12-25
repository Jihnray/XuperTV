package c1;

import d1.d;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import kotlin.jvm.internal.k;
import v2.g;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0018a f356b = new C0018a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static a f357c;
    private final ScheduledThreadPoolExecutor a = g.d();

    /* JADX INFO: renamed from: c1.a$a, reason: collision with other inner class name */
    public static final class C0018a {
        private C0018a() {
        }

        public /* synthetic */ C0018a(kotlin.jvm.internal.g gVar) {
            this();
        }

        private final a b() {
            if (a.f357c == null) {
                a.f357c = new a();
            }
            return a.f357c;
        }

        public final a a() {
            a aVarB = b();
            k.c(aVarB);
            return aVarB;
        }
    }

    public final ScheduledThreadPoolExecutor c() {
        return this.a;
    }

    public final void d(d dVar) {
        k.f(dVar, "request");
        this.a.execute(new g.e("Big Bee Net", dVar, false));
    }
}
