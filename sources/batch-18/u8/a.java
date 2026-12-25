package u8;

import android.content.Context;
import android.content.pm.PackageManager;
import com.mobile.bean.UpdateBean;
import df.h;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.net.Proxy;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import okhttp3.Dns;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import v2.f;
import v8.e;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class a {
    public static e i;
    private u8.b a;
    private u8.b b;
    private Observer<UpdateBean> c;
    private Observer<UpdateBean> d;
    private Disposable e;
    private Disposable f;
    private Context g;
    private final String h = "fix";

    /* JADX INFO: renamed from: u8.a$a, reason: collision with other inner class name */
    class C0028a implements Observer<UpdateBean> {
        final /* synthetic */ w8.a a;
        final /* synthetic */ boolean b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;

        C0028a(w8.a aVar, boolean z, String str, String str2, String str3) {
            this.a = aVar;
            this.b = z;
            this.c = str;
            this.d = str2;
            this.e = str3;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onNext(UpdateBean updateBean) {
            this.a.a(updateBean);
        }

        public void onComplete() {
            this.a.b();
        }

        public void onError(Throwable th) {
            if (th instanceof v8.b) {
                this.a.onError(th);
                return;
            }
            if (!this.b) {
                y8.a.e("updateA", th);
            }
            a.this.h(this.c, this.d, this.e, this.b, this.a);
        }

        public void onSubscribe(Disposable disposable) {
            a.this.e = disposable;
        }
    }

    class b implements Consumer<UpdateBean> {
        b() {
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void accept(UpdateBean updateBean) {
            if (updateBean == null) {
                throw new v8.b("main no update info");
            }
        }
    }

    class c implements Observer<UpdateBean> {
        final /* synthetic */ w8.a a;
        final /* synthetic */ boolean b;

        c(w8.a aVar, boolean z) {
            this.a = aVar;
            this.b = z;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onNext(UpdateBean updateBean) {
            this.a.a(updateBean);
        }

        public void onComplete() {
            this.a.b();
        }

        public void onError(Throwable th) {
            this.a.onError(th);
            if (this.b || (th instanceof v8.b)) {
                return;
            }
            y8.a.e("updateB", th);
            a.i.onBusinessFailure();
        }

        public void onSubscribe(Disposable disposable) {
            a.this.f = disposable;
        }
    }

    class d implements Consumer<UpdateBean> {
        d() {
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void accept(UpdateBean updateBean) {
            if (updateBean == null) {
                throw new v8.b("second no update info");
            }
        }
    }

    private void g(String str, String str2, String str3, boolean z, w8.a<UpdateBean> aVar) {
        this.c = new C0028a(aVar, z, str, str2, str3);
        j(this.a, str, "zh".equals(Locale.getDefault().getLanguage()) ? "en" : Locale.getDefault().getLanguage(), str2, str3).doOnNext(new b()).subscribe(this.c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(String str, String str2, String str3, boolean z, w8.a<UpdateBean> aVar) {
        this.d = new c(aVar, z);
        j(this.b, str, "zh".equals(Locale.getDefault().getLanguage()) ? "en" : Locale.getDefault().getLanguage(), str2, str3).doOnNext(new d()).subscribe(this.d);
    }

    private u8.b i(String str, OkHttpClient okHttpClient) {
        return (u8.b) new Retrofit.Builder().c(str).a(h.d()).b(new e()).g(okHttpClient).e().b(u8.b.class);
    }

    public void d() {
        Disposable disposable = this.e;
        if (disposable != null && !disposable.isDisposed()) {
            this.e.dispose();
        }
        Disposable disposable2 = this.f;
        if (disposable2 == null || disposable2.isDisposed()) {
            return;
        }
        this.f.dispose();
    }

    public void e(String str, int i2, String str2, String str3, boolean z, w8.a<UpdateBean> aVar) {
        g(str + "," + i2, str2, str3, z, aVar);
    }

    public void f(String str, String str2, w8.a<UpdateBean> aVar) {
        String packageName = this.g.getPackageName();
        int i2 = 0;
        try {
            i2 = this.g.getPackageManager().getPackageInfo(packageName, 0).versionCode;
            str = z8.b.a(str, "tvmarket");
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        e(packageName, i2, str, str2, false, aVar);
    }

    public a(Context context, Dns dns, Interceptor interceptor, String str, String str2, e eVar) {
        this.g = context.getApplicationContext();
        i = eVar;
        OkHttpClient.Builder builderProxy = new OkHttpClient.Builder().proxy(Proxy.NO_PROXY);
        if (interceptor != null) {
            builderProxy.addInterceptor(interceptor);
        }
        if (dns != null) {
            builderProxy.dns(dns);
        }
        OkHttpClient okHttpClientBuild = builderProxy.connectTimeout(20L, TimeUnit.SECONDS).connectionPool(r2.a.a()).build();
        this.a = i("http://" + str, okHttpClientBuild);
        this.b = i("http://" + str2, okHttpClientBuild);
    }

    private Observable<UpdateBean> j(u8.b bVar, String str, String str2, String str3, String str4) {
        if (str4.isEmpty()) {
            str4 = "unknown";
        }
        return bVar.a("checkUpdate", str, str2, str3, str4).compose(f.b());
    }
}
