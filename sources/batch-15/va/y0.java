package va;

import core.request.result.LoginResult;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public interface y0 extends u1 {

    public static final class a {
        public static /* synthetic */ void a(y0 y0Var, boolean z, String str, String str2, String str3, String str4, LoginResult loginResult, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onSucceedLogin");
            }
            y0Var.u5(z, str, str2, str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : loginResult);
        }
    }

    void d0(boolean z, String str);

    void p6(String str, String str2, String str3, String str4, boolean z, LoginResult loginResult);

    void u5(boolean z, String str, String str2, String str3, String str4, LoginResult loginResult);
}
