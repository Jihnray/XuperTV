package com.interactive.brasiliptv.utils;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.app.n;
import com.common.utils.mark.vod.detail.VodDetailRootView;
import com.module.childlock.view.MarqueTextView;
import com.module.view.FixGifImageView;
import com.module.view.LoadingView;
import com.module.view.net.NetSpeedTextView;
import com.open.leanback.widget.HorizontalGridView;
import com.open.leanback.widget.VerticalGridView;
import com.widget.custom.MemoryListView;
import com.zhy.autolayout.AutoFrameLayout;
import com.zhy.autolayout.AutoLinearLayout;
import com.zhy.autolayout.AutoRelativeLayout;
import n2.b;
import n2.f;
import ob.i;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class CustomLayoutInflater extends n {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    protected View createView(Context context, String str, AttributeSet attributeSet) {
        if (context == null || attributeSet == null) {
            return super.createView(context, str, attributeSet);
        }
        if (str != null) {
            switch (str.hashCode()) {
                case -2094840285:
                    if (str.equals("com.zhy.autolayout.AutoFrameLayout")) {
                        return new AutoFrameLayout(context, attributeSet);
                    }
                    break;
                case -2028715637:
                    if (str.equals("com.vod.view.PosterView")) {
                        f fVar = (f) i.e(f.class, new Object[0]);
                        if (fVar != null) {
                            return fVar.b(context, attributeSet);
                        }
                        return null;
                    }
                    break;
                case -1886410239:
                    if (str.equals("com.module.view.net.NetSpeedTextView")) {
                        return new NetSpeedTextView(context, attributeSet);
                    }
                    break;
                case -1822770707:
                    if (str.equals("com.module.view.LoadingView")) {
                        return new LoadingView(context, attributeSet);
                    }
                    break;
                case -1469986237:
                    if (str.equals("com.vod.view.VodPlayerWindow")) {
                        f fVar2 = (f) i.e(f.class, new Object[0]);
                        if (fVar2 != null) {
                            return fVar2.e(context, attributeSet);
                        }
                        return null;
                    }
                    break;
                case -1367281405:
                    if (str.equals("com.zhy.autolayout.AutoLinearLayout")) {
                        return new AutoLinearLayout(context, attributeSet);
                    }
                    break;
                case -1365822142:
                    if (str.equals("com.vod.view.VodDetailMenuPanel")) {
                        f fVar3 = (f) i.e(f.class, new Object[0]);
                        if (fVar3 != null) {
                            return fVar3.f(context, attributeSet);
                        }
                        return null;
                    }
                    break;
                case -1202560096:
                    if (str.equals("com.vod.view.VodDetailBottomScrollView")) {
                        f fVar4 = (f) i.e(f.class, new Object[0]);
                        if (fVar4 != null) {
                            return fVar4.a(context, attributeSet);
                        }
                        return null;
                    }
                    break;
                case -1136558486:
                    if (str.equals("com.zhy.autolayout.AutoRelativeLayout")) {
                        return new AutoRelativeLayout(context, attributeSet);
                    }
                    break;
                case -764354865:
                    if (str.equals("com.vod.view.NotificationBar")) {
                        f fVar5 = (f) i.e(f.class, new Object[0]);
                        if (fVar5 != null) {
                            return fVar5.d(context, attributeSet);
                        }
                        return null;
                    }
                    break;
                case -526931486:
                    if (str.equals("com.module.childlock.view.MarqueTextView")) {
                        return new MarqueTextView(context, attributeSet);
                    }
                    break;
                case -443652810:
                    if (str.equals("RelativeLayout")) {
                        return new RelativeLayout(context, attributeSet);
                    }
                    break;
                case 248176815:
                    if (str.equals("com.open.leanback.widget.HorizontalGridView")) {
                        return new HorizontalGridView(context, attributeSet);
                    }
                    break;
                case 1004413441:
                    if (str.equals("com.open.leanback.widget.VerticalGridView")) {
                        return new VerticalGridView(context, attributeSet);
                    }
                    break;
                case 1127291599:
                    if (str.equals("LinearLayout")) {
                        return new LinearLayout(context, attributeSet);
                    }
                    break;
                case 1197625662:
                    if (str.equals("com.live.view.MonitorKeyView")) {
                        b bVar = (b) i.e(b.class, new Object[0]);
                        if (bVar != null) {
                            return bVar.c(context, attributeSet);
                        }
                        return null;
                    }
                    break;
                case 1310765783:
                    if (str.equals("FrameLayout")) {
                        return new FrameLayout(context, attributeSet);
                    }
                    break;
                case 1761475037:
                    if (str.equals("com.module.view.FixGifImageView")) {
                        return new FixGifImageView(context, attributeSet, 0, 4, null);
                    }
                    break;
                case 1841022756:
                    if (str.equals("com.core.sysopt.mark.vod.detail.VodDetailRootView")) {
                        return new VodDetailRootView(context, attributeSet);
                    }
                    break;
                case 1888950756:
                    if (str.equals("com.widget.custom.MemoryListView")) {
                        return new MemoryListView(context, attributeSet);
                    }
                    break;
                case 1902908314:
                    if (str.equals("com.vod.view.VodDetailLeftPanel")) {
                        f fVar6 = (f) i.e(f.class, new Object[0]);
                        if (fVar6 != null) {
                            return fVar6.c(context, attributeSet);
                        }
                        return null;
                    }
                    break;
            }
        }
        return super.createView(context, str, attributeSet);
    }
}
