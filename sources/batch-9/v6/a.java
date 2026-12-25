package v6;

import com.interactive.brasiliptv.ui.activity.WelcomeActivity;
import com.module.event.EnterHomeAct;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class a implements te.d {
    private static final Map<Class<?>, te.c> a = new HashMap();

    static {
        b(new te.b(WelcomeActivity.class, true, new te.e[]{new te.e("enterHomeAct", EnterHomeAct.class)}));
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
