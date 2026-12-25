package com.main.ui.activity;

import android.content.Intent;
import com.module.event.PlayVoiceSearchLiveEvent;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class HomeActivity$s extends l implements ee.l<Intent, Intent> {
    final /* synthetic */ PlayVoiceSearchLiveEvent e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HomeActivity$s(PlayVoiceSearchLiveEvent playVoiceSearchLiveEvent) {
        super(1);
        this.e = playVoiceSearchLiveEvent;
    }

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public final Intent invoke(Intent intent) {
        k.f(intent, "it");
        Intent intentPutExtra = intent.putExtra("voice_channel_code", this.e.getChannelCode());
        k.e(intentPutExtra, "it.putExtra(LiveVoiceSea…_CODE, event.channelCode)");
        return intentPutExtra;
    }
}
