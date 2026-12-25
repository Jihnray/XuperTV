package ca;

import android.os.SystemClock;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.io.IOException;
import java.math.BigDecimal;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class i0 {
    public static final a t = new a(null);
    private static final ArrayList<String> u = ud.j.c(new String[]{"www.google.com", "www.baidu.com"});
    private float g;
    private float h;
    private boolean j;
    private Disposable q;
    private a1 r;
    private int s;
    private final String a = i0.class.getSimpleName();
    private final String b = "http_code";
    private final String c = "msg";
    private final String d = "total_ms";
    private final String e = "host";
    private final String f = "ping";
    private boolean i = true;
    private String k = "";
    private String l = "";
    private String m = "";
    private String n = "";
    private String o = "";
    private String p = "";

    static final class b extends kotlin.jvm.internal.l implements ee.l<String, ObservableSource<? extends Boolean>> {
        final /* synthetic */ int e;
        final /* synthetic */ i0 f;
        final /* synthetic */ int g;
        final /* synthetic */ boolean h;
        final /* synthetic */ int i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(int i, i0 i0Var, int i2, boolean z, int i3) {
            super(1);
            this.e = i;
            this.f = i0Var;
            this.g = i2;
            this.h = z;
            this.i = i3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void e(int i, i0 i0Var, String str, int i2, boolean z, int i3, ObservableEmitter observableEmitter) {
            kotlin.jvm.internal.k.f(i0Var, "this$0");
            kotlin.jvm.internal.k.f(str, "$url");
            kotlin.jvm.internal.k.f(observableEmitter, "it");
            try {
                ArrayList arrayList = new ArrayList();
                for (int i4 = 0; i4 < i; i4++) {
                    arrayList.add(i0Var.n(str, 80, i2));
                }
                observableEmitter.onNext(Boolean.valueOf(arrayList.isEmpty() ^ true ? i0Var.t(str, arrayList, i, z) : false));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
        public final ObservableSource<? extends Boolean> invoke(final String str) {
            kotlin.jvm.internal.k.f(str, "url");
            final int i = this.e;
            final i0 i0Var = this.f;
            final int i2 = this.g;
            final boolean z = this.h;
            final int i3 = this.i;
            return Observable.create(new ObservableOnSubscribe() { // from class: ca.j0
                public final void subscribe(ObservableEmitter observableEmitter) {
                    i0.b.e(i, i0Var, str, i2, z, i3, observableEmitter);
                }
            }).subscribeOn(Schedulers.io());
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.l<Boolean, td.t> {
        final /* synthetic */ float f;
        final /* synthetic */ kotlin.jvm.internal.s g;
        final /* synthetic */ boolean h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(float f, kotlin.jvm.internal.s sVar, boolean z) {
            super(1);
            this.f = f;
            this.g = sVar;
            this.h = z;
        }

        public final void b(Boolean bool) {
            kotlin.jvm.internal.k.e(bool, "it");
            if (bool.booleanValue()) {
                i0.this.g += 1.0f;
            } else {
                i0.this.h += 1.0f;
            }
            if (i0.this.i) {
                if (this.g.a) {
                    return;
                }
                if (i0.this.g > 0.0f) {
                    a1 a1Var = i0.this.r;
                    if (a1Var != null) {
                        a1Var.a(true, this.h, i0.this.s / ((int) i0.this.g));
                    }
                    this.g.a = true;
                    return;
                }
                if (i0.this.h == this.f) {
                    a1 a1Var2 = i0.this.r;
                    if (a1Var2 != null) {
                        a1.a.a(a1Var2, false, this.h, 0, 4, null);
                    }
                    this.g.a = true;
                    return;
                }
                return;
            }
            if (this.g.a) {
                return;
            }
            float f = 2;
            if (i0.this.g >= this.f / f) {
                a1 a1Var3 = i0.this.r;
                if (a1Var3 != null) {
                    a1Var3.a(true, this.h, i0.this.s / ((int) i0.this.g));
                }
                this.g.a = true;
                return;
            }
            if (i0.this.h > this.f / f) {
                a1 a1Var4 = i0.this.r;
                if (a1Var4 != null) {
                    a1.a.a(a1Var4, false, this.h, 0, 4, null);
                }
                this.g.a = true;
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Boolean) obj);
            return td.t.a;
        }
    }

    static final class d extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final d e = new d();

        d() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return td.t.a;
        }

        public final void invoke(Throwable th) {
            th.printStackTrace();
        }
    }

    private final void s(boolean z) {
        this.g = 0.0f;
        this.h = 0.0f;
        this.i = z;
    }

    public final void o(ArrayList<String> arrayList, String str, boolean z, boolean z2, String str2, String str3, String str4, String str5, String str6, String str7, int i, int i2) {
        kotlin.jvm.internal.k.f(str2, "mediaCode");
        kotlin.jvm.internal.k.f(str3, "title");
        kotlin.jvm.internal.k.f(str4, "bussType");
        kotlin.jvm.internal.k.f(str5, "cdnType");
        kotlin.jvm.internal.k.f(str6, "transId");
        kotlin.jvm.internal.k.f(str7, "eCode");
        s(z);
        this.j = z2;
        this.k = str2;
        this.l = str3;
        this.m = str4;
        this.n = str5;
        this.o = str6;
        this.p = str7;
        if (!z && z2) {
            a1 a1Var = this.r;
            if (a1Var != null) {
                a1.a.a(a1Var, false, z2, 0, 4, null);
                return;
            }
            return;
        }
        if (wa.b.g(arrayList)) {
            kotlin.jvm.internal.k.c(arrayList);
            v(arrayList, i, i2, 0, z2);
        } else if (str != null) {
            ArrayList<String> arrayListR = r(str);
            if (!arrayListR.isEmpty()) {
                v(arrayListR, i, i2, 0, z2);
            } else {
                v(u, i, i2, 0, z2);
            }
        }
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final ArrayList<String> a() {
            return i0.u;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final f1 n(String str, int i, int i2) throws IOException {
        IOException e;
        Socket socket = new Socket();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String str2 = "";
        try {
            try {
                InetAddress byName = InetAddress.getByName(str);
                kotlin.jvm.internal.k.e(byName, "getByName(url)");
                socket.connect(new InetSocketAddress(byName, i), i2 * 1000);
                String hostAddress = socket.getInetAddress().getHostAddress();
                kotlin.jvm.internal.k.e(hostAddress, "socket.inetAddress.hostAddress");
                try {
                    socket.close();
                    return new f1("200", "success", Double.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), hostAddress);
                } catch (IOException e2) {
                    e = e2;
                    str2 = hostAddress;
                    return new f1("-1", String.valueOf(e.getMessage()), Double.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), str2);
                }
            } catch (IOException e3) {
                e = e3;
            }
        } finally {
            socket.close();
        }
    }

    private final ArrayList<String> r(String str) {
        ArrayList<String> arrayList = new ArrayList<>();
        if (me.l.t(str, this.f, false, 2, null)) {
            String strSubstring = str.substring(me.l.C(str, this.f, 0, false, 6, null) + 5);
            kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String).substring(startIndex)");
            arrayList.addAll(me.l.T(strSubstring, new String[]{","}, false, 0, 6, null));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:13:0x0054 */
    /* JADX WARN: Code duplicated, block: B:14:0x0056 */
    /* JADX WARN: Code duplicated, block: B:18:0x0072 */
    /* JADX WARN: Code duplicated, block: B:19:0x0074 */
    /* JADX WARN: Code duplicated, block: B:63:0x007c */
    public final boolean t(String str, ArrayList<f1> arrayList, int i, boolean z) {
        double dDoubleValue;
        Double d2 = null;
        Double d3 = null;
        String str2 = "";
        double dDoubleValue2 = 0.0d;
        int i2 = 0;
        for (f1 f1Var : arrayList) {
            if (!kotlin.jvm.internal.k.a(f1Var.b(), "-1")) {
                i2++;
                if (f1Var.d() != null) {
                    Double d4 = f1Var.d();
                    kotlin.jvm.internal.k.c(d4);
                    dDoubleValue2 += d4.doubleValue();
                    if (d2 != null) {
                        Double d5 = f1Var.d();
                        kotlin.jvm.internal.k.c(d5);
                        if (d5.doubleValue() < d2.doubleValue()) {
                            d2 = f1Var.d();
                            kotlin.jvm.internal.k.c(d2);
                        } else if (d2 == null) {
                            d2 = f1Var.d();
                            kotlin.jvm.internal.k.c(d2);
                        }
                    } else if (d2 == null) {
                        d2 = f1Var.d();
                        kotlin.jvm.internal.k.c(d2);
                    }
                    if (d3 != null) {
                        Double d6 = f1Var.d();
                        kotlin.jvm.internal.k.c(d6);
                        if (d6.doubleValue() > d3.doubleValue()) {
                            Double d7 = f1Var.d();
                            kotlin.jvm.internal.k.c(d7);
                            d3 = d7;
                        } else if (d3 == null) {
                            Double d8 = f1Var.d();
                            kotlin.jvm.internal.k.c(d8);
                            d3 = d8;
                        }
                    } else if (d3 == null) {
                        Double d9 = f1Var.d();
                        kotlin.jvm.internal.k.c(d9);
                        d3 = d9;
                    }
                }
            }
            str2 = str2 + f1Var.c() + ';';
        }
        if (dDoubleValue2 == 0.0d) {
            dDoubleValue = 0.0d;
        } else {
            double d10 = i2;
            Double.isNaN(d10);
            dDoubleValue = dDoubleValue2 / d10;
            try {
                dDoubleValue = new BigDecimal(dDoubleValue).setScale(2, 4).doubleValue();
            } catch (Exception unused) {
            }
        }
        double d11 = i2;
        double size = arrayList.size();
        Double.isNaN(d11);
        Double.isNaN(size);
        c1 c1Var = new c1(d11 / size, d2, d3, Double.valueOf(dDoubleValue), str2, arrayList.get(0).a());
        String str3 = this.i ? "portal" : "cdn";
        String str4 = z ? "server" : "net";
        double dF = c1Var.f();
        i iVar = i.a;
        Double dC = c1Var.c();
        double dDoubleValue3 = dC != null ? dC.doubleValue() : 0.0d;
        Double dB = c1Var.b();
        double dDoubleValue4 = dB != null ? dB.doubleValue() : 0.0d;
        Double dA = c1Var.a();
        iVar.a(dDoubleValue3, dDoubleValue4, dA != null ? dA.doubleValue() : 0.0d, dF, str3, str4, this.p, this.k, this.l, c1Var.e(), c1Var.d(), str, this.m, this.n, this.o);
        if (i2 < i / 2) {
            return false;
        }
        this.s += (int) dDoubleValue;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ObservableSource w(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return (ObservableSource) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public final void q() {
        Disposable disposable;
        Disposable disposable2 = this.q;
        boolean z = false;
        if (disposable2 != null && !disposable2.isDisposed()) {
            z = true;
        }
        if (!z || (disposable = this.q) == null) {
            return;
        }
        disposable.dispose();
    }

    public final void u(a1 a1Var) {
        this.r = a1Var;
    }

    private final void v(ArrayList<String> arrayList, int i, int i2, int i3, boolean z) {
        float size = arrayList.size() + 0.0f;
        kotlin.jvm.internal.s sVar = new kotlin.jvm.internal.s();
        Observable observableFromIterable = Observable.fromIterable(arrayList);
        final b bVar = new b(i, this, i2, z, i3);
        Observable observableObserveOn = observableFromIterable.flatMap(new Function() { // from class: ca.f0
            public final Object apply(Object obj) {
                return i0.w(bVar, obj);
            }
        }).observeOn(AndroidSchedulers.mainThread());
        final c cVar = new c(size, sVar, z);
        Consumer consumer = new Consumer() { // from class: ca.g0
            public final void accept(Object obj) {
                i0.x(cVar, obj);
            }
        };
        final d dVar = d.e;
        this.q = observableObserveOn.subscribe(consumer, new Consumer() { // from class: ca.h0
            public final void accept(Object obj) {
                i0.y(dVar, obj);
            }
        });
    }
}
