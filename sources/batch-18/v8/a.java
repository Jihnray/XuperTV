package v8;

import com.mobile.bean.UpdateBean;
import okhttp3.ResponseBody;
import retrofit2.Converter;
import z8.f;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class a implements Converter<ResponseBody, UpdateBean> {
    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public UpdateBean a(ResponseBody responseBody) {
        return f.a(responseBody.byteStream());
    }
}
