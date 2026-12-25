package df;

import javax.annotation.Nullable;
import retrofit2.Response;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e<T> {

    @Nullable
    private final Response<T> a;

    @Nullable
    private final Throwable b;

    public static <T> e<T> a(Throwable th) {
        if (th != null) {
            return new e<>(null, th);
        }
        throw new NullPointerException("error == null");
    }

    public static <T> e<T> b(Response<T> response) {
        if (response != null) {
            return new e<>(response, null);
        }
        throw new NullPointerException("response == null");
    }

    private e(@Nullable Response<T> response, @Nullable Throwable th) {
        this.a = response;
        this.b = th;
    }
}
