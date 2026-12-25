package cb;

import android.content.Context;
import android.text.TextUtils;
import core.request.result.SnTokenResult;
import java.util.Locale;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a1 extends j<va.k1> {
    private String b;
    private final String c;

    public static final class a extends ya.a<SnTokenResult> {
        final /* synthetic */ Context c;

        a(Context context) {
            this.c = context;
        }

        /* JADX WARN: Code duplicated, block: B:12:0x007e */
        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(SnTokenResult snTokenResult) {
            String lowerCase;
            kotlin.jvm.internal.k.f(snTokenResult, "t");
            super.onNext(snTokenResult);
            if ("1".equals(snTokenResult.getData().isNew())) {
                eb.e0 e0Var = eb.e0.a;
                if (wa.b.f(snTokenResult.getData().getSn())) {
                    lowerCase = snTokenResult.getData().getSn();
                    if (lowerCase == null) {
                        lowerCase = "";
                    }
                } else if (wa.b.f(snTokenResult.getData().getSnToken())) {
                    String strA = m2.j.a(snTokenResult.getData().getSnToken() + "ntFT65w6itH!lHCPw7D=@qnsFC5adD28");
                    kotlin.jvm.internal.k.e(strA, "MD5(t.data.snToken + \"nt…tH!lHCPw7D=@qnsFC5adD28\")");
                    Locale locale = Locale.ROOT;
                    kotlin.jvm.internal.k.e(locale, "ROOT");
                    lowerCase = strA.toLowerCase(locale);
                    kotlin.jvm.internal.k.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                } else {
                    lowerCase = "";
                }
                e0Var.j0(lowerCase);
                if (e0Var.v().length() == 0) {
                    a1.this.a().H5("");
                    return;
                } else {
                    String userId = snTokenResult.getData().getUserId();
                    e0Var.X(userId != null ? userId : "");
                    eb.u.a.J(this.c);
                }
            } else {
                if (TextUtils.isEmpty(snTokenResult.getData().getSnToken())) {
                    a1.this.a().H5("");
                    return;
                }
                eb.e0 e0Var2 = eb.e0.a;
                String snToken = snTokenResult.getData().getSnToken();
                kotlin.jvm.internal.k.c(snToken);
                e0Var2.i0(snToken);
                String strA2 = m2.j.a(snTokenResult.getData().getSnToken() + "ntFT65w6itH!lHCPw7D=@qnsFC5adD28");
                kotlin.jvm.internal.k.e(strA2, "MD5(t.data.snToken + \"nt…tH!lHCPw7D=@qnsFC5adD28\")");
                String lowerCase2 = strA2.toLowerCase();
                kotlin.jvm.internal.k.e(lowerCase2, "this as java.lang.String).toLowerCase()");
                e0Var2.j0(lowerCase2);
            }
            jd.a aVar = jd.a.a;
            eb.e0 e0Var3 = eb.e0.a;
            aVar.n(e0Var3.v());
            i2.b.b("PortalModel", String.valueOf(e0Var3.v()), new Object[0]);
            l2.a aVar2 = l2.a.a;
            Context context = this.c;
            String str = za.a.c;
            kotlin.jvm.internal.k.e(str, "KEY_SP_SN");
            aVar2.c(context, str, e0Var3.v());
            a1.this.a().u3(snTokenResult);
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            a1.this.a().H5(wa.a.a(th, "EA7", "EA9", "500"));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(va.k1 k1Var, String str) {
        super(k1Var);
        kotlin.jvm.internal.k.f(k1Var, "view");
        kotlin.jvm.internal.k.f(str, "schedulerType");
        this.b = str;
        this.c = a1.class.getSimpleName();
    }

    public final void b(Context context) {
        kotlin.jvm.internal.k.f(context, "context");
        wa.b.a(db.f.f.a().h0(context, this.b), a().N3()).subscribe(new a(context));
    }

    public /* synthetic */ a1(va.k1 k1Var, String str, int i, kotlin.jvm.internal.g gVar) {
        this(k1Var, (i & 2) != 0 ? "ioSchedulers" : str);
    }
}
