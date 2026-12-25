package v6;

import com.module.event.AwakenVoiceAssistEvent;
import com.module.event.CloseDialogEvent;
import com.module.event.CloseForceBindEvent;
import com.module.event.LoginSuccessEvent;
import com.module.event.OrderPaymentSuccessfulDialogEvent;
import com.module.event.RemoteLoginEvent;
import com.request.bean.UserTokenInvalidEvent;
import java.util.HashMap;
import java.util.Map;
import m9.h1;
import m9.k0;
import m9.x0;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class b implements te.d {
    private static final Map<Class<?>, te.c> a = new HashMap();

    static {
        ThreadMode threadMode = ThreadMode.MAIN;
        b(new te.b(h1.class, true, new te.e[]{new te.e("loginSuccessMessage", LoginSuccessEvent.class, threadMode)}));
        b(new te.b(com.module.basemvp.a.class, true, new te.e[]{new te.e("onEventRemoteLogin", RemoteLoginEvent.class, threadMode, 0, true), new te.e("onExchangeExpired", h2.a.class, threadMode), new te.e("onUserTokenInvalid", UserTokenInvalidEvent.class, threadMode), new te.e("awakenVoiceAssist", AwakenVoiceAssistEvent.class, threadMode), new te.e("onEventInAppMsg", OrderPaymentSuccessfulDialogEvent.class, threadMode)}));
        b(new te.b(x0.class, true, new te.e[]{new te.e("OnEventCloseDialog", CloseDialogEvent.class, threadMode)}));
        b(new te.b(d9.b.class, true, new te.e[]{new te.e("registPushTagAndAlias", LoginSuccessEvent.class)}));
        b(new te.b(k0.class, true, new te.e[]{new te.e("CloseForceBindEvent", CloseForceBindEvent.class, threadMode)}));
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
