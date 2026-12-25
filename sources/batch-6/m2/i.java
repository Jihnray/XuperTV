package m2;

import android.text.TextUtils;
import java.util.Locale;
import me.jessyan.autosize.BuildConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class i {

    public enum a {
        ZH("zh"),
        EN("en"),
        PT("pt");

        public String a;

        a(String str) {
            this.a = str;
        }
    }

    public static a a() {
        if (Locale.getDefault().getLanguage().equalsIgnoreCase("zh")) {
            return a.ZH;
        }
        return a.EN;
    }

    public static String b() {
        return Locale.getDefault().getLanguage();
    }

    public static String c(String str, String str2) {
        if (f() && !TextUtils.isEmpty(str)) {
            return str;
        }
        if (!TextUtils.isEmpty(str2)) {
            return str2;
        }
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        return BuildConfig.FLAVOR;
    }

    public static boolean d() {
        return Locale.getDefault().getLanguage().equalsIgnoreCase("es");
    }

    public static boolean e() {
        return Locale.getDefault().getLanguage().equalsIgnoreCase("pt");
    }

    public static boolean f() {
        String language = Locale.getDefault().getLanguage();
        if (!language.equalsIgnoreCase("pt") && !language.equalsIgnoreCase("es")) {
            return false;
        }
        return true;
    }

    public static boolean g() {
        return Locale.getDefault().getLanguage().equalsIgnoreCase("zh");
    }
}
