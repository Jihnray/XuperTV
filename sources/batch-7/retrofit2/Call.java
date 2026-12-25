package retrofit2;

import okhttp3.Request;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface Call<T> extends Cloneable {
    void cancel();

    Call<T> clone();

    Response<T> execute();

    boolean isCanceled();

    Request request();

    void w(Callback<T> callback);
}
