package com.live.view.player;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.live.R$id;
import com.live.R$layout;
import com.module.R;
import com.module.view.notice.NoticeTextView;
import e9.a;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.k;
import s7.n;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class LivePlayerController extends FrameLayout {
    private a a;
    public Map<Integer, View> b;

    public View b(int i) {
        Map<Integer, View> map = this.b;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public final void g(boolean z) {
        boolean z2 = false;
        int i = z ? 0 : 8;
        int i2 = R$id.mBufferView;
        LivePlayerBufferView livePlayerBufferView = (LivePlayerBufferView) b(i2);
        if (livePlayerBufferView != null && i == livePlayerBufferView.getVisibility()) {
            z2 = true;
        }
        if (z2) {
            return;
        }
        ((LivePlayerBufferView) b(i2)).setVisibility(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LivePlayerController(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        k.f(context, "context");
        this.b = new LinkedHashMap();
        this.a = (a) context;
        LayoutInflater.from(context).inflate(R$layout.layout_live_player_controller, (ViewGroup) this, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setSwitchingHide$lambda$0(LivePlayerController livePlayerController) {
        k.f(livePlayerController, "this$0");
        ((TextView) livePlayerController.b(R$id.mTvPlayStatus)).setVisibility(8);
    }

    public final void c() {
        ((TextView) b(R$id.mTextChannelNo)).setVisibility(8);
    }

    public final void d() {
        int i = R$id.mTvPlayStatus;
        if (((TextView) b(i)).getVisibility() == 0) {
            ((TextView) b(i)).setText(getContext().getString(R.string.vod_menu_switch_player_success));
            ((TextView) b(i)).postDelayed(new n(this), 3000L);
            ((LivePlayerBufferView) b(R$id.mBufferView)).e();
        }
    }

    public final void e() {
        int i = R$id.mTvPlayStatus;
        ((TextView) b(i)).setText(getContext().getString(R.string.vod_menu_switching_player));
        ((TextView) b(i)).setVisibility(0);
        ((LivePlayerBufferView) b(R$id.mBufferView)).c();
    }

    public final void f(int i) {
        int i2 = R$id.mTextChannelNo;
        ((TextView) b(i2)).setText(String.valueOf(i));
        ((TextView) b(i2)).setVisibility(0);
    }

    public final a getMActivity() {
        return this.a;
    }

    public final void h() {
        NoticeTextView noticeTextView = (NoticeTextView) b(R$id.mNoticeView);
        if (noticeTextView != null) {
            noticeTextView.l();
        }
    }

    public final void setChannelName(String str) {
        k.f(str, "channelName");
        NoticeTextView noticeTextView = (NoticeTextView) b(R$id.mNoticeView);
        if (noticeTextView != null) {
            noticeTextView.setChannelNotice(str);
        }
    }

    public final void setMActivity(a aVar) {
        k.f(aVar, "<set-?>");
        this.a = aVar;
    }

    public final void setPlayNotice(String str) {
        k.f(str, "text");
        if (TextUtils.isEmpty(str)) {
            ((TextView) b(R$id.mTvPlayNotice)).setVisibility(8);
        } else {
            ((TextView) b(R$id.mTvPlayNotice)).setVisibility(0);
        }
        ((TextView) b(R$id.mTvPlayNotice)).setText(str);
    }
}
