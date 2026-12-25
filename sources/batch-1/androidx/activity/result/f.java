package androidx.activity.result;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class f implements Parcelable {
    public static final Parcelable.Creator<f> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IntentSender f380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Intent f381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f382c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f383d;

    class a implements Parcelable.Creator<f> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public f createFromParcel(Parcel parcel) {
            return new f(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public f[] newArray(int i) {
            return new f[i];
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private IntentSender f384a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Intent f385b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f386c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f387d;

        public f a() {
            return new f(this.f384a, this.f385b, this.f386c, this.f387d);
        }

        public b b(Intent intent) {
            this.f385b = intent;
            return this;
        }

        public b c(int i, int i2) {
            this.f387d = i;
            this.f386c = i2;
            return this;
        }

        public b(IntentSender intentSender) {
            this.f384a = intentSender;
        }
    }

    f(IntentSender intentSender, Intent intent, int i, int i2) {
        this.f380a = intentSender;
        this.f381b = intent;
        this.f382c = i;
        this.f383d = i2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Intent a() {
        return this.f381b;
    }

    public int b() {
        return this.f382c;
    }

    public int c() {
        return this.f383d;
    }

    public IntentSender d() {
        return this.f380a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f380a, i);
        parcel.writeParcelable(this.f381b, i);
        parcel.writeInt(this.f382c);
        parcel.writeInt(this.f383d);
    }

    f(Parcel parcel) {
        this.f380a = (IntentSender) parcel.readParcelable(IntentSender.class.getClassLoader());
        this.f381b = (Intent) parcel.readParcelable(Intent.class.getClassLoader());
        this.f382c = parcel.readInt();
        this.f383d = parcel.readInt();
    }
}
