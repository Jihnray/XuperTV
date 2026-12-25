package aa;

import androidx.fragment.app.o;
import com.module.db.UmengPush;
import core.request.result.LoginResult;
import ee.l;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public interface a {

    /* JADX INFO: renamed from: aa.a$a, reason: collision with other inner class name */
    public static final class C0001a {
        public static /* synthetic */ void a(a aVar, o oVar, boolean z, String str, l lVar, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showLoginDialog");
            }
            if ((i & 4) != 0) {
                str = "";
            }
            aVar.c(oVar, z, str, lVar);
        }

        public static /* synthetic */ void b(a aVar, o oVar, boolean z, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showSelectRetrieveMethodDialog");
            }
            if ((i & 2) != 0) {
                z = true;
            }
            aVar.b(oVar, z);
        }
    }

    void a(o oVar, UmengPush umengPush);

    void b(o oVar, boolean z);

    void c(o oVar, boolean z, String str, l<? super LoginResult, t> lVar);
}
