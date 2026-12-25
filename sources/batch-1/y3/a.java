package y3;

import android.accounts.Account;
import android.content.Context;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Scope;
import java.util.Set;
import y3.a.d;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a<O extends d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC0033a f1803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f1804b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f1805c;

    /* JADX INFO: renamed from: y3.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0033a<T extends f, O> extends e<T, O> {
        public T b(Context context, Looper looper, a4.d dVar, O o2, z3.c cVar, z3.h hVar) {
            throw new UnsupportedOperationException("buildClient must be implemented");
        }

        @Deprecated
        public T a(Context context, Looper looper, a4.d dVar, O o2, y3.f.a aVar, y3.f.b bVar) {
            return (T) b(context, looper, dVar, o2, aVar, bVar);
        }
    }

    public interface b {
    }

    public static class c<C extends b> {
    }

    public interface d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f1806a = new c(null);

        /* JADX INFO: renamed from: y3.a$d$a, reason: collision with other inner class name */
        public interface InterfaceC0034a extends d {
            Account b();
        }

        public interface b extends d {
            GoogleSignInAccount a();
        }

        public static final class c implements d {
            private c() {
            }

            /* synthetic */ c(m mVar) {
            }
        }
    }

    public static abstract class e<T extends b, O> {
    }

    public interface f extends b {
        Set<Scope> a();

        void b(String str);

        void c(a4.c.InterfaceC0001c interfaceC0001c);

        void d(a4.i iVar, Set<Scope> set);

        void e(a4.c.e eVar);

        boolean f();

        String g();

        void h();

        boolean i();

        boolean j();

        int k();

        x3.d[] l();

        String m();

        boolean n();
    }

    public static final class g<C extends f> extends c<C> {
    }

    public final AbstractC0033a a() {
        return this.f1803a;
    }

    public final String b() {
        return this.f1805c;
    }

    public <C extends f> a(String str, AbstractC0033a<C, O> abstractC0033a, g<C> gVar) {
        a4.n.j(abstractC0033a, "Cannot construct an Api with a null ClientBuilder");
        a4.n.j(gVar, "Cannot construct an Api with a null ClientKey");
        this.f1805c = str;
        this.f1803a = abstractC0033a;
        this.f1804b = gVar;
    }
}
