package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.w2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0195w2 implements ProtobufConverter {
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final W1 fromModel(C0243y2 c0243y2) {
        W1 w1 = new W1();
        EnumC0219x2 enumC0219x2 = c0243y2.a;
        if (enumC0219x2 != null) {
            int iOrdinal = enumC0219x2.ordinal();
            if (iOrdinal == 0) {
                w1.a = 6;
            } else if (iOrdinal == 1) {
                w1.a = 1;
            } else if (iOrdinal == 2) {
                w1.a = 2;
            } else if (iOrdinal == 3) {
                w1.a = 3;
            } else if (iOrdinal == 4) {
                w1.a = 4;
            } else if (iOrdinal != 5) {
                w1.a = 0;
            } else {
                w1.a = 5;
            }
        }
        Boolean bool = c0243y2.b;
        if (bool != null) {
            if (bool.booleanValue()) {
                w1.b = 1;
            } else {
                w1.b = 0;
            }
        }
        return w1;
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final C0243y2 toModel(W1 w1) {
        EnumC0219x2 enumC0219x2;
        Boolean bool = null;
        switch (w1.a) {
            case 1:
                enumC0219x2 = EnumC0219x2.ACTIVE;
                break;
            case 2:
                enumC0219x2 = EnumC0219x2.WORKING_SET;
                break;
            case 3:
                enumC0219x2 = EnumC0219x2.FREQUENT;
                break;
            case 4:
                enumC0219x2 = EnumC0219x2.RARE;
                break;
            case 5:
                enumC0219x2 = EnumC0219x2.RESTRICTED;
                break;
            case 6:
                enumC0219x2 = EnumC0219x2.EXEMPTED;
                break;
            default:
                enumC0219x2 = null;
                break;
        }
        int i = w1.b;
        if (i == 0) {
            bool = Boolean.FALSE;
        } else if (i == 1) {
            bool = Boolean.TRUE;
        }
        return new C0243y2(enumC0219x2, bool);
    }
}
