package com.module.playsetting.view;

import com.open.leanback.widget.VerticalGridView;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class b extends l implements ee.a<VerticalGridView> {
    final /* synthetic */ PlaySettingView e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    b(PlaySettingView playSettingView) {
        super(0);
        this.e = playSettingView;
    }

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public final VerticalGridView invoke() {
        return new VerticalGridView(this.e.getContext());
    }
}
