package c8;

import ca.c0;
import com.main.R;
import com.mobile.bean.UpdateBean;
import com.module.db.UmengPush;
import com.module.db.UmengPushDao;
import com.module.event.MsgUnReadSizeUpdateEvent;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class r$f implements w8.a<UpdateBean> {
    final /* synthetic */ r a;

    @Override // w8.a
    public void b() {
    }

    @Override // w8.a
    public void onError(Throwable th) {
    }

    r$f(r rVar) {
        this.a = rVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(UmengPush umengPush) {
        kotlin.jvm.internal.k.f(umengPush, "$message");
        new UmengPushDao().addOrUpdateUpgradeMessage(umengPush);
    }

    @Override // w8.a
    /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
    public void a(UpdateBean updateBean) {
        r.k4(this.a, updateBean);
        if (updateBean != null) {
            UmengPush umengPush = new UmengPush();
            umengPush.setMsgId(updateBean.versionName);
            umengPush.setTicker(this.a.Q4().getString(R.string.push_update_title));
            umengPush.setTitle(updateBean.versionName);
            umengPush.setText(c0.i(updateBean.note));
            umengPush.setMessageType(UmengPush.TYPE_UPGRADE);
            umengPush.setMessageTime(m2.d.h("yyyy-MM-dd HH:mm"));
            umengPush.setStatus(UmengPush.UN_READ);
            v2.g.c("update msg", new s(umengPush), false);
            re.c.d().m(new MsgUnReadSizeUpdateEvent());
        }
    }
}
