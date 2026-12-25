package x0;

import android.text.TextUtils;
import com.bigbee.bean.CommonParamBean;
import com.bigbee.bean.body.CustomizeBodyBean;
import com.bigbee.bean.body.KeyValueBean;
import com.bigbee.bean.request.BBEventRequestBean;
import com.bigbee.bean.request.CustomizeEventBean;
import com.bigbee.bean.request.EventNameValueBean;
import com.bigbee.db.DbOperations;
import com.bigbee.db.EventDbModel;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import td.f;
import td.g;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a implements b {
    private final String a;
    private String b;
    private String c;
    private String d;
    private String e;
    private String f;
    private String g;
    private String h;
    private String i;
    private final f j;
    private Gson k;

    /* JADX INFO: renamed from: x0.a$a, reason: collision with other inner class name */
    static final class C0014a extends l implements ee.a<DbOperations> {
        public static final C0014a e = new C0014a();

        C0014a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final DbOperations invoke() {
            return new DbOperations();
        }
    }

    private final DbOperations g() {
        return (DbOperations) this.j.getValue();
    }

    @Override // x0.b
    public BBEventRequestBean c(List<EventDbModel> list) {
        List<KeyValueBean> parameter;
        k.f(list, "collectInfos");
        CommonParamBean commonParamBeanA = z0.k.a.a();
        if (TextUtils.isEmpty(commonParamBeanA.getAppId())) {
            return null;
        }
        BBEventRequestBean bBEventRequestBean = new BBEventRequestBean(commonParamBeanA.getSn(), commonParamBeanA.getAppId(), commonParamBeanA.getModel(), commonParamBeanA.getMacAddr(), commonParamBeanA.getReserve1(), new ArrayList());
        for (EventDbModel eventDbModel : list) {
            if (!TextUtils.isEmpty(eventDbModel.eventId)) {
                long j = eventDbModel.startTime;
                if (j > 0) {
                    long j2 = eventDbModel.endTime;
                    if (j2 == 0 || j2 >= j) {
                        String str = eventDbModel.eventId;
                        k.e(str, "it.eventId");
                        String str2 = eventDbModel.appVer;
                        k.e(str2, "it.appVer");
                        CustomizeEventBean customizeEventBean = new CustomizeEventBean(str, str2, eventDbModel.sysVer, eventDbModel.startTime, eventDbModel.endTime, new ArrayList());
                        if (!TextUtils.isEmpty(eventDbModel.reserveA)) {
                            try {
                                CustomizeBodyBean customizeBodyBean = (CustomizeBodyBean) this.k.fromJson(eventDbModel.reserveA, CustomizeBodyBean.class);
                                if (customizeBodyBean != null && (parameter = customizeBodyBean.getParameter()) != null) {
                                    k.e(parameter, "parameter");
                                    for (KeyValueBean keyValueBean : parameter) {
                                        ArrayList parameter2 = customizeEventBean.getParameter();
                                        if (parameter2 != null) {
                                            String name = keyValueBean.getName();
                                            k.e(name, "listParameter.name");
                                            Object value = keyValueBean.getValue();
                                            k.e(value, "listParameter.value");
                                            parameter2.add(new EventNameValueBean(name, value));
                                        }
                                    }
                                }
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                        ArrayList event = bBEventRequestBean.getEvent();
                        if (event != null) {
                            event.add(customizeEventBean);
                        }
                    }
                }
            }
        }
        return bBEventRequestBean;
    }

    @Override // x0.b
    public List<EventDbModel> e() {
        List<EventDbModel> listQueryLimitNum;
        g1.a aVar = g1.a.a;
        if (aVar.a()) {
            aVar.h(false);
            listQueryLimitNum = g().queryAllList(true);
        } else {
            listQueryLimitNum = g().queryLimitNum(true);
        }
        k.e(listQueryLimitNum, "collectInfos");
        return listQueryLimitNum;
    }

    @Override // x0.b
    public void f(List<? extends EventDbModel> list) {
        k.f(list, "t");
        g().deleteListEvent(list);
    }

    public a() {
        String simpleName = a.class.getSimpleName();
        k.e(simpleName, "javaClass.simpleName");
        this.a = simpleName;
        this.b = "";
        this.c = "";
        this.d = "";
        this.e = "";
        this.f = "";
        this.g = "";
        this.h = "";
        this.i = "";
        this.j = g.a(C0014a.e);
        this.k = new Gson();
    }

    @Override // x0.b
    public void a() {
        g().deleteNum();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // x0.b
    public <T> void b(T t) {
        DbOperations dbOperationsG = g();
        k.d(t, "null cannot be cast to non-null type com.bigbee.db.EventDbModel");
        dbOperationsG.saveEvent((EventDbModel) t);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // x0.b
    public <T> void d(T t) {
        DbOperations dbOperationsG = g();
        k.d(t, "null cannot be cast to non-null type com.bigbee.db.EventDbModel");
        dbOperationsG.updateEvent((EventDbModel) t);
    }
}
