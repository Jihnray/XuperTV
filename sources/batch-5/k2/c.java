package k2;

import android.content.Context;
import androidx.fragment.app.o;
import ee.l;
import java.util.HashMap;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface c {

    public static final class a {
        public static /* synthetic */ void a(c cVar, String str, String str2, boolean z, int i8, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: saveInterfaceDataToFile");
            }
            if ((i8 & 4) != 0) {
                z = false;
            }
            cVar.c(str, str2, z);
        }
    }

    String a();

    String b(String str, String str2);

    void c(String str, String str2, boolean z);

    void d(HashMap<String, Object> map);

    int e();

    void f(o oVar, Context context);

    void g();

    String h();

    void i(l<? super String, t> lVar);
}
