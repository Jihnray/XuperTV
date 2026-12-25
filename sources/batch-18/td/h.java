package td;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class h {

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[j.values().length];
            try {
                iArr[j.SYNCHRONIZED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[j.PUBLICATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[j.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public static <T> f<T> a(ee.a<? extends T> aVar) {
        kotlin.jvm.internal.k.f(aVar, "initializer");
        return new p(aVar, null, 2, null);
    }

    public static <T> f<T> b(j jVar, ee.a<? extends T> aVar) {
        kotlin.jvm.internal.k.f(jVar, "mode");
        kotlin.jvm.internal.k.f(aVar, "initializer");
        int i = a.a[jVar.ordinal()];
        if (i == 1) {
            return new p(aVar, null, 2, null);
        }
        if (i == 2) {
            return new o(aVar);
        }
        if (i == 3) {
            return new u(aVar);
        }
        throw new k();
    }
}
