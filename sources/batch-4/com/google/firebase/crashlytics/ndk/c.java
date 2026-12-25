package com.google.firebase.crashlytics.ndk;

import android.content.Context;
import g5.c0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class c implements b5.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static c f229e;
    private final com.google.firebase.crashlytics.ndk.a a;
    private boolean b;
    private String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f230d;

    /* JADX INFO: Access modifiers changed from: private */
    interface a {
        void a();
    }

    public synchronized void d(final String str, final String str2, final long j, final c0 c0Var) {
        this.c = str;
        a aVar = new a() { // from class: com.google.firebase.crashlytics.ndk.b
            @Override // com.google.firebase.crashlytics.ndk.c.a
            public final void a() {
                this.a.g(str, str2, j, c0Var);
            }
        };
        this.f230d = aVar;
        if (this.b) {
            aVar.a();
        }
    }

    static c f(Context context, boolean z) {
        c cVar = new c(new com.google.firebase.crashlytics.ndk.a(context, new JniNativeApi(context), new j5.f(context)), z);
        f229e = cVar;
        return cVar;
    }

    public b5.g a(String str) {
        return new g(this.a.a(str));
    }

    public boolean b() {
        String str = this.c;
        return str != null && c(str);
    }

    public boolean c(String str) {
        return this.a.c(str);
    }

    c(com.google.firebase.crashlytics.ndk.a aVar, boolean z) {
        this.a = aVar;
        this.b = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(String str, String str2, long j, c0 c0Var) {
        b5.f.f().b("Initializing native session: " + str);
        if (!this.a.d(str, str2, j, c0Var)) {
            b5.f.f().k("Failed to initialize Crashlytics NDK for session " + str);
        }
    }
}
