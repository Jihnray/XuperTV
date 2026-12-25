package com.google.firebase.iid;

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
public class k {
    private final x4.d a;
    private final n b;
    private final w3.d c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final x5.b<g6.i> f248d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final x5.b<v5.k> f249e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final y5.d f250f;

    k(x4.d dVar, n nVar, w3.d dVar2, x5.b<g6.i> bVar, x5.b<v5.k> bVar2, y5.d dVar3) {
        this.a = dVar;
        this.b = nVar;
        this.c = dVar2;
        this.f248d = bVar;
        this.f249e = bVar2;
        this.f250f = dVar3;
    }

    public k(x4.d dVar, n nVar, x5.b<g6.i> bVar, x5.b<v5.k> bVar2, y5.d dVar2) {
        this(dVar, nVar, new w3.d(dVar.j()), bVar, bVar2, dVar2);
    }

    private static String a(byte[] bArr) {
        return Base64.encodeToString(bArr, 11);
    }

    private String c() {
        try {
            return a(MessageDigest.getInstance("SHA-1").digest(this.a.l().getBytes()));
        } catch (NoSuchAlgorithmException unused) {
            return "[HASH-ERROR]";
        }
    }

    private String e(Bundle bundle) throws IOException {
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
        String strValueOf = String.valueOf(bundle);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 21);
        sb.append("Unexpected response: ");
        sb.append(strValueOf);
        Log.w("FirebaseInstanceId", sb.toString(), new Throwable());
        throw new IOException("SERVICE_NOT_AVAILABLE");
    }

    static boolean f(String str) {
        return "SERVICE_NOT_AVAILABLE".equals(str) || "INTERNAL_SERVER_ERROR".equals(str) || "InternalServerError".equals(str);
    }

    private Bundle h(String str, String str2, String str3, Bundle bundle) {
        v5.k.a aVarB;
        bundle.putString("scope", str3);
        bundle.putString("sender", str2);
        bundle.putString("subtype", str2);
        bundle.putString("appid", str);
        bundle.putString("gmp_app_id", this.a.m().c());
        bundle.putString("gmsv", Integer.toString(this.b.d()));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", this.b.a());
        bundle.putString("app_ver_name", this.b.b());
        bundle.putString("firebase-app-name-hash", c());
        try {
            String strB = ((com.google.firebase.installations.g) v4.k.a(this.f250f.a(false))).b();
            if (TextUtils.isEmpty(strB)) {
                Log.w("FirebaseInstanceId", "FIS auth token is empty");
            } else {
                bundle.putString("Goog-Firebase-Installations-Auth", strB);
            }
        } catch (InterruptedException | ExecutionException e8) {
            Log.e("FirebaseInstanceId", "Failed to get FIS auth token", e8);
        }
        bundle.putString("cliv", "fiid-21.1.0");
        v5.k kVar = (v5.k) this.f249e.get();
        g6.i iVar = (g6.i) this.f248d.get();
        if (kVar != null && iVar != null && (aVarB = kVar.b("fire-iid")) != v5.k.a.b) {
            bundle.putString("Firebase-Client-Log-Type", Integer.toString(aVarB.a()));
            bundle.putString("Firebase-Client", iVar.getUserAgent());
        }
        return bundle;
    }

    public Task<String> d(String str, String str2, String str3) {
        return b(i(str, str2, str3, new Bundle()));
    }

    final /* synthetic */ String g(Task task) {
        return e((Bundle) task.l(IOException.class));
    }

    private Task<String> b(Task<Bundle> task) {
        return task.f(b.a(), new v4.a(this) { // from class: com.google.firebase.iid.j
            private final k a;

            {
                this.a = this;
            }

            @Override // v4.a
            public Object a(Task task2) {
                return this.a.g(task2);
            }
        });
    }

    private Task<Bundle> i(String str, String str2, String str3, Bundle bundle) {
        h(str, str2, str3, bundle);
        return this.c.a(bundle);
    }
}
