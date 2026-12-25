package io.appmetrica.analytics.network.internal;

import io.appmetrica.analytics.network.impl.e;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class Response {
    private final boolean a;
    private final int b;
    private final byte[] c;
    private final byte[] d;
    private final Map e;
    private final Throwable f;
    private final String g;

    public Response(Throwable th) {
        this(false, 0, new byte[0], new byte[0], new HashMap(), th);
    }

    public Response(boolean z, int i, byte[] bArr, byte[] bArr2, Map<String, List<String>> map, Throwable th) {
        this(z, i, bArr, bArr2, map, th, null);
    }

    public int getCode() {
        return this.b;
    }

    public byte[] getErrorData() {
        return this.d;
    }

    public Throwable getException() {
        return this.f;
    }

    public Map<String, List<String>> getHeaders() {
        return this.e;
    }

    public byte[] getResponseData() {
        return this.c;
    }

    public String getUrl() {
        return this.g;
    }

    public boolean isCompleted() {
        return this.a;
    }

    public String toString() {
        return "Response{completed=" + this.a + ", code=" + this.b + ", responseDataLength=" + this.c.length + ", errorDataLength=" + this.d.length + ", headers=" + this.e + ", exception=" + this.f + ", url=" + this.g + '}';
    }

    public Response(boolean z, int i, byte[] bArr, byte[] bArr2, Map<String, List<String>> map, Throwable th, String str) {
        Map mapA;
        this.a = z;
        this.b = i;
        this.c = bArr;
        this.d = bArr2;
        if (map == null) {
            mapA = Collections.emptyMap();
        } else {
            mapA = e.a(map);
        }
        this.e = mapA;
        this.f = th;
        this.g = str;
    }
}
