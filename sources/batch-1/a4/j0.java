package a4;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class j0 extends b4.a {
    public static final Parcelable.Creator<j0> CREATOR = new k0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final IBinder f147b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x3.b f148c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f149d;
    private final boolean e;

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        return this.f148c.equals(j0Var.f148c) && m.a(h(), j0Var.h());
    }

    public final x3.b f() {
        return this.f148c;
    }

    public final i h() {
        IBinder iBinder = this.f147b;
        if (iBinder == null) {
            return null;
        }
        return i.a.g(iBinder);
    }

    j0(int i, IBinder iBinder, x3.b bVar, boolean z2, boolean z3) {
        this.f146a = i;
        this.f147b = iBinder;
        this.f148c = bVar;
        this.f149d = z2;
        this.e = z3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = b4.c.a(parcel);
        b4.c.i(parcel, 1, this.f146a);
        b4.c.h(parcel, 2, this.f147b, false);
        b4.c.m(parcel, 3, this.f148c, i, false);
        b4.c.c(parcel, 4, this.f149d);
        b4.c.c(parcel, 5, this.e);
        b4.c.b(parcel, iA);
    }
}
