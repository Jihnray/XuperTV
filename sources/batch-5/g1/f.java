package g1;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import java.util.List;
import java.util.ListIterator;
import java.util.regex.Pattern;
import kotlin.jvm.internal.k;
import me.l;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f {
    public static final f a = new f();

    private f() {
    }

    public final boolean a(String addr) {
        List listE;
        k.f(addr, "addr");
        if (TextUtils.isEmpty(addr)) {
            return false;
        }
        if (l.C(addr, ":", 0, false, 6, null) != -1) {
            List listF = new me.j(":").f(addr, 0);
            if (!listF.isEmpty()) {
                ListIterator listIterator = listF.listIterator(listF.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        listE = ud.j.e();
                        break;
                    }
                    if (!(((String) listIterator.previous()).length() == 0)) {
                        listE = ud.j.P(listF, listIterator.nextIndex() + 1);
                        break;
                    }
                }
            } else {
                listE = ud.j.e();
                break;
            }
            String[] strArr = (String[]) listE.toArray(new String[0]);
            if (strArr != null) {
                if (!(strArr.length == 0)) {
                    addr = strArr[0];
                }
            }
        }
        if (addr.length() < 7 || addr.length() > 15 || k.a("", addr)) {
            return false;
        }
        return Pattern.compile("([1-9]|[1-9]\\d|1\\d{2}|2[0-4]\\d|25[0-5])(\\.(\\d|[1-9]\\d|1\\d{2}|2[0-4]\\d|25[0-5])){3}").matcher(addr).find();
    }

    public final boolean b(Context context) {
        k.f(context, "context");
        Object systemService = context.getSystemService("connectivity");
        k.d(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isAvailable();
    }
}
