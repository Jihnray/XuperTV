package io.appmetrica.analytics.impl;

import java.util.HashMap;
import java.util.LinkedList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Y8 extends Gf {
    public final C0118si a;
    public final HashMap b;
    public final C0087r4 c;

    public final HashMap a() {
        HashMap map = new HashMap();
        map.put(cb.EVENT_TYPE_ACTIVATION, new h(this.a));
        map.put(cb.EVENT_TYPE_START, new Fl(this.a));
        map.put(cb.EVENT_TYPE_REGULAR, new Hg(this.a));
        jb jbVar = new jb(this.a);
        map.put(cb.EVENT_TYPE_EXCEPTION_USER_PROTOBUF, jbVar);
        map.put(cb.EVENT_TYPE_EXCEPTION_USER_CUSTOM_PROTOBUF, jbVar);
        map.put(cb.EVENT_TYPE_SEND_REFERRER, jbVar);
        map.put(cb.EVENT_TYPE_CUSTOM_EVENT, jbVar);
        cb cbVar = cb.EVENT_TYPE_SET_SESSION_EXTRA;
        C0118si c0118si = this.a;
        map.put(cbVar, new Al(c0118si, c0118si.t));
        map.put(cb.EVENT_TYPE_APP_OPEN, new Og(this.a));
        map.put(cb.EVENT_TYPE_PURGE_BUFFER, new Sf(this.a));
        map.put(cb.EVENT_TYPE_CURRENT_SESSION_NATIVE_CRASH_PROTOBUF, new C0128t6(this.a));
        map.put(cb.EVENT_TYPE_PREV_SESSION_NATIVE_CRASH_PROTOBUF, new C0207wf(this.a));
        map.put(cb.EVENT_TYPE_EXCEPTION_UNHANDLED_FROM_FILE, new Wn(this.a));
        map.put(cb.EVENT_TYPE_PREV_SESSION_EXCEPTION_UNHANDLED_FROM_FILE, new C0231xf(this.a));
        map.put(cb.EVENT_TYPE_EXCEPTION_UNHANDLED_PROTOBUF, new Vn(this.a));
        map.put(cb.EVENT_TYPE_ANR, jbVar);
        cb cbVar2 = cb.EVENT_TYPE_APP_ENVIRONMENT_UPDATED;
        C0118si c0118si2 = this.a;
        map.put(cbVar2, new Al(c0118si2, c0118si2.e));
        cb cbVar3 = cb.EVENT_TYPE_APP_ENVIRONMENT_CLEARED;
        C0118si c0118si3 = this.a;
        map.put(cbVar3, new Al(c0118si3, c0118si3.f));
        map.put(cb.EVENT_TYPE_SEND_USER_PROFILE, jbVar);
        cb cbVar4 = cb.EVENT_TYPE_SET_USER_PROFILE_ID;
        C0118si c0118si4 = this.a;
        map.put(cbVar4, new Al(c0118si4, c0118si4.k));
        map.put(cb.EVENT_TYPE_SEND_REVENUE_EVENT, jbVar);
        map.put(cb.EVENT_TYPE_SEND_AD_REVENUE_EVENT, jbVar);
        map.put(cb.EVENT_TYPE_CLEANUP, jbVar);
        map.put(cb.EVENT_TYPE_SEND_ECOMMERCE_EVENT, jbVar);
        map.put(cb.EVENT_TYPE_WEBVIEW_SYNC, jbVar);
        map.put(cb.EVENT_CLIENT_EXTERNAL_ATTRIBUTION, new F9(this.a));
        return map;
    }

    public final C0118si b() {
        return this.a;
    }

    public Y8(Y4 y4) {
        C0118si c0118si = new C0118si(y4);
        this.a = c0118si;
        this.c = new C0087r4(c0118si);
        this.b = a();
    }

    public final void a(cb cbVar, pa paVar) {
        this.b.put(cbVar, paVar);
    }

    public final X8 a(int i) {
        LinkedList linkedList = new LinkedList();
        cb cbVarA = cb.a(i);
        C0087r4 c0087r4 = this.c;
        if (c0087r4 != null) {
            c0087r4.a(cbVarA, linkedList);
        }
        pa paVar = (pa) this.b.get(cbVarA);
        if (paVar != null) {
            paVar.a(linkedList);
        }
        return new W8(linkedList);
    }

    public final pa a(cb cbVar) {
        return (pa) this.b.get(cbVar);
    }
}
