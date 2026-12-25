package cb;

import core.request.result.GetNextColumnData;
import core.request.result.GetNextColumnResult;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class s0 extends j<va.k0> {

    public static final class a extends ya.a<GetNextColumnResult> {
        final /* synthetic */ String c;

        a(String str) {
            this.c = str;
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(GetNextColumnResult getNextColumnResult) {
            String returnCode;
            kotlin.jvm.internal.k.f(getNextColumnResult, "t");
            super.onNext(getNextColumnResult);
            if (kotlin.jvm.internal.k.a(getNextColumnResult.getReturnCode(), "304")) {
                s0.this.a().o2(getNextColumnResult, this.c);
                return;
            }
            if (getNextColumnResult.getData() != null) {
                GetNextColumnData data = getNextColumnResult.getData();
                kotlin.jvm.internal.k.c(data);
                if (!wa.b.d(data.getRecommendList())) {
                    GetNextColumnData data2 = getNextColumnResult.getData();
                    kotlin.jvm.internal.k.c(data2);
                    if (data2.getVersion().length() > 0) {
                        GetNextColumnData data3 = getNextColumnResult.getData();
                        kotlin.jvm.internal.k.c(data3);
                        l2.a.a.c(ua.c.b.a(), this.c, data3.getVersion());
                    }
                    s0.this.a().o2(getNextColumnResult, this.c);
                    return;
                }
            }
            va.k0 k0VarA = s0.this.a();
            if (kotlin.jvm.internal.k.a(getNextColumnResult.getReturnCode(), "aaa100027") || kotlin.jvm.internal.k.a(getNextColumnResult.getReturnCode(), "aaa100028") || kotlin.jvm.internal.k.a(getNextColumnResult.getReturnCode(), "aaa100083")) {
                returnCode = getNextColumnResult.getReturnCode();
                kotlin.jvm.internal.k.c(returnCode);
            } else {
                returnCode = "portal100023";
            }
            k0VarA.S2(returnCode);
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            s0.this.a().S2(wa.a.a(th, "EA7", "EA9", "500"));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(va.k0 k0Var) {
        super(k0Var);
        kotlin.jvm.internal.k.f(k0Var, "view");
    }

    public final void b(int i, int i2, String str) {
        kotlin.jvm.internal.k.f(str, "columnCode");
        String str2 = str + ';' + i;
        Observable observableSubscribeOn = db.f.f.a().V(i, Integer.valueOf(i2), str, (String) l2.a.a.a(ua.c.b.a(), str2, "")).subscribeOn(Schedulers.io());
        kotlin.jvm.internal.k.e(observableSubscribeOn, "PortalHelper.get().getNe…scribeOn(Schedulers.io())");
        wa.b.a(observableSubscribeOn, a().N3()).subscribe(new a(str2));
    }
}
