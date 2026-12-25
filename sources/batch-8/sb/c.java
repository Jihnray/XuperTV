package sb;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.therouter.router.RouteItem;
import ee.p;
import java.lang.ref.SoftReference;
import kotlin.jvm.internal.k;
import me.l;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class c {
    private String a;
    private final Intent b;
    private final String c;
    private final Bundle d;
    private Bundle e;
    private boolean f;
    private String g;
    private Uri h;
    private ClipData i;

    public c(String str, Intent intent) {
        String strSubstring;
        String strSubstring2;
        int i;
        this.a = str;
        this.b = intent;
        this.c = str;
        this.d = new Bundle();
        ob.j.f(!TextUtils.isEmpty(this.a), "Navigator", "Navigator constructor parameter url is empty");
        for (wb.c cVar : e.c()) {
            if (cVar != null && cVar.b(this.a)) {
                this.a = cVar.a(this.a);
            }
        }
        String strSubstring3 = this.a;
        if (strSubstring3 != null) {
            int iB = l.B(strSubstring3, '?', 0, false, 6, null);
            if (iB >= 0 && strSubstring3.length() > iB) {
                strSubstring3 = strSubstring3.substring(iB + 1);
                k.e(strSubstring3, "this as java.lang.String).substring(startIndex)");
            }
            for (String str2 : l.T(strSubstring3, new String[]{"&"}, false, 0, 6, null)) {
                int iC = l.C(str2, "=", 0, false, 6, null);
                if (iC > 0) {
                    strSubstring = str2.substring(0, iC);
                    k.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                } else {
                    strSubstring = str2;
                }
                if (iC <= 0 || str2.length() <= (i = iC + 1)) {
                    strSubstring2 = null;
                } else {
                    strSubstring2 = str2.substring(i);
                    k.e(strSubstring2, "this as java.lang.String).substring(startIndex)");
                }
                this.d.putString(strSubstring, strSubstring2);
            }
        }
    }

    public final void k(Context context) {
        q(this, context, null, 2, null);
    }

    public final void l(Context context, int i, wb.b bVar) {
        m(context, null, i, bVar);
    }

    public static /* synthetic */ void q(c cVar, Context context, wb.b bVar, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: navigation");
        }
        if ((i & 1) != 0) {
            context = ob.d.c();
        }
        if ((i & 2) != 0) {
            bVar = null;
        }
        cVar.n(context, bVar);
    }

    public static /* synthetic */ void r(c cVar, Fragment fragment, wb.b bVar, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: navigation");
        }
        if ((i & 2) != 0) {
            bVar = null;
        }
        cVar.p(fragment, bVar);
    }

    public final void f(Context context) {
        if (tb.a.a.b(this)) {
            q(this, context, null, 2, null);
        }
    }

    public final Intent g() {
        return this.b;
    }

    public final String h() {
        String str = this.a;
        if (str == null) {
            str = "";
        }
        if (!l.t(str, "?", false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(0, l.B(str, '?', 0, false, 6, null));
        k.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final String i() {
        return j(a.e);
    }

    public final String j(p<? super String, ? super String, String> pVar) {
        Object string;
        k.f(pVar, "handle");
        StringBuilder sb2 = new StringBuilder(h());
        boolean z = true;
        for (String str : this.d.keySet()) {
            if (z) {
                sb2.append("?");
                z = false;
            } else {
                sb2.append("&");
            }
            k.e(str, "key");
            Object obj = this.d.get(str);
            if (obj == null || (string = obj.toString()) == null) {
                string = "";
            }
            sb2.append((String) pVar.invoke(str, string));
        }
        String string2 = sb2.toString();
        k.e(string2, "stringBuilder.toString()");
        return string2;
    }

    public final void o(Fragment fragment, int i, wb.b bVar) {
        m(fragment != null ? fragment.z6() : null, fragment, i, bVar);
    }

    public final c s(String str, boolean z) {
        this.d.putBoolean(str, z);
        return this;
    }

    public final c t(int i) {
        this.d.putInt("therouter_intent_flags", i);
        return this;
    }

    public final c u(String str, int i) {
        this.d.putInt(str, i);
        return this;
    }

    public final c v(String str, Object obj) {
        k.f(str, "key");
        k.f(obj, "value");
        e.g().put(str, new SoftReference(obj));
        return this;
    }

    public final c w(String str, String str2) {
        this.d.putString(str, str2);
        return this;
    }

    public final void m(Context context, Fragment fragment, int i, wb.b bVar) {
        Bundle extras;
        if (j.h() && !this.f) {
            ob.j.d("Navigator::navigation", "begin navigate " + h(), null, 4, null);
            if (context == null) {
                context = ob.d.c();
            }
            Context context2 = context;
            if (bVar == null) {
                bVar = e.a();
            }
            String strH = h();
            for (wb.d dVar : e.d()) {
                if (dVar != null && dVar.b(strH)) {
                    String strA = dVar.a(strH);
                    ob.j.d("Navigator::navigation", strH + " replace to " + strA, null, 4, null);
                    strH = strA;
                }
            }
            RouteItem routeItemJ = j.j(strH);
            tb.a aVar = tb.a.a;
            if (aVar.b(this) && routeItemJ == null) {
                aVar.a(this, context2);
                return;
            }
            if (routeItemJ != null && (extras = routeItemJ.getExtras()) != null) {
                extras.putAll(this.d);
            }
            if (routeItemJ != null) {
                ob.j.d("Navigator::navigation", "match route " + routeItemJ, null, 4, null);
            }
            for (wb.e eVar : e.f()) {
                if (eVar != null && eVar.b(routeItemJ) && (routeItemJ = eVar.a(routeItemJ)) != null) {
                    ob.j.d("Navigator::navigation", "route replace to " + routeItemJ, null, 4, null);
                }
            }
            if (routeItemJ != null) {
                ob.j.d("Navigator::navigation", "NavigationCallback on found", null, 4, null);
                bVar.c(this);
                e.e().invoke(routeItemJ, new c(this, context2, fragment, i, bVar));
                bVar.b(this);
                return;
            }
            bVar.d(this);
            return;
        }
        this.f = true;
        ob.j.d("Navigator::navigation", "add pending navigator " + h(), null, 4, null);
        e.b().addLast(new f(this, new b(this, context, fragment, i, bVar)));
    }

    public final void n(Context context, wb.b bVar) {
        l(context, -1008600, bVar);
    }

    public final void p(Fragment fragment, wb.b bVar) {
        o(fragment, -1008600, bVar);
    }

    public c(String str) {
        this(str, null);
    }
}
