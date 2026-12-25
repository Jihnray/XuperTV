package cb;

import core.request.result.StartPlayVODResult;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class m2 extends j<va.n1> {

    public static final class a extends ya.a<StartPlayVODResult> {
        final /* synthetic */ int[] c;

        a(int[] iArr) {
            this.c = iArr;
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(StartPlayVODResult startPlayVODResult) {
            kotlin.jvm.internal.k.f(startPlayVODResult, "t");
            super.onNext(startPlayVODResult);
            va.n1 n1VarA = m2.this.a();
            int[] iArr = this.c;
            n1VarA.I1(startPlayVODResult, iArr != null ? iArr[0] : -1);
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            String strA = wa.a.a(th, "EA7", "500", "ea14");
            va.n1 n1VarA = m2.this.a();
            int[] iArr = this.c;
            n1VarA.U(strA, iArr != null ? iArr[0] : -1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(va.n1 n1Var) {
        super(n1Var);
        kotlin.jvm.internal.k.f(n1Var, "view");
    }

    public final void b(int i, String str, String str2, String str3, int i2, String str4, int[] iArr) {
        kotlin.jvm.internal.k.f(str, "contentId");
        kotlin.jvm.internal.k.f(str3, "type");
        wa.b.a(db.f.f.a().x0(i, str, str2, str3, i2, str4, iArr), a().N3()).subscribe(new a(iArr));
    }
}
