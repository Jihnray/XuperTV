package a4;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class h0 extends b4.a {
    public static final Parcelable.Creator<h0> CREATOR = new i0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Account f142b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f143c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final GoogleSignInAccount f144d;

    h0(int i, Account account, int i2, GoogleSignInAccount googleSignInAccount) {
        this.f141a = i;
        this.f142b = account;
        this.f143c = i2;
        this.f144d = googleSignInAccount;
    }

    public h0(Account account, int i, GoogleSignInAccount googleSignInAccount) {
        this(2, account, i, googleSignInAccount);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = b4.c.a(parcel);
        b4.c.i(parcel, 1, this.f141a);
        b4.c.m(parcel, 2, this.f142b, i, false);
        b4.c.i(parcel, 3, this.f143c);
        b4.c.m(parcel, 4, this.f144d, i, false);
        b4.c.b(parcel, iA);
    }
}
