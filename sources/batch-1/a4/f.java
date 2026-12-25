package a4;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class f extends b4.a {
    public static final Parcelable.Creator<f> CREATOR = new d1();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final Scope[] f120o = new Scope[0];
    static final x3.d[] p = new x3.d[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f122b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f123c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f124d;
    IBinder e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Scope[] f125f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    Bundle f126g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    Account f127h;
    x3.d[] i;
    x3.d[] j;
    boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f128l;
    boolean m;
    private String n;

    public final String f() {
        return this.n;
    }

    f(int i, int i2, int i3, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, x3.d[] dVarArr, x3.d[] dVarArr2, boolean z2, int i4, boolean z3, String str2) {
        Account accountI;
        scopeArr = scopeArr == null ? f120o : scopeArr;
        bundle = bundle == null ? new Bundle() : bundle;
        dVarArr = dVarArr == null ? p : dVarArr;
        dVarArr2 = dVarArr2 == null ? p : dVarArr2;
        this.f121a = i;
        this.f122b = i2;
        this.f123c = i3;
        if ("com.google.android.gms".equals(str)) {
            this.f124d = "com.google.android.gms";
        } else {
            this.f124d = str;
        }
        if (i < 2) {
            if (iBinder != null) {
                accountI = a.i(i.a.g(iBinder));
            } else {
                accountI = null;
            }
            this.f127h = accountI;
        } else {
            this.e = iBinder;
            this.f127h = account;
        }
        this.f125f = scopeArr;
        this.f126g = bundle;
        this.i = dVarArr;
        this.j = dVarArr2;
        this.k = z2;
        this.f128l = i4;
        this.m = z3;
        this.n = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        d1.a(this, parcel, i);
    }
}
