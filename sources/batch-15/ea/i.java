package ea;

import android.content.Context;
import av.l0;
import bc.m0;
import ca.r0;
import com.titan.ranger.bean.Entry;
import com.titan.ranger.bean.Env;
import core.request.result.CdnListBeanResult;
import core.request.result.GetSlbInfoBeanResultData;
import core.request.result.UrlListBeanResult;
import eb.e0;
import eb.f0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class i {
    public static final i a = new i();
    private static final String b = "TitanHelper";
    private static Env c;

    private i() {
    }

    public static void refreshEnvForRuntimeConfig() {
        Context context;
        Env env = c;
        if (env == null || (context = ua.c.c) == null) {
            return;
        }
        a.b(context, env.getParams());
    }

    public final void a(GetSlbInfoBeanResultData getSlbInfoBeanResultData) {
        String url;
        String url2;
        UrlListBeanResult urlListBeanResult;
        UrlListBeanResult urlListBeanResult2;
        k.f(getSlbInfoBeanResultData, "data");
        List cdn_list = getSlbInfoBeanResultData.getCdn_list();
        if (cdn_list == null || cdn_list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = cdn_list.iterator();
        while (it.hasNext()) {
            CdnListBeanResult cdnListBeanResult = (CdnListBeanResult) it.next();
            ArrayList arrayList2 = new ArrayList();
            List url_list = cdnListBeanResult.getUrl_list();
            if (url_list != null) {
                Iterator it2 = url_list.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((UrlListBeanResult) it2.next()).getUrl());
                }
            }
            String cdn_id_mark = cdnListBeanResult.getCdn_id_mark();
            String str = cdn_id_mark == null ? "" : cdn_id_mark;
            String tag = cdnListBeanResult.getTag();
            String str2 = tag == null ? "" : tag;
            String rule_id_mark = cdnListBeanResult.getRule_id_mark();
            String str3 = rule_id_mark == null ? "" : rule_id_mark;
            String main_addr = cdnListBeanResult.getMain_addr();
            String str4 = main_addr == null ? "" : main_addr;
            String main_addr_mark = cdnListBeanResult.getMain_addr_mark();
            String str5 = main_addr_mark == null ? "" : main_addr_mark;
            String spared_addr = cdnListBeanResult.getSpared_addr();
            String str6 = spared_addr == null ? "" : spared_addr;
            String spared_addr_mark = cdnListBeanResult.getSpared_addr_mark();
            String str7 = spared_addr_mark == null ? "" : spared_addr_mark;
            String str8 = k.a(cdnListBeanResult.getCdn_type(), "1") ? "slb" : "";
            r0.b bVar = r0.b;
            Iterator it3 = it;
            r0 r0VarA = bVar.a();
            List url_list2 = cdnListBeanResult.getUrl_list();
            if (url_list2 == null || (urlListBeanResult2 = (UrlListBeanResult) url_list2.get(0)) == null || (url = urlListBeanResult2.getUrl()) == null) {
                url = "";
            }
            String strB = r0VarA.b(url, "link");
            r0 r0VarA2 = bVar.a();
            List url_list3 = cdnListBeanResult.getUrl_list();
            if (url_list3 == null || (urlListBeanResult = (UrlListBeanResult) url_list3.get(0)) == null || (url2 = urlListBeanResult.getUrl()) == null) {
                url2 = "";
            }
            String strB2 = r0VarA2.b(url2, "sign_type");
            int size = cdn_list.size() - cdnListBeanResult.getSerial_number();
            String gslb_params = cdnListBeanResult.getGslb_params();
            if (gslb_params == null) {
                gslb_params = "";
            }
            arrayList.add(new Entry(str, str2, str3, str4, str5, str6, str7, str8, strB, strB2, size, 1, arrayList2, gslb_params));
            it = it3;
        }
        if (wa.b.g(arrayList)) {
            m0.l.a().V(arrayList, "miss");
        }
    }

    public final void b(Context context, String str) {
        k.f(context, "context");
        String strJ = k2.a.a.a().j(ua.c.b.a());
        String strValueOf = String.valueOf(m2.c.l(context));
        e0 e0Var = e0.a;
        String strJ2 = l0.j(e0Var.o());
        String strI = l0.i(e0Var.v());
        String str2 = hb.b.a;
        k.e(str2, "KEY");
        if (str == null) {
            str = "";
        }
        String strH = l0.h(f0.c());
        k.e(strH, "getAndroidId()");
        Env env = new Env(strJ, strValueOf, strJ2, strI, str2, str, strH, 0, 128, null);
        if (k.a(c, env)) {
            return;
        }
        c = env;
        m0 m0VarA = m0.l.a();
        Env env2 = c;
        k.c(env2);
        m0VarA.X(env2);
    }
}
