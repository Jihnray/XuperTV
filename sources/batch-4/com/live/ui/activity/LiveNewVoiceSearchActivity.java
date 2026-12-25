package com.live.ui.activity;

import android.view.KeyEvent;
import android.view.View;
import androidx.fragment.app.x;
import ca.i;
import ca.q0;
import com.live.R$id;
import com.live.R$layout;
import com.module.event.AwakenVoiceAssistEvent;
import com.module.event.FinishVoiceLiveEvent;
import core.request.result.ActiveResult;
import core.request.result.LoginResult;
import core.request.result.PosterList;
import ea.h;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import p7.s1;
import re.m;
import ud.j;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class LiveNewVoiceSearchActivity extends com.module.basemvp.a<i7.b> implements i7.c {
    public static final a W = new a(null);
    private static final String X = "channelCode";
    private static final String Y = "channelName";
    private static final String Z = "channelNumber";
    private static final String d0 = "channelPoster";

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private static final String f359e0 = "isFromOutSide";
    public Map<Integer, View> V = new LinkedHashMap();
    private final String F = LiveNewVoiceSearchActivity.class.getSimpleName();
    private final s1 G = new s1();
    private final td.f H = td.g.a(new b());
    private final td.f I = td.g.a(new c());
    private final td.f J = td.g.a(new d());
    private final td.f K = td.g.a(new g());
    private final td.f L = td.g.a(new f());

    static final class b extends l implements ee.a<String> {
        b() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final String invoke() {
            String stringExtra = LiveNewVoiceSearchActivity.this.getIntent().getStringExtra(LiveNewVoiceSearchActivity.W.a());
            return stringExtra == null ? "" : stringExtra;
        }
    }

    static final class c extends l implements ee.a<String> {
        c() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final String invoke() {
            String stringExtra = LiveNewVoiceSearchActivity.this.getIntent().getStringExtra(LiveNewVoiceSearchActivity.W.b());
            return stringExtra == null ? "" : stringExtra;
        }
    }

    static final class d extends l implements ee.a<Integer> {
        d() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Integer invoke() {
            return Integer.valueOf(LiveNewVoiceSearchActivity.this.getIntent().getIntExtra(LiveNewVoiceSearchActivity.W.c(), -1));
        }
    }

    public static final class e implements h.a {
        e() {
        }

        public void a(boolean z, String str, ActiveResult activeResult, LoginResult loginResult, String str2, String str3) {
            k.f(str, "errorCode");
            k.f(str2, "uri");
            k.f(str3, "accountType");
            if (z) {
                LiveNewVoiceSearchActivity.this.h5().J1();
            }
        }
    }

    static final class f extends l implements ee.a<Boolean> {
        f() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Boolean invoke() {
            return Boolean.valueOf(LiveNewVoiceSearchActivity.this.getIntent().getBooleanExtra(LiveNewVoiceSearchActivity.W.e(), false));
        }
    }

    static final class g extends l implements ee.a<List<? extends PosterList>> {
        g() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final List<PosterList> invoke() {
            String strU2 = LiveNewVoiceSearchActivity.this.u2();
            String strE = q0.a.d.e();
            String stringExtra = LiveNewVoiceSearchActivity.this.getIntent().getStringExtra(LiveNewVoiceSearchActivity.W.d());
            if (stringExtra == null) {
                stringExtra = "";
            }
            return j.b(new PosterList(strU2, strE, stringExtra));
        }
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final String a() {
            return LiveNewVoiceSearchActivity.X;
        }

        public final String b() {
            return LiveNewVoiceSearchActivity.Y;
        }

        public final String c() {
            return LiveNewVoiceSearchActivity.Z;
        }

        public final String d() {
            return LiveNewVoiceSearchActivity.d0;
        }

        public final String e() {
            return LiveNewVoiceSearchActivity.f359e0;
        }
    }

    @Override // i7.c
    public int E0() {
        return ((Number) this.J.getValue()).intValue();
    }

    @Override // i7.c
    public String F3() {
        return (String) this.I.getValue();
    }

    @Override // i7.c
    public List<PosterList> R2() {
        return (List) this.K.getValue();
    }

    @Override // i7.c
    public void T2(String str) {
        k.f(str, "errorCode");
        com.module.basemvp.a.F5(this, str, false, null, null, null, null, null, 126, null);
    }

    @Override // com.module.basemvp.a
    protected void U4() {
        this.G.cb("NewVoiceLive");
        if (b6()) {
            this.G.fb("voice/search/app/live");
        } else {
            this.G.fb("voice/search/live");
        }
        this.G.ab(true);
        long longExtra = getIntent().getLongExtra("startTime", -1L);
        int intExtra = getIntent().getIntExtra("itemPosition", -1);
        String stringExtra = getIntent().getStringExtra("searchWord");
        if (stringExtra != null) {
            i.a.d(stringExtra, F3(), intExtra, this.G.wa(), longExtra);
        }
        x xVarM = a4().m();
        k.e(xVarM, "supportFragmentManager.beginTransaction()");
        xVarM.q(R$id.mFlLive, this.G).h();
        h.a.I(new e());
    }

    @Override // com.module.basemvp.a
    /* JADX INFO: renamed from: Z5, reason: from bridge method before code generation */
    public i7.b i5() {
        return new k7.b(this, this);
    }

    public boolean b6() {
        return ((Boolean) this.L.getValue()).booleanValue();
    }

    @m
    public final void finishVioceMsg(FinishVoiceLiveEvent finishVoiceLiveEvent) {
        k.f(finishVoiceLiveEvent, "finishEvent");
        finish();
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
        return R$layout.activity_live_new_voice_search;
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (eb.a.a.c().size() != 1) {
            super.onBackPressed();
        } else {
            sb.c.q(ob.i.d("http://module_main/HomeActivity").u("formPageKey", 3).t(67108864), this, null, 2, null);
            finish();
        }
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

    @Override // i7.c
    public String u2() {
        return (String) this.H.getValue();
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
            s1Var.Ta(true);
        }
    }
}
