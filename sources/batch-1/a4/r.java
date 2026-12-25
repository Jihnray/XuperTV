package a4;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class r extends b4.a {
    public static final Parcelable.Creator<r> CREATOR = new v();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private List f182b;

    public final int f() {
        return this.f181a;
    }

    public final List h() {
        return this.f182b;
    }

    public final void i(l lVar) {
        if (this.f182b == null) {
            this.f182b = new ArrayList();
        }
        this.f182b.add(lVar);
    }

    public r(int i, @Nullable List list) {
        this.f181a = i;
        this.f182b = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = b4.c.a(parcel);
        b4.c.i(parcel, 1, this.f181a);
        b4.c.q(parcel, 2, this.f182b, false);
        b4.c.b(parcel, iA);
    }
}
