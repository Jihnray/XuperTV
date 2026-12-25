package x3;

import a4.p1;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class l0 extends b4.a {
    public static final Parcelable.Creator<l0> CREATOR = new m0();
    private final String a;

    @Nullable
    private final c0 b;
    private final boolean c;
    private final boolean d;

    l0(String str, @Nullable c0 c0Var, boolean z, boolean z7) {
        this.a = str;
        this.b = c0Var;
        this.c = z;
        this.d = z7;
    }

    l0(String str, @Nullable IBinder iBinder, boolean z, boolean z7) {
        this.a = str;
        d0 d0Var = null;
        if (iBinder != null) {
            try {
                h4.a aVarE = p1.g(iBinder).e();
                byte[] bArr = aVarE == null ? null : (byte[]) h4.b.i(aVarE);
                if (bArr != null) {
                    d0Var = new d0(bArr);
                } else {
                    Log.e("GoogleCertificatesQuery", "Could not unwrap certificate");
                }
            } catch (RemoteException e) {
                Log.e("GoogleCertificatesQuery", "Could not unwrap certificate", e);
            }
        }
        this.b = d0Var;
        this.c = z;
        this.d = z7;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = b4.c.a(parcel);
        b4.c.n(parcel, 1, this.a, false);
        c0 c0Var = this.b;
        if (c0Var == null) {
            Log.w("GoogleCertificatesQuery", "certificate binder is null");
            c0Var = null;
        }
        b4.c.h(parcel, 2, c0Var, false);
        b4.c.c(parcel, 3, this.c);
        b4.c.c(parcel, 4, this.d);
        b4.c.b(parcel, iA);
    }
}
