package cb;

import core.request.result.ConfigData;
import core.request.result.ConfigResult;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class k0 extends j<va.d0> {

    static final class a extends kotlin.jvm.internal.l implements ee.l<ConfigResult, td.t> {
        a() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((ConfigResult) obj);
            return td.t.a;
        }

        public final void b(ConfigResult configResult) {
            String config;
            if (configResult.getCode() == 200) {
                ConfigData data = configResult.getData();
                if (data != null && (config = data.getConfig()) != null) {
                    k0.this.a().C4(config);
                    return;
                }
                return;
            }
            k0.this.a().d3(configResult.getCode(), "");
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        b() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return td.t.a;
        }

        public final void invoke(Throwable th) {
            va.d0 d0VarA = k0.this.a();
            String message = th.getMessage();
            kotlin.jvm.internal.k.c(message);
            d0VarA.d3(0, message);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(va.d0 d0Var) {
        super(d0Var);
        kotlin.jvm.internal.k.f(d0Var, "view");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public final void d() {
        Observable observableA = wa.b.a(db.f.f.a().B(), a().N3());
        final a aVar = new a();
        Consumer consumer = new Consumer() { // from class: cb.i0
            public final void accept(Object obj) {
                k0.e(aVar, obj);
            }
        };
        final b bVar = new b();
        observableA.subscribe(consumer, new Consumer() { // from class: cb.j0
            public final void accept(Object obj) {
                k0.f(bVar, obj);
            }
        });
    }
}
