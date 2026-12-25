package com.google.firebase.messaging;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class m0 extends b4.a {
    public static final Parcelable.Creator<m0> CREATOR = new n0();
    Bundle a;
    private Map<String, String> b;
    private b c;

    public static class b {
        private final String a;
        private final String b;
        private final String[] c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f295d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f296e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String[] f297f;
        private final String g;
        private final String h;
        private final String i;
        private final String j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final String f298k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final String f299l;
        private final String m;
        private final Uri n;
        private final String o;
        private final Integer p;
        private final Integer q;
        private final Integer r;
        private final int[] s;
        private final Long t;
        private final boolean u;
        private final boolean v;
        private final boolean w;
        private final boolean x;
        private final boolean y;
        private final long[] z;

        private b(f0 f0Var) {
            this.a = f0Var.p("gcm.n.title");
            this.b = f0Var.h("gcm.n.title");
            this.c = b(f0Var, "gcm.n.title");
            this.f295d = f0Var.p("gcm.n.body");
            this.f296e = f0Var.h("gcm.n.body");
            this.f297f = b(f0Var, "gcm.n.body");
            this.g = f0Var.p("gcm.n.icon");
            this.i = f0Var.o();
            this.j = f0Var.p("gcm.n.tag");
            this.f298k = f0Var.p("gcm.n.color");
            this.f299l = f0Var.p("gcm.n.click_action");
            this.m = f0Var.p("gcm.n.android_channel_id");
            this.n = f0Var.f();
            this.h = f0Var.p("gcm.n.image");
            this.o = f0Var.p("gcm.n.ticker");
            this.p = f0Var.b("gcm.n.notification_priority");
            this.q = f0Var.b("gcm.n.visibility");
            this.r = f0Var.b("gcm.n.notification_count");
            this.u = f0Var.a("gcm.n.sticky");
            this.v = f0Var.a("gcm.n.local_only");
            this.w = f0Var.a("gcm.n.default_sound");
            this.x = f0Var.a("gcm.n.default_vibrate_timings");
            this.y = f0Var.a("gcm.n.default_light_settings");
            this.t = f0Var.j("gcm.n.event_time");
            this.s = f0Var.e();
            this.z = f0Var.q();
        }

        public String a() {
            return this.f295d;
        }

        public String c() {
            return this.a;
        }

        private static String[] b(f0 f0Var, String str) {
            Object[] objArrG = f0Var.g(str);
            if (objArrG == null) {
                return null;
            }
            String[] strArr = new String[objArrG.length];
            for (int i = 0; i < objArrG.length; i++) {
                strArr[i] = String.valueOf(objArrG[i]);
            }
            return strArr;
        }
    }

    public Map<String, String> f() {
        if (this.b == null) {
            this.b = e.a.a(this.a);
        }
        return this.b;
    }

    public b h() {
        if (this.c == null && f0.t(this.a)) {
            this.c = new b(new f0(this.a));
        }
        return this.c;
    }

    public m0(Bundle bundle) {
        this.a = bundle;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        n0.c(this, parcel, i);
    }
}
