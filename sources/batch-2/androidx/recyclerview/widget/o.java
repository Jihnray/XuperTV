package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class o {
    final b a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    a f153b = new a();

    static class a {
        int a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f154b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f155c;
        int d;
        int e;

        int c(int i, int i2) {
            if (i > i2) {
                return 1;
            }
            return i == i2 ? 2 : 4;
        }

        void d() {
            this.a = 0;
        }

        void a(int i) {
            this.a = i | this.a;
        }

        boolean b() {
            int i = this.a;
            if ((i & 7) != 0 && (i & (c(this.d, this.f154b) << 0)) == 0) {
                return false;
            }
            int i2 = this.a;
            if ((i2 & 112) != 0 && (i2 & (c(this.d, this.f155c) << 4)) == 0) {
                return false;
            }
            int i3 = this.a;
            if ((i3 & 1792) != 0 && (i3 & (c(this.e, this.f154b) << 8)) == 0) {
                return false;
            }
            int i4 = this.a;
            return (i4 & 28672) == 0 || (i4 & (c(this.e, this.f155c) << 12)) != 0;
        }

        void e(int i, int i2, int i3, int i4) {
            this.f154b = i;
            this.f155c = i2;
            this.d = i3;
            this.e = i4;
        }

        a() {
        }
    }

    interface b {
        View a(int i);

        int b(View view);

        int c();

        int d();

        int e(View view);
    }

    View a(int i, int i2, int i3, int i4) {
        int iC = this.a.c();
        int iD = this.a.d();
        int i5 = i2 > i ? 1 : -1;
        View view = null;
        while (i != i2) {
            View viewA = this.a.a(i);
            this.f153b.e(iC, iD, this.a.b(viewA), this.a.e(viewA));
            if (i3 != 0) {
                this.f153b.d();
                this.f153b.a(i3);
                if (this.f153b.b()) {
                    return viewA;
                }
            }
            if (i4 != 0) {
                this.f153b.d();
                this.f153b.a(i4);
                if (this.f153b.b()) {
                    view = viewA;
                }
            }
            i += i5;
        }
        return view;
    }

    boolean b(View view, int i) {
        this.f153b.e(this.a.c(), this.a.d(), this.a.b(view), this.a.e(view));
        if (i == 0) {
            return false;
        }
        this.f153b.d();
        this.f153b.a(i);
        return this.f153b.b();
    }

    o(b bVar) {
        this.a = bVar;
    }
}
