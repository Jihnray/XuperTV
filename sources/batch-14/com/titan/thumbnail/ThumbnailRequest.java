package com.titan.thumbnail;

import android.util.Log;
import cc.d;
import cc.g;
import df.h;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import okhttp3.ConnectionPool;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ThumbnailRequest {
    public static final ThumbnailRequest INSTANCE;
    private static final String TAG;
    private static long TIME_OUT;
    private static final String baseUrl;
    private static Disposable mDisposable;
    private static ThumbnailCallback mthumbnailCallback;
    private static final ConnectionPool sConnectionPool;

    /* JADX INFO: renamed from: com.titan.thumbnail.ThumbnailRequest$getThumbnail$1, reason: invalid class name */
    static final class AnonymousClass1 extends l implements ee.l<String, t> {
        final /* synthetic */ String $snapInfoUrl;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str) {
            super(1);
            this.$snapInfoUrl = str;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return t.a;
        }

        public final void invoke(String str) {
            ThumbnailRequest.INSTANCE.request(this.$snapInfoUrl);
        }
    }

    /* JADX INFO: renamed from: com.titan.thumbnail.ThumbnailRequest$getThumbnail$2, reason: invalid class name */
    static final class AnonymousClass2 extends l implements ee.l<Throwable, t> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        AnonymousClass2() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return t.a;
        }

        public final void invoke(Throwable th) {
            th.printStackTrace();
        }
    }

    private ThumbnailRequest() {
    }

    static {
        ThumbnailRequest thumbnailRequest = new ThumbnailRequest();
        INSTANCE = thumbnailRequest;
        TAG = thumbnailRequest.getClass().getSimpleName();
        baseUrl = "http://www.baidu.com";
        TIME_OUT = 15L;
        sConnectionPool = new ConnectionPool(5, 2L, TimeUnit.MINUTES);
    }

    private final Retrofit getRetrofit(String str) {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        long j = TIME_OUT;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient okHttpClientBuild = builder.connectTimeout(j, timeUnit).readTimeout(TIME_OUT, timeUnit).writeTimeout(TIME_OUT, timeUnit).connectionPool(sConnectionPool).build();
        k.e(okHttpClientBuild, "builder.build()");
        Retrofit retrofitE = new Retrofit.Builder().c(baseUrl).g(okHttpClientBuild).a(h.d()).b(ef.a.f()).e();
        k.e(retrofitE, "Builder()\n            .b…e())\n            .build()");
        return retrofitE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getThumbnail$lambda$0(ee.l lVar, Object obj) {
        k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getThumbnail$lambda$1(ee.l lVar, Object obj) {
        k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public final void cancel() {
        Disposable disposable = mDisposable;
        boolean z = false;
        if (disposable != null && !disposable.isDisposed()) {
            z = true;
        }
        if (z) {
            Disposable disposable2 = mDisposable;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            Log.d(TAG, "cancel");
        }
        mDisposable = null;
    }

    public final void getThumbnail(String str) {
        k.f(str, "snapInfoUrl");
        Observable observableCompose = Observable.just("ioSchedulers").compose(d.b());
        final AnonymousClass1 anonymousClass1 = new AnonymousClass1(str);
        Consumer consumer = new Consumer() { // from class: com.titan.thumbnail.b
            public final void accept(Object obj) {
                ThumbnailRequest.getThumbnail$lambda$0(anonymousClass1, obj);
            }
        };
        final AnonymousClass2 anonymousClass2 = AnonymousClass2.INSTANCE;
        observableCompose.subscribe(consumer, new Consumer() { // from class: com.titan.thumbnail.c
            public final void accept(Object obj) {
                ThumbnailRequest.getThumbnail$lambda$1(anonymousClass2, obj);
            }
        });
    }

    public final void setThumbnailCallback(ThumbnailCallback thumbnailCallback) {
        mthumbnailCallback = thumbnailCallback;
    }

    private final Observable<ThumbnailResult> getThumbnailResult(String str) {
        Observable<ThumbnailResult> observableCompose = ((ThumbnailApi) getRetrofit(str).b(ThumbnailApi.class)).getThumbnail(str).compose(d.a());
        k.e(observableCompose, "getRetrofit(snapInfoUrl)…chedulerHelper.io2main())");
        return observableCompose;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void request(String str) {
        boolean z = false;
        if (g.a(str)) {
            ThumbnailCallback thumbnailCallback = mthumbnailCallback;
            if (thumbnailCallback != null) {
                thumbnailCallback.onGetThumbnail(false);
                return;
            }
            return;
        }
        Disposable disposable = mDisposable;
        if (disposable != null && !disposable.isDisposed()) {
            z = true;
        }
        if (z) {
            Disposable disposable2 = mDisposable;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            mDisposable = null;
        }
        getThumbnailResult(str).subscribe(new Observer<ThumbnailResult>() { // from class: com.titan.thumbnail.ThumbnailRequest.request.1
            public void onComplete() {
            }

            public void onError(Throwable th) {
                k.f(th, "e");
                ThumbnailCallback thumbnailCallback2 = ThumbnailRequest.mthumbnailCallback;
                if (thumbnailCallback2 != null) {
                    thumbnailCallback2.onGetThumbnail(false);
                }
            }

            public void onNext(ThumbnailResult thumbnailResult) {
                k.f(thumbnailResult, "t");
                if (g.b(thumbnailResult.getSource_url()) && thumbnailResult.getCombines() != null) {
                    List<CombineData> combines = thumbnailResult.getCombines();
                    k.c(combines);
                    if (!combines.isEmpty()) {
                        ThumbnailUtil.INSTANCE.setData(thumbnailResult);
                        ThumbnailCallback thumbnailCallback2 = ThumbnailRequest.mthumbnailCallback;
                        if (thumbnailCallback2 != null) {
                            thumbnailCallback2.onGetThumbnail(true);
                            return;
                        }
                        return;
                    }
                }
                ThumbnailCallback thumbnailCallback3 = ThumbnailRequest.mthumbnailCallback;
                if (thumbnailCallback3 != null) {
                    thumbnailCallback3.onGetThumbnail(false);
                }
            }

            public void onSubscribe(Disposable disposable3) {
                k.f(disposable3, "d");
                ThumbnailRequest.mDisposable = disposable3;
            }
        });
    }
}
