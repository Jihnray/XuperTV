package eb;

import android.content.Context;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class f {
    public static final f a = new f();

    private f() {
    }

    public final void a(Context context, String str, String str2, int i, String str3) {
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(str, "uri");
        kotlin.jvm.internal.k.f(str2, "domain");
        kotlin.jvm.internal.k.f(str3, "userName");
        if (i < 0) {
            return;
        }
        HashMap map = new HashMap();
        String str4 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
        kotlin.jvm.internal.k.e(str4, "sDateFormat.format(Date())");
        map.put("key_start_time", str4);
        e0 e0Var = e0.a;
        map.put("sn", e0Var.v());
        map.put("userId", e0Var.o());
        map.put("apkVersion", String.valueOf(m2.c.l(ua.c.b.a())));
        map.put("key_uri", str);
        map.put("key_domin", str2);
        map.put("key_http_status", String.valueOf(i));
        map.put("key_user_name", str3);
    }

    public final void b(Context context, String str, int i, int i2) {
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(str, "uri");
        if (i2 < 0) {
            return;
        }
        HashMap map = new HashMap();
        String str2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
        kotlin.jvm.internal.k.e(str2, "sDateFormat.format(Date())");
        map.put("key_start_time", str2);
        e0 e0Var = e0.a;
        map.put("sn", e0Var.v());
        map.put("userId", e0Var.o());
        map.put("apkVersion", String.valueOf(m2.c.l(ua.c.b.a())));
        map.put("key_uri", str);
        map.put("key_error_code", String.valueOf(i));
        map.put("key_http_status", String.valueOf(i2));
    }
}
