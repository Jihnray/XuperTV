package vb;

import ob.i;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c implements wb.a {
    @Override // wb.a
    public <T> T a(String str, Object obj, sb.b bVar) {
        if (bVar == null || bVar.a() != 0) {
            return null;
        }
        try {
            i.e(Class.forName(bVar.c()), new Object[0]);
            return null;
        } catch (Exception unused) {
            return null;
        }
    }
}
