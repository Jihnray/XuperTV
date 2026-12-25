package a1;

import android.os.Looper;
import bc.m0;
import c3.k;
import com.google.gson.Gson;
import ec.m;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Cancellable;
import io.reactivex.schedulers.Schedulers;
import java.nio.ByteBuffer;
import java.util.HashMap;
import kotlin.jvm.internal.l;
import org.json.JSONException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f28b = new b(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final td.f<g> f29c = td.g.a(a.e);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final td.f f30a = td.g.a(c.e);

    static final class a extends l implements ee.a<g> {
        public static final a e = new a();

        a() {
            super(0);
        }

        @Override // ee.a
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final g invoke() {
            return new g();
        }
    }

    static final class c extends l implements ee.a<String> {
        public static final c e = new c();

        c() {
            super(0);
        }

        @Override // ee.a
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final String invoke() {
            return k.a.f();
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.g gVar) {
            this();
        }

        private final g b() {
            return (g) g.f29c.getValue();
        }

        public final g a() {
            return b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(final String str, String str2, String str3, HashMap map, final g gVar, Object obj, final String str4, ObservableEmitter observableEmitter) {
        ByteBuffer byteBuffer;
        Scheduler schedulerIo;
        byte[] bytes;
        kotlin.jvm.internal.k.f(str, "$agreement");
        kotlin.jvm.internal.k.f(str2, "$host");
        kotlin.jvm.internal.k.f(str3, "$uri");
        kotlin.jvm.internal.k.f(map, "$requestHeaderMap");
        kotlin.jvm.internal.k.f(gVar, "this$0");
        kotlin.jvm.internal.k.f(obj, "$requestBody");
        kotlin.jvm.internal.k.f(str4, "$method");
        kotlin.jvm.internal.k.f(observableEmitter, "emitter");
        final String strA = c3.g.a.a();
        String str5 = str + "://" + str2 + str3;
        String strE = c3.c.a.e(map);
        Gson gsonA = v2.d.a();
        try {
            String json = gsonA != null ? gsonA.toJson(obj) : null;
            if (json != null) {
                bytes = json.getBytes(me.d.b);
                kotlin.jvm.internal.k.e(bytes, "this as java.lang.String).getBytes(charset)");
            } else {
                bytes = null;
            }
            kotlin.jvm.internal.k.c(bytes);
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bytes.length);
            byteBufferAllocateDirect.put(bytes);
            byteBufferAllocateDirect.flip();
            kotlin.jvm.internal.k.e(byteBufferAllocateDirect, "directBuffer");
            byteBuffer = byteBufferAllocateDirect;
        } catch (Exception e) {
            e.printStackTrace();
            byteBuffer = null;
        }
        if (byteBuffer == null) {
            observableEmitter.onError(new JSONException("ToDirectByteBuffer exception"));
            return;
        }
        try {
            Looper looperMyLooper = Looper.myLooper();
            schedulerIo = looperMyLooper != null ? AndroidSchedulers.from(looperMyLooper) : Schedulers.io();
        } catch (Exception unused) {
            schedulerIo = Schedulers.io();
        }
        kotlin.jvm.internal.k.e(schedulerIo, "originalScheduler");
        final d dVar = new d(observableEmitter, schedulerIo);
        m.a.a(strA, dVar);
        m0.l.a().w(strA, str4, str5, strE, byteBuffer, k.a.g());
        observableEmitter.setCancellable(new Cancellable() { // from class: a1.f
            public final void cancel() {
                g.f(this.f24a, strA, str, str4, dVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(g gVar, String str, String str2, String str3, d dVar) {
        kotlin.jvm.internal.k.f(gVar, "this$0");
        kotlin.jvm.internal.k.f(str, "$session");
        kotlin.jvm.internal.k.f(str2, "$agreement");
        kotlin.jvm.internal.k.f(str3, "$method");
        kotlin.jvm.internal.k.f(dVar, "$callback");
        dVar.l();
        m0.l.a().u(str);
        m.a.d(str);
    }

    public final <T> Observable<T> d(final Object obj, final String str, final String str2, final String str3, final String str4, final HashMap<String, String> map) {
        kotlin.jvm.internal.k.f(obj, "requestBody");
        kotlin.jvm.internal.k.f(str, "host");
        kotlin.jvm.internal.k.f(str2, "uri");
        kotlin.jvm.internal.k.f(str3, "agreement");
        kotlin.jvm.internal.k.f(str4, "method");
        kotlin.jvm.internal.k.f(map, "requestHeaderMap");
        Observable<T> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: a1.e
            public final void subscribe(ObservableEmitter observableEmitter) {
                g.e(str3, str, str2, map, this, obj, str4, observableEmitter);
            }
        });
        kotlin.jvm.internal.k.e(observableCreate, "create<T> { emitter ->\n …)\n            }\n        }");
        return observableCreate;
    }
}
