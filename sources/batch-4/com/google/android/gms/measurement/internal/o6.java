package com.google.android.gms.measurement.internal;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@TargetApi(14)
final class o6 implements Application.ActivityLifecycleCallbacks {
    final /* synthetic */ p6 a;

    /* synthetic */ o6(p6 p6Var, r4.v vVar) {
        this.a = p6Var;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        q4 q4Var;
        Uri data;
        try {
            try {
                ((j5) this.a).a.b().v().a("onActivityCreated");
                Intent intent = activity.getIntent();
                if (intent == null || (data = intent.getData()) == null || !data.isHierarchical()) {
                    q4Var = ((j5) this.a).a;
                } else {
                    ((j5) this.a).a.N();
                    String stringExtra = intent.getStringExtra("android.intent.extra.REFERRER_NAME");
                    boolean z = true;
                    String str = true != ("android-app://com.google.android.googlequicksearchbox/https/www.google.com".equals(stringExtra) || "https://www.google.com".equals(stringExtra) || "android-app://com.google.appcrawler".equals(stringExtra)) ? "auto" : "gs";
                    String queryParameter = data.getQueryParameter("referrer");
                    if (bundle != null) {
                        z = false;
                    }
                    ((j5) this.a).a.a().z(new n6(this, z, data, str, queryParameter));
                    q4Var = ((j5) this.a).a;
                }
            } catch (RuntimeException e8) {
                ((j5) this.a).a.b().r().b("Throwable caught in onActivityCreated", e8);
                q4Var = ((j5) this.a).a;
            }
            b7 b7VarK = q4Var.K();
        } finally {
            ((j5) this.a).a.K().y(activity, bundle);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        ((j5) this.a).a.K().z(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        ((j5) this.a).a.K().A(activity);
        r8 r8VarM = ((j5) this.a).a.M();
        ((j5) r8VarM).a.a().z(new k8(r8VarM, ((j5) r8VarM).a.c().elapsedRealtime()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        r8 r8VarM = ((j5) this.a).a.M();
        ((j5) r8VarM).a.a().z(new j8(r8VarM, ((j5) r8VarM).a.c().elapsedRealtime()));
        ((j5) this.a).a.K().B(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        ((j5) this.a).a.K().C(activity, bundle);
    }
}
