package j1;

import android.util.Log;
import com.bumptech.glide.h;
import com.bumptech.glide.load.data.d;
import f2.c;
import f2.k;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import k1.e;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import q1.i;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class a implements d<InputStream>, Callback {
    private final Call.Factory a;
    private final i b;
    private InputStream c;
    private ResponseBody d;
    private d.a<? super InputStream> e;
    private volatile Call f;

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        if (Log.isLoggable("OkHttpFetcher", 3)) {
            Log.d("OkHttpFetcher", "OkHttp failed to obtain result", iOException);
        }
        this.e.c(iOException);
    }

    public Class<InputStream> a() {
        return InputStream.class;
    }

    public void b() {
        try {
            InputStream inputStream = this.c;
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (IOException unused) {
        }
        ResponseBody responseBody = this.d;
        if (responseBody != null) {
            responseBody.close();
        }
        this.e = null;
    }

    public void cancel() {
        Call call = this.f;
        if (call != null) {
            call.cancel();
        }
    }

    public void d(h hVar, d.a<? super InputStream> aVar) {
        Request.Builder builderUrl = new Request.Builder().url(this.b.h());
        for (Map.Entry entry : this.b.e().entrySet()) {
            builderUrl.addHeader((String) entry.getKey(), (String) entry.getValue());
        }
        Request requestBuild = builderUrl.build();
        this.e = aVar;
        this.f = this.a.newCall(requestBuild);
        this.f.enqueue(this);
    }

    public k1.a getDataSource() {
        return k1.a.REMOTE;
    }

    public a(Call.Factory factory, i iVar) {
        this.a = factory;
        this.b = iVar;
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        this.d = response.body();
        if (response.isSuccessful()) {
            InputStream inputStreamB = c.b(this.d.byteStream(), ((ResponseBody) k.d(this.d)).contentLength());
            this.c = inputStreamB;
            this.e.e(inputStreamB);
            return;
        }
        this.e.c(new e(response.message(), response.code()));
    }
}
