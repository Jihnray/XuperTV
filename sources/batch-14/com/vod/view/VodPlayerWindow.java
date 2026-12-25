package com.vod.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.e;
import androidx.fragment.app.x;
import com.module.bean.Album;
import com.module.event.AwakenVoiceAssistEvent;
import com.vod.R$drawable;
import com.zhy.autolayout.AutoFrameLayout;
import core.request.result.AssetData;
import ee.l;
import i2.b;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.k;
import td.t;
import wc.n1;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class VodPlayerWindow extends AutoFrameLayout {
    private final String a;
    private boolean b;
    private n1 c;
    private l<? super Boolean, t> d;
    public Map<Integer, View> e = new LinkedHashMap();

    private final void i() {
    }

    public final void g(String str, int i, String str2, String str3, int i2, boolean z, boolean z2, String str4, String str5, boolean z3, int i3, int i4) {
        x xVarR;
        k.f(str, "contentId");
        k.f(str2, "type");
        k.f(str3, "playType");
        k.f(str4, "umengEventKey");
        k.f(str5, "umengEventCategory");
        if (!this.c.q7()) {
            Context context = getContext();
            k.d(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            x xVarM = ((e) context).a4().m();
            if (xVarM != null && (xVarR = xVarM.r(getId(), this.c, "playerFragment")) != null) {
                xVarR.j();
            }
        }
        this.c.Wc(str, i, str2, str3, i2, z, z2, str4, str5, z3, i3, i4);
    }

    public VodPlayerWindow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = VodPlayerWindow.class.getSimpleName();
        setBackgroundResource(R$drawable.sel_player_window);
        i();
        this.c = new n1();
    }

    public final void a() {
        b.b(this.a, "exitFullScreen", new Object[0]);
        if (this.b && this.c.q7()) {
            this.b = false;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(bd.b.j(765), bd.b.g(430));
            layoutParams.gravity = 5;
            layoutParams.rightMargin = bd.b.j(80);
            layoutParams.topMargin = bd.b.g(50);
            setLayoutParams(layoutParams);
            this.c.e6(false);
            l<? super Boolean, t> lVar = this.d;
            if (lVar != null) {
                lVar.invoke(Boolean.FALSE);
            }
        }
    }

    public final void c(AwakenVoiceAssistEvent awakenVoiceAssistEvent) {
        k.f(awakenVoiceAssistEvent, "event");
        this.c.fc(awakenVoiceAssistEvent);
    }

    public final int getPlayIndex() {
        return this.c.Vb();
    }

    public final boolean getQualityEmpty() {
        return this.c.Xb();
    }

    public final boolean j() {
        return this.b;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x003c */
    public final boolean k(int i, KeyEvent keyEvent) {
        boolean zOnKeyDown;
        k.f(keyEvent, "event");
        if (keyEvent.getAction() != 0) {
            return false;
        }
        b.b(this.a, "dispatchKeyEvent keyCode: " + keyEvent.getKeyCode(), new Object[0]);
        if (this.b) {
            zOnKeyDown = this.c.onKeyDown(i, keyEvent);
            if (this.c.Hb()) {
                zOnKeyDown = false;
            }
        } else {
            zOnKeyDown = false;
        }
        if (zOnKeyDown) {
            return false;
        }
        if (i == 4) {
            if (!this.b) {
                return false;
            }
            a();
            return true;
        }
        if (i != 23 && i != 66) {
            if (i != 82) {
                return false;
            }
            return this.c.Id();
        }
        if (this.b || !hasFocus()) {
            return false;
        }
        o();
        return false;
    }

    public final void l(int i) {
        if (this.c.B7()) {
            n1.zc(this.c, i, false, 2, null);
        }
    }

    public final void m() {
        if (this.c.q7()) {
            this.c.Jc();
        }
    }

    public final void n() {
        if (this.c.q7()) {
            n1.Nc(this.c, false, 1, null);
        }
    }

    public final void o() {
        if (this.b || !this.c.q7()) {
            return;
        }
        this.b = true;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.leftMargin = 0;
        layoutParams.topMargin = 0;
        setLayoutParams(layoutParams);
        requestFocus();
        this.c.e6(true);
        l<? super Boolean, t> lVar = this.d;
        if (lVar != null) {
            lVar.invoke(Boolean.TRUE);
        }
    }

    public final void p(AssetData assetData, boolean z) {
        k.f(assetData, "detailData");
        this.c.Xc(assetData, z);
    }

    public final boolean q() {
        return this.c.xd();
    }

    public final boolean r() {
        return this.c.td();
    }

    public final void s() {
        if (this.c.q7()) {
            this.c.Gd();
        }
    }

    public final void setFullScreenListener(l<? super Boolean, t> lVar) {
        k.f(lVar, "listener");
        this.d = lVar;
    }

    public final void setHistoryAlbum(Album album) {
        k.f(album, "album");
        this.c.Vc(album);
    }

    public final void setPlayEntrance(String str) {
        k.f(str, "playEntrance");
        this.c.Yc(str);
    }
}
