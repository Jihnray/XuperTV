package r4;

import android.os.Bundle;
import android.os.Parcel;
import com.google.android.gms.internal.measurement.p0;
import com.google.android.gms.internal.measurement.q0;
import com.google.android.gms.measurement.internal.k9;
import com.google.android.gms.measurement.internal.t9;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class e extends p0 implements f {
    public e() {
        super("com.google.android.gms.measurement.internal.IMeasurementService");
    }

    protected final boolean b(int i, Parcel parcel, Parcel parcel2, int i2) {
        switch (i) {
            case 1:
                com.google.android.gms.measurement.internal.v vVar = (com.google.android.gms.measurement.internal.v) q0.a(parcel, com.google.android.gms.measurement.internal.v.CREATOR);
                t9 t9Var = (t9) q0.a(parcel, t9.CREATOR);
                q0.c(parcel);
                H(vVar, t9Var);
                parcel2.writeNoException();
                return true;
            case 2:
                k9 k9Var = (k9) q0.a(parcel, k9.CREATOR);
                t9 t9Var2 = (t9) q0.a(parcel, t9.CREATOR);
                q0.c(parcel);
                Q(k9Var, t9Var2);
                parcel2.writeNoException();
                return true;
            case 3:
            case 8:
            default:
                return false;
            case 4:
                t9 t9Var3 = (t9) q0.a(parcel, t9.CREATOR);
                q0.c(parcel);
                I(t9Var3);
                parcel2.writeNoException();
                return true;
            case 5:
                com.google.android.gms.measurement.internal.v vVar2 = (com.google.android.gms.measurement.internal.v) q0.a(parcel, com.google.android.gms.measurement.internal.v.CREATOR);
                String string = parcel.readString();
                String string2 = parcel.readString();
                q0.c(parcel);
                O(vVar2, string, string2);
                parcel2.writeNoException();
                return true;
            case 6:
                t9 t9Var4 = (t9) q0.a(parcel, t9.CREATOR);
                q0.c(parcel);
                l(t9Var4);
                parcel2.writeNoException();
                return true;
            case 7:
                t9 t9Var5 = (t9) q0.a(parcel, t9.CREATOR);
                boolean zG = q0.g(parcel);
                q0.c(parcel);
                List listQ = q(t9Var5, zG);
                parcel2.writeNoException();
                parcel2.writeTypedList(listQ);
                return true;
            case 9:
                com.google.android.gms.measurement.internal.v vVar3 = (com.google.android.gms.measurement.internal.v) q0.a(parcel, com.google.android.gms.measurement.internal.v.CREATOR);
                String string3 = parcel.readString();
                q0.c(parcel);
                byte[] bArrS = s(vVar3, string3);
                parcel2.writeNoException();
                parcel2.writeByteArray(bArrS);
                return true;
            case 10:
                long j = parcel.readLong();
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                q0.c(parcel);
                N(j, string4, string5, string6);
                parcel2.writeNoException();
                return true;
            case 11:
                t9 t9Var6 = (t9) q0.a(parcel, t9.CREATOR);
                q0.c(parcel);
                String strV = v(t9Var6);
                parcel2.writeNoException();
                parcel2.writeString(strV);
                return true;
            case 12:
                com.google.android.gms.measurement.internal.d dVar = (com.google.android.gms.measurement.internal.d) q0.a(parcel, com.google.android.gms.measurement.internal.d.CREATOR);
                t9 t9Var7 = (t9) q0.a(parcel, t9.CREATOR);
                q0.c(parcel);
                Z(dVar, t9Var7);
                parcel2.writeNoException();
                return true;
            case 13:
                com.google.android.gms.measurement.internal.d dVar2 = (com.google.android.gms.measurement.internal.d) q0.a(parcel, com.google.android.gms.measurement.internal.d.CREATOR);
                q0.c(parcel);
                p(dVar2);
                parcel2.writeNoException();
                return true;
            case 14:
                String string7 = parcel.readString();
                String string8 = parcel.readString();
                boolean zG2 = q0.g(parcel);
                t9 t9Var8 = (t9) q0.a(parcel, t9.CREATOR);
                q0.c(parcel);
                List listV = V(string7, string8, zG2, t9Var8);
                parcel2.writeNoException();
                parcel2.writeTypedList(listV);
                return true;
            case 15:
                String string9 = parcel.readString();
                String string10 = parcel.readString();
                String string11 = parcel.readString();
                boolean zG3 = q0.g(parcel);
                q0.c(parcel);
                List listO = o(string9, string10, string11, zG3);
                parcel2.writeNoException();
                parcel2.writeTypedList(listO);
                return true;
            case 16:
                String string12 = parcel.readString();
                String string13 = parcel.readString();
                t9 t9Var9 = (t9) q0.a(parcel, t9.CREATOR);
                q0.c(parcel);
                List listJ = J(string12, string13, t9Var9);
                parcel2.writeNoException();
                parcel2.writeTypedList(listJ);
                return true;
            case 17:
                String string14 = parcel.readString();
                String string15 = parcel.readString();
                String string16 = parcel.readString();
                q0.c(parcel);
                List listA = A(string14, string15, string16);
                parcel2.writeNoException();
                parcel2.writeTypedList(listA);
                return true;
            case 18:
                t9 t9Var10 = (t9) q0.a(parcel, t9.CREATOR);
                q0.c(parcel);
                X(t9Var10);
                parcel2.writeNoException();
                return true;
            case 19:
                Bundle bundle = (Bundle) q0.a(parcel, Bundle.CREATOR);
                t9 t9Var11 = (t9) q0.a(parcel, t9.CREATOR);
                q0.c(parcel);
                m(bundle, t9Var11);
                parcel2.writeNoException();
                return true;
            case 20:
                t9 t9Var12 = (t9) q0.a(parcel, t9.CREATOR);
                q0.c(parcel);
                U(t9Var12);
                parcel2.writeNoException();
                return true;
        }
    }
}
