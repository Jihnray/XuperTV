package cb;

import android.content.Context;
import android.text.TextUtils;
import core.request.result.GetColumnContentsResult;
import core.request.result.GetColumnContentsResultData;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class h0 extends j<va.c0> {
    private String b;
    private String c;

    public static final class a extends ya.a<GetColumnContentsResult> {
        final /* synthetic */ int c;

        a(int i) {
            this.c = i;
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(GetColumnContentsResult getColumnContentsResult) {
            String expireTimeStr;
            kotlin.jvm.internal.k.f(getColumnContentsResult, "t");
            super.onNext(getColumnContentsResult);
            GetColumnContentsResultData data = getColumnContentsResult.getData();
            if (wa.b.d(data != null ? data.getChildColumnList() : null)) {
                h0.this.a().K5("portal100022", this.c, true);
                return;
            }
            h0.this.a().v0(getColumnContentsResult, this.c);
            String json = v2.d.a().toJson(getColumnContentsResult);
            if (TextUtils.isEmpty(json)) {
                return;
            }
            k2.c cVarB = k2.a.a.b();
            if (cVarB != null) {
                String str = "column_data_" + this.c;
                kotlin.jvm.internal.k.e(json, "toJson");
                k2.c.a.a(cVarB, str, json, false, 4, null);
            }
            l2.a aVar = l2.a.a;
            Context contextA = ua.c.b.a();
            String str2 = "service_time_column_new_" + this.c;
            GetColumnContentsResultData data2 = getColumnContentsResult.getData();
            aVar.c(contextA, str2, Long.valueOf((data2 == null || (expireTimeStr = data2.getExpireTimeStr()) == null) ? 0L : Long.parseLong(expireTimeStr)));
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            h0.this.a().K5(wa.a.a(th, "EA7", "EA9", "500"), this.c, false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(va.c0 c0Var, String str) {
        super(c0Var);
        kotlin.jvm.internal.k.f(c0Var, "view");
        kotlin.jvm.internal.k.f(str, "schedulerType");
        this.b = str;
        this.c = "GetColumnContentsModel";
    }

    public final void b(Integer num, String str, int i, Integer num2, Integer num3, int i2, String str2) {
        wa.b.a(db.f.f.a().A(num, str, i, num2, num3, str2, this.b), a().N3()).subscribe(new a(i2));
    }

    public /* synthetic */ h0(va.c0 c0Var, String str, int i, kotlin.jvm.internal.g gVar) {
        this(c0Var, (i & 2) != 0 ? "io2main" : str);
    }
}
