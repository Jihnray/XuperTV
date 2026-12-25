package com.open.leanback.widget;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class f {
    private a[] a = {new a()};

    public static class a {
        int a = -1;
        int b = -1;
        int c = 0;
        float d = 50.0f;
        boolean e = false;
        private boolean f;

        public final void g(float f) {
            if ((f < 0.0f || f > 100.0f) && f != -1.0f) {
                throw new IllegalArgumentException();
            }
            this.d = f;
        }

        public final int a() {
            int i = this.b;
            return i != -1 ? i : this.a;
        }

        public final int b() {
            return this.c;
        }

        public final float c() {
            return this.d;
        }

        public final int d() {
            return this.a;
        }

        public boolean e() {
            return this.f;
        }

        public final void f(int i) {
            this.c = i;
        }

        public final void h(boolean z) {
            this.e = z;
        }

        public final void i(int i) {
            this.a = i;
        }
    }

    public a[] a() {
        return this.a;
    }
}
