package com.bumptech.glide.integration.okhttp3;

import java.io.InputStream;
import k1.h;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import q1.i;
import q1.p;
import q1.q;
import q1.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class b implements p<i, InputStream> {
    private final Call.Factory a;

    public static class a implements q<i, InputStream> {
        private static volatile Call.Factory b;
        private final Call.Factory a;

        public a() {
            this(a());
        }

        @Override // q1.q
        public void e() {
        }

        public a(Call.Factory factory) {
            this.a = factory;
        }

        private static Call.Factory a() {
            if (b == null) {
                synchronized (a.class) {
                    if (b == null) {
                        b = new OkHttpClient();
                    }
                }
            }
            return b;
        }

        @Override // q1.q
        public p<i, InputStream> c(t tVar) {
            return new b(this.a);
        }
    }

    @Override // q1.p
    /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
    public boolean a(i iVar) {
        return true;
    }

    @Override // q1.p
    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public p.a<InputStream> b(i iVar, int i, int i2, h hVar) {
        return new p.a<>(iVar, new j1.a(this.a, iVar));
    }

    public b(Call.Factory factory) {
        this.a = factory;
    }
}
