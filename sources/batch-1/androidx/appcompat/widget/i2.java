package androidx.appcompat.widget;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class i2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f861a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f862b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f863c = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f864d = Integer.MIN_VALUE;
    private int e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f865f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f866g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f867h = false;

    public void e(int i, int i2) {
        this.f867h = false;
        if (i != Integer.MIN_VALUE) {
            this.e = i;
            this.f861a = i;
        }
        if (i2 != Integer.MIN_VALUE) {
            this.f865f = i2;
            this.f862b = i2;
        }
    }

    public int a() {
        return this.f866g ? this.f861a : this.f862b;
    }

    public int b() {
        return this.f861a;
    }

    public int c() {
        return this.f862b;
    }

    public int d() {
        return this.f866g ? this.f862b : this.f861a;
    }

    public void f(boolean z2) {
        if (z2 == this.f866g) {
            return;
        }
        this.f866g = z2;
        if (!this.f867h) {
            this.f861a = this.e;
            this.f862b = this.f865f;
            return;
        }
        if (z2) {
            int i = this.f864d;
            if (i == Integer.MIN_VALUE) {
                i = this.e;
            }
            this.f861a = i;
            int i2 = this.f863c;
            if (i2 == Integer.MIN_VALUE) {
                i2 = this.f865f;
            }
            this.f862b = i2;
            return;
        }
        int i3 = this.f863c;
        if (i3 == Integer.MIN_VALUE) {
            i3 = this.e;
        }
        this.f861a = i3;
        int i4 = this.f864d;
        if (i4 == Integer.MIN_VALUE) {
            i4 = this.f865f;
        }
        this.f862b = i4;
    }

    public void g(int i, int i2) {
        this.f863c = i;
        this.f864d = i2;
        this.f867h = true;
        if (this.f866g) {
            if (i2 != Integer.MIN_VALUE) {
                this.f861a = i2;
            }
            if (i != Integer.MIN_VALUE) {
                this.f862b = i;
                return;
            }
            return;
        }
        if (i != Integer.MIN_VALUE) {
            this.f861a = i;
        }
        if (i2 != Integer.MIN_VALUE) {
            this.f862b = i2;
        }
    }

    i2() {
    }
}
