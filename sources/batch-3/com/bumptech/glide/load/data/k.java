package com.bumptech.glide.load.data;

import java.io.InputStream;
import t1.e0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k implements e<InputStream> {
    private final e0 a;

    public static final class a implements e.a<InputStream> {
        private final n1.b a;

        @Override // com.bumptech.glide.load.data.e.a
        public Class<InputStream> a() {
            return InputStream.class;
        }

        @Override // com.bumptech.glide.load.data.e.a
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public e<InputStream> b(InputStream inputStream) {
            return new k(inputStream, this.a);
        }

        public a(n1.b bVar) {
            this.a = bVar;
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public void b() {
        this.a.c();
    }

    public void c() {
        this.a.b();
    }

    @Override // com.bumptech.glide.load.data.e
    /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
    public InputStream a() {
        this.a.reset();
        return this.a;
    }

    public k(InputStream inputStream, n1.b bVar) {
        e0 e0Var = new e0(inputStream, bVar);
        this.a = e0Var;
        e0Var.mark(5242880);
    }
}
