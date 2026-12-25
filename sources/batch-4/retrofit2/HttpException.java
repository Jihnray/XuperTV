package retrofit2;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class HttpException extends RuntimeException {
    private final int a;
    private final String b;
    private final transient Response<?> c;

    private static String b(Response<?> response) {
        Utils.b(response, "response == null");
        return "HTTP " + response.b() + " " + response.e();
    }

    public int a() {
        return this.a;
    }

    public HttpException(Response<?> response) {
        super(b(response));
        this.a = response.b();
        this.b = response.e();
        this.c = response;
    }
}
