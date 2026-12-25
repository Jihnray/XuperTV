package io.appmetrica.analytics.coreapi.internal.event;

import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public interface CounterReportApi {
    int getBytesTruncated();

    int getCustomType();

    Map<String, byte[]> getExtras();

    String getName();

    int getType();

    String getValue();

    byte[] getValueBytes();

    void setBytesTruncated(int i);

    void setCustomType(int i);

    void setExtras(Map<String, byte[]> map);

    void setName(String str);

    void setType(int i);

    void setValue(String str);

    void setValueBytes(byte[] bArr);
}
