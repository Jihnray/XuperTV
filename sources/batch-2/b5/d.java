package b5;

import g5.c0;
import java.io.File;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d implements b5.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final g f318c = new b();
    private final x5.a<b5.a> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicReference<b5.a> f319b = new AtomicReference<>(null);

    private static final class b implements g {
        private b() {
        }

        @Override // b5.g
        public File a() {
            return null;
        }

        @Override // b5.g
        public File b() {
            return null;
        }

        @Override // b5.g
        public File c() {
            return null;
        }

        @Override // b5.g
        public File d() {
            return null;
        }

        @Override // b5.g
        public File e() {
            return null;
        }

        @Override // b5.g
        public File f() {
            return null;
        }
    }

    @Override // b5.a
    public g a(String str) {
        b5.a aVar = this.f319b.get();
        return aVar == null ? f318c : aVar.a(str);
    }

    @Override // b5.a
    public boolean b() {
        b5.a aVar = this.f319b.get();
        return aVar != null && aVar.b();
    }

    @Override // b5.a
    public boolean c(String str) {
        b5.a aVar = this.f319b.get();
        return aVar != null && aVar.c(str);
    }

    public d(x5.a<b5.a> aVar) {
        this.a = aVar;
        aVar.a(new x5.a.a() { // from class: b5.b
            public final void a(x5.b bVar) {
                this.a.g(bVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(x5.b bVar) {
        f.f().b("Crashlytics native component now available.");
        this.f319b.set((b5.a) bVar.get());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void h(String str, String str2, long j, c0 c0Var, x5.b bVar) {
        ((b5.a) bVar.get()).d(str, str2, j, c0Var);
    }

    @Override // b5.a
    public void d(final String str, final String str2, final long j, final c0 c0Var) {
        f.f().i("Deferring native open session: " + str);
        this.a.a(new x5.a.a() { // from class: b5.c
            public final void a(x5.b bVar) {
                d.h(str, str2, j, c0Var, bVar);
            }
        });
    }
}
