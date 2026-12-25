package com.main.ui.activity;

import core.request.result.BaseResult;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class HomeActivity$h0 extends ya.a<BaseResult> {
    final /* synthetic */ HomeActivity b;

    @Override // ya.a, io.reactivex.Observer
    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public void onNext(BaseResult baseResult) {
        k.f(baseResult, "t");
    }

    HomeActivity$h0(HomeActivity homeActivity) {
        this.b = homeActivity;
    }

    @Override // ya.a, io.reactivex.Observer
    public void onError(Throwable th) {
        k.f(th, "e");
        super.onError(th);
    }
}
