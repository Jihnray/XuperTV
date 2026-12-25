package m2;

import android.annotation.SuppressLint;
import android.os.Build;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import me.jessyan.autosize.BuildConfig;
import me.u;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class h {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static volatile boolean f32u;
    public static final h a = new h();
    private static final String b = h.class.getSimpleName();
    private static final String c = "2b494e53756c774c2f44465245733572";
    private static String d = "key_sn_token";
    private static String e = "key_device_id";
    private static String f = "key_sn_flag";
    private static String g = "key_preinstall_flag";
    private static String h = "key_user_id";
    private static String i = "key_user_identity";
    private static String j = "key_renew_flag";
    private static String k = "key_u";
    private static String l = "key_p";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static String f28m = "key_v";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static String f29n = "key_t";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static String f30o = "key_c";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static String f31p = "key_b_t";
    private static String q = "key_n_bt";

    @SuppressLint({"SdCardPath"})
    private static String r = "/sdcard/.properties";
    private static List<String> s = new ArrayList();
    private static final boolean t = true;
    private static final ConcurrentHashMap<String, Object> v = new ConcurrentHashMap<>();
    private static final Object w = new Object();

    static final class a extends kotlin.jvm.internal.l implements ee.l<String, Object> {
        public static final a e = new a();

        a() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Object invoke(String str) {
            kotlin.jvm.internal.k.f(str, "it");
            return new Object();
        }
    }

    private h() {
    }

    public final void resetCacheForRotation() {
        f32u = false;
        s.clear();
        v.clear();
        d = "key_sn_token";
        e = "key_device_id";
        f = "key_sn_flag";
        g = "key_preinstall_flag";
        k = "key_u";
        l = "key_p";
        f28m = "key_v";
        f29n = "key_t";
        f30o = "key_c";
        f31p = "key_b_t";
    }

    private final Object q(String str) {
        Object obj;
        if (Build.VERSION.SDK_INT >= 24) {
            ConcurrentHashMap<String, Object> concurrentHashMap = v;
            final a aVar = a.e;
            Object objComputeIfAbsent = concurrentHashMap.computeIfAbsent(str, new Function() { // from class: m2.g
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    return h.r(aVar, obj2);
                }
            });
            kotlin.jvm.internal.k.e(objComputeIfAbsent, "{\n            //computeI…}\n            }\n        }");
            return objComputeIfAbsent;
        }
        synchronized (w) {
            ConcurrentHashMap<String, Object> concurrentHashMap2 = v;
            Object obj2 = concurrentHashMap2.get(str);
            if (obj2 == null) {
                obj2 = new Object();
                concurrentHashMap2.put(str, obj2);
            }
            obj = obj2;
            kotlin.jvm.internal.k.e(obj, "fileLocks[path] ?: run {…newLock\n                }");
        }
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object r(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return lVar.invoke(obj);
    }

    private final Properties v(String str) throws Throwable {
        IOException e2;
        FileNotFoundException e3;
        Throwable th;
        Properties properties = new Properties();
        FileInputStream fileInputStream = null;
        try {
            try {
                if (!new File(str).exists()) {
                    return properties;
                }
                FileInputStream fileInputStream2 = new FileInputStream(str);
                try {
                    properties.load(fileInputStream2);
                    try {
                        fileInputStream2.close();
                    } catch (IOException e4) {
                        e4.printStackTrace();
                    }
                    return properties;
                } catch (FileNotFoundException e5) {
                    e3 = e5;
                    fileInputStream = fileInputStream2;
                } catch (IOException e6) {
                    e2 = e6;
                    fileInputStream = fileInputStream2;
                    e2.printStackTrace();
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException e7) {
                            e7.printStackTrace();
                        }
                    }
                    return properties;
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream = fileInputStream2;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException e8) {
                            e8.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (FileNotFoundException e9) {
            e3 = e9;
        } catch (IOException e10) {
            e2 = e10;
        }
        e3.printStackTrace();
        if (fileInputStream != null) {
            try {
                fileInputStream.close();
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }
        return properties;
    }

    public final void c(File file) {
        File[] fileArrListFiles;
        if (file == null || !file.exists()) {
            return;
        }
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length > 0) {
            for (File file2 : fileArrListFiles) {
                c(file2);
            }
        }
        file.delete();
    }

    public final String e() {
        return c;
    }

    public final String f() {
        return k;
    }

    public final String g() {
        return f29n;
    }

    public final String h() {
        return f30o;
    }

    public final String i() {
        return e;
    }

    public final String j() {
        return l;
    }

    public final String k() {
        return q;
    }

    public final String l() {
        return j;
    }

    public final String m() {
        return d;
    }

    public final String n() {
        return h;
    }

    public final String o() {
        return i;
    }

    public final String p() {
        return f28m;
    }

    public final void s() {
        if (f32u) {
            return;
        }
        String strE = c.e();
        kotlin.jvm.internal.k.e(strE, "getEnglishAppName()");
        String strM = u.m(strE, " ", BuildConfig.FLAVOR, false, 4, null);
        Locale locale = Locale.US;
        kotlin.jvm.internal.k.e(locale, "US");
        String lowerCase = strM.toLowerCase(locale);
        kotlin.jvm.internal.k.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        if (!u.h(lowerCase, "UniTV", true)) {
            d += '_' + lowerCase;
            e += '_' + lowerCase;
            f += '_' + lowerCase;
            g += '_' + lowerCase;
            k += '_' + lowerCase;
            l += '_' + lowerCase;
            f28m += '_' + lowerCase;
            f29n += '_' + lowerCase;
            f30o += '_' + lowerCase;
            f31p += '_' + lowerCase;
        }
        String strY = av.n.y();
        StringBuilder sb = new StringBuilder();
        sb.append(strY);
        String str = File.separator;
        sb.append(str);
        sb.append(".properties");
        r = sb.toString();
        s.add(strY + str + "Android" + str + ".config");
        List<String> list = s;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(strY);
        sb2.append(str);
        sb2.append(".config");
        list.add(sb2.toString());
        s.add(r);
        f32u = true;
    }

    public final String t(String str) throws Throwable {
        kotlin.jvm.internal.k.f(str, "key");
        Iterator<String> it = s.iterator();
        String strU = BuildConfig.FLAVOR;
        do {
            if (!it.hasNext()) {
                break;
            }
            strU = u(it.next(), str);
        } while (strU.length() == 0);
        if (!(strU.length() == 0)) {
            for (String str2 : s) {
                if (!new File(str2).exists()) {
                    y(str2, str, strU);
                }
            }
        }
        return strU;
    }

    public final String u(String str, String str2) throws Throwable {
        Exception e2;
        Throwable th;
        kotlin.jvm.internal.k.f(str, "path");
        kotlin.jvm.internal.k.f(str2, "key");
        Properties properties = new Properties();
        FileInputStream fileInputStream = null;
        try {
            try {
                if (!new File(str).exists()) {
                    return BuildConfig.FLAVOR;
                }
                FileInputStream fileInputStream2 = new FileInputStream(str);
                try {
                    properties.load(fileInputStream2);
                    String property = properties.getProperty(str2, BuildConfig.FLAVOR);
                    kotlin.jvm.internal.k.e(property, "properties.getProperty(key, \"\")");
                    String strB = b(property);
                    try {
                        fileInputStream2.close();
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                    return strB;
                } catch (Exception e4) {
                    e2 = e4;
                    fileInputStream = fileInputStream2;
                    e2.printStackTrace();
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (Exception e5) {
                            e5.printStackTrace();
                        }
                    }
                    return BuildConfig.FLAVOR;
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream = fileInputStream2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e6) {
            e2 = e6;
        }
        if (fileInputStream != null) {
            try {
                fileInputStream.close();
            } catch (Exception e7) {
                e7.printStackTrace();
            }
        }
        throw th;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00a3 */
    /* JADX WARN: Code duplicated, block: B:53:0x00a8 */
    /* JADX WARN: Code duplicated, block: B:55:0x00ad */
    public final String w(String str) throws Throwable {
        Throwable th;
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader;
        Exception e2;
        kotlin.jvm.internal.k.f(str, "tag");
        StringBuilder sb = new StringBuilder();
        File file = new File("/system/etc/.UCERT");
        if (!file.isDirectory()) {
            FileInputStream fileInputStream = null;
            try {
                FileInputStream fileInputStream2 = new FileInputStream(file);
                try {
                    inputStreamReader = new InputStreamReader(fileInputStream2);
                    try {
                        bufferedReader = new BufferedReader(inputStreamReader);
                        try {
                            if (kotlin.jvm.internal.k.a(str, "metadata")) {
                                String line = bufferedReader.readLine();
                                kotlin.jvm.internal.k.e(line, "it");
                                if (line != null) {
                                    sb.append(line);
                                }
                            } else if (kotlin.jvm.internal.k.a(str, "signdata")) {
                                kotlin.jvm.internal.k.e(bufferedReader.readLine(), "it");
                                String line2 = bufferedReader.readLine();
                                kotlin.jvm.internal.k.e(line2, "it");
                                if (line2 != null) {
                                    sb.append(line2);
                                }
                            }
                            fileInputStream2.close();
                            inputStreamReader.close();
                        } catch (Exception e3) {
                            e2 = e3;
                            fileInputStream = fileInputStream2;
                            try {
                                e2.printStackTrace();
                                if (fileInputStream != null) {
                                    fileInputStream.close();
                                }
                                if (inputStreamReader != null) {
                                    inputStreamReader.close();
                                }
                                if (bufferedReader != null) {
                                }
                                String string = sb.toString();
                                kotlin.jvm.internal.k.e(string, "sb.toString()");
                                return string;
                            } catch (Throwable th2) {
                                th = th2;
                                if (fileInputStream != null) {
                                    fileInputStream.close();
                                }
                                if (inputStreamReader != null) {
                                    inputStreamReader.close();
                                }
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            fileInputStream = fileInputStream2;
                            if (fileInputStream != null) {
                                fileInputStream.close();
                            }
                            if (inputStreamReader != null) {
                                inputStreamReader.close();
                            }
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            throw th;
                        }
                    } catch (Exception e4) {
                        e2 = e4;
                        bufferedReader = null;
                    } catch (Throwable th4) {
                        th = th4;
                        bufferedReader = null;
                    }
                } catch (Exception e5) {
                    e2 = e5;
                    inputStreamReader = null;
                    bufferedReader = null;
                } catch (Throwable th5) {
                    th = th5;
                    inputStreamReader = null;
                    bufferedReader = null;
                }
            } catch (Exception e6) {
                e2 = e6;
                inputStreamReader = null;
                bufferedReader = null;
            } catch (Throwable th6) {
                th = th6;
                inputStreamReader = null;
                bufferedReader = null;
            }
            bufferedReader.close();
        }
        String string2 = sb.toString();
        kotlin.jvm.internal.k.e(string2, "sb.toString()");
        return string2;
    }

    public final void x(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "key");
        kotlin.jvm.internal.k.f(str2, "value");
        Iterator<String> it = s.iterator();
        while (it.hasNext()) {
            y(it.next(), str, str2);
        }
    }

    private final String b(String str) {
        if (TextUtils.isEmpty(str) || !t) {
            return str;
        }
        try {
            String strA = hb.b.a(str, c);
            kotlin.jvm.internal.k.e(strA, "decryptThreeDESECB(string, KEY)");
            return strA;
        } catch (Exception unused) {
            return BuildConfig.FLAVOR;
        }
    }

    private final String d(String str) {
        if (TextUtils.isEmpty(str) || !t) {
            return str;
        }
        try {
            String strB = hb.b.b(str, c);
            kotlin.jvm.internal.k.e(strB, "encryptThreeDESECB(string, KEY)");
            return strB;
        } catch (Exception unused) {
            return BuildConfig.FLAVOR;
        }
    }

    private final void y(String str, String str2, String str3) {
        IOException e2;
        FileNotFoundException e3;
        Throwable th;
        IOException e4;
        synchronized (q(str)) {
            h hVar = a;
            Properties propertiesV = hVar.v(str);
            propertiesV.setProperty(str2, hVar.d(str3));
            FileOutputStream fileOutputStream = null;
            try {
                try {
                    File file = new File(str);
                    File parentFile = file.getParentFile();
                    if (!parentFile.exists()) {
                        parentFile.mkdirs();
                    }
                    if (!file.exists()) {
                        file.createNewFile();
                    }
                    FileOutputStream fileOutputStream2 = new FileOutputStream(str);
                    try {
                        propertiesV.store(fileOutputStream2, "personal info");
                        try {
                            fileOutputStream2.close();
                        } catch (IOException e5) {
                            e4 = e5;
                            e4.printStackTrace();
                        }
                    } catch (FileNotFoundException e6) {
                        e3 = e6;
                        fileOutputStream = fileOutputStream2;
                        e3.printStackTrace();
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException e7) {
                                e4 = e7;
                                e4.printStackTrace();
                            }
                        }
                    } catch (IOException e8) {
                        e2 = e8;
                        fileOutputStream = fileOutputStream2;
                        e2.printStackTrace();
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException e9) {
                                e4 = e9;
                                e4.printStackTrace();
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException e10) {
                                e10.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (FileNotFoundException e11) {
                e3 = e11;
            } catch (IOException e12) {
                e2 = e12;
            }
            t tVar = t.a;
        }
    }
}
