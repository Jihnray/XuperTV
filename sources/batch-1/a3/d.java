package a3;

import android.text.TextUtils;
import c3.k;
import com.dcs.bean.OtherJniException;
import com.dcs.bean.OwnHttpException;
import com.dcs.bean.PBException;
import com.dcs.bean.SSLJniException;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.net.ConnectException;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.l;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d<T> implements zb.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ObservableEmitter<T> f54a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class<T> f55b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Scheduler f56c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final td.f f57d;
    private Disposable e;

    static final class a extends l implements ee.a<String> {
        public static final a e = new a();

        a() {
            super(0);
        }

        @Override // ee.a
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final String invoke() {
            return k.a.f();
        }
    }

    static final class b extends l implements ee.l<T, t> {
        final /* synthetic */ d<T> e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f58f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(d<T> dVar, String str) {
            super(1);
            this.e = dVar;
            this.f58f = str;
        }

        public final void b(T t2) {
            if (((d) this.e).f54a.isDisposed()) {
                return;
            }
            ((d) this.e).f54a.onNext(t2);
            ((d) this.e).f54a.onComplete();
        }

        @Override // ee.l
        public /* bridge */ /* synthetic */ t invoke(Object obj) {
            b(obj);
            return t.a;
        }
    }

    static final class c extends l implements ee.l<Throwable, t> {
        final /* synthetic */ d<T> e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f59f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(d<T> dVar, String str) {
            super(1);
            this.e = dVar;
            this.f59f = str;
        }

        @Override // ee.l
        public /* bridge */ /* synthetic */ t invoke(Throwable th) {
            invoke2(th);
            return t.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable th) {
            th.printStackTrace();
            if (((d) this.e).f54a.isDisposed()) {
                return;
            }
            ((d) this.e).f54a.onError(th);
        }
    }

    @Override // zb.a
    public void a(String str, Object obj, String str2) {
        kotlin.jvm.internal.k.f(str, "event");
        kotlin.jvm.internal.k.f(obj, "data");
        kotlin.jvm.internal.k.f(str2, "app_ctx");
    }

    @Override // zb.a
    public void b(String str, int i, int i2, String str2, ByteBuffer byteBuffer, String str3) {
        kotlin.jvm.internal.k.f(str, "session");
        kotlin.jvm.internal.k.f(str2, "headers");
        kotlin.jvm.internal.k.f(str3, "data");
    }

    public d(ObservableEmitter<T> observableEmitter, Class<T> cls, Scheduler scheduler) {
        kotlin.jvm.internal.k.f(observableEmitter, "emitterParame");
        kotlin.jvm.internal.k.f(cls, "responseClass");
        kotlin.jvm.internal.k.f(scheduler, "originalScheduler");
        this.f54a = observableEmitter;
        this.f55b = cls;
        this.f56c = scheduler;
        this.f57d = td.g.a(a.e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(d dVar, String str, ByteBuffer byteBuffer, String str2, ObservableEmitter observableEmitter) {
        kotlin.jvm.internal.k.f(dVar, "this$0");
        kotlin.jvm.internal.k.f(str, "$headers");
        kotlin.jvm.internal.k.f(str2, "$session");
        kotlin.jvm.internal.k.f(observableEmitter, "emitter");
        try {
            dVar.m(str);
            String strB = c3.c.a.b(byteBuffer);
            if (strB == null || strB.length() == 0) {
                if (observableEmitter.isDisposed()) {
                    return;
                }
                observableEmitter.onError(new IllegalArgumentException("FromDirectByteBuffer exception"));
                return;
            }
            String strN = dVar.n(strB);
            if (TextUtils.isEmpty(strN)) {
                if (observableEmitter.isDisposed()) {
                    return;
                }
                observableEmitter.onError(new IllegalArgumentException("transformJson exception"));
            } else {
                Object objFromJson = cc.c.a().fromJson(strN, dVar.f55b);
                if (observableEmitter.isDisposed()) {
                    return;
                }
                observableEmitter.onNext(objFromJson);
                observableEmitter.onComplete();
            }
        } catch (Exception e) {
            if (!observableEmitter.isDisposed()) {
                observableEmitter.onError(e);
            }
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void m(String str) {
        try {
            w2.a aVar = w2.a.a;
            if (aVar.k() == null) {
                aVar.H(k(str, "timestamp"));
            }
        } catch (Exception unused) {
        }
    }

    private final String n(String str) {
        Gson gson = new Gson();
        JsonObject jsonObject = (JsonObject) gson.fromJson(str, JsonObject.class);
        String string = jsonObject.getAsJsonObject("log").toString();
        kotlin.jvm.internal.k.e(string, "logObject.toString()");
        jsonObject.remove("log");
        jsonObject.addProperty("log", string);
        String json = gson.toJson(jsonObject);
        kotlin.jvm.internal.k.e(json, "gson.toJson(jsonObject)");
        return json;
    }

    @Override // zb.a
    public void c(final String str, int i, int i2, final String str2, final ByteBuffer byteBuffer, String str3) {
        kotlin.jvm.internal.k.f(str, "session");
        kotlin.jvm.internal.k.f(str2, "headers");
        kotlin.jvm.internal.k.f(str3, "data");
        if (this.f54a.isDisposed()) {
            return;
        }
        if (i == 0 && i2 == 200) {
            if (byteBuffer == null) {
                this.f54a.onError(new IllegalArgumentException("body is null"));
                return;
            }
            Disposable disposable = this.e;
            if (disposable != null) {
                disposable.dispose();
            }
            Observable observableObserveOn = Observable.create(new ObservableOnSubscribe() { // from class: a3.a
                public final void subscribe(ObservableEmitter observableEmitter) {
                    d.h(this.f48a, str2, byteBuffer, str, observableEmitter);
                }
            }).subscribeOn(Schedulers.io()).observeOn(this.f56c);
            final b bVar = new b(this, str);
            Consumer consumer = new Consumer() { // from class: a3.b
                public final void accept(Object obj) {
                    d.i(bVar, obj);
                }
            };
            final c cVar = new c(this, str);
            this.e = observableObserveOn.subscribe(consumer, new Consumer() { // from class: a3.c
                public final void accept(Object obj) {
                    d.j(cVar, obj);
                }
            });
            return;
        }
        gc.b bVar2 = gc.b.a;
        if (bVar2.j(i)) {
            this.f54a.onError(new PBException(i, "PB"));
            return;
        }
        if (bVar2.k(i)) {
            this.f54a.onError(new ConnectException());
            return;
        }
        if (bVar2.l(i)) {
            this.f54a.onError(new SSLJniException(i, "SLL"));
        } else if (i != 0) {
            this.f54a.onError(new OtherJniException(i, "exception"));
        } else {
            m(str2);
            this.f54a.onError(new OwnHttpException(i2, "exception"));
        }
    }

    public final void l() {
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
        this.e = null;
    }

    private final String k(String str, String str2) {
        boolean z2;
        int i;
        int length = str2.length();
        int length2 = str.length();
        int i2 = 0;
        while (i2 < length2) {
            while (i2 < length2 && me.a.c(str.charAt(i2))) {
                i2++;
            }
            if (i2 < length2) {
                int i3 = 0;
                while (true) {
                    if (i3 < length) {
                        int i4 = i2 + i3;
                        if (i4 < length2 && Character.toLowerCase(str.charAt(i4)) == Character.toLowerCase(str2.charAt(i3))) {
                            i3++;
                        } else {
                            z2 = false;
                            break;
                        }
                    } else {
                        z2 = true;
                        break;
                    }
                }
                if (z2 && (i = i2 + length) < length2 && str.charAt(i) == ':') {
                    int i5 = i + 1;
                    while (i5 < length2 && me.a.c(str.charAt(i5))) {
                        i5++;
                    }
                    int i6 = i5;
                    while (i6 < length2 && str.charAt(i6) != '\n' && str.charAt(i6) != '\r') {
                        i6++;
                    }
                    String strSubstring = str.substring(i5, i6);
                    kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    return strSubstring;
                }
                while (i2 < length2 && str.charAt(i2) != '\n' && str.charAt(i2) != '\r') {
                    i2++;
                }
                while (i2 < length2 && (str.charAt(i2) == '\n' || str.charAt(i2) == '\r')) {
                    i2++;
                }
            } else {
                return "";
            }
        }
        return "";
    }
}
