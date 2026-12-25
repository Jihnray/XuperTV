package android.support.v4.media.session;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@SuppressLint({"BanParcelableUsage"})
public class ParcelableVolumeInfo implements Parcelable {
    public static final Parcelable.Creator<ParcelableVolumeInfo> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f297b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f298c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f299d;
    public int e;

    class a implements Parcelable.Creator<ParcelableVolumeInfo> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public ParcelableVolumeInfo createFromParcel(Parcel parcel) {
            return new ParcelableVolumeInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public ParcelableVolumeInfo[] newArray(int i) {
            return new ParcelableVolumeInfo[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f296a);
        parcel.writeInt(this.f298c);
        parcel.writeInt(this.f299d);
        parcel.writeInt(this.e);
        parcel.writeInt(this.f297b);
    }

    public ParcelableVolumeInfo(Parcel parcel) {
        this.f296a = parcel.readInt();
        this.f298c = parcel.readInt();
        this.f299d = parcel.readInt();
        this.e = parcel.readInt();
        this.f297b = parcel.readInt();
    }
}
