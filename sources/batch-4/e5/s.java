package e5;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import java.util.concurrent.Executor;
import v4.Task;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class s {
    private final SharedPreferences a;
    private final x4.d b;
    private final Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    v4.i<Void> f513d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f514e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f515f;
    private Boolean g;
    private final v4.i<Void> h;

    public synchronized boolean d() {
        boolean zBooleanValue;
        Boolean bool = this.g;
        zBooleanValue = bool != null ? bool.booleanValue() : this.b.s();
        e(zBooleanValue);
        return zBooleanValue;
    }

    public synchronized void g(Boolean bool) {
        try {
            if (bool != null) {
                this.f515f = false;
            }
            this.g = bool != null ? bool : a(this.b.j());
            h(this.a, bool);
            synchronized (this.c) {
                if (d()) {
                    if (!this.f514e) {
                        this.f513d.e(null);
                        this.f514e = true;
                    }
                } else if (this.f514e) {
                    this.f513d = new v4.i<>();
                    this.f514e = false;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private Boolean b() {
        if (!this.a.contains("firebase_crashlytics_collection_enabled")) {
            return null;
        }
        this.f515f = false;
        return Boolean.valueOf(this.a.getBoolean("firebase_crashlytics_collection_enabled", true));
    }

    private void e(boolean z) {
        String str;
        String str2 = z ? "ENABLED" : "DISABLED";
        if (this.g == null) {
            str = "global Firebase setting";
        } else {
            str = this.f515f ? "firebase_crashlytics_collection_enabled manifest flag" : "API";
        }
        b5.f.f().b(String.format("Crashlytics automatic data collection %s by %s.", str2, str));
    }

    private static Boolean f(Context context) {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_crashlytics_collection_enabled")) {
                return null;
            }
            return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_crashlytics_collection_enabled"));
        } catch (PackageManager.NameNotFoundException e8) {
            b5.f.f().e("Could not read data collection permission from manifest", e8);
            return null;
        }
    }

    public void c(boolean z) {
        if (!z) {
            throw new IllegalStateException("An invalid data collection token was used.");
        }
        this.h.e(null);
    }

    public Task<Void> i() {
        Task<Void> taskA;
        synchronized (this.c) {
            taskA = this.f513d.a();
        }
        return taskA;
    }

    public Task<Void> j(Executor executor) {
        return t0.i(executor, this.h.a(), i());
    }

    public s(x4.d dVar) {
        Object obj = new Object();
        this.c = obj;
        this.f513d = new v4.i<>();
        this.f514e = false;
        this.f515f = false;
        this.h = new v4.i<>();
        Context contextJ = dVar.j();
        this.b = dVar;
        this.a = g.r(contextJ);
        Boolean boolB = b();
        this.g = boolB == null ? a(contextJ) : boolB;
        synchronized (obj) {
            if (d()) {
                this.f513d.e(null);
                this.f514e = true;
            }
        }
    }

    private Boolean a(Context context) {
        Boolean boolF = f(context);
        if (boolF == null) {
            this.f515f = false;
            return null;
        }
        this.f515f = true;
        return Boolean.valueOf(Boolean.TRUE.equals(boolF));
    }

    @SuppressLint({"ApplySharedPref"})
    private static void h(SharedPreferences sharedPreferences, Boolean bool) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (bool != null) {
            editorEdit.putBoolean("firebase_crashlytics_collection_enabled", bool.booleanValue());
        } else {
            editorEdit.remove("firebase_crashlytics_collection_enabled");
        }
        editorEdit.apply();
    }
}
