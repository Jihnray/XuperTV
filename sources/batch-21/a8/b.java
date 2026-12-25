package a8;

import com.advertlib.bean.AdInfo;
import core.request.result.CouponCodeList;
import core.request.result.DeviceData;
import core.request.result.GetAuthInfoResult;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public interface b {

    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void a(b bVar, String str, List list, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showRetrieveToast");
            }
            if ((i & 2) != 0) {
                list = null;
            }
            bVar.x0(str, list);
        }
    }

    void B2(int i);

    int J3();

    void N0();

    void P();

    void V1();

    void a2(AdInfo adInfo);

    void e();

    void f(String str);

    void h2(List<CouponCodeList> list);

    void k3(AdInfo adInfo);

    void l(List<DeviceData> list, String str, boolean z);

    void l0();

    void n(GetAuthInfoResult getAuthInfoResult);

    void o3();

    void r(String str);

    void w(boolean z);

    void w0();

    void x0(String str, List<String> list);

    void y2(int i);

    void z1();
}
