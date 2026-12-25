package n2;

import androidx.fragment.app.o;
import com.module.db.UmengPush;
import core.request.result.LoginResult;
import ee.l;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface c {

    public static final class a {
        public static /* synthetic */ void a(c cVar, o oVar, ee.a aVar, boolean z, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showBindEmailDialog");
            }
            if ((i & 4) != 0) {
                z = false;
            }
            cVar.k(oVar, aVar, z);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void b(c cVar, o oVar, boolean z, ee.a aVar, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showBindPhoneDialog");
            }
            if ((i & 2) != 0) {
                z = false;
            }
            if ((i & 4) != 0) {
                aVar = null;
            }
            cVar.h(oVar, z, aVar);
        }
    }

    void a(o oVar, UmengPush umengPush);

    void b();

    void c(o oVar, boolean z, l<? super LoginResult, t> lVar);

    void d(o oVar, boolean z, l<? super LoginResult, t> lVar);

    void e(o oVar, boolean z, l<? super LoginResult, t> lVar);

    void f(o oVar);

    void g(o oVar);

    void h(o oVar, boolean z, ee.a<t> aVar);

    void i(o oVar, String str, String str2, String str3, ee.a<t> aVar);

    void j(o oVar);

    void k(o oVar, ee.a<t> aVar, boolean z);

    void l(o oVar, ee.a<t> aVar);
}
