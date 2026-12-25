package id;

import android.os.Looper;
import android.text.TextUtils;
import core.request.proxy.bean.ResponseHolder;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Cancellable;
import io.reactivex.schedulers.Schedulers;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class f extends id.a {
    public static final c b = new c(null);
    private static final td.f<f> c = td.g.a(a.e);
    private static final td.f<Map<String, ResponseHolder>> d = td.g.a(b.e);

    static final class a extends kotlin.jvm.internal.l implements ee.a<f> {
        public static final a e = new a();

        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final f invoke() {
            return new f();
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.a<Map<String, ResponseHolder>> {
        public static final b e = new b();

        b() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Map<String, ResponseHolder> invoke() {
            return Collections.synchronizedMap(new LinkedHashMap());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(String str, String str2, String str3, HashMap map, final f fVar, Object obj, String str4, final String str5, boolean z, Class cls, final String str6, String str7, boolean z2, ObservableEmitter observableEmitter) {
        Scheduler schedulerIo;
        kotlin.jvm.internal.k.f(str, "$uri");
        String str8 = str2;
        kotlin.jvm.internal.k.f(str8, "$host");
        kotlin.jvm.internal.k.f(fVar, "this$0");
        kotlin.jvm.internal.k.f(str4, "$decryptType");
        kotlin.jvm.internal.k.f(str5, "$method");
        kotlin.jvm.internal.k.f(cls, "$responseClass");
        kotlin.jvm.internal.k.f(str6, "$agreement");
        kotlin.jvm.internal.k.f(str7, "$serviceName");
        kotlin.jvm.internal.k.f(observableEmitter, "emitter");
        final String strA = c3.g.a.a();
        String str9 = '/' + str;
        if (!TextUtils.isEmpty(str3)) {
            kotlin.jvm.internal.k.c(str3);
            str9 = str3;
            str8 = str9;
        }
        String strF = new fd.b().f(map);
        String strD = new fd.c().d(obj);
        if (kotlin.jvm.internal.k.a(str4, "3des")) {
            try {
                fVar.b(str9, strD, str8, str5);
            } catch (Exception e) {
                observableEmitter.onError(e);
                return;
            }
        }
        ByteBuffer byteBufferC = c3.c.a.c(strD);
        if (byteBufferC == null) {
            observableEmitter.onError(new IllegalArgumentException("ToDirectByteBuffer exception"));
            return;
        }
        try {
            Looper looperMyLooper = Looper.myLooper();
            schedulerIo = looperMyLooper != null ? AndroidSchedulers.from(looperMyLooper) : Schedulers.io();
        } catch (Exception unused) {
            schedulerIo = Schedulers.io();
        }
        Scheduler scheduler = schedulerIo;
        kotlin.jvm.internal.k.e(scheduler, "originalScheduler");
        final gd.e eVar = new gd.e(observableEmitter, z, str4, cls, scheduler);
        ec.m.a.a(strA, eVar);
        if (!av.k.n(strA, str7, str6, str5, str9, str4, eVar, strF, byteBufferC)) {
            ByteBuffer byteBufferM = av.k.m(str9, byteBufferC);
            if (z2) {
                bc.m0.l.a().A(strA, str7, str5, str9, strF, byteBufferM, 60000, c3.k.a.b());
            } else {
                bc.m0.l.a().y(strA, str7, str5, str9, strF, byteBufferM, 60000, c3.k.a.b());
            }
        }
        observableEmitter.setCancellable(new Cancellable() { // from class: id.e
            @Override // io.reactivex.functions.Cancellable
            public final void cancel() {
                f.n(this.a, strA, str6, str5, eVar);
            }
        });
    }

    public static final class c {
        private c() {
        }

        public /* synthetic */ c(kotlin.jvm.internal.g gVar) {
            this();
        }

        private final f b() {
            return (f) f.c.getValue();
        }

        public final f a() {
            return b();
        }
    }

    private final String i(String str, String str2, String str3, hd.a aVar, String str4) throws UnsupportedEncodingException {
        String str5 = '/' + str3;
        if (!me.l.h(str, "GET", true) || aVar == null) {
            return str5;
        }
        String strJ = j(aVar);
        if (!(strJ.length() > 0)) {
            return str5;
        }
        return str5 + '?' + strJ;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(f fVar, String str, String str2, String str3, gd.e eVar) {
        kotlin.jvm.internal.k.f(fVar, "this$0");
        kotlin.jvm.internal.k.f(str, "$session");
        kotlin.jvm.internal.k.f(str2, "$agreement");
        kotlin.jvm.internal.k.f(str3, "$method");
        kotlin.jvm.internal.k.f(eVar, "$callback");
        eVar.n();
        bc.m0.l.a().u(str);
        ec.m.a.d(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(final f fVar, HashMap map, final String str, String str2, String str3, hd.a aVar, final String str4, Class cls, String str5, ObservableEmitter observableEmitter) throws UnsupportedEncodingException {
        Scheduler schedulerIo;
        kotlin.jvm.internal.k.f(fVar, "this$0");
        kotlin.jvm.internal.k.f(map, "$requestHeaderMap");
        kotlin.jvm.internal.k.f(str, "$method");
        kotlin.jvm.internal.k.f(str2, "$host");
        kotlin.jvm.internal.k.f(str3, "$uri");
        kotlin.jvm.internal.k.f(str4, "$agreement");
        kotlin.jvm.internal.k.f(cls, "$responseClass");
        kotlin.jvm.internal.k.f(str5, "$serviceName");
        kotlin.jvm.internal.k.f(observableEmitter, "emitter");
        final String strA = c3.g.a.a();
        String strF = new fd.b().f(map);
        String strI = fVar.i(str, str2, str3, aVar, str4);
        try {
            Looper looperMyLooper = Looper.myLooper();
            schedulerIo = looperMyLooper != null ? AndroidSchedulers.from(looperMyLooper) : Schedulers.io();
        } catch (Exception unused) {
            schedulerIo = Schedulers.io();
        }
        kotlin.jvm.internal.k.e(schedulerIo, "originalScheduler");
        final gd.i iVar = new gd.i(observableEmitter, cls, schedulerIo);
        ec.m.a.a(strA, iVar);
        bc.m0.l.a().y(strA, str5, str, strI, strF, null, 60000, c3.k.a.b());
        observableEmitter.setCancellable(new Cancellable() { // from class: id.d
            @Override // io.reactivex.functions.Cancellable
            public final void cancel() {
                f.r(this.a, strA, str4, str, iVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(f fVar, String str, String str2, String str3, gd.i iVar) {
        kotlin.jvm.internal.k.f(fVar, "this$0");
        kotlin.jvm.internal.k.f(str, "$session");
        kotlin.jvm.internal.k.f(str2, "$agreement");
        kotlin.jvm.internal.k.f(str3, "$method");
        kotlin.jvm.internal.k.f(iVar, "$callback");
        iVar.m();
        bc.m0.l.a().u(str);
        ec.m.a.d(str);
    }

    public final <T> Observable<T> k(final Object obj, final String str, final String str2, final String str3, final boolean z, final Class<T> cls, final String str4, final String str5, final HashMap<String, String> map, final String str6, final String str7, final boolean z2) {
        kotlin.jvm.internal.k.f(str, "host");
        kotlin.jvm.internal.k.f(str2, "uri");
        kotlin.jvm.internal.k.f(str3, "decryptType");
        kotlin.jvm.internal.k.f(cls, "responseClass");
        kotlin.jvm.internal.k.f(str4, "agreement");
        kotlin.jvm.internal.k.f(str5, "method");
        kotlin.jvm.internal.k.f(str7, "serviceName");
        Observable<T> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: id.b
            public final void subscribe(ObservableEmitter observableEmitter) {
                f.m(str2, str, str6, map, this, obj, str3, str5, z, cls, str4, str7, z2, observableEmitter);
            }
        });
        kotlin.jvm.internal.k.e(observableCreate, "create<T> { emitter ->\n …)\n            }\n        }");
        return observableCreate;
    }

    public final <T> Observable<T> o(final hd.a aVar, final String str, final String str2, final Class<T> cls, final String str3, final String str4, final HashMap<String, String> map, final String str5) {
        kotlin.jvm.internal.k.f(str, "host");
        kotlin.jvm.internal.k.f(str2, "uri");
        kotlin.jvm.internal.k.f(cls, "responseClass");
        kotlin.jvm.internal.k.f(str3, "agreement");
        kotlin.jvm.internal.k.f(str4, "method");
        kotlin.jvm.internal.k.f(map, "requestHeaderMap");
        kotlin.jvm.internal.k.f(str5, "serviceName");
        Observable<T> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: id.c
            public final void subscribe(ObservableEmitter observableEmitter) throws UnsupportedEncodingException {
                f.q(this.a, map, str4, str, str2, aVar, str3, cls, str5, observableEmitter);
            }
        });
        kotlin.jvm.internal.k.e(observableCreate, "create<T> { emitter ->\n …)\n            }\n        }");
        return observableCreate;
    }

    private final String j(hd.a aVar) throws UnsupportedEncodingException {
        boolean z;
        Map map = aVar.toMap();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getValue() != null) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            String str = (String) entry2.getKey();
            Object value = entry2.getValue();
            arrayList.add(URLEncoder.encode(str, "UTF-8") + '=' + URLEncoder.encode(String.valueOf(value), "UTF-8"));
        }
        return ud.j.G(arrayList, "&", null, null, 0, null, null, 62, null);
    }
}
