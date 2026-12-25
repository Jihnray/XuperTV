package com.mine.ui.activity;

import android.app.Dialog;
import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.widget.TextView;
import com.mine.R$color;
import com.mine.R$id;
import com.mine.R$layout;
import com.mine.R$string;
import com.module.view.LoadingView;
import com.zhy.autolayout.AutoLinearLayout;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import l8.e;
import l8.f;
import q8.d;
import r8.i;
import td.g;
import v2.c;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class InviteFriendsActivity extends com.module.basemvp.a<e> implements f {
    public Map<Integer, View> H = new LinkedHashMap();
    private String F = "";
    private final td.f G = g.a(a.e);

    static final class a extends l implements ee.a<i> {
        public static final a e = new a();

        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final i invoke() {
            return new i();
        }
    }

    public View U5(int i) {
        Map<Integer, View> map = this.H;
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W5(InviteFriendsActivity inviteFriendsActivity, View view) {
        k.f(inviteFriendsActivity, "this$0");
        Dialog dialogP9 = inviteFriendsActivity.X5().p9();
        boolean z = false;
        if (dialogP9 != null && dialogP9.isShowing()) {
            z = true;
        }
        if (z || inviteFriendsActivity.X5().B7()) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString(i.H0.a(), inviteFriendsActivity.F);
        inviteFriendsActivity.X5().T8(bundle);
        inviteFriendsActivity.X5().B9(inviteFriendsActivity.a4(), "InviteQrCodeDialog");
    }

    private final i X5() {
        return (i) this.G.getValue();
    }

    @Override // l8.f
    public void E1(String str) {
        k.f(str, "errCode");
        this.F = "";
        ((TextView) U5(R$id.mTvCode)).setText(Html.fromHtml(getString(R$string.invite_my_code, "")));
        com.module.basemvp.a.F5(this, str, false, null, null, null, null, null, 126, null);
    }

    @Override // l8.f
    public void H0(String str) {
        k.f(str, "inviteCode");
        this.F = str;
        ((TextView) U5(R$id.mTvCode)).setText(Html.fromHtml(getString(R$string.invite_my_code, str)));
    }

    protected void U4() {
        ((AutoLinearLayout) U5(R$id.mRootView)).setBackgroundDrawable(c.a(this, R$color.color_0b0b0b));
        ((TextView) U5(R$id.mTvCode)).setText(Html.fromHtml(getString(R$string.invite_my_code, "")));
        ((TextView) U5(R$id.mTvDownload)).setText(Html.fromHtml(getString(R$string.invite_download_tele, k2.a.a.a().e())));
        ((TextView) U5(R$id.mTvBenefit1)).setText(Html.fromHtml(getString(R$string.invite_benefit_1)));
        ((TextView) U5(R$id.mTvBenefit2)).setText(Html.fromHtml(getString(R$string.invite_benefit_2)));
        int i = R$id.mTvParticipate;
        ((TextView) U5(i)).setOnClickListener(new d(this));
        ((TextView) U5(i)).requestFocus();
    }

    /* JADX INFO: renamed from: Y5, reason: from bridge method before code generation */
    public e i5() {
        return new n8.i(this, this);
    }

    @Override // l8.f
    public void a() {
        ((LoadingView) U5(R$id.mLoadingView)).setVisibility(0);
    }

    @Override // l8.f
    public void b() {
        ((LoadingView) U5(R$id.mLoadingView)).setVisibility(8);
    }

    protected int l5() {
        return R$layout.activity_invite_friends;
    }
}
