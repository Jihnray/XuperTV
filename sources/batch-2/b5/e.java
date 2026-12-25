package b5;

import android.content.Context;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class e {
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f320b = null;

    private class b {
        private final String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f321b;

        private b() {
            int iQ = e5.g.q(e.this.a, "com.google.firebase.crashlytics.unity_version", "string");
            if (iQ == 0) {
                if (!e.this.c("flutter_assets/NOTICES.Z")) {
                    this.a = null;
                    this.f321b = null;
                    return;
                } else {
                    this.a = "Flutter";
                    this.f321b = null;
                    f.f().i("Development platform is: Flutter");
                    return;
                }
            }
            this.a = "Unity";
            String string = e.this.a.getResources().getString(iQ);
            this.f321b = string;
            f.f().i("Unity Editor version is: " + string);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean c(String str) {
        if (this.a.getAssets() == null) {
            return false;
        }
        try {
            InputStream inputStreamOpen = this.a.getAssets().open(str);
            if (inputStreamOpen == null) {
                return true;
            }
            inputStreamOpen.close();
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    private b f() {
        if (this.f320b == null) {
            this.f320b = new b();
        }
        return this.f320b;
    }

    public static boolean g(Context context) {
        return e5.g.q(context, "com.google.firebase.crashlytics.unity_version", "string") != 0;
    }

    public e(Context context) {
        this.a = context;
    }

    public String d() {
        return f().a;
    }

    public String e() {
        return f().f321b;
    }
}
