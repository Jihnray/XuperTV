package o0;

import android.content.Context;
import android.os.SystemClock;
import com.advertlib.bean.AdInfo;
import com.advertlib.bean.AdReportBean;
import com.advertlib.bean.AdReportBeanWrapper;
import com.advertlib.bean.ReportWrapperBean;
import com.advertlib.bean.TimeInfoBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import me.jessyan.autosize.BuildConfig;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class s {
    private static volatile q0.a b;
    public static final s a = new s();
    private static List<ReportWrapperBean> c = new ArrayList();
    private static final String d = s.class.getSimpleName();

    private s() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(List list) {
        kotlin.jvm.internal.k.f(list, "$ids");
        q0.a aVar = b;
        if (aVar != null) {
            aVar.m(list);
        }
    }

    private final void j(final ReportWrapperBean reportWrapperBean) {
        o oVar = o.a;
        final TimeInfoBean timeInfoBeanX = oVar.X();
        if (timeInfoBeanX == null || b == null) {
            c.add(reportWrapperBean);
        } else {
            oVar.W().execute(new v2.g.e("report event", new Runnable() { // from class: o0.q
                @Override // java.lang.Runnable
                public final void run() {
                    s.k(reportWrapperBean, timeInfoBeanX);
                }
            }, false));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(ReportWrapperBean reportWrapperBean, TimeInfoBean timeInfoBean) {
        kotlin.jvm.internal.k.f(reportWrapperBean, "$bean");
        boolean zIsClickEvent = reportWrapperBean.isClickEvent();
        int i = !zIsClickEvent ? 1 : 0;
        String ad_id = reportWrapperBean.getAdInfo().getAd_id();
        String ad_name = reportWrapperBean.getAdInfo().getAd_name();
        if (ad_name == null) {
            ad_name = "unknown";
        }
        String userName = reportWrapperBean.getUserName();
        int appVersion = reportWrapperBean.getAppVersion();
        String pagekegeName = reportWrapperBean.getPagekegeName();
        String media_type = reportWrapperBean.getAdInfo().getMedia_type();
        if (media_type == null) {
            media_type = BuildConfig.FLAVOR;
        }
        AdReportBean adReportBean = new AdReportBean(ad_id, ad_name, i, zIsClickEvent ? 1 : 0, BuildConfig.FLAVOR, BuildConfig.FLAVOR, userName, appVersion, pagekegeName, media_type, reportWrapperBean.getAdType(), timeInfoBean.getCurrTime(reportWrapperBean.getLocalTime()), reportWrapperBean.getGameStayTime());
        q0.a aVar = b;
        if (aVar != null) {
            aVar.q(adReportBean);
        }
    }

    public final void c() {
        if (c.isEmpty()) {
            return;
        }
        List<ReportWrapperBean> list = c;
        c = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            a.j((ReportWrapperBean) it.next());
        }
    }

    public final void d(final List<Integer> list) {
        kotlin.jvm.internal.k.f(list, "ids");
        o.a.W().execute(new v2.g.e("delete report", new Runnable() { // from class: o0.r
            @Override // java.lang.Runnable
            public final void run() {
                s.e(list);
            }
        }, false));
    }

    public final List<AdReportBeanWrapper> f(Context context) {
        kotlin.jvm.internal.k.f(context, "context");
        q0.a aVar = b;
        if (aVar != null) {
            return aVar.n();
        }
        return null;
    }

    public final void g(Context context) {
        kotlin.jvm.internal.k.f(context, "context");
        if (b == null) {
            synchronized (s.class) {
                if (b == null) {
                    b = new q0.a(context);
                }
                t tVar = t.a;
            }
        }
    }

    public final void h(Context context, String str, String str2, AdInfo adInfo) {
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(str2, "adType");
        if (adInfo == null) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String packageName = context.getPackageName();
        kotlin.jvm.internal.k.e(packageName, "context.packageName");
        j(new ReportWrapperBean(true, jElapsedRealtime, packageName, u0.g.a.b(context), str == null ? "unknown" : str, str2, adInfo, 0L, 128, null));
    }

    public final void i(Context context, String str, String str2, AdInfo adInfo) {
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(str2, "adType");
        kotlin.jvm.internal.k.f(adInfo, "adInfo");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String packageName = context.getPackageName();
        kotlin.jvm.internal.k.e(packageName, "context.packageName");
        j(new ReportWrapperBean(false, jElapsedRealtime, packageName, u0.g.a.b(context), str == null ? "unknown" : str, str2, adInfo, 0L, 128, null));
    }
}
