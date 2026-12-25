package r6;

import android.annotation.SuppressLint;
import android.graphics.drawable.Drawable;
import com.fczx.xuper.R;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import java.util.concurrent.Callable;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d implements h9.a {
    private e9.a a;
    private q6.a b;
    private boolean c;

    static final class a extends kotlin.jvm.internal.l implements ee.l<Drawable, t> {
        a() {
            super(1);
        }

        public final void b(Drawable drawable) {
            d.this.h().s2();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Drawable) obj);
            return t.a;
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.l<Throwable, t> {
        public static final b e = new b();

        b() {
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

    public void h2() {
    }

    public void q0() {
    }

    public d(e9.a aVar, q6.a aVar2) {
        kotlin.jvm.internal.k.f(aVar, "activity");
        kotlin.jvm.internal.k.f(aVar2, "view");
        this.a = aVar;
        this.b = aVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Drawable l(d dVar) {
        kotlin.jvm.internal.k.f(dVar, "this$0");
        return v2.c.b(dVar.a, R.color.color_0b0b0b, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public final q6.a h() {
        return this.b;
    }

    @SuppressLint({"CheckResult"})
    public void j() {
        if (this.c) {
            return;
        }
        this.c = true;
        Observable observableCompose = Observable.fromCallable(new Callable() { // from class: r6.a
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return d.l(this.a);
            }
        }).compose(v2.f.b());
        final a aVar = new a();
        Consumer consumer = new Consumer() { // from class: r6.b
            public final void accept(Object obj) {
                d.n(aVar, obj);
            }
        };
        final b bVar = b.e;
        observableCompose.subscribe(consumer, new Consumer() { // from class: r6.c
            public final void accept(Object obj) {
                d.o(bVar, obj);
            }
        });
    }
}
