package o8;

import android.text.TextUtils;
import cb.l1;
import com.module.event.LogoutEvent;
import com.module.event.RefreshUerInfoDisplayEvent;
import core.request.result.GetAuthInfoResult;
import core.request.result.GetAuthInfoResultData;
import core.request.result.LoginResult;
import core.request.result.UserInfo;
import eb.e0;
import va.y0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class b implements m8.c, y0, va.a {
    private e9.c a;
    private m8.d b;
    private String c;
    private String d;
    private final td.f e;
    private final td.f f;

    static final class a extends kotlin.jvm.internal.l implements ee.a<l1> {
        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final l1 invoke() {
            return new l1(b.this, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: o8.b$b, reason: collision with other inner class name */
    static final class C0012b extends kotlin.jvm.internal.l implements ee.a<cb.i> {
        C0012b() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final cb.i invoke() {
            return new cb.i(b.this);
        }
    }

    public void h2() {
    }

    public b(e9.c cVar, m8.d dVar) {
        kotlin.jvm.internal.k.f(cVar, "fragment");
        kotlin.jvm.internal.k.f(dVar, "view");
        this.a = cVar;
        this.b = dVar;
        this.c = "";
        this.d = "";
        this.e = td.h.a(new a());
        this.f = td.h.a(new C0012b());
    }

    private final l1 I0() {
        return (l1) this.e.getValue();
    }

    private final cb.i z3() {
        return (cb.i) this.f.getValue();
    }

    @Override // m8.c
    public void N() {
        e0 e0Var = e0.a;
        String strY = e0Var.y();
        I0().g(e0Var.d(), strY, e0Var.z(), "0", e0Var.g(), null, e0Var.A());
    }

    public <T> ic.b<T> N3() {
        return this.a.N3();
    }

    @Override // m8.c
    public void R1() {
        e0 e0Var = e0.a;
        this.c = e0Var.o();
        this.d = e0Var.p();
    }

    public void d0(boolean z, String str) {
        kotlin.jvm.internal.k.f(str, "errCode");
        this.b.H4();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0052 */
    public void n(GetAuthInfoResult getAuthInfoResult) {
        boolean z;
        String playlistUrl;
        kotlin.jvm.internal.k.f(getAuthInfoResult, "result");
        GetAuthInfoResultData data = getAuthInfoResult.getData();
        if (wa.b.f(data != null ? data.getUserIdentity() : null)) {
            GetAuthInfoResultData data2 = getAuthInfoResult.getData();
            String userIdentity = data2 != null ? data2.getUserIdentity() : null;
            e0 e0Var = e0.a;
            UserInfo userInfoX = e0Var.x();
            if (kotlin.jvm.internal.k.a(userIdentity, userInfoX != null ? userInfoX.getUserIdentity() : null)) {
                z = false;
            } else {
                UserInfo userInfoX2 = e0Var.x();
                if (userInfoX2 != null) {
                    GetAuthInfoResultData data3 = getAuthInfoResult.getData();
                    String userIdentity2 = data3 != null ? data3.getUserIdentity() : null;
                    kotlin.jvm.internal.k.c(userIdentity2);
                    userInfoX2.setUserIdentity(userIdentity2);
                }
                z = true;
            }
        } else {
            z = false;
        }
        UserInfo userInfoX3 = e0.a.x();
        if (userInfoX3 != null) {
            GetAuthInfoResultData data4 = getAuthInfoResult.getData();
            if (data4 == null || (playlistUrl = data4.getPlaylistUrl()) == null) {
                playlistUrl = "";
            }
            userInfoX3.setPlaylistUrl(playlistUrl);
        }
        re.c.d().m(new RefreshUerInfoDisplayEvent(z));
    }

    public void p6(String str, String str2, String str3, String str4, boolean z, LoginResult loginResult) {
        kotlin.jvm.internal.k.f(str, "accountType");
        kotlin.jvm.internal.k.f(str2, "password");
        kotlin.jvm.internal.k.f(str3, "userName");
        this.b.e();
    }

    public void q0() {
        if (e0.a.x() != null) {
            g2();
        }
    }

    public void r(String str) {
        if (!kotlin.jvm.internal.k.a("aaa100028", str) && !kotlin.jvm.internal.k.a("aaa100027", str)) {
            re.c.d().m(new RefreshUerInfoDisplayEvent(false, 1, null));
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            m8.d dVar = this.b;
            if (str == null) {
                str = "";
            }
            dVar.h0(str);
        }
    }

    public void u5(boolean z, String str, String str2, String str3, String str4, LoginResult loginResult) {
        kotlin.jvm.internal.k.f(str, "accountType");
        kotlin.jvm.internal.k.f(str2, "password");
        kotlin.jvm.internal.k.f(str3, "userName");
        if (z) {
            return;
        }
        this.b.O3();
        re.c.d().m(new LogoutEvent());
        n2.c cVar = (n2.c) ob.i.e(n2.c.class, new Object[0]);
        if (cVar != null) {
            cVar.b();
        }
    }

    @Override // m8.c
    public void b0() {
        I0().i(this.c, this.d);
    }

    @Override // m8.c
    public void g2() {
        z3().c("1");
    }
}
