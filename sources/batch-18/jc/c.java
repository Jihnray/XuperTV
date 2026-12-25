package jc;

import ic.d;
import io.reactivex.Observable;
import io.reactivex.functions.Function;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class c {
    private static final Function<jc.a, jc.a> a = new a();
    private static final Function<jc.b, jc.b> b = new b();

    static class a implements Function<jc.a, jc.a> {
        a() {
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public jc.a apply(jc.a aVar) {
            switch (C0000c.a[aVar.ordinal()]) {
                case 1:
                    return jc.a.DESTROY;
                case 2:
                    return jc.a.STOP;
                case 3:
                    return jc.a.PAUSE;
                case 4:
                    return jc.a.STOP;
                case 5:
                    return jc.a.DESTROY;
                case 6:
                    throw new ic.c("Cannot bind to Activity lifecycle when outside of it.");
                default:
                    throw new UnsupportedOperationException("Binding to " + aVar + " not yet implemented");
            }
        }
    }

    static class b implements Function<jc.b, jc.b> {
        b() {
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public jc.b apply(jc.b bVar) {
            switch (C0000c.b[bVar.ordinal()]) {
                case 1:
                    return jc.b.DETACH;
                case 2:
                    return jc.b.DESTROY;
                case 3:
                    return jc.b.DESTROY_VIEW;
                case 4:
                    return jc.b.STOP;
                case 5:
                    return jc.b.PAUSE;
                case 6:
                    return jc.b.STOP;
                case 7:
                    return jc.b.DESTROY_VIEW;
                case 8:
                    return jc.b.DESTROY;
                case 9:
                    return jc.b.DETACH;
                case 10:
                    throw new ic.c("Cannot bind to Fragment lifecycle when outside of it.");
                default:
                    throw new UnsupportedOperationException("Binding to " + bVar + " not yet implemented");
            }
        }
    }

    /* JADX INFO: renamed from: jc.c$c, reason: collision with other inner class name */
    static /* synthetic */ class C0000c {
        static final /* synthetic */ int[] a;
        static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[jc.b.values().length];
            b = iArr;
            try {
                iArr[jc.b.ATTACH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[jc.b.CREATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[jc.b.CREATE_VIEW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[jc.b.START.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                b[jc.b.RESUME.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                b[jc.b.PAUSE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                b[jc.b.STOP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                b[jc.b.DESTROY_VIEW.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                b[jc.b.DESTROY.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                b[jc.b.DETACH.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            int[] iArr2 = new int[jc.a.values().length];
            a = iArr2;
            try {
                iArr2[jc.a.CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[jc.a.START.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[jc.a.RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[jc.a.PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[jc.a.STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                a[jc.a.DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused16) {
            }
        }
    }

    public static <T> ic.b<T> a(Observable<jc.a> observable) {
        return d.b(observable, a);
    }

    public static <T> ic.b<T> b(Observable<jc.b> observable) {
        return d.b(observable, b);
    }
}
