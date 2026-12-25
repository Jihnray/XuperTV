package i7;

import core.request.result.Match;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface k {

    public static final class a {
        public static /* synthetic */ void a(k kVar, String str, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toPlayBack");
            }
            if ((i & 1) != 0) {
                str = null;
            }
            kVar.B3(str);
        }
    }

    void B3(String str);

    void E2(long j);

    void H3();

    void L3();

    void T1(k7.l lVar);

    void X0(boolean z);

    void a3();

    void c();

    void e3(boolean z, boolean z2);

    void f1();

    void h3();

    void t0(k7.l lVar, Match match);

    void t2(String str);

    void t3();

    void w1();

    void z3();
}
