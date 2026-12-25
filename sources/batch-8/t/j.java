package t;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class j implements f {
    private final LocaleList a;

    @Override // t.f
    public Object a() {
        return this.a;
    }

    public boolean equals(Object obj) {
        return androidx.appcompat.app.i.a(this.a, ((f) obj).a());
    }

    @Override // t.f
    public Locale get(int i) {
        return this.a.get(i);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return this.a.toString();
    }

    j(LocaleList localeList) {
        this.a = localeList;
    }
}
