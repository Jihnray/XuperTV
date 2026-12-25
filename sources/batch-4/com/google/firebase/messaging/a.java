package com.google.firebase.messaging;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a implements r5.a {
    public static final r5.a a = new a();

    /* JADX INFO: renamed from: com.google.firebase.messaging.a$a, reason: collision with other inner class name */
    private static final class C0001a implements q5.d<e6.a> {
        static final C0001a a = new C0001a();
        private static final q5.c b = q5.c.a("projectNumber").b(t5.a.b().c(1).a()).a();
        private static final q5.c c = q5.c.a("messageId").b(t5.a.b().c(2).a()).a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final q5.c f279d = q5.c.a("instanceId").b(t5.a.b().c(3).a()).a();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final q5.c f280e = q5.c.a("messageType").b(t5.a.b().c(4).a()).a();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final q5.c f281f = q5.c.a("sdkPlatform").b(t5.a.b().c(5).a()).a();
        private static final q5.c g = q5.c.a("packageName").b(t5.a.b().c(6).a()).a();
        private static final q5.c h = q5.c.a("collapseKey").b(t5.a.b().c(7).a()).a();
        private static final q5.c i = q5.c.a("priority").b(t5.a.b().c(8).a()).a();
        private static final q5.c j = q5.c.a("ttl").b(t5.a.b().c(9).a()).a();

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final q5.c f282k = q5.c.a("topic").b(t5.a.b().c(10).a()).a();

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final q5.c f283l = q5.c.a("bulkId").b(t5.a.b().c(11).a()).a();
        private static final q5.c m = q5.c.a("event").b(t5.a.b().c(12).a()).a();
        private static final q5.c n = q5.c.a("analyticsLabel").b(t5.a.b().c(13).a()).a();
        private static final q5.c o = q5.c.a("campaignId").b(t5.a.b().c(14).a()).a();
        private static final q5.c p = q5.c.a("composerLabel").b(t5.a.b().c(15).a()).a();

        private C0001a() {
        }

        @Override // q5.d
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public void a(e6.a aVar, q5.e eVar) {
            eVar.c(b, aVar.l());
            eVar.a(c, aVar.h());
            eVar.a(f279d, aVar.g());
            eVar.a(f280e, aVar.i());
            eVar.a(f281f, aVar.m());
            eVar.a(g, aVar.j());
            eVar.a(h, aVar.d());
            eVar.b(i, aVar.k());
            eVar.b(j, aVar.o());
            eVar.a(f282k, aVar.n());
            eVar.c(f283l, aVar.b());
            eVar.a(m, aVar.f());
            eVar.a(n, aVar.a());
            eVar.c(o, aVar.c());
            eVar.a(p, aVar.e());
        }
    }

    private static final class b implements q5.d<e6.b> {
        static final b a = new b();
        private static final q5.c b = q5.c.a("messagingClientEvent").b(t5.a.b().c(1).a()).a();

        private b() {
        }

        @Override // q5.d
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public void a(e6.b bVar, q5.e eVar) {
            eVar.a(b, bVar.a());
        }
    }

    private static final class c implements q5.d<g0> {
        static final c a = new c();
        private static final q5.c b = q5.c.d("messagingClientEventExtension");

        private c() {
        }

        @Override // q5.d
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public void a(g0 g0Var, q5.e eVar) {
            eVar.a(b, g0Var.b());
        }
    }

    @Override // r5.a
    public void a(r5.b<?> bVar) {
        bVar.a(g0.class, c.a);
        bVar.a(e6.b.class, b.a);
        bVar.a(e6.a.class, C0001a.a);
    }

    private a() {
    }
}
