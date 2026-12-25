package io.appmetrica.analytics.screenshot.internal;

import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import io.appmetrica.analytics.modulesapi.internal.client.BundleToServiceConfigConverter;
import io.appmetrica.analytics.modulesapi.internal.client.ClientContext;
import io.appmetrica.analytics.modulesapi.internal.client.ModuleClientEntryPoint;
import io.appmetrica.analytics.modulesapi.internal.client.ModuleServiceConfig;
import io.appmetrica.analytics.modulesapi.internal.client.ServiceConfigExtensionConfiguration;
import io.appmetrica.analytics.modulesapi.internal.client.ServiceConfigUpdateListener;
import io.appmetrica.analytics.screenshot.impl.C0292h;
import io.appmetrica.analytics.screenshot.impl.C0296l;
import io.appmetrica.analytics.screenshot.impl.C0297m;
import io.appmetrica.analytics.screenshot.impl.C0306w;
import io.appmetrica.analytics.screenshot.impl.C0307x;
import io.appmetrica.analytics.screenshot.impl.D;
import io.appmetrica.analytics.screenshot.impl.F;
import io.appmetrica.analytics.screenshot.impl.I;
import io.appmetrica.analytics.screenshot.impl.T;
import io.appmetrica.analytics.screenshot.impl.V;
import java.util.Iterator;
import kotlin.jvm.internal.k;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ScreenshotClientModuleEntryPoint extends ModuleClientEntryPoint<D> {
    private C0296l a;
    private V d;
    private final C0292h b = new C0292h();
    private final ScreenshotClientModuleEntryPoint$configUpdateListener$1 c = new ServiceConfigUpdateListener<D>() { // from class: io.appmetrica.analytics.screenshot.internal.ScreenshotClientModuleEntryPoint$configUpdateListener$1
        @Override // io.appmetrica.analytics.modulesapi.internal.client.ServiceConfigUpdateListener
        public void onServiceConfigUpdated(ModuleServiceConfig<D> moduleServiceConfig) {
            C0296l c0296l;
            ScreenshotClientModuleEntryPoint screenshotClientModuleEntryPoint = this.a;
            synchronized (screenshotClientModuleEntryPoint) {
                D featuresConfig = moduleServiceConfig.getFeaturesConfig();
                V v = null;
                if (featuresConfig != null) {
                    boolean zB = featuresConfig.b();
                    F fA = featuresConfig.a();
                    c0296l = new C0296l(zB, fA != null ? new C0297m(fA) : null);
                } else {
                    c0296l = null;
                }
                screenshotClientModuleEntryPoint.a = c0296l;
                if (screenshotClientModuleEntryPoint.d != null) {
                    V v2 = screenshotClientModuleEntryPoint.d;
                    if (v2 == null) {
                        k.u("screenshotCaptorsController");
                    } else {
                        v = v2;
                    }
                    v.a(screenshotClientModuleEntryPoint.a);
                }
                t tVar = t.a;
            }
        }
    };
    private final String e = "screenshot";
    private final ScreenshotClientModuleEntryPoint$serviceConfigExtensionConfiguration$1 f = new ServiceConfigExtensionConfiguration<D>() { // from class: io.appmetrica.analytics.screenshot.internal.ScreenshotClientModuleEntryPoint$serviceConfigExtensionConfiguration$1
        @Override // io.appmetrica.analytics.modulesapi.internal.client.ServiceConfigExtensionConfiguration
        public BundleToServiceConfigConverter<D> getBundleConverter() {
            return this.a.b;
        }

        @Override // io.appmetrica.analytics.modulesapi.internal.client.ServiceConfigExtensionConfiguration
        public ServiceConfigUpdateListener<D> getServiceConfigUpdateListener() {
            return this.a.c;
        }
    };

    public void initClientSide(ClientContext clientContext) {
        synchronized (this) {
            C0307x c0307x = new C0307x(clientContext);
            this.d = new V(AndroidUtils.isApiAchieved(34) ? new C0306w(clientContext, c0307x) : new I(clientContext, c0307x));
            t tVar = t.a;
        }
    }

    public void onActivated() {
        synchronized (this) {
            V v = this.d;
            if (v != null) {
                C0296l c0296l = this.a;
                Iterator it = v.a.iterator();
                while (it.hasNext()) {
                    ((T) it.next()).a();
                }
                v.a(c0296l);
            }
            t tVar = t.a;
        }
    }

    public String getIdentifier() {
        return this.e;
    }

    public ServiceConfigExtensionConfiguration<D> getServiceConfigExtensionConfiguration() {
        return this.f;
    }
}
