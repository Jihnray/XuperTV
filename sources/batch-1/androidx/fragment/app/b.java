package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@SuppressLint({"BanParcelableUsage"})
final class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int[] f1462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ArrayList<String> f1463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int[] f1464c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int[] f1465d;
    final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final String f1466f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final int f1467g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final int f1468h;
    final CharSequence i;
    final int j;
    final CharSequence k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final ArrayList<String> f1469l;
    final ArrayList<String> m;
    final boolean n;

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

    public b(androidx.fragment.app.a aVar) {
        int size = aVar.f1681c.size();
        this.f1462a = new int[size * 5];
        if (!aVar.i) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f1463b = new ArrayList<>(size);
        this.f1464c = new int[size];
        this.f1465d = new int[size];
        int i = 0;
        int i2 = 0;
        while (i < size) {
            x.a aVar2 = aVar.f1681c.get(i);
            int i3 = i2 + 1;
            this.f1462a[i2] = aVar2.f1689a;
            ArrayList<String> arrayList = this.f1463b;
            Fragment fragment = aVar2.f1690b;
            arrayList.add(fragment != null ? fragment.f1429f : null);
            int[] iArr = this.f1462a;
            int i4 = i3 + 1;
            iArr[i3] = aVar2.f1691c;
            int i5 = i4 + 1;
            iArr[i4] = aVar2.f1692d;
            int i6 = i5 + 1;
            iArr[i5] = aVar2.e;
            iArr[i6] = aVar2.f1693f;
            this.f1464c[i] = aVar2.f1694g.ordinal();
            this.f1465d[i] = aVar2.f1695h.ordinal();
            i++;
            i2 = i6 + 1;
        }
        this.e = aVar.f1685h;
        this.f1466f = aVar.k;
        this.f1467g = aVar.v;
        this.f1468h = aVar.f1686l;
        this.i = aVar.m;
        this.j = aVar.n;
        this.k = aVar.f1687o;
        this.f1469l = aVar.p;
        this.m = aVar.q;
        this.n = aVar.f1688r;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public androidx.fragment.app.a a(o oVar) {
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(oVar);
        int i = 0;
        int i2 = 0;
        while (i < this.f1462a.length) {
            x.a aVar2 = new x.a();
            int i3 = i + 1;
            aVar2.f1689a = this.f1462a[i];
            if (o.F0(2)) {
                Log.v("FragmentManager", "Instantiate " + aVar + " op #" + i2 + " base fragment #" + this.f1462a[i3]);
            }
            String str = this.f1463b.get(i2);
            if (str != null) {
                aVar2.f1690b = oVar.f0(str);
            } else {
                aVar2.f1690b = null;
            }
            aVar2.f1694g = androidx.lifecycle.d.b.values()[this.f1464c[i2]];
            aVar2.f1695h = androidx.lifecycle.d.b.values()[this.f1465d[i2]];
            int[] iArr = this.f1462a;
            int i4 = i3 + 1;
            int i5 = iArr[i3];
            aVar2.f1691c = i5;
            int i6 = i4 + 1;
            int i7 = iArr[i4];
            aVar2.f1692d = i7;
            int i8 = i6 + 1;
            int i9 = iArr[i6];
            aVar2.e = i9;
            int i10 = iArr[i8];
            aVar2.f1693f = i10;
            aVar.f1682d = i5;
            aVar.e = i7;
            aVar.f1683f = i9;
            aVar.f1684g = i10;
            aVar.e(aVar2);
            i2++;
            i = i8 + 1;
        }
        aVar.f1685h = this.e;
        aVar.k = this.f1466f;
        aVar.v = this.f1467g;
        aVar.i = true;
        aVar.f1686l = this.f1468h;
        aVar.m = this.i;
        aVar.n = this.j;
        aVar.f1687o = this.k;
        aVar.p = this.f1469l;
        aVar.q = this.m;
        aVar.f1688r = this.n;
        aVar.v(1);
        return aVar;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.f1462a);
        parcel.writeStringList(this.f1463b);
        parcel.writeIntArray(this.f1464c);
        parcel.writeIntArray(this.f1465d);
        parcel.writeInt(this.e);
        parcel.writeString(this.f1466f);
        parcel.writeInt(this.f1467g);
        parcel.writeInt(this.f1468h);
        TextUtils.writeToParcel(this.i, parcel, 0);
        parcel.writeInt(this.j);
        TextUtils.writeToParcel(this.k, parcel, 0);
        parcel.writeStringList(this.f1469l);
        parcel.writeStringList(this.m);
        parcel.writeInt(this.n ? 1 : 0);
    }

    public b(Parcel parcel) {
        this.f1462a = parcel.createIntArray();
        this.f1463b = parcel.createStringArrayList();
        this.f1464c = parcel.createIntArray();
        this.f1465d = parcel.createIntArray();
        this.e = parcel.readInt();
        this.f1466f = parcel.readString();
        this.f1467g = parcel.readInt();
        this.f1468h = parcel.readInt();
        this.i = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.j = parcel.readInt();
        this.k = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f1469l = parcel.createStringArrayList();
        this.m = parcel.createStringArrayList();
        this.n = parcel.readInt() != 0;
    }
}
