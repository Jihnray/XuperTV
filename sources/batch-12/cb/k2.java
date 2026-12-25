package cb;

import core.request.result.StartPlayBTVResult;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class k2 extends j<va.l1> {

    public static final class a extends ya.a<StartPlayBTVResult> {
        a() {
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(StartPlayBTVResult startPlayBTVResult) {
            kotlin.jvm.internal.k.f(startPlayBTVResult, "t");
            super.onNext(startPlayBTVResult);
            k2.this.a().Q5(startPlayBTVResult);
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            k2.this.a().U2(wa.a.a(th, "EA7", "500", "ea14"));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(va.l1 l1Var) {
        super(l1Var);
        kotlin.jvm.internal.k.f(l1Var, "view");
    }

    public final void b(String str, int i, String str2, String str3) {
        kotlin.jvm.internal.k.f(str, "type");
        kotlin.jvm.internal.k.f(str2, "channelCode");
        kotlin.jvm.internal.k.f(str3, "contentId");
        wa.b.a(db.f.f.a().v0(str, i, str2, str3), a().N3()).subscribe(new a());
    }
}
