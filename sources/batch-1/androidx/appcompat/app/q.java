package androidx.appcompat.app;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static q f522d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f525c;

    q() {
    }

    public void a(long j, double d2, double d3) {
        float f2 = (j - 946728000000L) / 8.64E7f;
        float f3 = (0.01720197f * f2) + 6.24006f;
        double d4 = f3;
        double dSin = Math.sin(d4) * 0.03341960161924362d;
        Double.isNaN(d4);
        double dSin2 = dSin + d4 + (Math.sin(2.0f * f3) * 3.4906598739326E-4d) + (Math.sin(f3 * 3.0f) * 5.236000106378924E-6d) + 1.796593063d + 3.141592653589793d;
        double d6 = (-d3) / 360.0d;
        double d7 = f2 - 9.0E-4f;
        Double.isNaN(d7);
        double dRound = Math.round(d7 - d6) + 9.0E-4f;
        Double.isNaN(dRound);
        double dSin3 = dRound + d6 + (Math.sin(d4) * 0.0053d) + (Math.sin(2.0d * dSin2) * (-0.0069d));
        double dAsin = Math.asin(Math.sin(dSin2) * Math.sin(0.4092797040939331d));
        double d8 = 0.01745329238474369d * d2;
        double dSin4 = (Math.sin(-0.10471975803375244d) - (Math.sin(d8) * Math.sin(dAsin))) / (Math.cos(d8) * Math.cos(dAsin));
        if (dSin4 >= 1.0d) {
            this.f525c = 1;
            this.f523a = -1L;
            this.f524b = -1L;
            return;
        }
        if (dSin4 <= -1.0d) {
            this.f525c = 0;
            this.f523a = -1L;
            this.f524b = -1L;
            return;
        }
        double dAcos = (float) (Math.acos(dSin4) / 6.283185307179586d);
        Double.isNaN(dAcos);
        this.f523a = Math.round((dSin3 + dAcos) * 8.64E7d) + 946728000000L;
        Double.isNaN(dAcos);
        long jRound = Math.round((dSin3 - dAcos) * 8.64E7d) + 946728000000L;
        this.f524b = jRound;
        if (jRound >= j || this.f523a <= j) {
            this.f525c = 1;
        } else {
            this.f525c = 0;
        }
    }

    static q b() {
        if (f522d == null) {
            f522d = new q();
        }
        return f522d;
    }
}
