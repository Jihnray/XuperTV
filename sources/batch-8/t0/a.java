package t0;

import com.advertlib.bean.AdvertResult;
import com.advertlib.bean.ReportResult;
import ff.f;
import ff.k;
import ff.o;
import ff.s;
import ff.w;
import ff.y;
import io.reactivex.Observable;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface a {
    @k({"Content-Type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/adserver/report")
    Observable<ReportResult> a(@s("agreement") String str, @s(IjkMediaPlayer.OnNativeInvokeListener.ARG_IP) String str2, @ff.a RequestBody requestBody);

    @k({"Content-Type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/adserver/v3/get_content")
    Observable<AdvertResult> b(@s("agreement") String str, @s(IjkMediaPlayer.OnNativeInvokeListener.ARG_IP) String str2, @ff.a RequestBody requestBody);

    @f
    @w
    Call<ResponseBody> c(@y String str);
}
