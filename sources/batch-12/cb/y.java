package cb;

import core.request.result.EpgResult;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class y extends j<va.v> {

    public static final class a extends ya.a<EpgResult> {
        final /* synthetic */ String c;

        a(String str) {
            this.c = str;
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(EpgResult epgResult) {
            kotlin.jvm.internal.k.f(epgResult, "t");
            super.onNext(epgResult);
            y.this.a().W4(epgResult.getData(), this.c);
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            y.this.a().A2(wa.a.a(th, "eb2", "500", "500"), this.c);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(va.v vVar) {
        super(vVar);
        kotlin.jvm.internal.k.f(vVar, "view");
    }

    public static /* synthetic */ void c(y yVar, String str, int i, String str2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        yVar.b(str, i, str2);
    }

    public final void b(String str, int i, String str2) {
        kotlin.jvm.internal.k.f(str, "channelCode");
        wa.b.a(db.f.f.a().Z(str, i), a().N3()).subscribe(new a(str2));
    }
}
