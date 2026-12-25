package v6;

import com.mine.ui.activity.UserCenterActivity;
import com.module.event.AccountLogoutEvent;
import com.module.event.CloseDialogEvent;
import com.module.event.ClosePersonalEvent;
import com.module.event.RefreshUerInfoDisplayEvent;
import com.module.event.UpdateRestrictStateEvent;
import com.module.event.UpdateSubscribeEvent;
import com.module.event.UpdateVodFavEvent;
import java.util.HashMap;
import java.util.Map;
import org.greenrobot.eventbus.ThreadMode;
import r8.n;
import s8.b0;
import s8.e0;
import s8.e1;
import s8.l;
import s8.u0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class d implements te.d {
    private static final Map<Class<?>, te.c> a = new HashMap();

    static {
        ThreadMode threadMode = ThreadMode.MAIN;
        b(new te.b(s8.b.class, true, new te.e[]{new te.e("refreshUerInfoDisplayMessage", RefreshUerInfoDisplayEvent.class), new te.e("handleExchangeSuccess", h2.b.class), new te.e("accountLogout", AccountLogoutEvent.class, threadMode)}));
        b(new te.b(n.class, true, new te.e[]{new te.e("OnEventCloseDialog", CloseDialogEvent.class, threadMode)}));
        b(new te.b(UserCenterActivity.class, true, new te.e[]{new te.e("refreshUerInfoDisplayMessage", RefreshUerInfoDisplayEvent.class), new te.e("closePersonalMessage", ClosePersonalEvent.class, threadMode)}));
        b(new te.b(u0.class, true, new te.e[]{new te.e("refreshUerInfoDisplayMessage", RefreshUerInfoDisplayEvent.class)}));
        b(new te.b(b0.class, true, new te.e[]{new te.e("updateRestrictStateEvent", UpdateRestrictStateEvent.class, threadMode)}));
        b(new te.b(l.class, true, new te.e[]{new te.e("handSubscribeUpdate", UpdateVodFavEvent.class)}));
        b(new te.b(r8.e.class, true, new te.e[]{new te.e("OnEventCloseDialog", CloseDialogEvent.class, threadMode)}));
        b(new te.b(e0.class, true, new te.e[]{new te.e("refreshUerInfoDisplayMessage", RefreshUerInfoDisplayEvent.class)}));
        b(new te.b(e1.class, true, new te.e[]{new te.e("handSubscribeUpdate", UpdateSubscribeEvent.class)}));
    }

    private static void b(te.c cVar) {
        a.put(cVar.c(), cVar);
    }

    public te.c a(Class<?> cls) {
        te.c cVar = a.get(cls);
        if (cVar != null) {
            return cVar;
        }
        return null;
    }
}
