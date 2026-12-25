package s0;

import android.content.Context;
import com.advertlib.bean.AdInfo;
import java.io.File;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;
import o0.o;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c implements a {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(r0.b bVar, String str, s sVar) {
        k.f(str, "$adType");
        k.f(sVar, "$isSuccess");
        if (bVar != null) {
            bVar.a(str, sVar.a);
        }
    }

    @Override // s0.a
    public File a(Context context, String str, AdInfo adInfo) {
        k.f(context, "context");
        k.f(str, "adType");
        k.f(adInfo, "adInfo");
        m0.b bVar = m0.b.a;
        String url = adInfo.getUrl();
        if (url == null) {
            url = "";
        }
        return bVar.b(context, url);
    }

    @Override // s0.a
    public void b(Context context, final String str, AdInfo adInfo, final r0.b bVar) {
        k.f(context, "context");
        k.f(str, "adType");
        k.f(adInfo, "adInfo");
        final s sVar = new s();
        m0.b bVar2 = m0.b.a;
        String url = adInfo.getUrl();
        if (url == null) {
            url = "";
        }
        sVar.a = bVar2.e(context, url);
        o.a.V().post(new Runnable() { // from class: s0.b
            @Override // java.lang.Runnable
            public final void run() {
                c.d(bVar, str, sVar);
            }
        });
    }
}
