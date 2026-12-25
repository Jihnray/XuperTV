package cb;

import core.request.result.PersonResult;
import core.request.result.PersonWorksResult;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class u1 extends j<va.d1> {
    private Disposable b;
    private Disposable c;

    static final class a extends kotlin.jvm.internal.l implements ee.l<Disposable, td.t> {
        a() {
            super(1);
        }

        public final void b(Disposable disposable) {
            u1.this.c = disposable;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Disposable) obj);
            return td.t.a;
        }
    }

    public static final class b extends ya.a<PersonWorksResult> {
        final /* synthetic */ String c;

        b(String str) {
            this.c = str;
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(PersonWorksResult personWorksResult) {
            kotlin.jvm.internal.k.f(personWorksResult, "t");
            super.onNext(personWorksResult);
            u1.this.a().r6(this.c, personWorksResult.getData());
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            u1.this.a().L5(this.c, wa.a.a(th, "eb2", "500", "500"));
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.l<Disposable, td.t> {
        c() {
            super(1);
        }

        public final void b(Disposable disposable) {
            u1.this.b = disposable;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Disposable) obj);
            return td.t.a;
        }
    }

    public static final class d extends ya.a<PersonResult> {
        d() {
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(PersonResult personResult) {
            kotlin.jvm.internal.k.f(personResult, "t");
            super.onNext(personResult);
            u1.this.a().T4(personResult.getData());
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            u1.this.a().c1(wa.a.a(th, "eb2", "500", "500"));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(va.d1 d1Var) {
        super(d1Var);
        kotlin.jvm.internal.k.f(d1Var, "view");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(u1 u1Var) {
        kotlin.jvm.internal.k.f(u1Var, "this$0");
        u1Var.c = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(u1 u1Var) {
        kotlin.jvm.internal.k.f(u1Var, "this$0");
        u1Var.b = null;
    }

    public final void h() {
        Disposable disposable = this.b;
        if (disposable != null) {
            wa.b.b(disposable);
        }
        this.b = null;
    }

    public final void i() {
        Disposable disposable = this.c;
        if (disposable != null) {
            wa.b.b(disposable);
        }
        this.c = null;
    }

    public final void j(String str, String str2, int i, int i2) {
        kotlin.jvm.internal.k.f(str, "puId");
        kotlin.jvm.internal.k.f(str2, "type");
        Observable observableA = wa.b.a(db.f.f.a().J(str, str2, i, i2), a().N3());
        final a aVar = new a();
        observableA.doOnSubscribe(new Consumer() { // from class: cb.s1
            public final void accept(Object obj) {
                u1.k(aVar, obj);
            }
        }).doFinally(new Action() { // from class: cb.t1
            @Override // io.reactivex.functions.Action
            public final void run() {
                u1.l(this.a);
            }
        }).subscribe(new b(str2));
    }

    public final void m(String str, String str2, String str3) {
        kotlin.jvm.internal.k.f(str, "contentId");
        kotlin.jvm.internal.k.f(str2, "imdb");
        kotlin.jvm.internal.k.f(str3, "type");
        Observable observableA = wa.b.a(db.f.f.a().Y(str, str2, str3), a().N3());
        final c cVar = new c();
        observableA.doOnSubscribe(new Consumer() { // from class: cb.q1
            public final void accept(Object obj) {
                u1.n(cVar, obj);
            }
        }).doFinally(new Action() { // from class: cb.r1
            @Override // io.reactivex.functions.Action
            public final void run() {
                u1.o(this.a);
            }
        }).subscribe(new d());
    }
}
