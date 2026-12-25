package c8;

import com.module.event.ShowErrorMsgEvent;
import core.request.result.ActiveResult;
import core.request.result.LoginResult;
import core.request.result.LoginResultData;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class r$w implements ea.h.a {
    final /* synthetic */ r a;

    r$w(r rVar) {
        this.a = rVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(r rVar) {
        kotlin.jvm.internal.k.f(rVar, "this$0");
        rVar.g2();
        rVar.q5();
    }

    @Override // ea.h.a
    public void a(boolean z, String str, ActiveResult activeResult, LoginResult loginResult, String str2, String str3) {
        LoginResultData data;
        LoginResultData data2;
        kotlin.jvm.internal.k.f(str, "errorCode");
        kotlin.jvm.internal.k.f(str2, "uri");
        kotlin.jvm.internal.k.f(str3, "accountType");
        e9.a aVarQ4 = this.a.Q4();
        if (aVarQ4 != null && aVarQ4.isFinishing()) {
            return;
        }
        if (!z) {
            if (wa.b.f(str)) {
                eb.q.a.a(str);
                re.c.d().m(new ShowErrorMsgEvent(str, str2));
                return;
            }
            return;
        }
        if (this.a.W5().J3() != 1) {
            final r rVar = this.a;
            v2.g.c("onHomeAppStart", new Runnable() { // from class: c8.t
                @Override // java.lang.Runnable
                public final void run() {
                    r$w.c(rVar);
                }
            }, false);
            return;
        }
        String hasPwd = null;
        if (kotlin.jvm.internal.k.a((loginResult == null || (data2 = loginResult.getData()) == null) ? null : data2.getPwdTip(), "yes")) {
            if (loginResult != null && (data = loginResult.getData()) != null) {
                hasPwd = data.getHasPwd();
            }
            if (kotlin.jvm.internal.k.a(hasPwd, "1")) {
                this.a.W5().e();
            }
        }
        if (activeResult != null) {
            r.a4(this.a, activeResult);
            if (k2.a.a.a().L()) {
                r.Y3(this.a, activeResult.getData());
            }
        } else if (loginResult != null) {
            r.b4(this.a, loginResult);
        } else {
            this.a.g2();
        }
        this.a.q5();
    }
}
