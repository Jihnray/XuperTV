package s6;

import android.content.Context;
import androidx.fragment.app.o;
import av.n;
import ca.w;
import com.module.event.CloseDialogEvent;
import ee.l;
import java.util.HashMap;
import java.util.Map;
import k2.c;
import kotlin.jvm.internal.k;
import td.t;
import z8.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a implements c {
    private HashMap<String, Object> a;

    public String a() {
        return n.q();
    }

    public int e() {
        return n.p();
    }

    public void f(o oVar, Context context) {
        k.f(oVar, "supportFragmentManager");
        k.f(context, "context");
    }

    public String b(String str, String str2) {
        k.f(str, "plainData");
        k.f(str2, "encryptKey");
        String strA = b.a(str, str2);
        k.e(strA, "encryption(plainData, encryptKey)");
        return strA;
    }

    public void c(String str, String str2, boolean z) {
        k.f(str, "fileName");
        k.f(str2, "fileContent");
        ca.k.a.g(str, str2);
    }

    public void d(HashMap<String, Object> map) {
        k.f(map, "parameters");
        if (this.a != null) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                HashMap<String, Object> map2 = this.a;
                if (map2 != null) {
                    map2.put(key, value);
                }
            }
        } else {
            this.a = map;
        }
        HashMap<String, Object> map3 = this.a;
        if (map3 != null) {
            z0.c.a.h(map3);
        }
    }

    public String h() {
        String strV = n.v();
        k.e(strV, "MAC_DES_KEY");
        return strV;
    }

    public void i(l<? super String, t> lVar) {
        w.w(w.a, lVar, null, null, 6, null);
    }

    public void g() {
        re.c.d().m(new CloseDialogEvent());
    }
}
