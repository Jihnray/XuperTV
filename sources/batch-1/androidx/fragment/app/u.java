package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@SuppressLint({"BanParcelableUsage"})
final class u implements Parcelable {
    public static final Parcelable.Creator<u> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f1661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f1662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f1663c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f1664d;
    final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final String f1665f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final boolean f1666g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final boolean f1667h;
    final boolean i;
    final Bundle j;
    final boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final int f1668l;
    Bundle m;

    class a implements Parcelable.Creator<u> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public u createFromParcel(Parcel parcel) {
            return new u(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public u[] newArray(int i) {
            return new u[i];
        }
    }

    u(Fragment fragment) {
        this.f1661a = fragment.getClass().getName();
        this.f1662b = fragment.f1429f;
        this.f1663c = fragment.n;
        this.f1664d = fragment.w;
        this.e = fragment.x;
        this.f1665f = fragment.f1438y;
        this.f1666g = fragment.B;
        this.f1667h = fragment.m;
        this.i = fragment.A;
        this.j = fragment.f1430g;
        this.k = fragment.f1439z;
        this.f1668l = fragment.d0.ordinal();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentState{");
        sb.append(this.f1661a);
        sb.append(" (");
        sb.append(this.f1662b);
        sb.append(")}:");
        if (this.f1663c) {
            sb.append(" fromLayout");
        }
        if (this.e != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.e));
        }
        String str = this.f1665f;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(this.f1665f);
        }
        if (this.f1666g) {
            sb.append(" retainInstance");
        }
        if (this.f1667h) {
            sb.append(" removing");
        }
        if (this.i) {
            sb.append(" detached");
        }
        if (this.k) {
            sb.append(" hidden");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f1661a);
        parcel.writeString(this.f1662b);
        parcel.writeInt(this.f1663c ? 1 : 0);
        parcel.writeInt(this.f1664d);
        parcel.writeInt(this.e);
        parcel.writeString(this.f1665f);
        parcel.writeInt(this.f1666g ? 1 : 0);
        parcel.writeInt(this.f1667h ? 1 : 0);
        parcel.writeInt(this.i ? 1 : 0);
        parcel.writeBundle(this.j);
        parcel.writeInt(this.k ? 1 : 0);
        parcel.writeBundle(this.m);
        parcel.writeInt(this.f1668l);
    }

    u(Parcel parcel) {
        this.f1661a = parcel.readString();
        this.f1662b = parcel.readString();
        this.f1663c = parcel.readInt() != 0;
        this.f1664d = parcel.readInt();
        this.e = parcel.readInt();
        this.f1665f = parcel.readString();
        this.f1666g = parcel.readInt() != 0;
        this.f1667h = parcel.readInt() != 0;
        this.i = parcel.readInt() != 0;
        this.j = parcel.readBundle();
        this.k = parcel.readInt() != 0;
        this.m = parcel.readBundle();
        this.f1668l = parcel.readInt();
    }
}
