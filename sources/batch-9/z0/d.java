package z0;

import android.text.TextUtils;
import com.bigbee.bean.body.CustomizeBodyBean;
import com.bigbee.bean.body.EventBodyBean;
import com.bigbee.bean.body.KeyValueBean;
import com.bigbee.db.EventDbModel;
import com.google.gson.Gson;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d {
    public static final d a = new d();
    private static final String b = d.class.getSimpleName();
    private static final Gson c = new Gson();

    public static final class a implements g1.d.c {
        final /* synthetic */ long a;
        final /* synthetic */ long b;
        final /* synthetic */ String c;
        final /* synthetic */ HashMap<String, Object> d;
        final /* synthetic */ boolean e;

        a(long j, long j2, String str, HashMap<String, Object> map, boolean z) {
            this.a = j;
            this.b = j2;
            this.c = str;
            this.d = map;
            this.e = z;
        }

        public void a() {
            g1.h hVar = g1.h.a;
            long jA = hVar.a();
            long j = this.a;
            g1.a aVar = g1.a.a;
            long jG = jA + (j - aVar.g());
            long jA2 = this.b > 0 ? hVar.a() + (this.b - aVar.g()) : jG;
            k kVar = k.a;
            if (!TextUtils.isEmpty(kVar.a().getUserName())) {
                HashMap<String, Object> map = this.d;
                String userName = kVar.a().getUserName();
                if (userName == null) {
                    userName = "";
                }
                map.put("uname", userName);
            }
            h.q.a().v(d.a.c(this.c, this.d, jG, jA2, this.e));
        }
    }

    private d() {
    }

    public final synchronized void a(String str, HashMap<String, Object> map, long j, long j2, boolean z, boolean z7) {
        kotlin.jvm.internal.k.f(str, "eventId");
        kotlin.jvm.internal.k.f(map, "parameters");
        if (str.length() > 0) {
            g1.d.c.a().f(new a(j, j2, str, map, z));
        }
    }

    public final EventDbModel c(String str, HashMap<String, Object> map, long j, long j2, boolean z) {
        kotlin.jvm.internal.k.f(map, "parameters");
        CustomizeBodyBean customizeBodyBean = new CustomizeBodyBean();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        if (!map.isEmpty()) {
            for (String str2 : map.keySet()) {
                if (map.get(str2) != null) {
                    copyOnWriteArrayList.add(new KeyValueBean(str2, map.get(str2)));
                }
            }
        }
        k kVar = k.a;
        if (!TextUtils.isEmpty(kVar.a().getUserId())) {
            copyOnWriteArrayList.add(new KeyValueBean("uid", kVar.a().getUserId()));
        }
        if (!copyOnWriteArrayList.isEmpty()) {
            customizeBodyBean.setParameter(copyOnWriteArrayList);
        }
        EventDbModel eventDbModel = new EventDbModel();
        eventDbModel.notIntactEvent = z;
        String json = c.toJson(customizeBodyBean);
        kotlin.jvm.internal.k.e(json, "eventGson.toJson(mCustomKeyValueBean)");
        EventDbModel eventDbModelTransportEventDbModel = new EventBodyBean(kVar.a().getAppVer(), kVar.a().getSysVer(), j, str, json, j2, kVar.a().getRangerVer()).transportEventDbModel(eventDbModel);
        kotlin.jvm.internal.k.e(eventDbModelTransportEventDbModel, "mEventBodyBean.transportEventDbModel(eventDbModel)");
        return eventDbModelTransportEventDbModel;
    }
}
