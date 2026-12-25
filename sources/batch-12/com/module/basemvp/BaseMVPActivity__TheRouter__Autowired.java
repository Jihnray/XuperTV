package com.module.basemvp;

import androidx.annotation.Keep;
import java.util.Iterator;
import ob.i;
import sb.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@Keep
public class BaseMVPActivity__TheRouter__Autowired {
    public static final String TAG = "Created by kymjs, and APT Version is 1.2.1.";
    public static final String THEROUTER_APT_VERSION = "1.2.1";

    public static void autowiredInject(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            Iterator it = i.h().iterator();
            while (it.hasNext()) {
                try {
                    Boolean bool = (Boolean) ((wb.a) it.next()).a("boolean", aVar, new b("boolean", "extra_from_router", 0, "", "com.module.basemvp.BaseMVPActivity", "isFromRouter", false, "No desc."));
                    if (bool != null) {
                        aVar.B = bool.booleanValue();
                    }
                } catch (Exception e) {
                    if (i.o()) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }
}
