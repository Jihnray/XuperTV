package ne;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public enum e0 {
    DEFAULT,
    LAZY,
    ATOMIC,
    UNDISPATCHED;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[e0.values().length];
            iArr[e0.DEFAULT.ordinal()] = 1;
            iArr[e0.ATOMIC.ordinal()] = 2;
            iArr[e0.UNDISPATCHED.ordinal()] = 3;
            iArr[e0.LAZY.ordinal()] = 4;
            a = iArr;
        }
    }

    public final <R, T> void e(ee.p<? super R, ? super wd.d<? super T>, ? extends Object> pVar, R r, wd.d<? super T> dVar) {
        int i = a.a[ordinal()];
        if (i == 1) {
            pe.a.d(pVar, r, dVar, null, 4, null);
            return;
        }
        if (i == 2) {
            wd.f.a(pVar, r, dVar);
        } else if (i == 3) {
            pe.b.a(pVar, r, dVar);
        } else if (i != 4) {
            throw new td.k();
        }
    }

    public final boolean f() {
        return this == LAZY;
    }
}
