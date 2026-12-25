package f5;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class b {
    private final Map<String, String> a = new HashMap();
    private final int b;
    private final int c;

    public synchronized Map<String, String> a() {
        return Collections.unmodifiableMap(new HashMap(this.a));
    }

    public synchronized boolean d(String str, String str2) {
        String strB = b(str);
        if (this.a.size() >= this.b && !this.a.containsKey(strB)) {
            b5.f.f().k("Ignored entry \"" + str + "\" when adding custom keys. Maximum allowable: " + this.b);
            return false;
        }
        String strC = c(str2, this.c);
        if (e5.g.A(this.a.get(strB), strC)) {
            return false;
        }
        Map<String, String> map = this.a;
        if (str2 == null) {
            strC = "";
        }
        map.put(strB, strC);
        return true;
    }

    public synchronized void e(Map<String, String> map) {
        int i8 = 0;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String strB = b(entry.getKey());
            if (this.a.size() < this.b || this.a.containsKey(strB)) {
                String value = entry.getValue();
                this.a.put(strB, value == null ? "" : c(value, this.c));
            } else {
                i8++;
            }
        }
        if (i8 > 0) {
            b5.f.f().k("Ignored " + i8 + " entries when adding custom keys. Maximum allowable: " + this.b);
        }
    }

    private String b(String str) {
        if (str != null) {
            return c(str, this.c);
        }
        throw new IllegalArgumentException("Custom attribute key must not be null.");
    }

    public static String c(String str, int i8) {
        if (str == null) {
            return str;
        }
        String strTrim = str.trim();
        return strTrim.length() > i8 ? strTrim.substring(0, i8) : strTrim;
    }

    public b(int i8, int i9) {
        this.b = i8;
        this.c = i9;
    }
}
