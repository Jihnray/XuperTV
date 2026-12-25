package com.interactive.brasiliptv.service;

import com.google.firebase.iid.FirebaseInstanceId;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.m0;
import com.module.event.OrderPaymentSuccessfulDialogEvent;
import com.module.event.OrderPaymentSuccessfulEvent;
import core.request.result.UserInfo;
import eb.e0;
import i2.b;
import java.util.Map;
import jd.a;
import kotlin.jvm.internal.k;
import re.c;
import td.l;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class MyFirebaseMessagingService extends FirebaseMessagingService {
    private final String g = MyFirebaseMessagingService.class.getSimpleName();
    private final String h = "1";
    private final String i = "0";
    private final String j = "2";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final l<String, String> f334k = new l<>("1", "2");

    private final boolean v(Map<String, String> map, l<String, String> lVar) {
        return k.a(map.get("messageType"), lVar.c()) && (k.a(this.i, lVar.d()) || k.a(map.get("type"), lVar.d()));
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void q(m0 m0Var) {
        k.f(m0Var, "remoteMessage");
        super.q(m0Var);
        if (m0Var.h() == null) {
            Map<String, String> mapF = m0Var.f();
            k.e(mapF, "remoteMessage.data");
            w(mapF);
        }
        m0.b bVarH = m0Var.h();
        if (bVarH != null) {
            b.b(this.g, "Message Notification title: " + bVarH.c(), new Object[0]);
            b.b(this.g, "Message Notification Body: " + bVarH.a(), new Object[0]);
            b.b(this.g, "Message Notification data: " + m0Var.f(), new Object[0]);
        }
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void s(String str) {
        k.f(str, "token");
        super.s(str);
        b.b(this.g, "Refreshed token: " + str, new Object[0]);
        b.b(this.g, "firebase " + FirebaseInstanceId.i().n(), new Object[0]);
        a.a.l(str);
    }

    private final void w(Map<String, String> map) {
        String userId;
        if (map.isEmpty()) {
            return;
        }
        b.b(this.g, "receive in app message.", new Object[0]);
        b.b(this.g, "message data:" + map + '.', new Object[0]);
        UserInfo userInfoX = e0.a.x();
        if (userInfoX != null) {
            userId = userInfoX.getUserId();
        } else {
            userId = null;
        }
        if (k.a(userId, map.get("userId")) && v(map, this.f334k)) {
            c.d().m(new OrderPaymentSuccessfulEvent());
            c cVarD = c.d();
            String str = map.get("title");
            String str2 = "";
            if (str == null) {
                str = "";
            }
            String str3 = map.get("text");
            if (str3 != null) {
                str2 = str3;
            }
            cVarD.m(new OrderPaymentSuccessfulDialogEvent(str, str2));
        }
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void p() {
        super.p();
        b.b(this.g, "onDeletedMessages", new Object[0]);
    }
}
