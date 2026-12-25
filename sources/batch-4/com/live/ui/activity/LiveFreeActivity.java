package com.live.ui.activity;

import android.view.KeyEvent;
import android.view.View;
import androidx.fragment.app.x;
import com.live.R$id;
import com.live.R$layout;
import com.module.basemvp.a;
import com.module.event.AwakenVoiceAssistEvent;
import g7.f;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.k;
import p7.e1;
import p7.s1;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class LiveFreeActivity extends a<k7.a> implements i7.a {
    public Map<Integer, View> H = new LinkedHashMap();
    private final String F = "LiveFreeActivity";
    private final s1 G = new s1();

    @Override // com.module.basemvp.a
    /* JADX INFO: renamed from: P5, reason: from bridge method before code generation */
    public k7.a i5() {
        return new k7.a(this, this);
    }

    @Override // com.module.basemvp.a
    public void j5(AwakenVoiceAssistEvent awakenVoiceAssistEvent) {
        k.f(awakenVoiceAssistEvent, "event");
        s1 s1Var = this.G;
        if (s1Var != null) {
            s1Var.ya(awakenVoiceAssistEvent);
        }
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

    @Override // com.module.basemvp.a
    protected void U4() {
        x xVarM = a4().m();
        k.e(xVarM, "supportFragmentManager.beginTransaction()");
        xVarM.r(R$id.mFlLive, this.G, "liveFrag").h();
        this.G.cb("FreeLive");
        f fVar = f.a;
        fVar.Y(e1.U0.a());
        fVar.X(fVar.q());
        this.G.ab(true);
    }

    @Override // com.module.basemvp.a, android.app.Activity
    protected void onPause() {
        super.onPause();
    }

    @Override // com.module.basemvp.a, android.app.Activity
    protected void onResume() {
        s1 s1Var;
        super.onResume();
        s1 s1Var2 = this.G;
        boolean z = false;
        if (s1Var2 != null && s1Var2.La()) {
            z = true;
        }
        if (!z && (s1Var = this.G) != null) {
            s1Var.Ta(true);
        }
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        s1 s1Var = this.G;
        if (s1Var != null) {
            s1Var.Pa();
        }
    }
}
