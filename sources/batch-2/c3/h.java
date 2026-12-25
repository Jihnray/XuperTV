package c3;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class h {
    public static final h a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f371b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static SharedPreferences f372c;

    private h() {
    }

    static {
        h hVar = new h();
        a = hVar;
        f371b = hVar.getClass().getSimpleName();
    }

    public final String a(String str) {
        kotlin.jvm.internal.k.f(str, "key");
        if (f372c == null) {
            f372c = w2.a.a.a().getSharedPreferences("log", 0);
        }
        SharedPreferences sharedPreferences = f372c;
        String strA = a.a(sharedPreferences != null ? sharedPreferences.getString(str, "") : null);
        kotlin.jvm.internal.k.e(strA, "decrypt(sp?.getString(key, \"\"))");
        return strA;
    }

    public final void b(String str, String str2) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutString;
        kotlin.jvm.internal.k.f(str, "key");
        kotlin.jvm.internal.k.f(str2, "value");
        if (f372c == null) {
            f372c = w2.a.a.a().getSharedPreferences("log", 0);
        }
        SharedPreferences sharedPreferences = f372c;
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null || (editorPutString = editorEdit.putString(str, str2)) == null) {
            return;
        }
        editorPutString.apply();
    }

    public final void c(String str, String str2) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutString;
        kotlin.jvm.internal.k.f(str, "key");
        kotlin.jvm.internal.k.f(str2, "value");
        if (f372c == null) {
            f372c = w2.a.a.a().getSharedPreferences("log", 0);
        }
        SharedPreferences sharedPreferences = f372c;
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null || (editorPutString = editorEdit.putString(str, a.c(str2))) == null) {
            return;
        }
        editorPutString.apply();
    }
}
