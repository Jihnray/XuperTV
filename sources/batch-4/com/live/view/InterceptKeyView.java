package com.live.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import com.zhy.autolayout.AutoFrameLayout;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class InterceptKeyView extends AutoFrameLayout {
    private a a;
    public Map<Integer, View> b = new LinkedHashMap();

    public interface a {
        boolean M1(KeyEvent keyEvent, boolean z);
    }

    public InterceptKeyView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(keyEvent, "event");
        a aVar = this.a;
        if (aVar != null ? aVar.M1(keyEvent, true) : false) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public final void setOnInterceptKeyEventListener(a aVar) {
        kotlin.jvm.internal.k.f(aVar, "onInterceptKeyEventListener");
        this.a = aVar;
    }
}
