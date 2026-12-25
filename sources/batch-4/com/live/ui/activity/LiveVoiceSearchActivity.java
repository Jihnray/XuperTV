package com.live.ui.activity;

import android.content.Intent;
import android.view.KeyEvent;
import android.view.View;
import androidx.fragment.app.x;
import com.live.R$id;
import com.live.R$layout;
import i7.d;
import i7.e;
import java.util.LinkedHashMap;
import java.util.Map;
import k7.c;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;
import p7.s1;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class LiveVoiceSearchActivity extends com.module.basemvp.a<d> implements e {
    public static final a I = new a(null);
    public Map<Integer, View> H = new LinkedHashMap();
    private final String F = LiveVoiceSearchActivity.class.getSimpleName();
    private final s1 G = new s1();

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    @Override // com.module.basemvp.a
    /* JADX INFO: renamed from: P5, reason: from bridge method before code generation */
    public d i5() {
        return new c(this, this);
    }

    @Override // com.module.basemvp.a
    protected int l5() {
        return R$layout.activity_live;
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        k.f(keyEvent, "event");
        boolean zOnKeyDown = this.G.onKeyDown(i, keyEvent);
        return zOnKeyDown ? zOnKeyDown : super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        k.f(keyEvent, "event");
        boolean zOa = this.G.Oa(i, keyEvent);
        return zOa ? zOa : super.onKeyUp(i, keyEvent);
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        k.f(intent, "intent");
        super.onNewIntent(intent);
        d dVarH5 = h5();
        String stringExtra = intent.getStringExtra("voice_channel_code");
        if (stringExtra == null) {
            stringExtra = "";
        }
        dVarH5.S(stringExtra);
        h5().g1();
    }

    @Override // com.module.basemvp.a
    protected void U4() {
        h5().q1();
        this.G.cb("VoiceLive");
        x xVarM = a4().m();
        k.e(xVarM, "supportFragmentManager.beginTransaction()");
        xVarM.q(R$id.mFlLive, this.G).h();
        d dVarH5 = h5();
        String stringExtra = getIntent().getStringExtra("voice_channel_code");
        if (stringExtra == null) {
            stringExtra = "";
        }
        dVarH5.S(stringExtra);
    }

    @Override // com.module.basemvp.a, android.app.Activity
    protected void onPause() {
        super.onPause();
        s1 s1Var = this.G;
        if (s1Var != null) {
            s1Var.Pa();
        }
    }

    @Override // com.module.basemvp.a, android.app.Activity
    protected void onResume() {
        super.onResume();
        s1 s1Var = this.G;
        if (s1Var != null) {
            s1.Ua(s1Var, false, 1, null);
        }
    }
}
