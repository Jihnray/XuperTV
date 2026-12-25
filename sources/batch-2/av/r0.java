package av;

import android.os.Handler;
import android.os.Looper;
import com.module.view.LeftkeybordView;
import core.request.result.AssetList;
import core.request.result.ResourceSearchResult;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-76c066f466f80a91fc50aa6040cd7a059c8b7b7d0853a33e3034b10dd66376bf */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class r0 {
    public static final Pattern a = Pattern.compile("\\p{InCombiningDiacriticalMarks}+");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Pattern f270b = Pattern.compile("[^a-z0-9]+");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Handler f271c = new Handler(Looper.getMainLooper());
    public static final WeakHashMap d = new WeakHashMap();
    public static final WeakHashMap e = new WeakHashMap();
    public static final Object f = new Object();
    public static final m0 g = new m0(0);
    public static final Object h = new Object();
    public static final m0 i = new m0(1);
    public static final Object j = new Object();
    public static final HashMap k = new HashMap();

    public static int a(ResourceSearchResult resourceSearchResult, List list) {
        return Math.max(resourceSearchResult != null ? resourceSearchResult.getTotalSize() : 0, list != null ? list.size() : 0);
    }

    public static int b(String str, String str2, int i2) {
        int length = str.length();
        int length2 = str2.length();
        if (Math.abs(length - length2) > i2) {
            return i2 + 1;
        }
        if (length == 0) {
            return length2;
        }
        if (length2 == 0) {
            return length;
        }
        int i3 = length2 + 1;
        int[] iArr = new int[i3];
        int[] iArr2 = new int[i3];
        int[] iArr3 = new int[i3];
        char c9 = 0;
        for (int i4 = 0; i4 <= length2; i4++) {
            iArr2[i4] = i4;
        }
        int[] iArr4 = iArr;
        int[] iArr5 = iArr2;
        int i5 = 1;
        while (i5 <= length) {
            iArr3[c9] = i5;
            char cCharAt = str.charAt(i5 - 1);
            int i6 = i5;
            for (int i7 = 1; i7 <= length2; i7++) {
                int i8 = i7 - 1;
                char cCharAt2 = str2.charAt(i8);
                int iMin = Math.min(Math.min(iArr5[i7] + 1, iArr3[i8] + 1), iArr5[i8] + (cCharAt == cCharAt2 ? 0 : 1));
                if (i5 > 1 && i7 > 1) {
                    int i9 = i7 - 2;
                    if (cCharAt == str2.charAt(i9) && str.charAt(i5 - 2) == cCharAt2) {
                        iMin = Math.min(iMin, iArr4[i9] + 1);
                    }
                }
                iArr3[i7] = iMin;
                if (iMin < i6) {
                    i6 = iMin;
                }
            }
            if (i6 > i2) {
                return i2 + 1;
            }
            i5++;
            int[] iArr6 = iArr5;
            iArr5 = iArr3;
            iArr3 = iArr4;
            iArr4 = iArr6;
            c9 = 0;
        }
        return iArr5[length2];
    }

    public static List c(String str, String str2, ResourceSearchResult resourceSearchResult) {
        int i2;
        String contentId;
        String strG = g(str);
        String[] strArrM = m(strG);
        List resourceList = resourceSearchResult != null ? resourceSearchResult.getResourceList() : null;
        if (resourceList != null && !resourceList.isEmpty()) {
            e(resourceList);
        }
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        if (resourceList != null) {
            int size = resourceList.size();
            i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                AssetList assetList = (AssetList) resourceList.get(i3);
                if (assetList != null && ((contentId = assetList.getContentId()) == null || contentId.isEmpty() || hashSet.add(contentId))) {
                    arrayList.add(new q0(assetList, Math.max(j(strG, strArrM, assetList), 60), i2));
                    i2++;
                }
            }
        } else {
            i2 = 0;
        }
        List listL = l(strG, 25, arrayList.isEmpty() ? 140 : 240);
        int size2 = listL.size();
        for (int i4 = 0; i4 < size2; i4++) {
            AssetList assetList2 = (AssetList) listL.get(i4);
            String contentId2 = assetList2.getContentId();
            if (contentId2 == null || contentId2.isEmpty() || hashSet.add(contentId2)) {
                arrayList.add(new q0(assetList2, j(strG, strArrM, assetList2), i2));
                i2++;
            }
        }
        Collections.sort(arrayList, new n0(0));
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size3 = arrayList.size();
        for (int i5 = 0; i5 < size3; i5++) {
            arrayList2.add(((q0) arrayList.get(i5)).a);
        }
        if (arrayList2.isEmpty() || strG.isEmpty()) {
            return arrayList2;
        }
        int iA = a(resourceSearchResult, arrayList2);
        synchronized (h) {
            i.put(strG, new p0(new ArrayList(arrayList2), iA, System.currentTimeMillis()));
        }
        return arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0094 */
    public static String d(String str, String str2, ResourceSearchResult resourceSearchResult) {
        String strSubstring;
        if (str != null && (resourceSearchResult == null || resourceSearchResult.getResourceList() == null || resourceSearchResult.getResourceList().isEmpty())) {
            String strG = g(str);
            if (strG.length() >= 3) {
                synchronized (j) {
                    try {
                        HashMap map = k;
                        if (map.containsKey(strG)) {
                            return null;
                        }
                        if (!str.trim().equalsIgnoreCase(strG) && !strG.equals(str2)) {
                            map.put(strG, strG);
                            return strG;
                        }
                        String[] strArrM = m(strG);
                        if (strArrM.length >= 2) {
                            strSubstring = strArrM[0];
                            for (int i2 = 1; i2 < strArrM.length; i2++) {
                                if (strArrM[i2].length() > strSubstring.length()) {
                                    strSubstring = strArrM[i2];
                                }
                            }
                            if (strSubstring.length() < 4 || strSubstring.equals(strG)) {
                                strSubstring = null;
                            }
                        } else if (strG.length() >= 5) {
                            strSubstring = strG.substring(0, strG.length() >= 7 ? strG.length() - 2 : strG.length() - 1);
                        } else {
                            strSubstring = null;
                        }
                        if (strSubstring == null || strSubstring.equals(strG) || !l(strG, 5, 220).isEmpty()) {
                            return null;
                        }
                        k.put(strG, strSubstring);
                        return strSubstring;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        return null;
    }

    public static void e(List list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        synchronized (f) {
            try {
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    AssetList assetList = (AssetList) list.get(i2);
                    if (assetList != null) {
                        String contentId = assetList.getContentId();
                        String name = assetList.getName();
                        if (contentId != null && !contentId.isEmpty() && name != null && !name.isEmpty()) {
                            g.put(contentId, new o0(assetList));
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean f(String str, String str2) {
        if (str == null || str.trim().isEmpty()) {
            return true;
        }
        if (str2 != null) {
            String strG = g(str);
            String strG2 = g(str2);
            if (!strG.equals(strG2)) {
                synchronized (j) {
                    try {
                        String str3 = (String) k.get(strG);
                        return str3 == null || !g(str3).equals(strG2);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        return false;
    }

    public static String g(String str) {
        if (str == null) {
            return "";
        }
        String strTrim = str.trim();
        if (strTrim.isEmpty()) {
            return "";
        }
        return f270b.matcher(a.matcher(Normalizer.normalize(strTrim, Normalizer.Form.NFD)).replaceAll("").toLowerCase(Locale.ROOT)).replaceAll(" ").trim();
    }

    public static void h(LeftkeybordView leftkeybordView, String str) {
        if (leftkeybordView == null) {
            return;
        }
        try {
            Runnable runnable = (Runnable) d.remove(leftkeybordView);
            if (runnable != null) {
                f271c.removeCallbacks(runnable);
            }
            WeakHashMap weakHashMap = e;
            if (str == null || str.isEmpty()) {
                weakHashMap.remove(leftkeybordView);
            } else {
                weakHashMap.put(leftkeybordView, str);
            }
        } catch (Throwable unused) {
        }
    }

    public static void i(LeftkeybordView leftkeybordView, CharSequence charSequence) {
        if (leftkeybordView == null) {
            return;
        }
        try {
            WeakHashMap weakHashMap = d;
            Runnable runnable = (Runnable) weakHashMap.remove(leftkeybordView);
            Handler handler = f271c;
            if (runnable != null) {
                handler.removeCallbacks(runnable);
            }
            String strTrim = charSequence == null ? "" : charSequence.toString().trim();
            boolean zIsEmpty = strTrim.isEmpty();
            WeakHashMap weakHashMap2 = e;
            if (zIsEmpty) {
                weakHashMap2.remove(leftkeybordView);
                ee.l textChangeListener = leftkeybordView.getTextChangeListener();
                if (textChangeListener != null) {
                    textChangeListener.invoke("");
                    return;
                }
                return;
            }
            if (strTrim.equals((String) weakHashMap2.get(leftkeybordView))) {
                return;
            }
            long j2 = strTrim.length() <= 1 ? 360L : 240L;
            o oVar = new o(leftkeybordView, strTrim, 1);
            weakHashMap.put(leftkeybordView, oVar);
            handler.postDelayed(oVar, j2);
        } catch (Throwable unused) {
        }
    }

    public static int j(String str, String[] strArr, AssetList assetList) {
        if (str.isEmpty()) {
            return 0;
        }
        String contentId = assetList.getContentId();
        if (contentId != null) {
            synchronized (f) {
                try {
                    o0 o0Var = (o0) g.get(contentId);
                    if (o0Var != null) {
                        return k(str, strArr, o0Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return k(str, strArr, new o0(assetList));
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0050 */
    public static int k(String str, String[] strArr, o0 o0Var) {
        int iMax;
        int iB;
        int iB2;
        String str2;
        char c9;
        String str3 = o0Var.f260b;
        String str4 = o0Var.f;
        String str5 = o0Var.e;
        String[] strArr2 = o0Var.f261c;
        String str6 = o0Var.d;
        int i2 = 0;
        if (str3.isEmpty()) {
            iMax = 0;
            break;
        }
        if (str3.equals(str)) {
            iMax = 1000;
        } else if (!str3.startsWith(str)) {
            int i3 = 0;
            while (true) {
                if (i3 >= strArr2.length) {
                    if (!str3.contains(str)) {
                        iMax = 0;
                        break;
                    }
                    iMax = Math.max(0, 320);
                    break;
                }
                if (strArr2[i3].startsWith(str)) {
                    iMax = Math.max(0, 540);
                    break;
                }
                i3++;
            }
        } else {
            iMax = Math.max(0, 740);
        }
        if (!str6.isEmpty() && iMax < 900) {
            if (str6.equals(str)) {
                iMax = Math.max(iMax, 920);
            } else if (str6.startsWith(str)) {
                iMax = Math.max(iMax, 660);
            } else if (str6.contains(str)) {
                iMax = Math.max(iMax, 260);
            }
        }
        int i4 = 3;
        int i5 = 4;
        if (strArr.length > 0 && strArr2.length > 0) {
            int i6 = 0;
            int i7 = 0;
            int i8 = 0;
            while (i6 < strArr.length) {
                String str7 = strArr[i6];
                if (str7.isEmpty()) {
                    str2 = str6;
                } else {
                    while (true) {
                        if (i2 >= strArr2.length) {
                            if (str7.length() < i4 || (!str3.contains(str7) && (str6.isEmpty() || !str6.contains(str7)))) {
                                if (str7.length() < i5) {
                                    str2 = str6;
                                    c9 = 0;
                                    break;
                                }
                                int i9 = str7.length() >= 7 ? 2 : 1;
                                int i10 = 0;
                                while (true) {
                                    if (i10 >= strArr2.length) {
                                        str2 = str6;
                                        c9 = 0;
                                        break;
                                    }
                                    String str8 = strArr2[i10];
                                    if (Math.abs(str8.length() - str7.length()) > i9) {
                                        str2 = str6;
                                        if (str8.length() > str7.length() && str8.length() >= 4 && b(str7, str8.substring(0, Math.min(str8.length(), str7.length() + 1)), i9) <= i9) {
                                            c9 = 1;
                                            break;
                                        }
                                        i10++;
                                        str6 = str2;
                                    } else {
                                        str2 = str6;
                                        if (b(str7, str8, i9) <= i9) {
                                            c9 = 1;
                                            break;
                                        }
                                        i10++;
                                        str6 = str2;
                                    }
                                }
                            }
                        } else if (!strArr2[i2].startsWith(str7)) {
                            i2++;
                            continue;
                        }
                        str2 = str6;
                        c9 = 2;
                        break;
                    }
                    if (c9 == 2) {
                        i7++;
                    } else if (c9 == 1) {
                        i8++;
                    }
                }
                i6++;
                str6 = str2;
                i2 = 0;
                i4 = 3;
                i5 = 4;
            }
            if (i7 + i8 == strArr.length) {
                iMax = i7 == strArr.length ? Math.max(iMax, strArr.length > 1 ? 480 : 420) : Math.max(iMax, (i7 * 45) + 230);
            } else if (strArr.length >= 2 && i7 >= strArr.length - 1) {
                iMax = Math.max(iMax, 190);
            }
        }
        if (iMax < 240 && str.length() >= 4 && !str3.isEmpty()) {
            String strReplace = str.replace(" ", "");
            String strReplace2 = str3.replace(" ", "");
            int i11 = strReplace.length() >= 7 ? 2 : 1;
            int iMin = Math.min(strReplace2.length(), strReplace.length() + i11);
            if (iMin >= 4 && (iB2 = b(strReplace, strReplace2.substring(0, iMin), i11)) <= i11) {
                iMax = Math.max(iMax, iB2 != 1 ? 175 : 240);
            }
            if (iMax < 200) {
                int iMax2 = 0;
                for (String str9 : strArr2) {
                    if (str9.length() >= 4 && Math.abs(str9.length() - strReplace.length()) <= i11 && (iB = b(strReplace, str9, i11)) <= i11) {
                        iMax2 = Math.max(iMax2, iB == 1 ? 220 : 160);
                    }
                }
                if (iMax2 > iMax) {
                    iMax = iMax2;
                }
            }
        }
        if (iMax < 180 && str.length() >= 3) {
            if (!str5.isEmpty() && str5.contains(str)) {
                iMax = Math.max(iMax, 175);
            } else if (!str4.isEmpty() && str4.contains(str)) {
                iMax = Math.max(iMax, 145);
            }
        }
        if (iMax == 0) {
            return 0;
        }
        float f2 = o0Var.g;
        return (f2 <= 0.0f || f2 > 10.0f) ? iMax : Math.round(f2 * 6.0f) + iMax;
    }

    public static List l(String str, int i2, int i3) {
        int i4;
        if (str == null || str.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        String[] strArrM = m(str);
        ArrayList arrayList = new ArrayList();
        synchronized (f) {
            try {
                int i5 = 0;
                for (o0 o0Var : g.values()) {
                    int iK = k(str, strArrM, o0Var);
                    if (iK >= i3) {
                        arrayList.add(new q0(o0Var.a, iK, i5));
                        i5++;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (arrayList.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        Collections.sort(arrayList, new n0(1));
        int iMin = Math.min(i2, arrayList.size());
        ArrayList arrayList2 = new ArrayList(iMin);
        for (i4 = 0; i4 < iMin; i4++) {
            arrayList2.add(((q0) arrayList.get(i4)).a);
        }
        return arrayList2;
    }

    public static String[] m(String str) {
        return (str == null || str.isEmpty()) ? new String[0] : str.split(" ");
    }

    public static boolean n(qc.i iVar, String str) {
        p0 p0Var;
        if (iVar == null || str == null) {
            return false;
        }
        String strG = g(str);
        if (strG.isEmpty()) {
            return false;
        }
        synchronized (j) {
            k.remove(strG);
        }
        synchronized (h) {
            try {
                m0 m0Var = i;
                p0Var = (p0) m0Var.get(strG);
                if (p0Var == null) {
                    p0Var = null;
                } else if (System.currentTimeMillis() - p0Var.f265c > 600000 || p0Var.a.isEmpty()) {
                    m0Var.remove(strG);
                    p0Var = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        try {
            if (p0Var != null) {
                iVar.b();
                iVar.t(new ArrayList(p0Var.a), p0Var.f264b);
                return true;
            }
            List listL = l(strG, 25, 180);
            if (listL.isEmpty()) {
                return false;
            }
            iVar.b();
            iVar.t(listL, listL.size());
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean o(qc.i iVar, String str) {
        if (iVar != null && str != null) {
            String strG = g(str);
            if (strG.isEmpty()) {
                return false;
            }
            List listL = l(strG, 25, 160);
            if (!listL.isEmpty()) {
                try {
                    iVar.b();
                    iVar.t(listL, listL.size());
                    return true;
                } catch (Throwable unused) {
                }
            }
        }
        return false;
    }
}
