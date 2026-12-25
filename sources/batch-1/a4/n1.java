package a4;

import android.accounts.Account;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class n1 extends n4.a implements i {
    @Override // a4.i
    public final Account c() {
        Parcel parcelB = b(2, g());
        Account account = (Account) n4.c.a(parcelB, Account.CREATOR);
        parcelB.recycle();
        return account;
    }

    n1(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IAccountAccessor");
    }
}
