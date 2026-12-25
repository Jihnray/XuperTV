package r0;

import com.advertlib.bean.AdInfo;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface c {

    public static final class a {
        public static /* synthetic */ List a(c cVar, String str, List list, String str2, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getRandomAdListInfo");
            }
            if ((i & 4) != 0) {
                str2 = null;
            }
            return cVar.a(str, list, str2);
        }
    }

    List<AdInfo> a(String str, List<AdInfo> list, String str2);

    AdInfo b(String str, List<AdInfo> list, String str2);

    void c(AdInfo adInfo);
}
