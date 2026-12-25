package io.appmetrica.analytics.impl;

import android.content.Context;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Ve implements Sc {
    public final Context a;
    public final String b;
    public final String c;

    public final Ve a(Context context, String str, String str2) {
        return new Ve(context, str, str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Ve)) {
            return false;
        }
        Ve ve = (Ve) obj;
        return kotlin.jvm.internal.k.a(this.a, ve.a) && kotlin.jvm.internal.k.a(this.b, ve.b) && kotlin.jvm.internal.k.a(this.c, ve.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "PreferencesBasedModuleEntryPoint(context=" + this.a + ", prefName=" + this.b + ", prefValueName=" + this.c + ')';
    }

    public static Ve a(Ve ve, Context context, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            context = ve.a;
        }
        if ((i & 2) != 0) {
            str = ve.b;
        }
        if ((i & 4) != 0) {
            str2 = ve.c;
        }
        ve.getClass();
        return new Ve(context, str, str2);
    }

    public Ve(Context context, String str, String str2) {
        this.a = context;
        this.b = str;
        this.c = str2;
    }

    @Override // io.appmetrica.analytics.impl.Sc
    public final String a() {
        String string = this.a.getSharedPreferences(this.b, 0).getString(this.c, "");
        return string == null ? "" : string;
    }
}
