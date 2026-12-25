package u8;

import com.mobile.bean.UpdateBean;
import ff.f;
import ff.t;
import io.reactivex.Observable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public interface b {
    @f("/MarketServer/update")
    Observable<UpdateBean> a(@t("action") String str, @t("packagenamesAndVersioncodes") String str2, @t("language") String str3, @t("sn") String str4, @t("userId") String str5);
}
