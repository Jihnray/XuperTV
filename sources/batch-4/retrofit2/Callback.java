package retrofit2;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface Callback<T> {
    void a(Call<T> call, Throwable th);

    void b(Call<T> call, Response<T> response);
}
