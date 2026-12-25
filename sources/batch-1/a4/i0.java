package a4;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new h0[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iU = b4.b.u(parcel);
        int iP = 0;
        Account account = null;
        GoogleSignInAccount googleSignInAccount = null;
        int iP2 = 0;
        while (parcel.dataPosition() < iU) {
            int iN = b4.b.n(parcel);
            int i = b4.b.i(iN);
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            b4.b.t(parcel, iN);
                        } else {
                            googleSignInAccount = (GoogleSignInAccount) b4.b.c(parcel, iN, GoogleSignInAccount.CREATOR);
                        }
                    } else {
                        iP2 = b4.b.p(parcel, iN);
                    }
                } else {
                    account = (Account) b4.b.c(parcel, iN, Account.CREATOR);
                }
            } else {
                iP = b4.b.p(parcel, iN);
            }
        }
        b4.b.h(parcel, iU);
        return new h0(iP, account, iP2, googleSignInAccount);
    }
}
