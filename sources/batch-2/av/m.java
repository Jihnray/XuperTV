package av;

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-76c066f466f80a91fc50aa6040cd7a059c8b7b7d0853a33e3034b10dd66376bf */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class m {
    public static final Object a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f248b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HashMap f249c = new HashMap();
    public static final HashMap d = new HashMap();
    public static String e = null;
    public static String f = null;

    public static void a(String str) {
        JSONArray jSONArrayOptJSONArray;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("data");
            if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("favoriteList")) != null) {
                synchronized (a) {
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        try {
                            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
                            if (jSONObjectOptJSONObject2 != null) {
                                String strOptString = jSONObjectOptJSONObject2.optString("contentId", "");
                                long jOptLong = jSONObjectOptJSONObject2.optLong("favoriteId", -1L);
                                if (jOptLong <= 0) {
                                    jOptLong = jSONObjectOptJSONObject2.optLong("id", -1L);
                                }
                                if (jOptLong > 0 && !TextUtils.isEmpty(strOptString)) {
                                    f249c.put(String.valueOf(jOptLong), strOptString);
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void b(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str2).optJSONObject("data");
            if (jSONObjectOptJSONObject == null) {
                return;
            }
            long jOptLong = jSONObjectOptJSONObject.optLong("subscribeId", -1L);
            if (jOptLong > 0) {
                synchronized (f248b) {
                    try {
                        d.put(String.valueOf(jOptLong), str);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void c(String str) {
        JSONArray jSONArrayOptJSONArray;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("data");
            if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("subscribeList")) != null) {
                synchronized (f248b) {
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        try {
                            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
                            if (jSONObjectOptJSONObject2 != null) {
                                String strOptString = jSONObjectOptJSONObject2.optString("contentId", "");
                                long jOptLong = jSONObjectOptJSONObject2.optLong("subscribeId", -1L);
                                if (jOptLong > 0 && !TextUtils.isEmpty(strOptString)) {
                                    d.put(String.valueOf(jOptLong), strOptString);
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void d(Context context, String str, String str2, g gVar) {
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || n.P(context)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str2);
            String strOptString = jSONObject.optString("userId", "");
            String strOptString2 = jSONObject.optString("userToken", "");
            if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                if (str.endsWith("getFavorite")) {
                    m(context, strOptString, strOptString2, gVar);
                    return;
                }
                if (str.endsWith("getSubscribe")) {
                    n(context, strOptString, strOptString2, gVar);
                } else if (str.endsWith("getItemData")) {
                    m(context, strOptString, strOptString2, gVar);
                    n(context, strOptString, strOptString2, gVar);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void e(Context context, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("contentId", "");
            String strOptString2 = jSONObject.optString("type", "");
            if (!TextUtils.isEmpty(strOptString)) {
                b(strOptString, str2);
            }
            if (h(str2) && !TextUtils.isEmpty(strOptString)) {
                synchronized (f248b) {
                    try {
                        JSONObject jSONObjectJ = j(context, "sub_items");
                        jSONObjectJ.put(strOptString, strOptString2);
                        p(context, "sub_items", jSONObjectJ);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void f(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("delList");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
                String strOptString = jSONObject.optString("type", "");
                synchronized (a) {
                    try {
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                            String strOptString2 = jSONArrayOptJSONArray.optString(i, "");
                            if (!TextUtils.isEmpty(strOptString2)) {
                                linkedHashSet.add(strOptString2);
                                String str2 = (String) f249c.get(strOptString2);
                                if (!TextUtils.isEmpty(str2)) {
                                    linkedHashSet.add(str2);
                                }
                            }
                        }
                        if (linkedHashSet.isEmpty()) {
                            return;
                        }
                        JSONObject jSONObjectJ = j(context, "fav_buckets");
                        if (!k(jSONObjectJ, linkedHashSet, strOptString) && !TextUtils.isEmpty(strOptString)) {
                            k(jSONObjectJ, linkedHashSet, "");
                        }
                        p(context, "fav_buckets", jSONObjectJ);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void g(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(str).optJSONArray("delList");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
                synchronized (f248b) {
                    try {
                        JSONObject jSONObjectJ = j(context, "sub_items");
                        boolean z = false;
                        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                            String strOptString = jSONArrayOptJSONArray.optString(i, "");
                            if (!TextUtils.isEmpty(strOptString)) {
                                if (jSONObjectJ.has(strOptString)) {
                                    jSONObjectJ.remove(strOptString);
                                    z = true;
                                }
                                String str2 = (String) d.get(strOptString);
                                if (!TextUtils.isEmpty(str2) && jSONObjectJ.has(str2)) {
                                    jSONObjectJ.remove(str2);
                                    z = true;
                                }
                            }
                        }
                        if (z) {
                            p(context, "sub_items", jSONObjectJ);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static boolean h(String str) {
        try {
            String strOptString = new JSONObject(str).optString("returnCode", "");
            return "0".equals(strOptString) || "0000".equals(strOptString);
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void i(Context context, String str, String str2, String str3) {
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str3) || n.P(context)) {
            return;
        }
        if (!str.endsWith("addFavorite")) {
            if (str.endsWith("delFavorite")) {
                f(context, str2);
                return;
            }
            if (str.endsWith("getFavorite")) {
                a(str3);
                return;
            }
            if (str.endsWith("addSubscribe")) {
                e(context, str2, str3);
                return;
            } else if (str.endsWith("delSubscribe")) {
                g(context, str2);
                return;
            } else {
                if (str.endsWith("getSubscribe")) {
                    c(str3);
                    return;
                }
                return;
            }
        }
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        a(str3);
        if (h(str3)) {
            try {
                JSONObject jSONObject = new JSONObject(str2);
                String strOptString = jSONObject.optString("type", "");
                String strOptString2 = jSONObject.optString("blFlag", "0");
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("contentIdList");
                if (!TextUtils.isEmpty(strOptString) && jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(strOptString);
                    sb.append("|");
                    if (TextUtils.isEmpty(strOptString2)) {
                        strOptString2 = "0";
                    }
                    sb.append(strOptString2);
                    String string = sb.toString();
                    synchronized (a) {
                        try {
                            JSONObject jSONObjectJ = j(context, "fav_buckets");
                            LinkedHashSet linkedHashSet = new LinkedHashSet(o(jSONObjectJ.optJSONArray(string)));
                            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                                String strOptString3 = jSONArrayOptJSONArray.optString(i, "");
                                if (!TextUtils.isEmpty(strOptString3)) {
                                    linkedHashSet.add(strOptString3);
                                }
                            }
                            JSONArray jSONArray = new JSONArray();
                            Iterator it = linkedHashSet.iterator();
                            while (it.hasNext()) {
                                jSONArray.put((String) it.next());
                            }
                            jSONObjectJ.put(string, jSONArray);
                            p(context, "fav_buckets", jSONObjectJ);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static JSONObject j(Context context, String str) {
        try {
            String string = context.getSharedPreferences("x5_fav_vault", 0).getString(str, "");
            if (!TextUtils.isEmpty(string)) {
                return new JSONObject(string);
            }
        } catch (Throwable unused) {
        }
        return new JSONObject();
    }

    public static boolean k(JSONObject jSONObject, LinkedHashSet linkedHashSet, String str) {
        ArrayList arrayList = new ArrayList();
        Iterator<String> itKeys = jSONObject.keys();
        int i = 0;
        boolean z = false;
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!TextUtils.isEmpty(str)) {
                int iIndexOf = next.indexOf(124);
                if (!str.equals(iIndexOf >= 0 ? next.substring(0, iIndexOf) : next)) {
                }
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(next);
            if (jSONArrayOptJSONArray != null) {
                JSONArray jSONArray = new JSONArray();
                for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                    String strOptString = jSONArrayOptJSONArray.optString(i2, "");
                    if (!TextUtils.isEmpty(strOptString) && !linkedHashSet.contains(strOptString)) {
                        jSONArray.put(strOptString);
                    } else if (linkedHashSet.contains(strOptString)) {
                        z = true;
                    }
                }
                try {
                    if (jSONArray.length() == 0) {
                        arrayList.add(next);
                    } else {
                        jSONObject.put(next, jSONArray);
                    }
                } catch (Throwable unused) {
                }
            }
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            jSONObject.remove((String) obj);
        }
        return z;
    }

    public static String l(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str3)) {
            return str;
        }
        if (str3.startsWith("/")) {
            str3 = str3.substring(1);
        }
        if (!TextUtils.isEmpty(str2)) {
            if (str2.startsWith("/")) {
                str2 = str2.substring(1);
            }
            int iLastIndexOf = str.lastIndexOf(str2);
            if (iLastIndexOf >= 0) {
                return str.substring(0, iLastIndexOf) + str3 + str.substring(str2.length() + iLastIndexOf);
            }
        }
        int iLastIndexOf2 = str.lastIndexOf("api/");
        return iLastIndexOf2 >= 0 ? str.substring(0, iLastIndexOf2).concat(str3) : str;
    }

    public static void m(Context context, String str, String str2, g gVar) {
        synchronized (a) {
            try {
                if (str.equals(e)) {
                    return;
                }
                JSONObject jSONObjectJ = j(context, "fav_buckets");
                if (jSONObjectJ.length() == 0) {
                    e = str;
                    return;
                }
                Iterator<String> itKeys = jSONObjectJ.keys();
                boolean z = false;
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    JSONArray jSONArrayOptJSONArray = jSONObjectJ.optJSONArray(next);
                    if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
                        int iIndexOf = next.indexOf(124);
                        String strSubstring = iIndexOf >= 0 ? next.substring(0, iIndexOf) : next;
                        String strSubstring2 = iIndexOf >= 0 ? next.substring(iIndexOf + 1) : "0";
                        if (!TextUtils.isEmpty(strSubstring)) {
                            ArrayList arrayListO = o(jSONArrayOptJSONArray);
                            int i = 0;
                            while (i < arrayListO.size()) {
                                int i2 = i + 25;
                                int iMin = Math.min(arrayListO.size(), i2);
                                JSONArray jSONArray = new JSONArray();
                                while (i < iMin) {
                                    jSONArray.put(arrayListO.get(i));
                                    i++;
                                }
                                try {
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("type", strSubstring);
                                    jSONObject.put("contentIdList", jSONArray);
                                    jSONObject.put("userToken", str2);
                                    jSONObject.put("userId", str);
                                    jSONObject.put("blFlag", TextUtils.isEmpty(strSubstring2) ? "0" : strSubstring2);
                                    String strA = gVar.a("api/portalCore/v2/addFavorite", jSONObject.toString());
                                    if (strA == null) {
                                        z = true;
                                    } else {
                                        a(strA);
                                    }
                                } catch (Throwable unused) {
                                }
                                i = i2;
                            }
                        }
                    }
                }
                if (!z) {
                    e = str;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void n(Context context, String str, String str2, g gVar) {
        synchronized (f248b) {
            try {
                if (str.equals(f)) {
                    return;
                }
                JSONObject jSONObjectJ = j(context, "sub_items");
                if (jSONObjectJ.length() == 0) {
                    f = str;
                    return;
                }
                Iterator<String> itKeys = jSONObjectJ.keys();
                boolean z = false;
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    String strOptString = jSONObjectJ.optString(next, "");
                    if (!TextUtils.isEmpty(next)) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("userToken", str2);
                            jSONObject.put("userId", str);
                            jSONObject.put("type", strOptString);
                            jSONObject.put("contentId", next);
                            String strA = gVar.a("api/portalCore/addSubscribe", jSONObject.toString());
                            if (strA == null) {
                                z = true;
                            } else {
                                b(next, strA);
                            }
                        } catch (Throwable unused) {
                        }
                    }
                }
                if (!z) {
                    f = str;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static ArrayList o(JSONArray jSONArray) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                String strOptString = jSONArray.optString(i, "");
                if (!TextUtils.isEmpty(strOptString)) {
                    linkedHashSet.add(strOptString);
                }
            }
        }
        return new ArrayList(linkedHashSet);
    }

    public static void p(Context context, String str, JSONObject jSONObject) {
        try {
            context.getSharedPreferences("x5_fav_vault", 0).edit().putString(str, jSONObject.toString()).apply();
        } catch (Throwable unused) {
        }
    }
}
