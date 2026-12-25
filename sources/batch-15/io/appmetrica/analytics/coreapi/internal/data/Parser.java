package io.appmetrica.analytics.coreapi.internal.data;

import td.m;
import td.n;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public interface Parser<IN, OUT> {

    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static <IN, OUT> OUT parseOrNull(Parser<? super IN, ? extends OUT> parser, IN in) {
            OUT out;
            try {
                m.a aVar = m.a;
                out = (OUT) m.a(parser.parse(in));
            } catch (Throwable th) {
                m.a aVar2 = m.a;
                out = (OUT) m.a(n.a(th));
            }
            if (m.c(out)) {
                return null;
            }
            return out;
        }
    }

    OUT parse(IN in);

    OUT parseOrNull(IN in);
}
