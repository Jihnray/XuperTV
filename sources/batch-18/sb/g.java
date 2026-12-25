package sb;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import kotlin.jvm.internal.k;
import me.l;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class g<V> extends HashMap<String, V> {
    public V b(String str) {
        V v;
        String strSubstring;
        if (str == null) {
            return null;
        }
        V v2 = (V) super.get(str);
        if (v2 != null) {
            return v2;
        }
        int iB = l.B(str, '?', 0, false, 6, null);
        if (iB > 0) {
            strSubstring = str.substring(0, iB);
            k.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            v = (V) super.get(strSubstring);
            if (v != null) {
                return v;
            }
        } else {
            v = v2;
            strSubstring = null;
        }
        for (String str2 : keySet()) {
            if (str2 != null && l.t(str2, "\\", false, 2, null)) {
                Pattern patternCompile = Pattern.compile(str2);
                if (patternCompile.matcher(str).find()) {
                    return (V) super.get(str2);
                }
                if (strSubstring != null && patternCompile.matcher(str).find()) {
                    return (V) super.get(str2);
                }
            }
        }
        return v;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ V remove(Object obj) {
        if (obj == null ? true : obj instanceof String) {
            return (V) h((String) obj);
        }
        return null;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj == null ? true : obj instanceof String) {
            return a((String) obj);
        }
        return false;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ V get(Object obj) {
        if (obj == null ? true : obj instanceof String) {
            return b((String) obj);
        }
        return null;
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj == null ? true : obj instanceof String) ? obj2 : e((String) obj, obj2);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if (obj == null ? true : obj instanceof String) {
            return i((String) obj, obj2);
        }
        return false;
    }

    public /* bridge */ boolean a(String str) {
        return super.containsKey(str);
    }

    public /* bridge */ Set<Map.Entry<String, Object>> c() {
        return super.entrySet();
    }

    public /* bridge */ Set<String> d() {
        return super.keySet();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* bridge */ Object e(String str, Object obj) {
        return super.getOrDefault(str, obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<String, V>> entrySet() {
        return (Set<Map.Entry<String, V>>) c();
    }

    public /* bridge */ int f() {
        return super.size();
    }

    public /* bridge */ Collection<Object> g() {
        return super.values();
    }

    public /* bridge */ Object h(String str) {
        return super.remove(str);
    }

    public /* bridge */ boolean i(String str, Object obj) {
        return super.remove(str, obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<String> keySet() {
        return d();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ int size() {
        return f();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Collection<V> values() {
        return (Collection<V>) g();
    }
}
