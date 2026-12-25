package org.xutils.http.request;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Type;
import me.jessyan.autosize.BuildConfig;
import org.xutils.http.RequestParams;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class AssetsRequest extends ResRequest {
    @Override // org.xutils.http.request.ResRequest, org.xutils.http.request.UriRequest
    public InputStream getInputStream() throws IOException {
        if (this.inputStream == null) {
            InputStream inputStreamOpen = this.params.getContext().getResources().getAssets().open(this.queryUrl.replace("assets://", BuildConfig.FLAVOR));
            this.inputStream = inputStreamOpen;
            this.contentLength = inputStreamOpen.available();
        }
        return this.inputStream;
    }

    public AssetsRequest(RequestParams requestParams, Type type) {
        super(requestParams, type);
    }
}
