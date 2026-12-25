package b;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@SuppressLint({"BanParcelableUsage"})
public class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final boolean f1747a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Handler f1748b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    b.a f1749c;

    class a implements Parcelable.Creator<b> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public b createFromParcel(Parcel parcel) {
            return new b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public b[] newArray(int i) {
            return new b[i];
        }
    }

    /* JADX INFO: renamed from: b.b$b, reason: collision with other inner class name */
    class C0029b extends b.a.a {
        C0029b() {
        }

        public void e0(int i, Bundle bundle) {
            b bVar = b.this;
            Handler handler = bVar.f1748b;
            if (handler != null) {
                handler.post(bVar.new c(i, bundle));
            } else {
                bVar.a(i, bundle);
            }
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f1751a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Bundle f1752b;

        c(int i, Bundle bundle) {
            this.f1751a = i;
            this.f1752b = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.a(this.f1751a, this.f1752b);
        }
    }

    protected void a(int i, Bundle bundle) {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            if (this.f1749c == null) {
                this.f1749c = new C0029b();
            }
            parcel.writeStrongBinder(this.f1749c.asBinder());
        }
    }

    b(Parcel parcel) {
        this.f1749c = b.a.a.b(parcel.readStrongBinder());
    }
}
