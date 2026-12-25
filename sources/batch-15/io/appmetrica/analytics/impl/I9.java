package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.parsing.JsonUtils;
import io.appmetrica.analytics.coreutils.internal.time.TimeProvider;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class I9 extends Sg {
    public final J9 b;

    @Override // io.appmetrica.analytics.impl.Sg
    public final boolean a(Q5 q5) {
        long jOptLong;
        J9 j9 = this.b;
        C9 c9 = j9.a.t().B;
        Long lValueOf = c9 != null ? Long.valueOf(c9.a) : null;
        if (lValueOf != null) {
            yo yoVar = j9.a.t;
            synchronized (yoVar) {
                jOptLong = yoVar.a.a().optLong("external_attribution_window_start", -1L);
            }
            if (jOptLong < 0) {
                jOptLong = j9.b.currentTimeMillis();
                j9.a.t.a(jOptLong);
            }
            if (j9.b.currentTimeMillis() - jOptLong <= lValueOf.longValue()) {
                B9 b9 = (B9) MessageNano.mergeFrom(new B9(), q5.getValueBytes());
                int i = b9.a;
                String str = new String(b9.b, me.d.b);
                String str2 = (String) this.b.a.c.k().get(Integer.valueOf(i));
                if (str2 != null) {
                    try {
                        if (!(!JsonUtils.isEqualTo(new JSONObject(str), new JSONObject(str2)))) {
                            this.a.m.info("Ignoring attribution of type `" + L9.a(i) + "` with value `" + str + "` since it is not new", new Object[0]);
                            return true;
                        }
                    } catch (Throwable unused) {
                    }
                }
                J9 j10 = this.b;
                Map mapK = j10.a.c.k();
                mapK.put(Integer.valueOf(i), str);
                j10.a.c.b(mapK);
                this.a.m.info("Handling attribution of type `" + L9.a(i) + '`', new Object[0]);
                return false;
            }
        }
        this.a.m.info("Ignoring attribution since out of collecting interval", new Object[0]);
        return true;
    }

    public I9(Y4 y4, TimeProvider timeProvider) {
        super(y4);
        this.b = new J9(y4, timeProvider);
    }
}
