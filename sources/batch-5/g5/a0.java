package g5;

import com.google.auto.value.AutoValue;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@AutoValue
public abstract class a0 {
    private static final Charset a = Charset.forName("UTF-8");

    @AutoValue
    public static abstract class a {

        /* JADX INFO: renamed from: g5.a0$a$a, reason: collision with other inner class name */
        @AutoValue.Builder
        public static abstract class AbstractC0008a {
            public abstract a a();

            public abstract AbstractC0008a b(int i8);

            public abstract AbstractC0008a c(int i8);

            public abstract AbstractC0008a d(String str);

            public abstract AbstractC0008a e(long j2);

            public abstract AbstractC0008a f(int i8);

            public abstract AbstractC0008a g(long j2);

            public abstract AbstractC0008a h(long j2);

            public abstract AbstractC0008a i(String str);
        }

        public abstract int b();

        public abstract int c();

        public abstract String d();

        public abstract long e();

        public abstract int f();

        public abstract long g();

        public abstract long h();

        public abstract String i();

        public static AbstractC0008a a() {
            return new g5.c.b();
        }
    }

    @AutoValue.Builder
    public static abstract class b {
        public abstract a0 a();

        public abstract b b(String str);

        public abstract b c(String str);

        public abstract b d(String str);

        public abstract b e(String str);

        public abstract b f(d dVar);

        public abstract b g(int i8);

        public abstract b h(String str);

        public abstract b i(e eVar);
    }

    @AutoValue
    public static abstract class c {

        @AutoValue.Builder
        public static abstract class a {
            public abstract c a();

            public abstract a b(String str);

            public abstract a c(String str);
        }

        public abstract String b();

        public abstract String c();

        public static a a() {
            return new g5.d.b();
        }
    }

    @AutoValue
    public static abstract class d {

        @AutoValue.Builder
        public static abstract class a {
            public abstract d a();

            public abstract a b(b0<b> b0Var);

            public abstract a c(String str);
        }

        @AutoValue
        public static abstract class b {

            @AutoValue.Builder
            public static abstract class a {
                public abstract b a();

                public abstract a b(byte[] bArr);

                public abstract a c(String str);
            }

            public abstract byte[] b();

            public abstract String c();

            public static a a() {
                return new f.b();
            }
        }

        public abstract b0<b> b();

        public abstract String c();

        public static a a() {
            return new g5.e.b();
        }
    }

    @AutoValue
    public static abstract class e {

        @AutoValue
        public static abstract class a {

            /* JADX INFO: renamed from: g5.a0$e$a$a, reason: collision with other inner class name */
            @AutoValue.Builder
            public static abstract class AbstractC0009a {
                public abstract a a();

                public abstract AbstractC0009a b(String str);

                public abstract AbstractC0009a c(String str);

                public abstract AbstractC0009a d(String str);

                public abstract AbstractC0009a e(String str);

                public abstract AbstractC0009a f(String str);

                public abstract AbstractC0009a g(String str);
            }

            @AutoValue
            public static abstract class b {
                public abstract String a();
            }

            public abstract String b();

            public abstract String c();

            public abstract String d();

            public abstract String e();

            public abstract String f();

            public abstract b g();

            public abstract String h();

            public static AbstractC0009a a() {
                return new h.b();
            }
        }

        @AutoValue.Builder
        public static abstract class b {
            public abstract e a();

            public abstract b b(a aVar);

            public abstract b c(boolean z);

            public abstract b d(c cVar);

            public abstract b e(Long l8);

            public abstract b f(b0<d> b0Var);

            public abstract b g(String str);

            public abstract b h(int i8);

            public abstract b i(String str);

            public abstract b k(AbstractC0022e abstractC0022e);

            public abstract b l(long j2);

            public abstract b m(f fVar);

            public b j(byte[] bArr) {
                return i(new String(bArr, a0.a));
            }
        }

        @AutoValue
        public static abstract class c {

            @AutoValue.Builder
            public static abstract class a {
                public abstract c a();

                public abstract a b(int i8);

                public abstract a c(int i8);

                public abstract a d(long j2);

                public abstract a e(String str);

                public abstract a f(String str);

                public abstract a g(String str);

                public abstract a h(long j2);

                public abstract a i(boolean z);

                public abstract a j(int i8);
            }

            public abstract int b();

            public abstract int c();

            public abstract long d();

            public abstract String e();

            public abstract String f();

            public abstract String g();

            public abstract long h();

            public abstract int i();

            public abstract boolean j();

            public static a a() {
                return new j.b();
            }
        }

        @AutoValue
        public static abstract class d {

            @AutoValue
            public static abstract class a {

                /* JADX INFO: renamed from: g5.a0$e$d$a$a, reason: collision with other inner class name */
                @AutoValue.Builder
                public static abstract class AbstractC0010a {
                    public abstract a a();

                    public abstract AbstractC0010a b(Boolean bool);

                    public abstract AbstractC0010a c(b0<c> b0Var);

                    public abstract AbstractC0010a d(b bVar);

                    public abstract AbstractC0010a e(b0<c> b0Var);

                    public abstract AbstractC0010a f(int i8);
                }

                @AutoValue
                public static abstract class b {

                    /* JADX INFO: renamed from: g5.a0$e$d$a$b$a, reason: collision with other inner class name */
                    @AutoValue
                    public static abstract class AbstractC0011a {

                        /* JADX INFO: renamed from: g5.a0$e$d$a$b$a$a, reason: collision with other inner class name */
                        @AutoValue.Builder
                        public static abstract class AbstractC0012a {
                            public abstract AbstractC0011a a();

                            public abstract AbstractC0012a b(long j2);

                            public abstract AbstractC0012a c(String str);

                            public abstract AbstractC0012a d(long j2);

                            public abstract AbstractC0012a e(String str);

                            public AbstractC0012a f(byte[] bArr) {
                                return e(new String(bArr, a0.a));
                            }
                        }

                        public abstract long b();

                        public abstract String c();

                        public abstract long d();

                        public abstract String e();

                        public static AbstractC0012a a() {
                            return new n.b();
                        }

                        public byte[] f() {
                            String strE = e();
                            if (strE != null) {
                                return strE.getBytes(a0.a);
                            }
                            return null;
                        }
                    }

                    /* JADX INFO: renamed from: g5.a0$e$d$a$b$b, reason: collision with other inner class name */
                    @AutoValue.Builder
                    public static abstract class AbstractC0013b {
                        public abstract b a();

                        public abstract AbstractC0013b b(a aVar);

                        public abstract AbstractC0013b c(b0<AbstractC0011a> b0Var);

                        public abstract AbstractC0013b d(c cVar);

                        public abstract AbstractC0013b e(AbstractC0015d abstractC0015d);

                        public abstract AbstractC0013b f(b0<AbstractC0017e> b0Var);
                    }

                    @AutoValue
                    public static abstract class c {

                        /* JADX INFO: renamed from: g5.a0$e$d$a$b$c$a, reason: collision with other inner class name */
                        @AutoValue.Builder
                        public static abstract class AbstractC0014a {
                            public abstract c a();

                            public abstract AbstractC0014a b(c cVar);

                            public abstract AbstractC0014a c(b0<AbstractC0017e.AbstractC0019b> b0Var);

                            public abstract AbstractC0014a d(int i8);

                            public abstract AbstractC0014a e(String str);

                            public abstract AbstractC0014a f(String str);
                        }

                        public abstract c b();

                        public abstract b0<AbstractC0017e.AbstractC0019b> c();

                        public abstract int d();

                        public abstract String e();

                        public abstract String f();

                        public static AbstractC0014a a() {
                            return new o.b();
                        }
                    }

                    /* JADX INFO: renamed from: g5.a0$e$d$a$b$d, reason: collision with other inner class name */
                    @AutoValue
                    public static abstract class AbstractC0015d {

                        /* JADX INFO: renamed from: g5.a0$e$d$a$b$d$a, reason: collision with other inner class name */
                        @AutoValue.Builder
                        public static abstract class AbstractC0016a {
                            public abstract AbstractC0015d a();

                            public abstract AbstractC0016a b(long j2);

                            public abstract AbstractC0016a c(String str);

                            public abstract AbstractC0016a d(String str);
                        }

                        public abstract long b();

                        public abstract String c();

                        public abstract String d();

                        public static AbstractC0016a a() {
                            return new p.b();
                        }
                    }

                    /* JADX INFO: renamed from: g5.a0$e$d$a$b$e, reason: collision with other inner class name */
                    @AutoValue
                    public static abstract class AbstractC0017e {

                        /* JADX INFO: renamed from: g5.a0$e$d$a$b$e$a, reason: collision with other inner class name */
                        @AutoValue.Builder
                        public static abstract class AbstractC0018a {
                            public abstract AbstractC0017e a();

                            public abstract AbstractC0018a b(b0<AbstractC0019b> b0Var);

                            public abstract AbstractC0018a c(int i8);

                            public abstract AbstractC0018a d(String str);
                        }

                        /* JADX INFO: renamed from: g5.a0$e$d$a$b$e$b, reason: collision with other inner class name */
                        @AutoValue
                        public static abstract class AbstractC0019b {

                            /* JADX INFO: renamed from: g5.a0$e$d$a$b$e$b$a, reason: collision with other inner class name */
                            @AutoValue.Builder
                            public static abstract class AbstractC0020a {
                                public abstract AbstractC0019b a();

                                public abstract AbstractC0020a b(String str);

                                public abstract AbstractC0020a c(int i8);

                                public abstract AbstractC0020a d(long j2);

                                public abstract AbstractC0020a e(long j2);

                                public abstract AbstractC0020a f(String str);
                            }

                            public abstract String b();

                            public abstract int c();

                            public abstract long d();

                            public abstract long e();

                            public abstract String f();

                            public static AbstractC0020a a() {
                                return new r.b();
                            }
                        }

                        public abstract b0<AbstractC0019b> b();

                        public abstract int c();

                        public abstract String d();

                        public static AbstractC0018a a() {
                            return new q.b();
                        }
                    }

                    public abstract a b();

                    public abstract b0<AbstractC0011a> c();

                    public abstract c d();

                    public abstract AbstractC0015d e();

                    public abstract b0<AbstractC0017e> f();

                    public static AbstractC0013b a() {
                        return new m.b();
                    }
                }

                public abstract Boolean b();

                public abstract b0<c> c();

                public abstract b d();

                public abstract b0<c> e();

                public abstract int f();

                public abstract AbstractC0010a g();

                public static AbstractC0010a a() {
                    return new l.b();
                }
            }

            @AutoValue.Builder
            public static abstract class b {
                public abstract d a();

                public abstract b b(a aVar);

                public abstract b c(c cVar);

                public abstract b d(AbstractC0021d abstractC0021d);

                public abstract b e(long j2);

                public abstract b f(String str);
            }

            @AutoValue
            public static abstract class c {

                @AutoValue.Builder
                public static abstract class a {
                    public abstract c a();

                    public abstract a b(Double d);

                    public abstract a c(int i8);

                    public abstract a d(long j2);

                    public abstract a e(int i8);

                    public abstract a f(boolean z);

                    public abstract a g(long j2);
                }

                public abstract Double b();

                public abstract int c();

                public abstract long d();

                public abstract int e();

                public abstract long f();

                public abstract boolean g();

                public static a a() {
                    return new s.b();
                }
            }

            /* JADX INFO: renamed from: g5.a0$e$d$d, reason: collision with other inner class name */
            @AutoValue
            public static abstract class AbstractC0021d {

                /* JADX INFO: renamed from: g5.a0$e$d$d$a */
                @AutoValue.Builder
                public static abstract class a {
                    public abstract AbstractC0021d a();

                    public abstract a b(String str);
                }

                public abstract String b();

                public static a a() {
                    return new t.b();
                }
            }

            public abstract a b();

            public abstract c c();

            public abstract AbstractC0021d d();

            public abstract long e();

            public abstract String f();

            public abstract b g();

            public static b a() {
                return new k.b();
            }
        }

        /* JADX INFO: renamed from: g5.a0$e$e, reason: collision with other inner class name */
        @AutoValue
        public static abstract class AbstractC0022e {

            /* JADX INFO: renamed from: g5.a0$e$e$a */
            @AutoValue.Builder
            public static abstract class a {
                public abstract AbstractC0022e a();

                public abstract a b(String str);

                public abstract a c(boolean z);

                public abstract a d(int i8);

                public abstract a e(String str);
            }

            public abstract String b();

            public abstract int c();

            public abstract String d();

            public abstract boolean e();

            public static a a() {
                return new u.b();
            }
        }

        @AutoValue
        public static abstract class f {

            @AutoValue.Builder
            public static abstract class a {
                public abstract f a();

                public abstract a b(String str);
            }

            public abstract String b();

            public static a a() {
                return new v.b();
            }
        }

        public abstract a b();

        public abstract c c();

        public abstract Long d();

        public abstract b0<d> e();

        public abstract String f();

        public abstract int g();

        public abstract String h();

        public abstract AbstractC0022e j();

        public abstract long k();

        public abstract f l();

        public abstract boolean m();

        public abstract b n();

        public static b a() {
            return new g.b().c(false);
        }

        public byte[] i() {
            return h().getBytes(a0.a);
        }

        e o(b0<d> b0Var) {
            return n().f(b0Var).a();
        }

        e p(long j2, boolean z, String str) {
            b bVarN = n();
            bVarN.e(Long.valueOf(j2));
            bVarN.c(z);
            if (str != null) {
                bVarN.m(f.a().b(str).a());
            }
            return bVarN.a();
        }
    }

    public abstract String c();

    public abstract String d();

    public abstract String e();

    public abstract String f();

    public abstract d g();

    public abstract int h();

    public abstract String i();

    public abstract e j();

    protected abstract b k();

    public static b b() {
        return new g5.b.C0023b();
    }

    public a0 l(b0<e.d> b0Var) {
        if (j() != null) {
            return k().i(j().o(b0Var)).a();
        }
        throw new IllegalStateException("Reports without sessions cannot have events added to them.");
    }

    public a0 m(d dVar) {
        return k().i(null).f(dVar).a();
    }

    public a0 n(long j2, boolean z, String str) {
        b bVarK = k();
        if (j() != null) {
            bVarK.i(j().p(j2, z, str));
        }
        return bVarK.a();
    }
}
