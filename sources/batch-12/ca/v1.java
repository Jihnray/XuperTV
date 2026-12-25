package ca;

import com.module.bean.SeriesSeasonBean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class v1 {
    private final String a = "S[0-9]{1,3}";
    private final String b = "Temp.[0-9]{1,3}";
    private final String c = "Temp.\\s[0-9]{1,3}";
    private final String d = "T[0-9]{1,3}";

    /* JADX WARN: Code duplicated, block: B:7:0x005a */
    public final SeriesSeasonBean a(String str) {
        String string;
        String strSubstring;
        kotlin.jvm.internal.k.f(str, "name");
        Matcher matcher = Pattern.compile(this.a).matcher(str);
        Matcher matcher2 = Pattern.compile(this.b).matcher(str);
        Matcher matcher3 = Pattern.compile(this.c).matcher(str);
        Matcher matcher4 = Pattern.compile(this.d).matcher(str);
        if (matcher.find()) {
            string = matcher.group(0).toString();
            if (me.l.g(str, string, false, 2, null)) {
                strSubstring = str.substring(0, str.length() - string.length());
                kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            } else {
                strSubstring = str;
            }
        } else if (matcher2.find()) {
            string = matcher2.group(0).toString();
            if (me.l.g(str, string, false, 2, null)) {
                strSubstring = str.substring(0, str.length() - string.length());
                kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            } else {
                strSubstring = str;
            }
        } else if (matcher3.find()) {
            string = matcher3.group(0).toString();
            if (me.l.g(str, string, false, 2, null)) {
                strSubstring = str.substring(0, str.length() - string.length());
                kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            } else {
                strSubstring = str;
            }
        } else {
            if (matcher4.find()) {
                string = matcher4.group(0).toString();
                if (me.l.g(str, string, false, 2, null)) {
                    strSubstring = str.substring(0, str.length() - string.length());
                    kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                }
            } else {
                string = "";
            }
            strSubstring = str;
        }
        Matcher matcher5 = Pattern.compile("[0-9]{1,3}").matcher(string);
        String string2 = matcher5.find() ? matcher5.group(0).toString() : "1";
        i2.b.b("VodNameUtil", "name:" + str + " -- season=" + string2, new Object[0]);
        return new SeriesSeasonBean(strSubstring, string2);
    }
}
