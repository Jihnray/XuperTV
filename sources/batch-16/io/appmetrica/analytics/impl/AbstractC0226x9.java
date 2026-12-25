package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.x9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class AbstractC0226x9 {
    public static final Set a;
    public static final EnumSet b;
    public static final EnumSet c;
    public static final EnumSet d;
    public static final EnumSet e;
    public static final EnumSet f;
    public static final EnumSet g;
    public static final EnumSet h;
    public static final List i;
    public static final List j;

    static {
        cb cbVar = cb.EVENT_TYPE_EXCEPTION_USER_PROTOBUF;
        cb cbVar2 = cb.EVENT_TYPE_EXCEPTION_USER_CUSTOM_PROTOBUF;
        cb cbVar3 = cb.EVENT_TYPE_EXCEPTION_UNHANDLED_PROTOBUF;
        cb cbVar4 = cb.EVENT_TYPE_EXCEPTION_UNHANDLED_FROM_FILE;
        cb cbVar5 = cb.EVENT_TYPE_PREV_SESSION_EXCEPTION_UNHANDLED_FROM_FILE;
        cb cbVar6 = cb.EVENT_TYPE_ANR;
        a = CollectionUtils.unmodifiableSetOf(new Integer[]{5892, 5896, 5891, 5889, 5890, 5968});
        cb cbVar7 = cb.EVENT_TYPE_UNDEFINED;
        cb cbVar8 = cb.EVENT_TYPE_PURGE_BUFFER;
        cb cbVar9 = cb.EVENT_TYPE_SEND_REFERRER;
        cb cbVar10 = cb.EVENT_TYPE_APP_ENVIRONMENT_UPDATED;
        cb cbVar11 = cb.EVENT_TYPE_APP_ENVIRONMENT_CLEARED;
        cb cbVar12 = cb.EVENT_TYPE_PREV_SESSION_NATIVE_CRASH_PROTOBUF;
        cb cbVar13 = cb.EVENT_TYPE_SET_SESSION_EXTRA;
        b = EnumSet.of(cbVar7, cbVar8, cbVar9, cbVar10, cbVar11, cb.EVENT_TYPE_ACTIVATION, cbVar12, cbVar5, cbVar13);
        cb cbVar14 = cb.EVENT_TYPE_UPDATE_FOREGROUND_TIME;
        cb cbVar15 = cb.EVENT_TYPE_CURRENT_SESSION_NATIVE_CRASH_PROTOBUF;
        c = EnumSet.of(cbVar14, cbVar4, cbVar5, cbVar12, cbVar15);
        cb cbVar16 = cb.EVENT_TYPE_REGULAR;
        d = EnumSet.of(cbVar4, cbVar5, cbVar3, cbVar, cbVar2, cbVar15, cbVar12, cbVar16, cb.EVENT_CLIENT_EXTERNAL_ATTRIBUTION, cb.EVENT_TYPE_SEND_ECOMMERCE_EVENT, cb.EVENT_TYPE_SEND_REVENUE_EVENT, cb.EVENT_TYPE_SEND_AD_REVENUE_EVENT, cbVar8, cb.EVENT_TYPE_INIT, cb.EVENT_TYPE_SEND_USER_PROFILE, cb.EVENT_TYPE_SET_USER_PROFILE_ID, cbVar9, cbVar10, cbVar11, cb.EVENT_TYPE_FIRST_ACTIVATION, cb.EVENT_TYPE_START, cb.EVENT_TYPE_APP_OPEN, cb.EVENT_TYPE_APP_UPDATE, cbVar6);
        e = EnumSet.of(cbVar16);
        f = EnumSet.of(cbVar16);
        g = EnumSet.of(cbVar12);
        h = EnumSet.of(cb.EVENT_TYPE_ALIVE, cbVar8, cbVar13, cbVar5, cbVar12);
        i = Arrays.asList(0, 6145, 4097, 8224);
        j = Arrays.asList(12290);
    }
}
