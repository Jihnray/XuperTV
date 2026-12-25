package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.Handler;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.ServiceComponentsInitializer;
import io.appmetrica.analytics.coreutils.internal.reflection.ReflectionUtils;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import io.appmetrica.analytics.modulesapi.internal.service.ModuleServiceEntryPoint;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class fa {
    public static final fa d = new fa();
    public final C0135td a = new C0135td();
    public final ServiceComponentsInitializer b = ck.a();
    public boolean c = false;

    public final void a(Context context) {
        cd cdVar;
        C0026oa.a(context);
        this.b.onCreate(context);
        this.a.getClass();
        List<String> listA = C0026oa.I.s.a();
        ArrayList arrayList = new ArrayList(ud.j.m(listA, 10));
        for (String str : listA) {
            Object objLoadAndInstantiateClassWithDefaultConstructor = ReflectionUtils.loadAndInstantiateClassWithDefaultConstructor(str, ModuleServiceEntryPoint.class);
            if (objLoadAndInstantiateClassWithDefaultConstructor == null) {
                cdVar = new cd(str, false);
            } else {
                C0026oa.I.p().a((ModuleServiceEntryPoint<Object>) objLoadAndInstantiateClassWithDefaultConstructor);
                cdVar = new cd(str, true);
            }
            arrayList.add(cdVar);
        }
        new C0035ok(C0026oa.I.D().d).a(context);
        xo xoVar = C0026oa.I.D().c;
        synchronized (xoVar) {
            xoVar.a.a();
        }
        C0026oa.I.q().a();
        a().a(arrayList);
    }

    public final void b(Context context) {
        if (this.c) {
            return;
        }
        synchronized (this) {
            if (!this.c) {
                a(context);
                this.c = true;
            }
        }
    }

    public static dd a() {
        lk lkVar = C0026oa.I.d;
        if (lkVar.b == null) {
            synchronized (lkVar) {
                if (lkVar.b == null) {
                    lkVar.a.getClass();
                    db dbVarA = A9.a("IAA-SC");
                    lkVar.b = new A9(dbVarA, dbVarA.getLooper(), new Handler(dbVarA.getLooper()));
                }
            }
        }
        return new dd(lkVar.b, C0026oa.I.y(), "service_modules", new SystemTimeProvider());
    }
}
