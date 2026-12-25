package t1;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class o {
    public static final o a = new a();
    public static final o b = new b();
    public static final o c = new e();
    public static final o d = new c();
    public static final o e;
    public static final o f;
    public static final o g;
    public static final k1.g<o> h;
    static final boolean i;

    private static class a extends o {
        @Override // t1.o
        public float b(int i, int i2, int i3, int i4) {
            int iMin = Math.min(i2 / i4, i / i3);
            if (iMin == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(iMin);
        }

        @Override // t1.o
        public g a(int i, int i2, int i3, int i4) {
            return g.QUALITY;
        }

        a() {
        }
    }

    private static class b extends o {
        @Override // t1.o
        public float b(int i, int i2, int i3, int i4) {
            int iCeil = (int) Math.ceil(Math.max(i2 / i4, i / i3));
            int iMax = Math.max(1, Integer.highestOneBit(iCeil));
            return 1.0f / (iMax << (iMax >= iCeil ? 0 : 1));
        }

        @Override // t1.o
        public g a(int i, int i2, int i3, int i4) {
            return g.MEMORY;
        }

        b() {
        }
    }

    private static class c extends o {
        @Override // t1.o
        public float b(int i, int i2, int i3, int i4) {
            return Math.min(1.0f, o.c.b(i, i2, i3, i4));
        }

        c() {
        }

        @Override // t1.o
        public g a(int i, int i2, int i3, int i4) {
            if (b(i, i2, i3, i4) == 1.0f) {
                return g.QUALITY;
            }
            return o.c.a(i, i2, i3, i4);
        }
    }

    private static class d extends o {
        @Override // t1.o
        public float b(int i, int i2, int i3, int i4) {
            return Math.max(i3 / i, i4 / i2);
        }

        @Override // t1.o
        public g a(int i, int i2, int i3, int i4) {
            return g.QUALITY;
        }

        d() {
        }
    }

    private static class e extends o {
        @Override // t1.o
        public g a(int i, int i2, int i3, int i4) {
            return o.i ? g.QUALITY : g.MEMORY;
        }

        @Override // t1.o
        public float b(int i, int i2, int i3, int i4) {
            if (o.i) {
                return Math.min(i3 / i, i4 / i2);
            }
            int iMax = Math.max(i2 / i4, i / i3);
            if (iMax == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(iMax);
        }

        e() {
        }
    }

    private static class f extends o {
        @Override // t1.o
        public float b(int i, int i2, int i3, int i4) {
            return 1.0f;
        }

        @Override // t1.o
        public g a(int i, int i2, int i3, int i4) {
            return g.QUALITY;
        }

        f() {
        }
    }

    public enum g {
        MEMORY,
        QUALITY
    }

    public abstract g a(int i2, int i3, int i4, int i5);

    public abstract float b(int i2, int i3, int i4, int i5);

    static {
        d dVar = new d();
        e = dVar;
        f = new f();
        g = dVar;
        h = k1.g.f("com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy", dVar);
        i = true;
    }
}
