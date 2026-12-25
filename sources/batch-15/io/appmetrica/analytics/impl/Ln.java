package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.control.Toggle;
import io.appmetrica.analytics.coreutils.internal.toggle.ConjunctiveCompositeThreadSafeToggle;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Ln {
    public final F3 a;
    public final Eo b;
    public final ConjunctiveCompositeThreadSafeToggle c;

    public Ln(Toggle toggle) {
        F3 f3 = new F3(oa.k().y());
        this.a = f3;
        Eo eo = new Eo();
        this.b = eo;
        Toggle[] toggleArr = new Toggle[3];
        toggleArr[0] = f3;
        toggleArr[1] = eo;
        toggleArr[2] = toggle == null ? new wo() : toggle;
        this.c = new ConjunctiveCompositeThreadSafeToggle(ud.j.h(toggleArr), "loc-def");
    }
}
