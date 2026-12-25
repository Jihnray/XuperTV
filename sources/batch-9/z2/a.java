package z2;

import a3.g;
import c3.k;
import com.dcs.bean.N1Bean;
import com.dcs.bean.N1Data;
import com.dcs.bean.V1Bean;
import com.dcs.bean.V1Data;
import com.dcs.bean.V1Result;
import io.reactivex.Observable;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class a {
    private g a;
    private String b;

    /* JADX INFO: renamed from: z2.a$a, reason: collision with other inner class name */
    class C0019a extends x2.a<Throwable, Observable<? extends V1Result>> {
        C0019a() {
        }

        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public Observable<? extends V1Result> a(Throwable th) {
            return Observable.error(th);
        }
    }

    class b extends x2.a<Throwable, Observable<? extends V1Result>> {
        b() {
        }

        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public Observable<? extends V1Result> a(Throwable th) {
            return Observable.error(th);
        }
    }

    public a() {
        this.b = "dcs";
    }

    public String a() {
        return this.b;
    }

    public Observable<V1Result> b(N1Data n1Data) {
        N1Bean n1Bean = new N1Bean(n1Data, 0);
        k kVar = k.a;
        String strE = kVar.e(kVar.c());
        String strE2 = kVar.e(kVar.d());
        String strG = w2.a.a.g();
        String str = "/n1/" + strE + "/" + strE2;
        HashMap map = new HashMap();
        map.put("ETag", strG);
        map.put("Content-type", "application/json;charset=utf-8");
        return this.a.d(n1Bean, "", str, V1Result.class, "https", "POST", map, this.b).onErrorResumeNext(new b());
    }

    public void c(String str) {
        this.b = str;
    }

    public Observable<V1Result> d(V1Data v1Data) {
        V1Bean v1Bean = new V1Bean(v1Data, 0);
        k kVar = k.a;
        String strE = kVar.e(kVar.c());
        String strE2 = kVar.e(kVar.d());
        String strF = w2.a.a.f();
        String str = "/v1/" + strE + "/" + strE2;
        HashMap map = new HashMap();
        map.put("ETag", strF);
        map.put("Content-type", "application/json;charset=utf-8");
        return this.a.d(v1Bean, "", str, V1Result.class, "https", "POST", map, this.b).onErrorResumeNext(new C0019a());
    }

    public a(String str) {
        this();
        this.a = g.b.a();
        this.b = str;
    }
}
