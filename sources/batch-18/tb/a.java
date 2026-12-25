package tb;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import ob.d;
import ob.j;
import qb.e;
import sb.c;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a {
    public static final a a = new a();
    private static final ConcurrentHashMap<String, List<ub.a>> b = new ConcurrentHashMap<>();

    private a() {
    }

    public final synchronized void a(c cVar, Context context) {
        Context contextC;
        k.f(cVar, "navigator");
        if (TextUtils.isEmpty(cVar.h())) {
            return;
        }
        j.c("ActionManager", "handleAction->" + cVar.i(), C0026a.e);
        ArrayList<ub.a> arrayList = new ArrayList();
        List<ub.a> list = b.get(cVar.h());
        CopyOnWriteArrayList<ub.a> copyOnWriteArrayList = list != null ? new CopyOnWriteArrayList(list) : null;
        Bundle bundle = new Bundle();
        if (copyOnWriteArrayList != null) {
            for (ub.a aVar : copyOnWriteArrayList) {
                if (aVar != null) {
                    aVar.d(bundle);
                    e.b(new qb.a(cVar.i()));
                    if (context == null) {
                        contextC = d.c();
                        k.c(contextC);
                    } else {
                        contextC = context;
                    }
                    boolean zB = aVar.b(contextC, cVar);
                    Bundle bundleA = aVar.a();
                    arrayList.add(aVar);
                    if (zB) {
                        bundle = bundleA;
                        break;
                    }
                    bundle = bundleA;
                }
            }
        }
        for (ub.a aVar2 : arrayList) {
            aVar2.d(bundle);
            aVar2.c();
        }
    }

    /* JADX INFO: renamed from: tb.a$a, reason: collision with other inner class name */
    static final class C0026a extends l implements ee.a<t> {
        public static final C0026a e = new C0026a();

        C0026a() {
            super(0);
        }

        public final void b() {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            k.e(stackTrace, "currentThread().stackTrace");
            for (StackTraceElement stackTraceElement : stackTrace) {
                j.d("ActionManager", String.valueOf(stackTraceElement), null, 4, null);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            b();
            return t.a;
        }
    }

    public final boolean b(c cVar) {
        k.f(cVar, "navigator");
        return b.get(cVar.h()) != null;
    }
}
