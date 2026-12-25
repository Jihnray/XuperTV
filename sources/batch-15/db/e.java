package db;

import android.os.SystemClock;
import com.request.bean.SubtitleDownloadErrorEvent;
import core.request.bean.SubTitleFileList;
import core.request.converterFactory.bean.ResultException;
import eb.e0;
import io.appmetrica.analytics.coreutils.internal.io.Base64Utils;
import io.reactivex.Notification;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.u;
import okhttp3.OkHttpClient;
import okhttp3.ResponseBody;
import retrofit2.Response;
import retrofit2.Retrofit;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class e {
    public static final b e = new b(null);
    private static final td.f<e> f = td.g.a(a.e);
    private final String a = "DownloadService";
    private final List<String> b = new ArrayList();
    private final long c = 15L;
    private final td.f d = td.g.a(new c());

    static final class a extends kotlin.jvm.internal.l implements ee.a<e> {
        public static final a e = new a();

        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final e invoke() {
            return new e();
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.a<xa.a> {
        c() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final xa.a invoke() {
            return (xa.a) e.this.q().b(xa.a.class);
        }
    }

    static final class d extends kotlin.jvm.internal.l implements ee.l<Notification<Boolean>, t> {
        final /* synthetic */ String f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str) {
            super(1);
            this.f = str;
        }

        public final void b(Notification<Boolean> notification) {
            e.this.b.remove(this.f);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Notification) obj);
            return t.a;
        }
    }

    /* JADX INFO: renamed from: db.e$e, reason: collision with other inner class name */
    static final class C0000e extends kotlin.jvm.internal.l implements ee.l<Boolean, t> {
        final /* synthetic */ SubTitleFileList e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0000e(SubTitleFileList subTitleFileList) {
            super(1);
            this.e = subTitleFileList;
        }

        public final void b(Boolean bool) {
            this.e.setDownloadFinished(true);
            this.e.setDownloadError(!bool.booleanValue());
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Boolean) obj);
            return t.a;
        }
    }

    static final class f extends kotlin.jvm.internal.l implements ee.l<Throwable, t> {
        final /* synthetic */ SubTitleFileList e;
        final /* synthetic */ e f;
        final /* synthetic */ u g;
        final /* synthetic */ long h;
        final /* synthetic */ String i;
        final /* synthetic */ String j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(SubTitleFileList subTitleFileList, e eVar, u uVar, long j, String str, String str2) {
            super(1);
            this.e = subTitleFileList;
            this.f = eVar;
            this.g = uVar;
            this.h = j;
            this.i = str;
            this.j = str2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return t.a;
        }

        public final void invoke(Throwable th) {
            this.e.setDownloadFinished(true);
            this.e.setDownloadError(true);
            if (!(th instanceof ResultException)) {
                String message = th.getMessage();
                if (!(message != null && me.l.t(message, "Canceled", false, 2, null))) {
                    if (th instanceof TimeoutException) {
                        this.g.a = 50010;
                    } else if (th instanceof SocketTimeoutException) {
                        this.g.a = 50012;
                    } else if (th instanceof UnknownHostException) {
                        this.g.a = 50014;
                    } else {
                        this.g.a = 50015;
                    }
                    z0.c cVar = z0.c.a;
                    long j = this.h;
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    String str = this.i;
                    z0.c.e(cVar, j, jElapsedRealtime, str, str, this.g.a, e0.a.n(), null, true, null, 0, 832, null);
                }
            }
            re.c cVarD = re.c.d();
            String str2 = this.j;
            String message2 = th.getMessage();
            if (message2 == null) {
                message2 = "";
            }
            cVarD.m(new SubtitleDownloadErrorEvent(str2, message2));
        }
    }

    static final class g extends kotlin.jvm.internal.l implements ee.l<Response<ResponseBody>, Boolean> {
        final /* synthetic */ File f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(File file) {
            super(1);
            this.f = file;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Boolean invoke(Response<ResponseBody> response) throws Throwable {
            boolean zR;
            kotlin.jvm.internal.k.f(response, "it");
            ResponseBody responseBody = (ResponseBody) response.a();
            if (!response.d() || responseBody == null) {
                zR = false;
            } else {
                e eVar = e.this;
                InputStream inputStreamByteStream = responseBody.byteStream();
                kotlin.jvm.internal.k.e(inputStreamByteStream, "body.byteStream()");
                zR = eVar.r(inputStreamByteStream, this.f);
            }
            if (zR) {
                return Boolean.valueOf(zR);
            }
            throw new IllegalArgumentException("文件下载失败");
        }
    }

    public static final class h implements Function<Throwable, ObservableSource<Boolean>> {
        final /* synthetic */ int a;
        final /* synthetic */ e b;
        final /* synthetic */ String c;
        final /* synthetic */ u d;
        final /* synthetic */ long e;
        final /* synthetic */ String f;
        final /* synthetic */ File g;

        h(int i, e eVar, String str, u uVar, long j, String str2, File file) {
            this.a = i;
            this.b = eVar;
            this.c = str;
            this.d = uVar;
            this.e = j;
            this.f = str2;
            this.g = file;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public ObservableSource<Boolean> apply(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            if (this.a == 0) {
                Observable observableJust = Observable.just(Boolean.FALSE);
                kotlin.jvm.internal.k.e(observableJust, "just(false)");
                return observableJust;
            }
            if (!(th instanceof ResultException)) {
                String message = th.getMessage();
                boolean z = false;
                if (message != null && me.l.t(message, "Canceled", false, 2, null)) {
                    z = true;
                }
                if (!z) {
                    if (th instanceof TimeoutException) {
                        this.d.a = 50010;
                    } else if (th instanceof SocketTimeoutException) {
                        this.d.a = 50012;
                    } else if (th instanceof UnknownHostException) {
                        this.d.a = 50014;
                    } else {
                        this.d.a = 50015;
                    }
                    z0.c cVar = z0.c.a;
                    long j = this.e;
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    String str = this.c;
                    z0.c.e(cVar, j, jElapsedRealtime, str, str, this.d.a, e0.a.n(), null, true, null, 0, 832, null);
                }
            }
            re.c cVarD = re.c.d();
            String str2 = this.f;
            StringBuilder sb = new StringBuilder();
            sb.append(this.a);
            sb.append('+');
            String message2 = th.getMessage();
            if (message2 == null) {
                message2 = "";
            }
            sb.append(message2);
            cVarD.m(new SubtitleDownloadErrorEvent(str2, sb.toString()));
            return this.b.n(this.f, this.c, this.g, this.a - 1);
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.g gVar) {
            this();
        }

        private final e b() {
            return (e) e.f.getValue();
        }

        public final e a() {
            return b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean o(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return (Boolean) lVar.invoke(obj);
    }

    private final xa.a p() {
        return (xa.a) this.d.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Retrofit q() {
        OkHttpClient.Builder builderDns = new OkHttpClient.Builder().retryOnConnectionFailure(true).connectTimeout(this.c, TimeUnit.SECONDS).connectionPool(r2.a.a()).addInterceptor(new eb.e()).dns(jd.c.a.c());
        X509TrustManager x509TrustManagerA = kd.a.a();
        if (x509TrustManagerA != null) {
            builderDns.sslSocketFactory(new kd.h(x509TrustManagerA), x509TrustManagerA);
        }
        OkHttpClient okHttpClientBuild = builderDns.build();
        kotlin.jvm.internal.k.e(okHttpClientBuild, "builder.build()");
        Retrofit retrofitE = new Retrofit.Builder().c("http://www.baidu.com").g(okHttpClientBuild).a(df.h.d()).e();
        kotlin.jvm.internal.k.e(retrofitE, "Builder()\n              …\n                .build()");
        return retrofitE;
    }

    public final Observable<Boolean> j(String str, SubTitleFileList subTitleFileList, String str2, int i) {
        String strA;
        kotlin.jvm.internal.k.f(str, "contentId");
        kotlin.jvm.internal.k.f(subTitleFileList, "subTitleFileList");
        kotlin.jvm.internal.k.f(str2, "filepath");
        String url = subTitleFileList.getUrl();
        if (url == null || (strA = c3.e.a(url, "key_subtitle")) == null) {
            strA = "";
        }
        String str3 = strA;
        if (!(str3.length() == 0)) {
            if (!(str2.length() == 0)) {
                File file = new File(str2);
                if (file.exists()) {
                    file.delete();
                }
                if (!file.getParentFile().exists() && !file.getParentFile().mkdirs()) {
                    subTitleFileList.setDownloadFinished(true);
                    subTitleFileList.setDownloadError(true);
                    Observable<Boolean> observableEmpty = Observable.empty();
                    kotlin.jvm.internal.k.e(observableEmpty, "empty()");
                    return observableEmpty;
                }
                synchronized (e.class) {
                    if (this.b.contains(str3)) {
                        Observable<Boolean> observableEmpty2 = Observable.empty();
                        kotlin.jvm.internal.k.e(observableEmpty2, "empty()");
                        return observableEmpty2;
                    }
                    this.b.add(str3);
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    u uVar = new u();
                    uVar.a = -1;
                    Observable<Boolean> observableN = n(str, str3, file, i);
                    final d dVar = new d(str3);
                    Observable observableDoOnEach = observableN.doOnEach(new Consumer() { // from class: db.a
                        public final void accept(Object obj) {
                            e.k(dVar, obj);
                        }
                    });
                    final C0000e c0000e = new C0000e(subTitleFileList);
                    Observable observableDoOnNext = observableDoOnEach.doOnNext(new Consumer() { // from class: db.b
                        public final void accept(Object obj) {
                            e.l(c0000e, obj);
                        }
                    });
                    final f fVar = new f(subTitleFileList, this, uVar, jElapsedRealtime, str3, str);
                    Observable<Boolean> observableCompose = observableDoOnNext.doOnError(new Consumer() { // from class: db.c
                        public final void accept(Object obj) {
                            e.m(fVar, obj);
                        }
                    }).compose(v2.f.b());
                    kotlin.jvm.internal.k.e(observableCompose, "fun downloadFile(content…erHelper.io2main())\n    }");
                    return observableCompose;
                }
            }
        }
        Observable<Boolean> observableEmpty3 = Observable.empty();
        kotlin.jvm.internal.k.e(observableEmpty3, "empty()");
        return observableEmpty3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Observable<Boolean> n(String str, String str2, File file, int i) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        u uVar = new u();
        uVar.a = -1;
        Observable observableA = p().a(str2);
        final g gVar = new g(file);
        Observable<Boolean> observableOnErrorResumeNext = observableA.map(new Function() { // from class: db.d
            public final Object apply(Object obj) {
                return e.o(gVar, obj);
            }
        }).onErrorResumeNext(new h(i, this, str2, uVar, jElapsedRealtime, str, file));
        kotlin.jvm.internal.k.e(observableOnErrorResumeNext, "private fun downloadFile…\n                })\n    }");
        return observableOnErrorResumeNext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class tmw3g7.w888ba$agw53h
    	at tmw3g7.w888ba.v3uzmn(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:17)
    	at k46qp3.vk34n7.mye8t4(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:3)
    	at jp2pm4.mye8t4.ur5k65(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:14)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.xp45qt(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:102)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.k9tktj(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:74)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.sy8xg2(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:21)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.agw53h(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:1)
    	at bnppd2.aq9rv5.apply(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:44)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.aq9rv5(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:32)
     */
    public final boolean r(InputStream inputStream, File file) throws Throwable {
        Exception e2;
        Throwable th;
        if (file.exists()) {
            file.delete();
        }
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                try {
                    byte[] bArr = new byte[Base64Utils.IO_BUFFER_SIZE];
                    while (true) {
                        int i = inputStream.read(bArr);
                        if (i != -1) {
                            fileOutputStream2.write(bArr, 0, i);
                        } else {
                            fileOutputStream2.flush();
                            eb.g.a.a(inputStream, fileOutputStream2);
                            return true;
                        }
                    }
                } catch (Exception e3) {
                    e2 = e3;
                    fileOutputStream = fileOutputStream2;
                    e2.printStackTrace();
                    eb.g.a.a(inputStream, fileOutputStream);
                    return false;
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = fileOutputStream2;
                    eb.g.a.a(inputStream, fileOutputStream);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e4) {
            e2 = e4;
        }
    }
}
