package io.appmetrica.analytics;

import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class PreloadInfo {
    private final String a;
    private final Map b;

    public static class Builder {
        private final String a;
        private final HashMap b;

        /* synthetic */ Builder(String str, int i) {
            this(str);
        }

        private Builder(String str) {
            this.a = str;
            this.b = new HashMap();
        }

        public PreloadInfo build() {
            return new PreloadInfo(this, 0);
        }

        public Builder setAdditionalParams(String str, String str2) {
            if (str != null && str2 != null) {
                this.b.put(str, str2);
            }
            return this;
        }
    }

    /* synthetic */ PreloadInfo(Builder builder, int i) {
        this(builder);
    }

    private PreloadInfo(Builder builder) {
        this.a = builder.a;
        this.b = CollectionUtils.unmodifiableMapCopy(builder.b);
    }

    public static Builder newBuilder(String str) {
        return new Builder(str, 0);
    }

    public Map<String, String> getAdditionalParams() {
        return this.b;
    }

    public String getTrackingId() {
        return this.a;
    }
}
