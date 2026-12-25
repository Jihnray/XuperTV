package com.google.firebase.messaging;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.ExecutionException;
import v4.Task;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class z {
    private final x4.d a;
    private final e0 b;
    private final w3.d c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final x5.b<g6.i> f311d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final x5.b<v5.k> f312e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final y5.d f313f;

    z(x4.d dVar, e0 e0Var, x5.b<g6.i> bVar, x5.b<v5.k> bVar2, y5.d dVar2) {
        this(dVar, e0Var, new w3.d(dVar.j()), bVar, bVar2, dVar2);
    }

    private static String b(byte[] bArr) {
        return Base64.encodeToString(bArr, 11);
    }

    private Task<String> c(Task<Bundle> task) {
        return task.f(new androidx.profileinstaller.i(), new v4.a() { // from class: com.google.firebase.messaging.y
            @Override // v4.a
            public final Object a(Task task2) {
                return this.a.h(task2);
            }
        });
    }

    private String d() {
        try {
            return b(MessageDigest.getInstance("SHA-1").digest(this.a.l().getBytes()));
        } catch (NoSuchAlgorithmException unused) {
            return "[HASH-ERROR]";
        }
    }

    private String f(Bundle bundle) throws IOException {
        if (bundle == null) {
            throw new IOException("SERVICE_NOT_AVAILABLE");
        }
        String string = bundle.getString("registration_id");
        if (string != null) {
            return string;
        }
        String string2 = bundle.getString("unregistered");
        if (string2 != null) {
            return string2;
        }
        String string3 = bundle.getString("error");
        if ("RST".equals(string3)) {
            throw new IOException("INSTANCE_ID_RESET");
        }
        if (string3 != null) {
            throw new IOException(string3);
        }
        Log.w("FirebaseMessaging", "Unexpected response: " + bundle, new Throwable());
        throw new IOException("SERVICE_NOT_AVAILABLE");
    }

    static boolean g(String str) {
        return "SERVICE_NOT_AVAILABLE".equals(str) || "INTERNAL_SERVER_ERROR".equals(str) || "InternalServerError".equals(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String h(Task task) {
        return f((Bundle) task.l(IOException.class));
    }

    private void i(String str, String str2, Bundle bundle) {
        v5.k.a aVarB;
        bundle.putString("scope", str2);
        bundle.putString("sender", str);
        bundle.putString("subtype", str);
        bundle.putString("gmp_app_id", this.a.m().c());
        bundle.putString("gmsv", Integer.toString(this.b.d()));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", this.b.a());
        bundle.putString("app_ver_name", this.b.b());
        bundle.putString("firebase-app-name-hash", d());
        try {
            String strB = ((com.google.firebase.installations.g) v4.k.a(this.f313f.a(false))).b();
            if (TextUtils.isEmpty(strB)) {
                Log.w("FirebaseMessaging", "FIS auth token is empty");
            } else {
                bundle.putString("Goog-Firebase-Installations-Auth", strB);
            }
        } catch (InterruptedException | ExecutionException e8) {
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e8);
        }
        bundle.putString("appid", (String) v4.k.a(this.f313f.getId()));
        bundle.putString("cliv", "fcm-23.0.8");
        v5.k kVar = (v5.k) this.f312e.get();
        g6.i iVar = (g6.i) this.f311d.get();
        if (kVar == null || iVar == null || (aVarB = kVar.b("fire-iid")) == v5.k.a.b) {
            return;
        }
        bundle.putString("Firebase-Client-Log-Type", Integer.toString(aVarB.a()));
        bundle.putString("Firebase-Client", iVar.getUserAgent());
    }

    Task<String> e() {
        return c(j(e0.c(this.a), "*", new Bundle()));
    }

    Task<?> k(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/" + str2);
        return c(j(str, "/topics/" + str2, bundle));
    }

    Task<?> l(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/" + str2);
        bundle.putString("delete", "1");
        return c(j(str, "/topics/" + str2, bundle));
    }

    private Task<Bundle> j(String str, String str2, Bundle bundle) {
        try {
            i(str, str2, bundle);
            return this.c.a(bundle);
        } catch (InterruptedException | ExecutionException e8) {
            return v4.k.d(e8);
        }
    }

    z(x4.d dVar, e0 e0Var, w3.d dVar2, x5.b<g6.i> bVar, x5.b<v5.k> bVar2, y5.d dVar3) {
        this.a = dVar;
        this.b = e0Var;
        this.c = dVar2;
        this.f311d = bVar;
        this.f312e = bVar2;
        this.f313f = dVar3;
    }
}
