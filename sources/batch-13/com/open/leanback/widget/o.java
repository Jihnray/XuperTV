package com.open.leanback.widget;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
class o {
    private int a = 0;
    public final a b;
    public final a c;
    private a d;
    private a e;

    public static class a {
        private int a;
        private int b;
        private int c;
        private int d;
        private int e = 2;
        private int f = 3;
        private int g = 0;
        private float h = 50.0f;
        private int i;
        private int j;
        private int k;
        private boolean l;
        private String m;

        public final void A(float f) {
            if ((f < 0.0f || f > 100.0f) && f != -1.0f) {
                throw new IllegalArgumentException();
            }
            this.h = f;
        }

        final int b(int i, int i2) {
            return i - i2;
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0027, code lost:
        
            r4.d = r4.b - r4.j;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0048, code lost:
        
            r4.c = (r4.a - r4.j) - r5;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void B(int r5, int r6, int r7, int r8) {
            /*
                Method dump skipped, instruction units count: 236
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.open.leanback.widget.o.a.B(int, int, int, int):void");
        }

        final int a() {
            if (this.l) {
                int i = this.g;
                int i2 = i >= 0 ? this.i - i : -i;
                float f = this.h;
                return f != -1.0f ? i2 - ((int) ((this.i * f) / 100.0f)) : i2;
            }
            int i3 = this.g;
            if (i3 < 0) {
                i3 += this.i;
            }
            float f2 = this.h;
            return f2 != -1.0f ? i3 + ((int) ((this.i * f2) / 100.0f)) : i3;
        }

        public final int c() {
            return (this.i - this.j) - this.k;
        }

        public final int d() {
            return this.c;
        }

        public final int e() {
            return this.d;
        }

        public final int f() {
            return this.k;
        }

        public final int g() {
            return this.j;
        }

        public final int i() {
            return this.i;
        }

        public final int j() {
            return this.f;
        }

        public final int k() {
            return this.g;
        }

        public final float l() {
            return this.h;
        }

        public final void n() {
            this.b = Integer.MIN_VALUE;
            this.d = Integer.MIN_VALUE;
        }

        public final boolean o() {
            return this.a == Integer.MAX_VALUE;
        }

        public final boolean p() {
            return this.b == Integer.MIN_VALUE;
        }

        final boolean q() {
            return (this.e & 2) != 0;
        }

        final boolean r() {
            return (this.e & 1) != 0;
        }

        void s() {
            this.b = Integer.MIN_VALUE;
            this.a = Integer.MAX_VALUE;
        }

        public final void t(int i, int i2) {
            this.j = i;
            this.k = i2;
        }

        public String toString() {
            return " min:" + this.b + " " + this.d + " max:" + this.a + " " + this.c;
        }

        final void u(boolean z) {
            this.e = z ? this.e | 2 : this.e & (-3);
        }

        final void v(boolean z) {
            this.e = z ? this.e | 1 : this.e & (-2);
        }

        public final void w(boolean z) {
            this.l = z;
        }

        public final void x(int i) {
            this.i = i;
        }

        public final void y(int i) {
            this.f = i;
        }

        public final void z(int i) {
            this.g = i;
        }

        public a(String str) {
            s();
            this.m = str;
        }

        public final int h(int i) {
            int i2;
            int i3;
            int i4 = i();
            int iA = a();
            boolean zP = p();
            boolean zO = o();
            if (!zP) {
                int i5 = this.j;
                int i6 = iA - i5;
                if (this.l ? (this.f & 2) != 0 : (this.f & 1) != 0) {
                    int i7 = this.b;
                    if (i - i7 <= i6) {
                        int i8 = i7 - i5;
                        if (!zO && i8 > (i3 = this.c)) {
                            return i3;
                        }
                        return i8;
                    }
                }
            }
            if (!zO) {
                int i9 = this.k;
                int i10 = (i4 - iA) - i9;
                if (this.l ? (this.f & 1) != 0 : (this.f & 2) != 0) {
                    int i11 = this.a;
                    if (i11 - i <= i10) {
                        int i12 = i11 - (i4 - i9);
                        if (!zP && i12 < (i2 = this.d)) {
                            return i2;
                        }
                        return i12;
                    }
                }
            }
            return b(i, iA);
        }

        public final void m() {
            this.a = Integer.MAX_VALUE;
            this.c = Integer.MAX_VALUE;
        }
    }

    public final a a() {
        return this.d;
    }

    public final a c() {
        return this.e;
    }

    public final void d(int i) {
        this.a = i;
        if (i == 0) {
            this.d = this.c;
            this.e = this.b;
        } else {
            this.d = this.b;
            this.e = this.c;
        }
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("horizontal=");
        stringBuffer.append(this.c.toString());
        stringBuffer.append("; vertical=");
        stringBuffer.append(this.b.toString());
        return stringBuffer.toString();
    }

    o() {
        a aVar = new a("vertical");
        this.b = aVar;
        a aVar2 = new a("horizontal");
        this.c = aVar2;
        this.d = aVar2;
        this.e = aVar;
    }

    public final void b() {
        a().s();
    }
}
