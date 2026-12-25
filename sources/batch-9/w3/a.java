package w3;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a extends b4.a {
    public static final Parcelable.Creator<a> CREATOR = new e();
    Intent a;

    public Intent f() {
        return this.a;
    }

    public a(Intent intent) {
        this.a = intent;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = b4.c.a(parcel);
        b4.c.m(parcel, 1, this.a, i, false);
        b4.c.b(parcel, iA);
    }
}
