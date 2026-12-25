package com.vod.ui.activity;

import android.widget.TextView;
import com.vod.R$color;
import com.vod.R$drawable;
import com.vod.R$id;
import com.vod.view.VodDetailBottomScrollView;
import com.vod.view.VodDetailLeftPanel;
import com.vod.view.VodPlayerWindow;
import kotlin.jvm.internal.l;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class VodDetailsActivity$f extends l implements ee.l<Boolean, t> {
    final /* synthetic */ VodDetailsActivity e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VodDetailsActivity$f(VodDetailsActivity vodDetailsActivity) {
        super(1);
        this.e = vodDetailsActivity;
    }

    public final void b(boolean z) {
        TextView textView;
        if (z) {
            VodDetailsActivity vodDetailsActivity = this.e;
            int i = R$id.llMeun;
            VodDetailLeftPanel vodDetailLeftPanel = (VodDetailLeftPanel) vodDetailsActivity.Z5(i);
            TextView textView2 = vodDetailLeftPanel != null ? (TextView) vodDetailLeftPanel.k(R$id.tvMore) : null;
            if (textView2 != null) {
                textView2.setEnabled(false);
            }
            VodDetailLeftPanel vodDetailLeftPanel2 = (VodDetailLeftPanel) this.e.Z5(i);
            textView = vodDetailLeftPanel2 != null ? (TextView) vodDetailLeftPanel2.k(R$id.tvMore) : null;
            if (textView != null) {
                textView.setFocusable(false);
            }
            ((VodPlayerWindow) this.e.Z5(R$id.mPlayerWindow)).setBackgroundColor(this.e.getResources().getColor(R$color.color_000000));
        } else {
            VodDetailsActivity vodDetailsActivity2 = this.e;
            int i2 = R$id.llMeun;
            VodDetailLeftPanel vodDetailLeftPanel3 = (VodDetailLeftPanel) vodDetailsActivity2.Z5(i2);
            TextView textView3 = vodDetailLeftPanel3 != null ? (TextView) vodDetailLeftPanel3.k(R$id.tvMore) : null;
            if (textView3 != null) {
                textView3.setEnabled(true);
            }
            VodDetailLeftPanel vodDetailLeftPanel4 = (VodDetailLeftPanel) this.e.Z5(i2);
            textView = vodDetailLeftPanel4 != null ? (TextView) vodDetailLeftPanel4.k(R$id.tvMore) : null;
            if (textView != null) {
                textView.setFocusable(true);
            }
            ((VodDetailBottomScrollView) this.e.Z5(R$id.mScrollView)).scrollTo(0, 0);
            VodDetailsActivity vodDetailsActivity3 = this.e;
            int i3 = R$id.mPlayerWindow;
            ((VodPlayerWindow) vodDetailsActivity3.Z5(i3)).requestFocus();
            ((VodPlayerWindow) this.e.Z5(i3)).setBackgroundResource(R$drawable.sel_player_window);
            VodDetailsActivity.u6(this.e);
        }
        VodDetailsActivity.o6(this.e, !z);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        b(((Boolean) obj).booleanValue());
        return t.a;
    }
}
