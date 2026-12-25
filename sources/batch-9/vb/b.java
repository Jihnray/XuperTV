package vb;

import java.lang.ref.SoftReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b implements wb.a {
    @Override // wb.a
    public <T> T a(String str, Object obj, sb.b bVar) {
        SoftReference softReference;
        if (bVar == null || bVar.a() != 0 || !sb.e.g().keySet().contains(bVar.b()) || (softReference = (SoftReference) sb.e.g().remove(bVar.b())) == null) {
            return null;
        }
        return (T) softReference.get();
    }
}
