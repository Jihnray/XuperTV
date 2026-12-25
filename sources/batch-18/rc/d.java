package rc;

import android.annotation.SuppressLint;
import cb.u1;
import core.request.result.PersonData;
import core.request.result.PersonDetailInfo;
import core.request.result.PersonWorksData;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import va.d1;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class d implements pc.a, d1 {
    private e9.a a;
    private pc.b b;
    private final String c;
    private final td.f d;

    static final class a extends kotlin.jvm.internal.l implements ee.l<ArrayList<PersonDetailInfo>, td.t> {
        a() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((ArrayList) obj);
            return td.t.a;
        }

        public final void b(ArrayList<PersonDetailInfo> arrayList) {
            if (arrayList.size() == 0) {
                d.this.H3().F0();
                return;
            }
            pc.b bVarH3 = d.this.H3();
            kotlin.jvm.internal.k.e(arrayList, "it");
            bVarH3.M1(arrayList);
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final b e = new b();

        b() {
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

    static final class c extends kotlin.jvm.internal.l implements ee.a<u1> {
        c() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final u1 invoke() {
            return new u1(d.this);
        }
    }

    public void q0() {
    }

    public d(e9.a aVar, pc.b bVar) {
        kotlin.jvm.internal.k.f(aVar, "activity");
        kotlin.jvm.internal.k.f(bVar, "view");
        this.a = aVar;
        this.b = bVar;
        this.c = d.class.getSimpleName();
        this.d = td.h.a(new c());
    }

    private final u1 B3() {
        return (u1) this.d.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ArrayList C3(PersonData personData) {
        List<PersonDetailInfo> actorDisplayList;
        List<PersonDetailInfo> directorList;
        ArrayList arrayList = new ArrayList();
        if (personData != null && (directorList = personData.getDirectorList()) != null) {
            for (PersonDetailInfo personDetailInfo : directorList) {
                personDetailInfo.setPersonType(0);
                arrayList.add(personDetailInfo);
            }
        }
        if (personData != null && (actorDisplayList = personData.getActorDisplayList()) != null) {
            for (PersonDetailInfo personDetailInfo2 : actorDisplayList) {
                personDetailInfo2.setPersonType(1);
                arrayList.add(personDetailInfo2);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F3(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G3(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public final pc.b H3() {
        return this.b;
    }

    @Override // va.d1
    public void L5(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "type");
        kotlin.jvm.internal.k.f(str2, "errCode");
        if (kotlin.jvm.internal.k.a(str, this.b.J1())) {
            this.b.d();
            this.b.m0(str, str2);
        }
    }

    public <T> ic.b<T> N3() {
        return this.a.N3();
    }

    @Override // pc.a
    public void Q1(String str, String str2, int i, int i2) {
        kotlin.jvm.internal.k.f(str, "puId");
        kotlin.jvm.internal.k.f(str2, "type");
        this.b.c();
        B3().j(str, str2, i, i2);
    }

    @Override // va.d1
    @SuppressLint({"CheckResult"})
    public void T4(final PersonData personData) {
        this.b.d();
        Observable observableCompose = Observable.fromCallable(new Callable() { // from class: rc.a
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return d.C3(personData);
            }
        }).compose(v2.f.b());
        kotlin.jvm.internal.k.e(observableCompose, "fromCallable {\n         …chedulerHelper.io2main())");
        Observable observableA = wa.b.a(observableCompose, this.a.N3());
        final a aVar = new a();
        Consumer consumer = new Consumer() { // from class: rc.b
            public final void accept(Object obj) {
                d.F3(aVar, obj);
            }
        };
        final b bVar = b.e;
        observableA.subscribe(consumer, new Consumer() { // from class: rc.c
            public final void accept(Object obj) {
                d.G3(bVar, obj);
            }
        });
    }

    @Override // va.d1
    public void c1(String str) {
        kotlin.jvm.internal.k.f(str, "errCode");
        this.b.d();
        this.b.k2(str);
    }

    @Override // pc.a
    public void d(String str, String str2, String str3) {
        kotlin.jvm.internal.k.f(str, "contentId");
        kotlin.jvm.internal.k.f(str2, "imdb");
        kotlin.jvm.internal.k.f(str3, "type");
        this.b.c();
        B3().m(str, str2, str3);
    }

    @Override // va.d1
    public void r6(String str, PersonWorksData personWorksData) {
        kotlin.jvm.internal.k.f(str, "type");
        if (kotlin.jvm.internal.k.a(str, this.b.J1())) {
            this.b.d();
            if (personWorksData != null) {
                this.b.O1(str, personWorksData);
            }
        }
    }

    public void h2() {
        B3().h();
        B3().i();
    }
}
