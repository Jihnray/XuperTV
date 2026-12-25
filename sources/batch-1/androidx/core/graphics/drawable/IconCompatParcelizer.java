package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.os.Parcelable;
import androidx.versionedparcelable.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class IconCompatParcelizer {
    public static void write(IconCompat iconCompat, a aVar) {
        aVar.x(true, true);
        iconCompat.o(aVar.f());
        int i = iconCompat.f1220a;
        if (-1 != i) {
            aVar.F(i, 1);
        }
        byte[] bArr = iconCompat.f1222c;
        if (bArr != null) {
            aVar.B(bArr, 2);
        }
        Parcelable parcelable = iconCompat.f1223d;
        if (parcelable != null) {
            aVar.H(parcelable, 3);
        }
        int i2 = iconCompat.e;
        if (i2 != 0) {
            aVar.F(i2, 4);
        }
        int i3 = iconCompat.f1224f;
        if (i3 != 0) {
            aVar.F(i3, 5);
        }
        ColorStateList colorStateList = iconCompat.f1225g;
        if (colorStateList != null) {
            aVar.H(colorStateList, 6);
        }
        String str = iconCompat.i;
        if (str != null) {
            aVar.J(str, 7);
        }
        String str2 = iconCompat.j;
        if (str2 != null) {
            aVar.J(str2, 8);
        }
    }

    public static IconCompat read(a aVar) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f1220a = aVar.p(iconCompat.f1220a, 1);
        iconCompat.f1222c = aVar.j(iconCompat.f1222c, 2);
        iconCompat.f1223d = aVar.r(iconCompat.f1223d, 3);
        iconCompat.e = aVar.p(iconCompat.e, 4);
        iconCompat.f1224f = aVar.p(iconCompat.f1224f, 5);
        iconCompat.f1225g = (ColorStateList) aVar.r(iconCompat.f1225g, 6);
        iconCompat.i = aVar.t(iconCompat.i, 7);
        iconCompat.j = aVar.t(iconCompat.j, 8);
        iconCompat.n();
        return iconCompat;
    }
}
