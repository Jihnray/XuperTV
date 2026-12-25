package i2;

import android.util.Log;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class c implements d {
    c() {
    }

    private String e(String str, Object... objArr) {
        return (objArr == null || objArr.length == 0) ? str : String.format(str, objArr);
    }

    @Override // i2.d
    public void a(String str, String str2, Object... objArr) {
        a.a(str2);
        Log.i(str, e(str2, objArr));
    }

    @Override // i2.d
    public void b(String str, Object obj) {
        Log.d(str, a.b(obj));
    }

    @Override // i2.d
    public void c(String str, String str2, Object... objArr) {
        a.a(str2);
        Log.d(str, e(str2, objArr));
    }

    @Override // i2.d
    public void d(String str, String str2, Object... objArr) {
        a.a(str2);
        Log.e(str, e(str2, objArr));
    }
}
