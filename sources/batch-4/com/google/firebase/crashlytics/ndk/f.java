package com.google.firebase.crashlytics.ndk;

import java.io.File;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class f {
    public final File a;
    public final File b;
    public final File c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final File f231d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final File f232e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final File f233f;
    public final File g;

    static final class b {
        private File a;
        private File b;
        private File c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private File f234d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private File f235e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private File f236f;
        private File g;

        b() {
        }

        b h(File file) {
            this.f235e = file;
            return this;
        }

        f i() {
            return new f(this);
        }

        b j(File file) {
            this.f236f = file;
            return this;
        }

        b k(File file) {
            this.c = file;
            return this;
        }

        b l(File file) {
            this.a = file;
            return this;
        }

        b m(File file) {
            this.g = file;
            return this;
        }

        b n(File file) {
            this.f234d = file;
            return this;
        }
    }

    private f(b bVar) {
        this.a = bVar.a;
        this.b = bVar.b;
        this.c = bVar.c;
        this.f231d = bVar.f234d;
        this.f232e = bVar.f235e;
        this.f233f = bVar.f236f;
        this.g = bVar.g;
    }
}
