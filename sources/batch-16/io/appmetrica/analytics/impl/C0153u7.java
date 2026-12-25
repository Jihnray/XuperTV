package io.appmetrica.analytics.impl;

import android.content.ContentValues;
import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.protobuf.nano.MessageNano;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.u7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0153u7 implements Converter {
    public final C0090r7 a;

    public C0153u7() {
        this(null, 1, null);
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final ContentValues fromModel(C0129t7 c0129t7) {
        ContentValues contentValues = new ContentValues();
        Long l = c0129t7.a;
        if (l != null) {
            contentValues.put("id", Long.valueOf(l.longValue()));
        }
        Wk wk = c0129t7.b;
        if (wk != null) {
            contentValues.put("type", Integer.valueOf(wk.a));
        }
        String str = c0129t7.c;
        if (str != null) {
            contentValues.put("report_request_parameters", str);
        }
        C0090r7 c0090r7 = this.a;
        contentValues.put("session_description", MessageNano.toByteArray(c0090r7.a.fromModel(c0129t7.d)));
        return contentValues;
    }

    public C0153u7(C0090r7 c0090r7) {
        this.a = c0090r7;
    }

    public /* synthetic */ C0153u7(C0090r7 c0090r7, int i, kotlin.jvm.internal.g gVar) {
        this((i & 1) != 0 ? new C0090r7(null, 1, null) : c0090r7);
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final C0129t7 toModel(ContentValues contentValues) {
        Wk wk;
        int iIntValue;
        Long asLong = contentValues.getAsLong("id");
        Integer asInteger = contentValues.getAsInteger("type");
        if (asInteger != null) {
            Integer numValueOf = Integer.valueOf(asInteger.intValue());
            wk = Wk.FOREGROUND;
            if (numValueOf != null && (iIntValue = numValueOf.intValue()) != 0 && iIntValue == 1) {
                wk = Wk.BACKGROUND;
            }
        } else {
            wk = null;
        }
        return new C0129t7(asLong, wk, contentValues.getAsString("report_request_parameters"), this.a.toModel(contentValues.getAsByteArray("session_description")));
    }
}
