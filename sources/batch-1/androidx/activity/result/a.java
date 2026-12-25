package androidx.activity.result;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new C0007a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Intent f364b;

    /* JADX INFO: renamed from: androidx.activity.result.a$a, reason: collision with other inner class name */
    class C0007a implements Parcelable.Creator<a> {
        C0007a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public a createFromParcel(Parcel parcel) {
            return new a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public a[] newArray(int i) {
            return new a[i];
        }
    }

    public a(int i, Intent intent) {
        this.f363a = i;
        this.f364b = intent;
    }

    public static String c(int i) {
        if (i != -1) {
            return i != 0 ? String.valueOf(i) : "RESULT_CANCELED";
        }
        return "RESULT_OK";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Intent a() {
        return this.f364b;
    }

    public int b() {
        return this.f363a;
    }

    public String toString() {
        return "ActivityResult{resultCode=" + c(this.f363a) + ", data=" + this.f364b + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f363a);
        parcel.writeInt(this.f364b == null ? 0 : 1);
        Intent intent = this.f364b;
        if (intent != null) {
            intent.writeToParcel(parcel, i);
        }
    }

    a(Parcel parcel) {
        this.f363a = parcel.readInt();
        this.f364b = parcel.readInt() == 0 ? null : (Intent) Intent.CREATOR.createFromParcel(parcel);
    }
}
