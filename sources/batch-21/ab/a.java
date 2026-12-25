package ab;

import av.l0;
import core.request.result.GetAuthInfoResult;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class a {
    private static int b;
    private static GetAuthInfoResult e;
    private static int f;
    private static long j;
    public static final a a = new a();
    private static String c = "";
    private static String d = "";
    private static final String g = "org.coolx.tvframework.PROGRAM_TYPE";
    private static String h = "";
    private static String i = "";
    private static String k = "";
    private static String l = "";

    private a() {
    }

    public final void o(GetAuthInfoResult getAuthInfoResult) {
        l0.z(getAuthInfoResult);
        e = getAuthInfoResult;
    }

    public final int a() {
        return b;
    }

    public final String b() {
        return h;
    }

    public final String c() {
        return i;
    }

    public final int d() {
        return f;
    }

    public final String e() {
        return g;
    }

    public final long f() {
        return j;
    }

    public final GetAuthInfoResult g() {
        return e;
    }

    public final void h(int i2) {
        b = i2;
    }

    public final void i(String str) {
        k.f(str, "<set-?>");
        c = str;
    }

    public final void j(String str) {
        k.f(str, "<set-?>");
        h = str;
    }

    public final void k(String str) {
        k.f(str, "<set-?>");
        l = str;
    }

    public final void l(String str) {
        k.f(str, "<set-?>");
        i = str;
    }

    public final void m(int i2) {
        f = i2;
    }

    public final void n(long j2) {
        j = j2;
    }

    public final void p(String str) {
        k.f(str, "<set-?>");
        d = str;
    }
}
