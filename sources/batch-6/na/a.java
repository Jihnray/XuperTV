package na;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import av.n;
import com.push.R;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class a {
    private static final String a = "a";

    public static Pair a() {
        return e(b.z, b.A, R.string.ad_main, R.string.ad_backup);
    }

    public static Pair b() {
        return e(b.F, b.G, R.string.bigbee_main, R.string.bigbee_backup);
    }

    public static Pair c() {
        return e(b.f, b.g, R.string.dcs_main, R.string.dcs_backup);
    }

    private static String d(int i) {
        String string = c.a.getResources().getString(i);
        return "false".equals(c.a.getResources().getString(R.string.domain_is_security)) ? string : oa.b.a(string, n.s());
    }

    public static Pair e(b bVar, b bVar2, int i, int i2) {
        if (!l(c.a)) {
            return null;
        }
        String strB = oa.a.b(c.a, bVar.e());
        if (TextUtils.isEmpty(strB)) {
            strB = d(i);
        }
        String strB2 = oa.a.b(c.a, bVar2.e());
        if (TextUtils.isEmpty(strB2)) {
            strB2 = d(i2);
        }
        return new Pair(strB, strB2);
    }

    public static String f(b bVar, int i) {
        if (!l(c.a)) {
            return null;
        }
        String strB = oa.a.b(c.a, bVar.e());
        return TextUtils.isEmpty(strB) ? d(i) : strB;
    }

    public static Pair g() {
        return e(b.h, b.i, R.string.epg_main, R.string.epg_backup);
    }

    public static Pair h() {
        return e(b.r, b.s, R.string.notice_main, R.string.notice_backup);
    }

    public static Pair i() {
        return n.w(e(b.d, b.e, R.string.portal_main, R.string.portal_backup));
    }

    public static String j() {
        return f(b.D, R.string.scan_qr_login);
    }

    public static Pair k() {
        return e(b.b, b.c, R.string.upgrade_main, R.string.upgrade_backup);
    }

    private static boolean l(Context context) {
        if (context == null) {
            Log.w(a, "uMContext is NULL, domain get failed！！！");
        }
        return context != null;
    }
}
