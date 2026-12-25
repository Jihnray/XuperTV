package io.appmetrica.analytics.billing.impl;

import android.content.Context;
import io.appmetrica.analytics.billinginterface.internal.BillingType;
import io.appmetrica.analytics.billinginterface.internal.config.BillingConfig;
import io.appmetrica.analytics.billinginterface.internal.monitor.BillingMonitor;
import io.appmetrica.analytics.billinginterface.internal.monitor.DummyBillingMonitor;
import io.appmetrica.analytics.billingv6.internal.BillingLibraryMonitor;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.ServiceModuleReporterComponentContext;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.ServiceModuleReporterComponentLifecycleListener;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.applicationstate.ApplicationState;
import io.appmetrica.analytics.coreutils.internal.reflection.ReflectionUtils;
import io.appmetrica.analytics.modulesapi.internal.service.ServiceContext;
import java.lang.reflect.Field;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class m implements ServiceModuleReporterComponentLifecycleListener {
    public final ServiceContext a;
    public B b;
    public BillingMonitor c;

    public final void a(B b) {
        BillingConfig billingConfig;
        BillingMonitor billingMonitor = this.c;
        if (billingMonitor != null) {
            if (b != null) {
                A a = b.b;
                billingConfig = new BillingConfig(a.a, a.b);
            } else {
                billingConfig = null;
            }
            billingMonitor.onBillingConfigChanged(billingConfig);
        }
        this.b = b;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.servicecomponents.ServiceModuleReporterComponentLifecycleListener
    public final void onMainReporterCreated(ServiceModuleReporterComponentContext serviceModuleReporterComponentContext) {
        String str;
        BillingType billingType;
        BillingMonitor billingLibraryMonitor;
        BillingMonitor dummyBillingMonitor;
        Field field;
        if (serviceModuleReporterComponentContext.getConfig().isRevenueAutoTrackingEnabled()) {
            Context context = this.a.getContext();
            IHandlerExecutor defaultExecutor = this.a.getExecutorProvider().getDefaultExecutor();
            Executor uiExecutor = this.a.getExecutorProvider().getUiExecutor();
            try {
                Class<?> clsFindClass = ReflectionUtils.findClass("com.android.billingclient.BuildConfig");
                str = (String) ((clsFindClass == null || (field = clsFindClass.getField("VERSION_NAME")) == null) ? null : field.get(null));
            } catch (Throwable unused) {
                str = null;
            }
            if (str == null || me.l.j(str) || me.l.o(str, "2.", false, 2, null) || me.l.o(str, "3.", false, 2, null) || me.l.o(str, "4.", false, 2, null)) {
                billingType = BillingType.NONE;
            } else if (me.l.o(str, "5.", false, 2, null) || me.l.o(str, "6.", false, 2, null) || me.l.o(str, "7.", false, 2, null)) {
                billingType = BillingType.LIBRARY_V6;
            } else {
                billingType = me.l.o(str, "8.", false, 2, null) ? BillingType.LIBRARY_V8 : BillingType.LIBRARY_V8;
            }
            k kVar = new k(this.a.getServiceStorageProvider().createBinaryStateStorageFactory("auto_inapp_collecting_info_data", new e(), new C0016b(null, 1, null)).create(this.a.getContext()));
            j jVar = new j(serviceModuleReporterComponentContext.getReporter(), this.a.getExecutorProvider().getReportRunnableExecutor(), null, 4, null);
            int i = l.a[billingType.ordinal()];
            if (i == 1) {
                billingLibraryMonitor = new BillingLibraryMonitor(context, defaultExecutor, uiExecutor, kVar, jVar, null, null, 96, null);
                dummyBillingMonitor = billingLibraryMonitor;
            } else if (i != 2) {
                dummyBillingMonitor = new DummyBillingMonitor();
            } else {
                billingLibraryMonitor = new io.appmetrica.analytics.billingv8.internal.BillingLibraryMonitor(context, defaultExecutor, uiExecutor, kVar, jVar, null, null, 96, null);
                dummyBillingMonitor = billingLibraryMonitor;
            }
            this.c = dummyBillingMonitor;
            a(this.b);
            if (this.a.getApplicationStateProvider().registerStickyObserver(new md.b(this)) == ApplicationState.VISIBLE) {
                try {
                    BillingMonitor billingMonitor = this.c;
                    if (billingMonitor != null) {
                        billingMonitor.onSessionResumed();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public m(ServiceContext serviceContext, B b) {
        this.a = serviceContext;
        this.b = b;
    }

    public static final void a(m mVar, ApplicationState applicationState) {
        mVar.getClass();
        if (applicationState == ApplicationState.VISIBLE) {
            try {
                BillingMonitor billingMonitor = mVar.c;
                if (billingMonitor != null) {
                    billingMonitor.onSessionResumed();
                }
            } catch (Throwable unused) {
            }
        }
    }
}
