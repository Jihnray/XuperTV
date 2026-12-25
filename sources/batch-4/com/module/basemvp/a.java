package com.module.basemvp;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Toast;
import androidx.fragment.app.o;
import ca.d1;
import ca.e0;
import ca.k1;
import ca.p1;
import ca.w1;
import ca.x;
import cb.e1;
import com.module.R;
import com.module.event.AwakenVoiceAssistEvent;
import com.module.event.OrderPaymentSuccessfulDialogEvent;
import com.module.event.RemoteLoginEvent;
import com.request.bean.UserTokenInvalidEvent;
import d9.b;
import gc.d;
import h9.a;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.k;
import l9.e;
import me.jessyan.autosize.AutoSizeCompat;
import me.l;
import ob.i;
import org.greenrobot.eventbus.ThreadMode;
import re.m;
import v2.g;
import z0.c;
import z0.h;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class a<P extends h9.a> extends e9.a implements e0.b {
    public static final a E = new a(null);
    private boolean A;
    public boolean B;
    private boolean C;
    public Map<Integer, View> D = new LinkedHashMap();
    private final String v = "BaseMVPActivity";
    public P w;
    private long x;
    protected Context y;
    private Toast z;

    public final void I5(int i, boolean z, Boolean bool, String str, String str2, String str3, String str4, String str5, String str6, String str7, Integer num) {
        String string;
        k.f(str, "errMsg");
        k.f(str2, "uri");
        k.f(str3, "bussType");
        k.f(str4, "mCode");
        k.f(str5, "title");
        k.f(str6, "host");
        k.f(str7, "cdnType");
        String strE = !TextUtils.isEmpty(str) ? str : x.a.e(H4(), i);
        c.a.f(str4, str5, str6, str3, str7, !TextUtils.isEmpty(str) ? l.e0(str, "-", null, 2, null) : x.a.d(H4(), i), (num == null || (string = num.toString()) == null) ? String.valueOf(i) : string, str2);
        if (TextUtils.isEmpty(strE) || isFinishing()) {
            return;
        }
        new Handler(Looper.getMainLooper()).post(new g9.c(this, strE, bool));
    }

    protected abstract void U4();

    protected abstract P i5();

    protected abstract int l5();

    protected boolean n5() {
        return false;
    }

    public boolean q5() {
        return true;
    }

    public static /* synthetic */ void F5(a aVar, String str, boolean z, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showErrorMsg");
        }
        aVar.D5(str, (i & 2) != 0 ? false : z, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? "" : str3, (i & 16) != 0 ? "" : str4, (i & 32) != 0 ? "" : str5, (i & 64) == 0 ? str6 : "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G5(a aVar, String str) {
        k.f(aVar, "this$0");
        k.f(str, "$errorStr");
        k1.c(k1.a, aVar.H4(), str, null, 4, null);
    }

    public static /* synthetic */ void J5(a aVar, int i, boolean z, Boolean bool, String str, String str2, String str3, String str4, String str5, String str6, String str7, Integer num, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showPlayErrorMsg");
        }
        aVar.I5(i, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? null : bool, (i2 & 8) != 0 ? "" : str, (i2 & 16) != 0 ? "" : str2, (i2 & 32) != 0 ? "" : str3, (i2 & 64) != 0 ? "" : str4, (i2 & 128) != 0 ? "" : str5, (i2 & 256) != 0 ? "" : str6, (i2 & 512) == 0 ? str7 : "", (i2 & 1024) == 0 ? num : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N5(a aVar, String str, Boolean bool) {
        k.f(aVar, "this$0");
        k.f(str, "$errorStr");
        k1.a.b(aVar.H4(), str, bool);
    }

    private final void Q4() {
        h.q.a().o(this);
    }

    public static /* synthetic */ void a5(a aVar, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: exit");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        aVar.X4(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s5(a aVar) {
        k.f(aVar, "this$0");
        aVar.Q4();
    }

    protected final void A5(Context context) {
        k.f(context, "<set-?>");
        this.y = context;
    }

    public final void B5(P p) {
        k.f(p, "<set-?>");
        this.w = p;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00ea */
    /* JADX WARN: Code duplicated, block: B:24:0x00f0 */
    /* JADX WARN: Code duplicated, block: B:26:0x00f9 */
    /* JADX WARN: Code duplicated, block: B:27:0x00fd */
    public final void D5(String str, boolean z, String str2, String str3, String str4, String str5, String str6) {
        String strD;
        k.f(str, "errorCode");
        k.f(str2, "uri");
        k.f(str3, "bussType");
        k.f(str4, "mCode");
        k.f(str5, "title");
        k.f(str6, "cdnType");
        if ((k.a("aaa100028", str) || k.a("aaa100027", str)) && k2.a.a.a().H()) {
            eb.e0.a.Y(true);
            aa.a aVar = (aa.a) i.e(aa.a.class, new Object[0]);
            if (aVar != null) {
                o oVarA4 = a4();
                k.e(oVarA4, "supportFragmentManager");
                aa.a.a.a(aVar, oVarA4, false, null, e.e, 4, null);
            }
        } else if (k.a("aaa100083", str)) {
            eb.e0.a.Y(true);
            aa.a aVar2 = (aa.a) i.e(aa.a.class, new Object[0]);
            if (aVar2 != null) {
                o oVarA5 = a4();
                k.e(oVarA5, "supportFragmentManager");
                aVar2.a(oVarA5, null);
            }
        } else if (!k.a("aaa100094", str)) {
            x xVar = x.a;
            String strB = xVar.b(H4(), str, z);
            String simpleName = getClass().getSimpleName();
            k.e(simpleName, "this.javaClass.simpleName");
            if (!l.t(simpleName, "HomeActivity", false, 2, null)) {
                String simpleName2 = getClass().getSimpleName();
                k.e(simpleName2, "this.javaClass.simpleName");
                if (l.t(simpleName2, "VodDetailsActivity", false, 2, null)) {
                    if (!TextUtils.isEmpty(strB)) {
                        if (k.a(str2, "apk")) {
                            strD = "";
                        } else {
                            strD = w2.a.a.d();
                        }
                        c.a.f(str4, str5, strD, str3, str6, xVar.a(H4(), str, z), str, str2);
                    }
                }
            } else if (!TextUtils.isEmpty(strB)) {
                if (k.a(str2, "apk")) {
                    strD = "";
                } else {
                    strD = w2.a.a.d();
                }
                c.a.f(str4, str5, strD, str3, str6, xVar.a(H4(), str, z), str, str2);
            }
            if (!TextUtils.isEmpty(strB) && !isFinishing()) {
                new Handler(Looper.getMainLooper()).post(new g9.a(this, strB));
            }
        }
    }

    public void X4(boolean z) {
        ca.h.j.a().w();
        e eVar = e.a;
        Context contextH4 = H4();
        String strH = m2.c.h(H4());
        k.e(strH, "getPackageName(context)");
        eVar.e(contextH4, strH, false, z);
    }

    public void Z2() {
        d.c("task", "start");
    }

    @m(threadMode = ThreadMode.MAIN)
    public final void awakenVoiceAssist(AwakenVoiceAssistEvent awakenVoiceAssistEvent) {
        k.f(awakenVoiceAssistEvent, "event");
        if (this.A) {
            if (awakenVoiceAssistEvent.getCommad() == -1) {
                w1.a.d(this, awakenVoiceAssistEvent);
            } else {
                j5(awakenVoiceAssistEvent);
            }
        }
    }

    protected void b4() {
        b9.a aVar = b9.a.a;
        aVar.d("setContentView");
        setContentView(l5());
        aVar.b("setContentView");
        B5(i5());
        eb.a.a.a(this);
        if (n5()) {
            return;
        }
        r5();
    }

    protected final Context c5() {
        Context context = this.y;
        if (context != null) {
            return context;
        }
        k.u("mContext");
        return null;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        k.f(keyEvent, "event");
        if (keyEvent.getKeyCode() == 61) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public final P h5() {
        P p = this.w;
        if (p != null) {
            return p;
        }
        k.u("mPresenter");
        return null;
    }

    public void j5(AwakenVoiceAssistEvent awakenVoiceAssistEvent) {
        k.f(awakenVoiceAssistEvent, "event");
        awakenVoiceAssistEvent.getCommad();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        k.f(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        AutoSizeCompat.autoConvertDensityOfGlobal(getResources());
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        h.q.a().n();
        if (re.c.d().k(this)) {
            re.c.d().v(this);
        }
        eb.a.a.e(this);
        h5().h2();
        super.onDestroy();
    }

    @m(threadMode = ThreadMode.MAIN)
    public final void onEventInAppMsg(OrderPaymentSuccessfulDialogEvent orderPaymentSuccessfulDialogEvent) {
        k.f(orderPaymentSuccessfulDialogEvent, "event");
        if (this.A && !this.C) {
            String string = TextUtils.isEmpty(orderPaymentSuccessfulDialogEvent.getTitle()) ? getString(R.string.account_tips) : orderPaymentSuccessfulDialogEvent.getTitle();
            k.e(string, "if (TextUtils.isEmpty(ev…nt_tips) else event.title");
            d1 d1Var = d1.a;
            o oVarA4 = a4();
            k.e(oVarA4, "supportFragmentManager");
            String text = orderPaymentSuccessfulDialogEvent.getText();
            String string2 = getString(R.string.dialog_close);
            k.e(string2, "getString(R.string.dialog_close)");
            d1.j(d1Var, oVarA4, text, "", string2, true, new b(), false, string, false, 320, null);
            this.C = true;
        }
    }

    @m(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onEventRemoteLogin(RemoteLoginEvent remoteLoginEvent) {
        k.f(remoteLoginEvent, "event");
        if (this.A) {
            re.c.d().t(remoteLoginEvent);
            e1.h(new e1(new c(this, remoteLoginEvent)), true, 0L, 2, null);
        }
    }

    @m(threadMode = ThreadMode.MAIN)
    public final void onExchangeExpired(h2.a aVar) {
        k.f(aVar, "event");
        if (!aVar.a()) {
            v2.e.a("ex");
            e eVar = e.a;
            Context contextA = b.f469d.a();
            String strH = m2.c.h(H4());
            k.e(strH, "getPackageName(context)");
            e.f(eVar, contextA, strH, false, false, 12, null);
            return;
        }
        eb.e0.a.Y(true);
        aa.a aVar2 = (aa.a) i.e(aa.a.class, new Object[0]);
        if (aVar2 != null) {
            o oVarA4 = a4();
            k.e(oVarA4, "supportFragmentManager");
            aa.a.a.a(aVar2, oVarA4, false, null, d.e, 4, null);
        }
    }

    @m(threadMode = ThreadMode.MAIN)
    public final void onUserTokenInvalid(UserTokenInvalidEvent userTokenInvalidEvent) {
        k.f(userTokenInvalidEvent, "event");
        if (this.A) {
            d1 d1Var = d1.a;
            o oVarA4 = a4();
            k.e(oVarA4, "supportFragmentManager");
            d1Var.l(oVarA4);
        }
    }

    public final boolean p5() {
        return this.w != null;
    }

    protected final void r5() {
        b9.a aVar = b9.a.a;
        b9.a.e(aVar, null, 1, null);
        U4();
        x5();
        h5().q0();
        b9.a.c(aVar, null, 1, null);
    }

    private final void x5() {
        re.c.d().r(this);
    }

    public void k1() {
        e0.e();
        d.c("home", "start");
        v2.e.a("home");
        a5(this, false, 1, null);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        if (!getClass().getName().equals("com.interactive.brasiliptv.ui.activity.WelcomeActivity") && bundle != null && (w2.a.a.e() == null || TextUtils.isEmpty(eb.i.a.a()))) {
            a5(this, false, 1, null);
            Intent launchIntentForPackage = H4().getPackageManager().getLaunchIntentForPackage(H4().getPackageName());
            if (launchIntentForPackage != null) {
                H4().startActivity(Intent.makeRestartActivityTask(launchIntentForPackage.getComponent()));
                try {
                    try {
                        System.exit(0);
                        throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
                    } catch (Exception unused) {
                        Process.killProcess(Process.myPid());
                        Process.killProcess(Process.myPid());
                        finish();
                        return;
                    }
                } catch (Throwable th) {
                    Process.killProcess(Process.myPid());
                    throw th;
                }
            }
            finish();
            return;
        }
        b9.a aVar = b9.a.a;
        aVar.d("baseCreate");
        super.onCreate(bundle);
        A5(this);
        aVar.b("baseCreate");
        b4();
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        this.A = false;
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
        g.c("bigbee resume", new g9.b(this), false);
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        if (q5()) {
            ca.h.j.a().t(this);
        }
        this.A = true;
        e0.d(H4());
        e0.c(this);
        if (!k.a(getClass().getSimpleName(), "WelcomeActivity") && !k.a(getClass().getSimpleName(), "VoiceSearchActivity") && k.a(hb.b.a, "2b494e53756c664c2f44465245733572")) {
            p1.a.u();
            Intent intent = new Intent("android.intent.action.MAIN");
            intent.addCategory("android.intent.category.HOME");
            intent.setFlags(268435456);
            ua.c.b.a().startActivity(intent);
            Process.killProcess(Process.myPid());
            System.exit(0);
            throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
        }
    }

    @Override // android.app.Activity
    protected void onUserLeaveHint() {
        super.onUserLeaveHint();
        if ((getIntent().getFlags() & 262144) != 0 && getPackageManager().hasSystemFeature("amazon.hardware.fire_tv") && k2.a.a.a().p()) {
            a5(this, false, 1, null);
        }
    }

    protected final void v5() {
        Toast toast;
        if (System.currentTimeMillis() - this.x > 2000) {
            Toast toast2 = this.z;
            if (toast2 != null) {
                toast2.cancel();
            }
            Toast toastMakeText = Toast.makeText(this, getString(R.string.press_again_to_exits), 0);
            this.z = toastMakeText;
            u2.a.a(toastMakeText);
            if (!isFinishing() && (toast = this.z) != null) {
                toast.show();
            }
            this.x = System.currentTimeMillis();
            return;
        }
        Toast toast3 = this.z;
        if (toast3 != null) {
            toast3.cancel();
        }
        v2.e.a("p2");
        X4(true);
        finish();
        super.onBackPressed();
    }
}
