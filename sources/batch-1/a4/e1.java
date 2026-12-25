package a4;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Uri f115f = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").build();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f117b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ComponentName f118c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f119d;
    private final boolean e;

    public final int a() {
        return this.f119d;
    }

    public final ComponentName b() {
        return this.f118c;
    }

    public final String d() {
        return this.f117b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e1)) {
            return false;
        }
        e1 e1Var = (e1) obj;
        return m.a(this.f116a, e1Var.f116a) && m.a(this.f117b, e1Var.f117b) && m.a(this.f118c, e1Var.f118c) && this.f119d == e1Var.f119d && this.e == e1Var.e;
    }

    public final int hashCode() {
        return m.b(this.f116a, this.f117b, this.f118c, Integer.valueOf(this.f119d), Boolean.valueOf(this.e));
    }

    public final Intent c(Context context) {
        Bundle bundleCall;
        if (this.f116a == null) {
            return new Intent().setComponent(this.f118c);
        }
        Intent intent = null;
        if (this.e) {
            Bundle bundle = new Bundle();
            bundle.putString("serviceActionBundleKey", this.f116a);
            try {
                bundleCall = context.getContentResolver().call(f115f, "serviceIntentCall", (String) null, bundle);
            } catch (IllegalArgumentException e) {
                Log.w("ConnectionStatusConfig", "Dynamic intent resolution failed: ".concat(e.toString()));
                bundleCall = null;
            }
            intent = bundleCall != null ? (Intent) bundleCall.getParcelable("serviceResponseIntentKey") : null;
            if (intent == null) {
                Log.w("ConnectionStatusConfig", "Dynamic lookup for intent failed for action: ".concat(String.valueOf(this.f116a)));
            }
        }
        return intent != null ? intent : new Intent(this.f116a).setPackage(this.f117b);
    }

    public final String toString() {
        String str = this.f116a;
        if (str != null) {
            return str;
        }
        n.i(this.f118c);
        return this.f118c.flattenToString();
    }

    public e1(String str, String str2, int i, boolean z2) {
        n.e(str);
        this.f116a = str;
        n.e(str2);
        this.f117b = str2;
        this.f118c = null;
        this.f119d = i;
        this.e = z2;
    }
}
