package y3;

import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.GoogleApiActivity;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.Set;
import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;
import v4.Task;
import y3.a.d;
import z3.o;
import z3.z;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class e<O extends y3.a.d> {
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final y3.a f422c;
    private final y3.a.d d;
    private final z3.b e;
    private final Looper f;
    private final int g;

    @NotOnlyInitialized
    private final f h;
    private final z3.j i;
    protected final com.google.android.gms.common.api.internal.b j;

    public static class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f423c = new C0023a().a();
        public final z3.j a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Looper f424b;

        /* JADX INFO: renamed from: y3.e$a$a, reason: collision with other inner class name */
        public static class C0023a {
            private z3.j a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private Looper f425b;

            public a a() {
                if (this.a == null) {
                    this.a = new z3.a();
                }
                if (this.f425b == null) {
                    this.f425b = Looper.getMainLooper();
                }
                return new a(this.a, null, this.f425b, null);
            }
        }

        private a(z3.j jVar, Account account, Looper looper) {
            this.a = jVar;
            this.f424b = looper;
        }

        /* synthetic */ a(z3.j jVar, Account account, Looper looper, n nVar) {
            this(jVar, null, looper);
        }
    }

    private e(Context context, Activity activity, y3.a aVar, y3.a.d dVar, a aVar2) {
        a4.n.j(context, "Null context is not permitted.");
        a4.n.j(aVar, "Api must not be null.");
        a4.n.j(aVar2, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        this.a = context.getApplicationContext();
        String str = null;
        if (e4.k.k()) {
            try {
                str = (String) Context.class.getMethod("getAttributionTag", new Class[0]).invoke(context, new Object[0]);
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
        }
        this.f421b = str;
        this.f422c = aVar;
        this.d = dVar;
        this.f = aVar2.f424b;
        z3.b bVarA = z3.b.a(aVar, dVar, str);
        this.e = bVarA;
        this.h = new o(this);
        com.google.android.gms.common.api.internal.b bVarX = com.google.android.gms.common.api.internal.b.x(this.a);
        this.j = bVarX;
        this.g = bVarX.m();
        this.i = aVar2.a;
        if (activity != null && !(activity instanceof GoogleApiActivity) && Looper.myLooper() == Looper.getMainLooper()) {
            com.google.android.gms.common.api.internal.f.u(activity, bVarX, bVarA);
        }
        bVarX.b(this);
    }

    public <TResult, A extends y3.a.b> Task<TResult> d(com.google.android.gms.common.api.internal.c<A, TResult> cVar) {
        return k(2, cVar);
    }

    public <TResult, A extends y3.a.b> Task<TResult> e(com.google.android.gms.common.api.internal.c<A, TResult> cVar) {
        return k(0, cVar);
    }

    public final z3.b<O> f() {
        return this.e;
    }

    protected String g() {
        return this.f421b;
    }

    public final int h() {
        return this.g;
    }

    private final Task k(int i, com.google.android.gms.common.api.internal.c cVar) {
        v4.i iVar = new v4.i();
        this.j.D(this, i, cVar, iVar, this.i);
        return iVar.a();
    }

    protected a4.d.a c() {
        Account accountB;
        GoogleSignInAccount googleSignInAccountA;
        GoogleSignInAccount googleSignInAccountA2;
        a4.d.a aVar = new a4.d.a();
        y3.a.d dVar = this.d;
        if (!(dVar instanceof y3.a.d.b) || (googleSignInAccountA2 = ((y3.a.d.b) dVar).a()) == null) {
            y3.a.d dVar2 = this.d;
            accountB = dVar2 instanceof y3.a.d.a ? ((y3.a.d.a) dVar2).b() : null;
        } else {
            accountB = googleSignInAccountA2.f();
        }
        aVar.d(accountB);
        y3.a.d dVar3 = this.d;
        Set setEmptySet = (!(dVar3 instanceof y3.a.d.b) || (googleSignInAccountA = ((y3.a.d.b) dVar3).a()) == null) ? Collections.emptySet() : googleSignInAccountA.r();
        aVar.c(setEmptySet);
        aVar.e(this.a.getClass().getName());
        aVar.b(this.a.getPackageName());
        return aVar;
    }

    public final z j(Context context, Handler handler) {
        return new z(context, handler, c().a());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final y3.a.f i(Looper looper, com.google.android.gms.common.api.internal.m mVar) {
        y3.a.f fVarA = ((y3.a.a) a4.n.i(this.f422c.a())).a(this.a, looper, c().a(), this.d, mVar, mVar);
        String strG = g();
        if (strG != null && (fVarA instanceof a4.c)) {
            ((a4.c) fVarA).P(strG);
        }
        if (strG != null && (fVarA instanceof z3.g)) {
            ((z3.g) fVarA).r(strG);
        }
        return fVarA;
    }

    public e(Context context, y3.a<O> aVar, O o, a aVar2) {
        this(context, null, aVar, o, aVar2);
    }
}
