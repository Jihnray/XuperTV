package a;

import android.content.Context;
import com.mine.ui.activity.UserCenterActivity__TheRouter__Autowired;
import com.mine.ui.fragment.CouponFragment__TheRouter__Autowired;
import com.module.basemvp.BaseMVPActivity__TheRouter__Autowired;
import com.vod.ui.activity.TopicActivity__TheRouter__Autowired;
import com.vod.ui.activity.VodCategoryActivity__TheRouter__Autowired;
import com.vod.ui.activity.VodDetailsActivity__TheRouter__Autowired;
import ob.i;
import pb.Digraph;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class TheRouterServiceProvideInjecter {
    public static final void addFlowTask(Context context, Digraph digraph) {
        try {
            ServiceProvider__TheRouter__1192462935.addFlowTask(context, digraph);
        } catch (Throwable unused) {
        }
        try {
            ServiceProvider__TheRouter__1193931219.addFlowTask(context, digraph);
        } catch (Throwable unused2) {
        }
        try {
            ServiceProvider__TheRouter__1417569739.addFlowTask(context, digraph);
        } catch (Throwable unused3) {
        }
        try {
            ServiceProvider__TheRouter__1443225019.addFlowTask(context, digraph);
        } catch (Throwable unused4) {
        }
        try {
            ServiceProvider__TheRouter__1742816711.addFlowTask(context, digraph);
        } catch (Throwable unused5) {
        }
        try {
            ServiceProvider__TheRouter__2093150317.addFlowTask(context, digraph);
        } catch (Throwable unused6) {
        }
        try {
            ServiceProvider__TheRouter__561680824.addFlowTask(context, digraph);
        } catch (Throwable unused7) {
        }
        try {
            ServiceProvider__TheRouter__700610655.addFlowTask(context, digraph);
        } catch (Throwable unused8) {
        }
        try {
            ServiceProvider__TheRouter__826349804.addFlowTask(context, digraph);
        } catch (Throwable unused9) {
        }
        try {
            ServiceProvider__TheRouter__920540537.addFlowTask(context, digraph);
        } catch (Throwable unused10) {
        }
    }

    public static final void autowiredInject(Object obj) {
        try {
            UserCenterActivity__TheRouter__Autowired.autowiredInject(obj);
        } catch (Throwable unused) {
        }
        try {
            CouponFragment__TheRouter__Autowired.autowiredInject(obj);
        } catch (Throwable unused2) {
        }
        try {
            BaseMVPActivity__TheRouter__Autowired.autowiredInject(obj);
        } catch (Throwable unused3) {
        }
        try {
            TopicActivity__TheRouter__Autowired.autowiredInject(obj);
        } catch (Throwable unused4) {
        }
        try {
            VodCategoryActivity__TheRouter__Autowired.autowiredInject(obj);
        } catch (Throwable unused5) {
        }
        try {
            VodDetailsActivity__TheRouter__Autowired.autowiredInject(obj);
        } catch (Throwable unused6) {
        }
    }

    public static final void initDefaultRouteMap() {
        try {
            RouterMap__TheRouter__1036741788.addRoute();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        try {
            RouterMap__TheRouter__1443932012.addRoute();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        try {
            RouterMap__TheRouter__1674627630.addRoute();
        } catch (Throwable th3) {
            th3.printStackTrace();
        }
        try {
            RouterMap__TheRouter__1893906464.addRoute();
        } catch (Throwable th4) {
            th4.printStackTrace();
        }
        try {
            RouterMap__TheRouter__2114578984.addRoute();
        } catch (Throwable th5) {
            th5.printStackTrace();
        }
        try {
            RouterMap__TheRouter__399056890.addRoute();
        } catch (Throwable th6) {
            th6.printStackTrace();
        }
        try {
            RouterMap__TheRouter__815251962.addRoute();
        } catch (Throwable th7) {
            th7.printStackTrace();
        }
        try {
            RouterMap__TheRouter__942549818.addRoute();
        } catch (Throwable th8) {
            th8.printStackTrace();
        }
    }

    public static final void trojan() {
        try {
            i.i().privateAddInterceptor(new ServiceProvider__TheRouter__1192462935());
        } catch (Throwable th) {
            th.printStackTrace();
        }
        try {
            i.i().privateAddInterceptor(new ServiceProvider__TheRouter__1193931219());
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        try {
            i.i().privateAddInterceptor(new ServiceProvider__TheRouter__1417569739());
        } catch (Throwable th3) {
            th3.printStackTrace();
        }
        try {
            i.i().privateAddInterceptor(new ServiceProvider__TheRouter__1443225019());
        } catch (Throwable th4) {
            th4.printStackTrace();
        }
        try {
            i.i().privateAddInterceptor(new ServiceProvider__TheRouter__1742816711());
        } catch (Throwable th5) {
            th5.printStackTrace();
        }
        try {
            i.i().privateAddInterceptor(new ServiceProvider__TheRouter__2093150317());
        } catch (Throwable th6) {
            th6.printStackTrace();
        }
        try {
            i.i().privateAddInterceptor(new ServiceProvider__TheRouter__561680824());
        } catch (Throwable th7) {
            th7.printStackTrace();
        }
        try {
            i.i().privateAddInterceptor(new ServiceProvider__TheRouter__700610655());
        } catch (Throwable th8) {
            th8.printStackTrace();
        }
        try {
            i.i().privateAddInterceptor(new ServiceProvider__TheRouter__826349804());
        } catch (Throwable th9) {
            th9.printStackTrace();
        }
        try {
            i.i().privateAddInterceptor(new ServiceProvider__TheRouter__920540537());
        } catch (Throwable th10) {
            th10.printStackTrace();
        }
    }
}
