package f3;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b implements r5.a {
    public static final r5.a a = new b();

    private static final class a implements q5.d<f3.a> {
        static final a a = new a();
        private static final q5.c b = q5.c.d("sdkVersion");
        private static final q5.c c = q5.c.d("model");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final q5.c f565d = q5.c.d("hardware");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final q5.c f566e = q5.c.d("device");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final q5.c f567f = q5.c.d("product");
        private static final q5.c g = q5.c.d("osBuild");
        private static final q5.c h = q5.c.d("manufacturer");
        private static final q5.c i = q5.c.d("fingerprint");
        private static final q5.c j = q5.c.d("locale");

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final q5.c f568k = q5.c.d("country");

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final q5.c f569l = q5.c.d("mccMnc");
        private static final q5.c m = q5.c.d("applicationBuild");

        private a() {
        }

        @Override // q5.d
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public void a(f3.a aVar, q5.e eVar) {
            eVar.a(b, aVar.m());
            eVar.a(c, aVar.j());
            eVar.a(f565d, aVar.f());
            eVar.a(f566e, aVar.d());
            eVar.a(f567f, aVar.l());
            eVar.a(g, aVar.k());
            eVar.a(h, aVar.h());
            eVar.a(i, aVar.e());
            eVar.a(j, aVar.g());
            eVar.a(f568k, aVar.c());
            eVar.a(f569l, aVar.i());
            eVar.a(m, aVar.b());
        }
    }

    /* JADX INFO: renamed from: f3.b$b, reason: collision with other inner class name */
    private static final class C0015b implements q5.d<j> {
        static final C0015b a = new C0015b();
        private static final q5.c b = q5.c.d("logRequest");

        private C0015b() {
        }

        @Override // q5.d
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public void a(j jVar, q5.e eVar) {
            eVar.a(b, jVar.c());
        }
    }

    private static final class c implements q5.d<k> {
        static final c a = new c();
        private static final q5.c b = q5.c.d("clientType");
        private static final q5.c c = q5.c.d("androidClientInfo");

        private c() {
        }

        @Override // q5.d
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public void a(k kVar, q5.e eVar) {
            eVar.a(b, kVar.c());
            eVar.a(c, kVar.b());
        }
    }

    private static final class d implements q5.d<l> {
        static final d a = new d();
        private static final q5.c b = q5.c.d("eventTimeMs");
        private static final q5.c c = q5.c.d("eventCode");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final q5.c f570d = q5.c.d("eventUptimeMs");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final q5.c f571e = q5.c.d("sourceExtension");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final q5.c f572f = q5.c.d("sourceExtensionJsonProto3");
        private static final q5.c g = q5.c.d("timezoneOffsetSeconds");
        private static final q5.c h = q5.c.d("networkConnectionInfo");

        private d() {
        }

        @Override // q5.d
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public void a(l lVar, q5.e eVar) {
            eVar.c(b, lVar.c());
            eVar.a(c, lVar.b());
            eVar.c(f570d, lVar.d());
            eVar.a(f571e, lVar.f());
            eVar.a(f572f, lVar.g());
            eVar.c(g, lVar.h());
            eVar.a(h, lVar.e());
        }
    }

    private static final class e implements q5.d<m> {
        static final e a = new e();
        private static final q5.c b = q5.c.d("requestTimeMs");
        private static final q5.c c = q5.c.d("requestUptimeMs");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final q5.c f573d = q5.c.d("clientInfo");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final q5.c f574e = q5.c.d("logSource");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final q5.c f575f = q5.c.d("logSourceName");
        private static final q5.c g = q5.c.d("logEvent");
        private static final q5.c h = q5.c.d("qosTier");

        private e() {
        }

        @Override // q5.d
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public void a(m mVar, q5.e eVar) {
            eVar.c(b, mVar.g());
            eVar.c(c, mVar.h());
            eVar.a(f573d, mVar.b());
            eVar.a(f574e, mVar.d());
            eVar.a(f575f, mVar.e());
            eVar.a(g, mVar.c());
            eVar.a(h, mVar.f());
        }
    }

    private static final class f implements q5.d<o> {
        static final f a = new f();
        private static final q5.c b = q5.c.d("networkType");
        private static final q5.c c = q5.c.d("mobileSubtype");

        private f() {
        }

        @Override // q5.d
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public void a(o oVar, q5.e eVar) {
            eVar.a(b, oVar.c());
            eVar.a(c, oVar.b());
        }
    }

    @Override // r5.a
    public void a(r5.b<?> bVar) {
        C0015b c0015b = C0015b.a;
        bVar.a(j.class, c0015b);
        bVar.a(f3.d.class, c0015b);
        e eVar = e.a;
        bVar.a(m.class, eVar);
        bVar.a(g.class, eVar);
        c cVar = c.a;
        bVar.a(k.class, cVar);
        bVar.a(f3.e.class, cVar);
        a aVar = a.a;
        bVar.a(f3.a.class, aVar);
        bVar.a(f3.c.class, aVar);
        d dVar = d.a;
        bVar.a(l.class, dVar);
        bVar.a(f3.f.class, dVar);
        f fVar = f.a;
        bVar.a(o.class, fVar);
        bVar.a(i.class, fVar);
    }

    private b() {
    }
}
