package io.appmetrica.analytics;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public interface DeferredDeeplinkListener {

    public enum Error {
        NOT_A_FIRST_LAUNCH("Deferred deeplink can be requested during first launch only."),
        PARSE_ERROR("Google Play referrer did not contain deferred deeplink."),
        NO_REFERRER("No referrer was found"),
        UNKNOWN("Unknown error");

        private final String a;

        public String getDescription() {
            return this.a;
        }

        Error(String str) {
            this.a = str;
        }
    }

    void onDeeplinkLoaded(String str);

    void onError(Error error, String str);
}
