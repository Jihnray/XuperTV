package androidx.lifecycle;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f1735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f1736b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e0.a f1737c;

    public interface a {
        <T extends s> T a(Class<T> cls);

        <T extends s> T b(Class<T> cls, e0.a aVar);
    }

    public static class b implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f1738a = new a(null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final e0.a.b<String> f1739b = a.C0027a.f1740a;

        public static final class a {

            /* JADX INFO: renamed from: androidx.lifecycle.u$b$a$a, reason: collision with other inner class name */
            private static final class C0027a implements e0.a.b<String> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final C0027a f1740a = new C0027a();

                private C0027a() {
                }
            }

            private a() {
            }

            public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
                this();
            }
        }
    }

    public static class c {
        public void a(s sVar) {
            kotlin.jvm.internal.k.f(sVar, "viewModel");
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public u(v vVar, a aVar) {
        this(vVar, aVar, null, 4, null);
        kotlin.jvm.internal.k.f(vVar, "store");
        kotlin.jvm.internal.k.f(aVar, "factory");
    }

    public u(v vVar, a aVar, e0.a aVar2) {
        kotlin.jvm.internal.k.f(vVar, "store");
        kotlin.jvm.internal.k.f(aVar, "factory");
        kotlin.jvm.internal.k.f(aVar2, "defaultCreationExtras");
        this.f1735a = vVar;
        this.f1736b = aVar;
        this.f1737c = aVar2;
    }

    public <T extends s> T a(Class<T> cls) {
        kotlin.jvm.internal.k.f(cls, "modelClass");
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        return (T) b("androidx.lifecycle.ViewModelProvider.DefaultKey:" + canonicalName, cls);
    }

    public <T extends s> T b(String str, Class<T> cls) {
        T t2;
        kotlin.jvm.internal.k.f(str, "key");
        kotlin.jvm.internal.k.f(cls, "modelClass");
        T t3 = (T) this.f1735a.b(str);
        if (!cls.isInstance(t3)) {
            e0.b bVar = new e0.b(this.f1737c);
            bVar.b(b.f1739b, str);
            try {
                t2 = (T) this.f1736b.b(cls, bVar);
            } catch (AbstractMethodError unused) {
                t2 = (T) this.f1736b.a(cls);
            }
            this.f1735a.d(str, t2);
            return t2;
        }
        Object obj = this.f1736b;
        c cVar = obj instanceof c ? (c) obj : null;
        if (cVar != null) {
            kotlin.jvm.internal.k.c(t3);
            cVar.a(t3);
        }
        kotlin.jvm.internal.k.d(t3, "null cannot be cast to non-null type T of androidx.lifecycle.ViewModelProvider.get");
        return t3;
    }

    public /* synthetic */ u(v vVar, a aVar, e0.a aVar2, int i, kotlin.jvm.internal.g gVar) {
        this(vVar, aVar, (i & 4) != 0 ? e0.a.a.b : aVar2);
    }
}
