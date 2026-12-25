package io.appmetrica.analytics;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class AdvIdentifiersResult {
    public final AdvId googleAdvId;
    public final AdvId huaweiAdvId;
    public final AdvId yandexAdvId;

    public enum Details {
        OK,
        IDENTIFIER_PROVIDER_UNAVAILABLE,
        INVALID_ADV_ID,
        FEATURE_DISABLED,
        NO_STARTUP,
        INTERNAL_ERROR,
        FORBIDDEN_BY_CLIENT_CONFIG
    }

    public static class AdvId {
        public final String advId;
        public final Details details;
        public final String errorExplanation;

        public AdvId(String str, Details details, String str2) {
            this.advId = str;
            this.details = details;
            this.errorExplanation = str2;
        }
    }

    public AdvIdentifiersResult(AdvId advId, AdvId advId2, AdvId advId3) {
        this.googleAdvId = advId;
        this.huaweiAdvId = advId2;
        this.yandexAdvId = advId3;
    }
}
