package io.appmetrica.analytics.idsync.internal.model;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.k;
import p0.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class RequestConfig {
    private final String a;
    private final String b;
    private final Preconditions c;
    private final Map d;
    private final long e;
    private final long f;
    private final List g;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!k.a(RequestConfig.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type io.appmetrica.analytics.idsync.internal.model.RequestConfig");
        }
        RequestConfig requestConfig = (RequestConfig) obj;
        return this.e == requestConfig.e && this.f == requestConfig.f && k.a(this.a, requestConfig.a) && k.a(this.b, requestConfig.b) && k.a(this.c, requestConfig.c) && k.a(this.d, requestConfig.d) && k.a(this.g, requestConfig.g);
    }

    public final Map<String, List<String>> getHeaders() {
        return this.d;
    }

    public final Preconditions getPreconditions() {
        return this.c;
    }

    public final long getResendIntervalForInvalidResponse() {
        return this.f;
    }

    public final long getResendIntervalForValidResponse() {
        return this.e;
    }

    public final String getType() {
        return this.a;
    }

    public final String getUrl() {
        return this.b;
    }

    public final List<Integer> getValidResponseCodes() {
        return this.g;
    }

    public int hashCode() {
        return this.g.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + ((this.a.hashCode() + ((a.a(this.f) + (a.a(this.e) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public String toString() {
        return "RequestConfig(type='" + this.a + "', url='" + this.b + "', preconditions=" + this.c + ", headers=" + this.d + ", resendIntervalForValidResponse=" + this.e + ", resendIntervalForInvalidResponse=" + this.f + ", validResponseCodes=" + this.g + ')';
    }

    public RequestConfig(String str, String str2, Preconditions preconditions, Map<String, ? extends List<String>> map, long j, long j2, List<Integer> list) {
        this.a = str;
        this.b = str2;
        this.c = preconditions;
        this.d = map;
        this.e = j;
        this.f = j2;
        this.g = list;
    }
}
