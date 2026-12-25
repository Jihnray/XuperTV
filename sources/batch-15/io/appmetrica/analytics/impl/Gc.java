package io.appmetrica.analytics.impl;

import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Gc extends HashMap {
    public int a;

    public Gc() {
        this.a = 0;
    }

    public Gc(String str) {
        super(hb.d(str));
        this.a = 0;
        for (String str2 : keySet()) {
            String str3 = (String) get(str2);
            this.a = str2.length() + (str3 == null ? 0 : str3.length()) + this.a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final String put(String str, String str2) {
        if (containsKey(str)) {
            int length = 0;
            if (str2 == null) {
                if (containsKey(str)) {
                    String str3 = (String) get(str);
                    int i = this.a;
                    int length2 = str.length();
                    if (str3 != null) {
                        length = str3.length();
                    }
                    this.a = i - (length2 + length);
                }
                return (String) super.remove(str);
            }
            String str4 = (String) get(str);
            int i2 = this.a;
            int length3 = str2.length();
            if (str4 != null) {
                length = str4.length();
            }
            this.a = (length3 - length) + i2;
            return (String) super.put(str, str2);
        }
        if (str2 != null) {
            this.a = str2.length() + str.length() + this.a;
            return (String) super.put(str, str2);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        int length;
        if (containsKey(obj)) {
            String str = (String) get(obj);
            int i = this.a;
            int length2 = ((String) obj).length();
            if (str == null) {
                length = 0;
            } else {
                length = str.length();
            }
            this.a = i - (length2 + length);
        }
        return (String) super.remove(obj);
    }
}
