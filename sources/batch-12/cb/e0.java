package cb;

import core.request.result.CheckForceBindResult;
import core.request.result.ForceBindData;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class e0 extends j<va.z> {

    public static final class a extends ya.a<CheckForceBindResult> {
        a() {
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(CheckForceBindResult checkForceBindResult) {
            kotlin.jvm.internal.k.f(checkForceBindResult, "t");
            super.onNext(checkForceBindResult);
            if (!kotlin.jvm.internal.k.a(checkForceBindResult.getReturnCode(), "0") || checkForceBindResult.getData() == null) {
                e0.this.a().s4("");
                return;
            }
            va.z zVarA = e0.this.a();
            ForceBindData data = checkForceBindResult.getData();
            kotlin.jvm.internal.k.c(data);
            zVarA.y3(data);
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            e0.this.a().s4("");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(va.z zVar) {
        super(zVar);
        kotlin.jvm.internal.k.f(zVar, "view");
    }

    public final void b() {
        wa.b.a(db.f.f.a().n(), a().N3()).subscribe(new a());
    }
}
