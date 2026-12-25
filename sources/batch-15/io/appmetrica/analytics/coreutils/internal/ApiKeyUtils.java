package io.appmetrica.analytics.coreutils.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ApiKeyUtils {
    public static final ApiKeyUtils INSTANCE = new ApiKeyUtils();

    public static final String createPartialApiKey(String str) {
        if (str == null || str.length() != 36) {
            return StringUtils.UNDEFINED;
        }
        StringBuilder sb = new StringBuilder(str);
        sb.replace(8, str.length() - 4, "-xxxx-xxxx-xxxx-xxxxxxxx");
        return sb.toString();
    }

    private ApiKeyUtils() {
    }
}
