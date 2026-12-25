package r4;

import android.os.Bundle;
import java.util.EnumMap;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b {
    public static final b b = new b(null, null);
    private final EnumMap a;

    public b(Boolean bool, Boolean bool2) {
        EnumMap enumMap = new EnumMap(a.class);
        this.a = enumMap;
        enumMap.put(a.AD_STORAGE, bool);
        enumMap.put(a.ANALYTICS_STORAGE, bool2);
    }

    public static boolean j(int i, int i2) {
        return i <= i2;
    }

    private static Boolean n(String str) {
        if (str == null) {
            return null;
        }
        if (str.equals("granted")) {
            return Boolean.TRUE;
        }
        if (str.equals("denied")) {
            return Boolean.FALSE;
        }
        return null;
    }

    public final boolean l(b bVar, a... aVarArr) {
        for (a aVar : aVarArr) {
            Boolean bool = (Boolean) this.a.get(aVar);
            Boolean bool2 = (Boolean) bVar.a.get(aVar);
            Boolean bool3 = Boolean.FALSE;
            if (bool == bool3 && bool2 != bool3) {
                return true;
            }
        }
        return false;
    }

    public static b a(Bundle bundle) {
        if (bundle == null) {
            return b;
        }
        EnumMap enumMap = new EnumMap(a.class);
        for (a aVar : a.values()) {
            enumMap.put(aVar, n(bundle.getString(aVar.a)));
        }
        return new b(enumMap);
    }

    public static b b(String str) {
        EnumMap enumMap = new EnumMap(a.class);
        if (str != null) {
            int i = 0;
            while (true) {
                a[] aVarArr = a.d;
                int length = aVarArr.length;
                if (i >= 2) {
                    break;
                }
                a aVar = aVarArr[i];
                int i2 = i + 2;
                if (i2 < str.length()) {
                    char cCharAt = str.charAt(i2);
                    Boolean bool = null;
                    if (cCharAt != '-') {
                        if (cCharAt == '0') {
                            bool = Boolean.FALSE;
                        } else if (cCharAt == '1') {
                            bool = Boolean.TRUE;
                        }
                    }
                    enumMap.put(aVar, bool);
                }
                i++;
            }
        }
        return new b(enumMap);
    }

    static final int m(Boolean bool) {
        if (bool == null) {
            return 0;
        }
        return bool.booleanValue() ? 1 : 2;
    }

    public final b c(b bVar) {
        EnumMap enumMap = new EnumMap(a.class);
        for (a aVar : a.values()) {
            Boolean boolValueOf = (Boolean) this.a.get(aVar);
            Boolean bool = (Boolean) bVar.a.get(aVar);
            if (boolValueOf == null) {
                boolValueOf = bool;
            } else if (bool != null) {
                boolValueOf = Boolean.valueOf(boolValueOf.booleanValue() && bool.booleanValue());
            }
            enumMap.put(aVar, boolValueOf);
        }
        return new b(enumMap);
    }

    public final b d(b bVar) {
        EnumMap enumMap = new EnumMap(a.class);
        for (a aVar : a.values()) {
            Boolean bool = (Boolean) this.a.get(aVar);
            if (bool == null) {
                bool = (Boolean) bVar.a.get(aVar);
            }
            enumMap.put(aVar, bool);
        }
        return new b(enumMap);
    }

    public final Boolean e() {
        return (Boolean) this.a.get(a.AD_STORAGE);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        for (a aVar : a.values()) {
            if (m((Boolean) this.a.get(aVar)) != m((Boolean) bVar.a.get(aVar))) {
                return false;
            }
        }
        return true;
    }

    public final Boolean f() {
        return (Boolean) this.a.get(a.ANALYTICS_STORAGE);
    }

    public final String h() {
        StringBuilder sb = new StringBuilder("G1");
        a[] aVarArr = a.d;
        int length = aVarArr.length;
        for (int i = 0; i < 2; i++) {
            Boolean bool = (Boolean) this.a.get(aVarArr[i]);
            sb.append(bool == null ? '-' : bool.booleanValue() ? '1' : '0');
        }
        return sb.toString();
    }

    public final int hashCode() {
        Iterator it = this.a.values().iterator();
        int iM = 17;
        while (it.hasNext()) {
            iM = (iM * 31) + m((Boolean) it.next());
        }
        return iM;
    }

    public final boolean i(a aVar) {
        Boolean bool = (Boolean) this.a.get(aVar);
        return bool == null || bool.booleanValue();
    }

    public final boolean k(b bVar) {
        return l(bVar, (a[]) this.a.keySet().toArray(new a[0]));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("settings: ");
        a[] aVarArrValues = a.values();
        int length = aVarArrValues.length;
        for (int i = 0; i < length; i++) {
            a aVar = aVarArrValues[i];
            if (i != 0) {
                sb.append(", ");
            }
            sb.append(aVar.name());
            sb.append("=");
            Boolean bool = (Boolean) this.a.get(aVar);
            if (bool == null) {
                sb.append("uninitialized");
            } else {
                sb.append(true != bool.booleanValue() ? "denied" : "granted");
            }
        }
        return sb.toString();
    }

    public static String g(Bundle bundle) {
        String string;
        for (a aVar : a.values()) {
            if (bundle.containsKey(aVar.a) && (string = bundle.getString(aVar.a)) != null && n(string) == null) {
                return string;
            }
        }
        return null;
    }

    public b(EnumMap enumMap) {
        EnumMap enumMap2 = new EnumMap(a.class);
        this.a = enumMap2;
        enumMap2.putAll(enumMap);
    }
}
