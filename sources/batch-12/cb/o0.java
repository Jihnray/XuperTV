package cb;

import android.text.TextUtils;
import core.request.result.GetInviteCodeData;
import core.request.result.GetInviteCodeResult;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class o0 extends j<va.h0> {
    private final String b;

    public static final class a extends ya.a<GetInviteCodeResult> {
        a() {
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(GetInviteCodeResult getInviteCodeResult) {
            kotlin.jvm.internal.k.f(getInviteCodeResult, "t");
            super.onNext(getInviteCodeResult);
            GetInviteCodeData data = getInviteCodeResult.getData();
            if (TextUtils.isEmpty(data != null ? data.getInviteCode() : null)) {
                o0.this.a().w3("");
                return;
            }
            va.h0 h0VarA = o0.this.a();
            GetInviteCodeData data2 = getInviteCodeResult.getData();
            kotlin.jvm.internal.k.c(data2);
            String inviteCode = data2.getInviteCode();
            kotlin.jvm.internal.k.c(inviteCode);
            h0VarA.v2(inviteCode);
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            o0.this.a().w3(wa.a.a(th, "eb2", "500", "500"));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(va.h0 h0Var) {
        super(h0Var);
        kotlin.jvm.internal.k.f(h0Var, "view");
        this.b = "GetInviteCodeModel";
    }

    public final void b() {
        wa.b.a(db.f.f.a().I(), a().N3()).subscribe(new a());
    }
}
