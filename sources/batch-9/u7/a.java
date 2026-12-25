package u7;

import android.app.Activity;
import androidx.fragment.app.o;
import cb.l1;
import com.login.ui.activity.ForcePasswordChangeActivity;
import com.module.event.LoginSuccessRequestDataEvent;
import com.request.bean.AutoLoginBean;
import core.request.result.LoginResult;
import eb.e0;
import eb.h;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import ob.i;
import re.c;
import td.t;
import va.y0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a implements t7.a, y0 {
    private e9.a a;
    private t7.b b;
    private AutoLoginBean c;
    private l1 d;

    /* JADX INFO: renamed from: u7.a$a, reason: collision with other inner class name */
    static final class C0006a extends l implements ee.l<LoginResult, t> {
        public static final C0006a e = new C0006a();

        C0006a() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((LoginResult) obj);
            return t.a;
        }

        public final void b(LoginResult loginResult) {
            c.d().m(new LoginSuccessRequestDataEvent(true, false, null, 6, null));
        }
    }

    public void h2() {
    }

    public void q0() {
    }

    public a(e9.a aVar, t7.b bVar) {
        k.f(aVar, "activity");
        k.f(bVar, "view");
        this.a = aVar;
        this.b = bVar;
    }

    private final void I0() {
        String username;
        String username2;
        AutoLoginBean autoLoginBean = this.c;
        if (k.a(autoLoginBean != null ? autoLoginBean.getAccountType() : null, "3")) {
            AutoLoginBean autoLoginBean2 = this.c;
            if (autoLoginBean2 == null || (username2 = autoLoginBean2.getUsername()) == null) {
                username2 = "";
            }
            String strD = kd.c.d(username2, k2.a.a.a().o());
            l2.a aVar = l2.a.a;
            d9.b.a aVar2 = d9.b.d;
            aVar.c(aVar2.a(), "user_account_PHONE", strD);
            aVar.c(aVar2.a(), "user_account_EMAIL", "");
        }
        AutoLoginBean autoLoginBean3 = this.c;
        if (!k.a(autoLoginBean3 != null ? autoLoginBean3.getAccountType() : null, "2")) {
            AutoLoginBean autoLoginBean4 = this.c;
            if (!k.a(autoLoginBean4 != null ? autoLoginBean4.getAccountType() : null, "1")) {
                AutoLoginBean autoLoginBean5 = this.c;
                if (!k.a(autoLoginBean5 != null ? autoLoginBean5.getAccountType() : null, "6")) {
                    return;
                }
            }
        }
        AutoLoginBean autoLoginBean6 = this.c;
        if (autoLoginBean6 == null || (username = autoLoginBean6.getUsername()) == null) {
            username = "";
        }
        String strD2 = kd.c.d(username, k2.a.a.a().o());
        l2.a aVar3 = l2.a.a;
        d9.b.a aVar4 = d9.b.d;
        aVar3.c(aVar4.a(), "user_account_EMAIL", strD2);
        aVar3.c(aVar4.a(), "user_account_PHONE", "");
    }

    public void B0() {
        this.c = h.a.c();
    }

    public <T> ic.b<T> N3() {
        return this.a.N3();
    }

    public void c0() {
        this.d = new l1(this, null, 2, null);
        AutoLoginBean autoLoginBean = this.c;
        if (autoLoginBean != null) {
            autoLoginBean.setPassword(e0.a.z());
            l1 l1Var = this.d;
            if (l1Var != null) {
                l1Var.g(autoLoginBean.getAccountType(), autoLoginBean.getUsername(), autoLoginBean.getPassword(), "1", autoLoginBean.getAreaCode(), autoLoginBean.getVerificationCode(), autoLoginBean.getVerificationToken());
            }
        }
    }

    public void d0(boolean z, String str) {
        o oVarA4;
        aa.a aVar;
        k.f(str, "errCode");
        Activity activityD = eb.a.a.d(ForcePasswordChangeActivity.class);
        androidx.appcompat.app.c cVar = activityD instanceof androidx.appcompat.app.c ? (androidx.appcompat.app.c) activityD : null;
        if (cVar != null && (oVarA4 = cVar.a4()) != null && (aVar = (aa.a) i.e(aa.a.class, new Object[0])) != null) {
            aVar.c(oVarA4, false, str, C0006a.e);
        }
        this.a.finish();
    }

    public void p6(String str, String str2, String str3, String str4, boolean z, LoginResult loginResult) {
        k.f(str, "accountType");
        k.f(str2, "password");
        k.f(str3, "userName");
        this.a.finish();
    }

    public void u5(boolean z, String str, String str2, String str3, String str4, LoginResult loginResult) {
        k.f(str, "accountType");
        k.f(str2, "password");
        k.f(str3, "userName");
        I0();
        c.d().m(new LoginSuccessRequestDataEvent(true, false, null, 6, null));
        this.a.finish();
    }
}
