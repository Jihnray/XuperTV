package a4;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iU = b4.b.u(parcel);
        Scope[] scopeArr = f.f120o;
        Bundle bundle = new Bundle();
        x3.d[] dVarArr = f.p;
        x3.d[] dVarArr2 = dVarArr;
        String strD = null;
        IBinder iBinderO = null;
        Account account = null;
        String strD2 = null;
        int iP = 0;
        int iP2 = 0;
        int iP3 = 0;
        boolean zJ = false;
        int iP4 = 0;
        boolean zJ2 = false;
        while (parcel.dataPosition() < iU) {
            int iN = b4.b.n(parcel);
            switch (b4.b.i(iN)) {
                case 1:
                    iP = b4.b.p(parcel, iN);
                    break;
                case 2:
                    iP2 = b4.b.p(parcel, iN);
                    break;
                case 3:
                    iP3 = b4.b.p(parcel, iN);
                    break;
                case 4:
                    strD = b4.b.d(parcel, iN);
                    break;
                case 5:
                    iBinderO = b4.b.o(parcel, iN);
                    break;
                case 6:
                    scopeArr = (Scope[]) b4.b.f(parcel, iN, Scope.CREATOR);
                    break;
                case 7:
                    bundle = b4.b.a(parcel, iN);
                    break;
                case 8:
                    account = (Account) b4.b.c(parcel, iN, Account.CREATOR);
                    break;
                case 9:
                default:
                    b4.b.t(parcel, iN);
                    break;
                case 10:
                    dVarArr = (x3.d[]) b4.b.f(parcel, iN, x3.d.CREATOR);
                    break;
                case 11:
                    dVarArr2 = (x3.d[]) b4.b.f(parcel, iN, x3.d.CREATOR);
                    break;
                case 12:
                    zJ = b4.b.j(parcel, iN);
                    break;
                case 13:
                    iP4 = b4.b.p(parcel, iN);
                    break;
                case 14:
                    zJ2 = b4.b.j(parcel, iN);
                    break;
                case 15:
                    strD2 = b4.b.d(parcel, iN);
                    break;
            }
        }
        b4.b.h(parcel, iU);
        return new f(iP, iP2, iP3, strD, iBinderO, scopeArr, bundle, account, dVarArr, dVarArr2, zJ, iP4, zJ2, strD2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new f[i];
    }

    static void a(f fVar, Parcel parcel, int i) {
        int iA = b4.c.a(parcel);
        b4.c.i(parcel, 1, fVar.f121a);
        b4.c.i(parcel, 2, fVar.f122b);
        b4.c.i(parcel, 3, fVar.f123c);
        b4.c.n(parcel, 4, fVar.f124d, false);
        b4.c.h(parcel, 5, fVar.e, false);
        b4.c.p(parcel, 6, fVar.f125f, i, false);
        b4.c.e(parcel, 7, fVar.f126g, false);
        b4.c.m(parcel, 8, fVar.f127h, i, false);
        b4.c.p(parcel, 10, fVar.i, i, false);
        b4.c.p(parcel, 11, fVar.j, i, false);
        b4.c.c(parcel, 12, fVar.k);
        b4.c.i(parcel, 13, fVar.f128l);
        b4.c.c(parcel, 14, fVar.m);
        b4.c.n(parcel, 15, fVar.f(), false);
        b4.c.b(parcel, iA);
    }
}
