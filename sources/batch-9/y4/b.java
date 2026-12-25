package y4;

import a4.n;
import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.z2;
import com.google.firebase.analytics.connector.internal.f;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class b implements y4.a {
    private static volatile y4.a c;
    final q4.a a;
    final Map b;

    class a implements y4.a.a {
        final /* synthetic */ String a;

        a(String str) {
            this.a = str;
        }
    }

    public void a(String str, String str2, Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (com.google.firebase.analytics.connector.internal.b.f(str) && com.google.firebase.analytics.connector.internal.b.d(str2, bundle) && com.google.firebase.analytics.connector.internal.b.c(str, str2, bundle)) {
            com.google.firebase.analytics.connector.internal.b.b(str, str2, bundle);
            this.a.a(str, str2, bundle);
        }
    }

    b(q4.a aVar) {
        n.i(aVar);
        this.a = aVar;
        this.b = new ConcurrentHashMap();
    }

    public static y4.a d(x4.d dVar, Context context, u5.d dVar2) {
        n.i(dVar);
        n.i(context);
        n.i(dVar2);
        n.i(context.getApplicationContext());
        if (c == null) {
            synchronized (b.class) {
                if (c == null) {
                    Bundle bundle = new Bundle(1);
                    if (dVar.t()) {
                        dVar2.a(x4.a.class, new Executor() { // from class: y4.c
                            @Override // java.util.concurrent.Executor
                            public final void execute(Runnable runnable) {
                                runnable.run();
                            }
                        }, new u5.b() { // from class: y4.d
                            public final void a(u5.a aVar) {
                                b.e(aVar);
                            }
                        });
                        bundle.putBoolean("dataCollectionDefaultEnabled", dVar.s());
                    }
                    c = new b(z2.t(context, null, null, null, bundle).q());
                }
            }
        }
        return c;
    }

    static /* synthetic */ void e(u5.a aVar) {
        boolean z = ((x4.a) aVar.a()).a;
        synchronized (b.class) {
            ((b) n.i(c)).a.d(z);
        }
    }

    private final boolean f(String str) {
        if (!str.isEmpty() && this.b.containsKey(str) && this.b.get(str) != null) {
            return true;
        }
        return false;
    }

    public y4.a.a b(String str, y4.a.b bVar) {
        Object fVar;
        n.i(bVar);
        if (!com.google.firebase.analytics.connector.internal.b.f(str) || f(str)) {
            return null;
        }
        q4.a aVar = this.a;
        if ("fiam".equals(str)) {
            fVar = new com.google.firebase.analytics.connector.internal.d(aVar, bVar);
        } else if (!"crash".equals(str) && !"clx".equals(str)) {
            fVar = null;
        } else {
            fVar = new f(aVar, bVar);
        }
        if (fVar == null) {
            return null;
        }
        this.b.put(str, fVar);
        return new a(str);
    }

    public void c(String str, String str2, Object obj) {
        if (!com.google.firebase.analytics.connector.internal.b.f(str) || !com.google.firebase.analytics.connector.internal.b.g(str, str2)) {
            return;
        }
        this.a.c(str, str2, obj);
    }
}
