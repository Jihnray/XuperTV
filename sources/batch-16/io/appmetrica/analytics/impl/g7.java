package io.appmetrica.analytics.impl;

import android.content.ContentValues;
import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.protobuf.nano.MessageNano;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class g7 implements Converter {
    public final d7 a;

    public g7() {
        this(null, 1, null);
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final ContentValues fromModel(f7 f7Var) {
        ContentValues contentValues = new ContentValues();
        Long l = f7Var.a;
        if (l != null) {
            contentValues.put("session_id", Long.valueOf(l.longValue()));
        }
        Wk wk = f7Var.b;
        if (wk != null) {
            contentValues.put("session_type", Integer.valueOf(wk.a));
        }
        Long l2 = f7Var.c;
        if (l2 != null) {
            contentValues.put("number_in_session", Long.valueOf(l2.longValue()));
        }
        cb cbVar = f7Var.d;
        if (cbVar != null) {
            contentValues.put("type", Integer.valueOf(cbVar.a));
        }
        Long l3 = f7Var.e;
        if (l3 != null) {
            contentValues.put("global_number", Long.valueOf(l3.longValue()));
        }
        Long l4 = f7Var.f;
        if (l4 != null) {
            contentValues.put("time", Long.valueOf(l4.longValue()));
        }
        d7 d7Var = this.a;
        contentValues.put("event_description", MessageNano.toByteArray(d7Var.a.fromModel(f7Var.g)));
        return contentValues;
    }

    public g7(d7 d7Var) {
        this.a = d7Var;
    }

    public /* synthetic */ g7(d7 d7Var, int i, kotlin.jvm.internal.g gVar) {
        this((i & 1) != 0 ? new d7(null, 1, null) : d7Var);
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final f7 toModel(ContentValues contentValues) {
        Wk wk;
        int iIntValue;
        Long asLong = contentValues.getAsLong("session_id");
        Integer asInteger = contentValues.getAsInteger("session_type");
        if (asInteger != null) {
            Integer numValueOf = Integer.valueOf(asInteger.intValue());
            wk = Wk.FOREGROUND;
            if (numValueOf != null && (iIntValue = numValueOf.intValue()) != 0 && iIntValue == 1) {
                wk = Wk.BACKGROUND;
            }
        } else {
            wk = null;
        }
        Long asLong2 = contentValues.getAsLong("number_in_session");
        Integer asInteger2 = contentValues.getAsInteger("type");
        return new f7(asLong, wk, asLong2, asInteger2 != null ? cb.a(asInteger2.intValue()) : null, contentValues.getAsLong("global_number"), contentValues.getAsLong("time"), this.a.toModel(contentValues.getAsByteArray("event_description")));
    }
}
