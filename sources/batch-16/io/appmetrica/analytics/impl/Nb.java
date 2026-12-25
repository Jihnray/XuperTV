package io.appmetrica.analytics.impl;

import android.location.Location;
import io.appmetrica.analytics.coreapi.internal.system.PermissionExtractor;
import io.appmetrica.analytics.locationapi.internal.LastKnownLocationExtractorProvider;
import io.appmetrica.analytics.locationapi.internal.LastKnownLocationExtractorProviderFactory;
import io.appmetrica.analytics.locationapi.internal.LocationControllerObserver;
import io.appmetrica.analytics.locationapi.internal.LocationFilter;
import io.appmetrica.analytics.locationapi.internal.LocationReceiverProvider;
import io.appmetrica.analytics.locationapi.internal.LocationReceiverProviderFactory;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Nb implements Lb {
    public final C0206we a = new C0206we();
    public final C0180vb b = new C0180vb();
    public final Xb c = new Xb();

    public final void a(Location location) {
    }

    public final void b(Object obj) {
    }

    public final Location getSystemLocation() {
        return null;
    }

    public final Location getUserLocation() {
        return null;
    }

    public final void init() {
    }

    public final void registerControllerObserver(LocationControllerObserver locationControllerObserver) {
    }

    public final void registerSource(LastKnownLocationExtractorProvider lastKnownLocationExtractorProvider) {
    }

    public final void unregisterSource(LastKnownLocationExtractorProvider lastKnownLocationExtractorProvider) {
    }

    public final void updateLocationFilter(LocationFilter locationFilter) {
    }

    public final void a(Object obj) {
    }

    public final LastKnownLocationExtractorProviderFactory getLastKnownExtractorProviderFactory() {
        return this.b;
    }

    public final LocationReceiverProviderFactory getLocationReceiverProviderFactory() {
        return this.c;
    }

    public final PermissionExtractor getPermissionExtractor() {
        return this.a;
    }

    public final void registerSource(LocationReceiverProvider locationReceiverProvider) {
    }

    public final void unregisterSource(LocationReceiverProvider locationReceiverProvider) {
    }

    public final void a(boolean z) {
    }
}
