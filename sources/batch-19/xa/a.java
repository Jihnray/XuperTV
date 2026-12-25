package xa;

import ff.f;
import ff.k;
import ff.w;
import ff.y;
import io.reactivex.Observable;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public interface a {
    @f
    @k({"Connection:keep-alive", "Content-Type:application/octet-stream"})
    @w
    Observable<Response<ResponseBody>> a(@y String str);
}
