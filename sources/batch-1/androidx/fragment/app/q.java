package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@SuppressLint({"BanParcelableUsage"})
final class q implements Parcelable {
    public static final Parcelable.Creator<q> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ArrayList<u> f1646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    ArrayList<String> f1647b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    b[] f1648c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f1649d;
    String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    ArrayList<String> f1650f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    ArrayList<Bundle> f1651g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    ArrayList<o.m> f1652h;

    class a implements Parcelable.Creator<q> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public q createFromParcel(Parcel parcel) {
            return new q(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public q[] newArray(int i) {
            return new q[i];
        }
    }

    public q() {
        this.e = null;
        this.f1650f = new ArrayList<>();
        this.f1651g = new ArrayList<>();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.f1646a);
        parcel.writeStringList(this.f1647b);
        parcel.writeTypedArray(this.f1648c, i);
        parcel.writeInt(this.f1649d);
        parcel.writeString(this.e);
        parcel.writeStringList(this.f1650f);
        parcel.writeTypedList(this.f1651g);
        parcel.writeTypedList(this.f1652h);
    }

    public q(Parcel parcel) {
        this.e = null;
        this.f1650f = new ArrayList<>();
        this.f1651g = new ArrayList<>();
        this.f1646a = parcel.createTypedArrayList(u.CREATOR);
        this.f1647b = parcel.createStringArrayList();
        this.f1648c = (b[]) parcel.createTypedArray(b.CREATOR);
        this.f1649d = parcel.readInt();
        this.e = parcel.readString();
        this.f1650f = parcel.createStringArrayList();
        this.f1651g = parcel.createTypedArrayList(Bundle.CREATOR);
        this.f1652h = parcel.createTypedArrayList(o.m.CREATOR);
    }
}
