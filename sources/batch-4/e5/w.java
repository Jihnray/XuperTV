package e5;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.util.Locale;
import java.util.UUID;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class w implements x {
    private static final Pattern g = Pattern.compile("[^\\p{Alnum}]");
    private static final String h = Pattern.quote("/");
    private final y a;
    private final Context b;
    private final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final y5.d f520d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final s f521e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f522f;

    private synchronized String b(String str, SharedPreferences sharedPreferences) {
        String strE;
        strE = e(UUID.randomUUID().toString());
        b5.f.f().i("Created new Crashlytics installation ID: " + strE + " for FID: " + str);
        sharedPreferences.edit().putString("crashlytics.installation.id", strE).putString("firebase.installation.id", str).apply();
        return strE;
    }

    @Override // e5.x
    public synchronized String a() {
        String str = this.f522f;
        if (str != null) {
            return str;
        }
        b5.f.f().i("Determining Crashlytics installation ID...");
        SharedPreferences sharedPreferencesR = g.r(this.b);
        String string = sharedPreferencesR.getString("firebase.installation.id", null);
        b5.f.f().i("Cached Firebase Installation ID: " + string);
        if (this.f521e.d()) {
            String strD = d();
            b5.f.f().i("Fetched Firebase Installation ID: " + strD);
            if (strD == null) {
                strD = string == null ? c() : string;
            }
            if (strD.equals(string)) {
                this.f522f = l(sharedPreferencesR);
            } else {
                this.f522f = b(strD, sharedPreferencesR);
            }
        } else if (k(string)) {
            this.f522f = l(sharedPreferencesR);
        } else {
            this.f522f = b(c(), sharedPreferencesR);
        }
        if (this.f522f == null) {
            b5.f.f().k("Unable to determine Crashlytics Install Id, creating a new one.");
            this.f522f = b(c(), sharedPreferencesR);
        }
        b5.f.f().i("Crashlytics installation ID: " + this.f522f);
        return this.f522f;
    }

    static String c() {
        return "SYN_" + UUID.randomUUID().toString();
    }

    private String d() {
        try {
            return (String) t0.d(this.f520d.getId());
        } catch (Exception e8) {
            b5.f.f().l("Failed to retrieve Firebase Installations ID.", e8);
            return null;
        }
    }

    private static String e(String str) {
        if (str == null) {
            return null;
        }
        return g.matcher(str).replaceAll("").toLowerCase(Locale.US);
    }

    static boolean k(String str) {
        return str != null && str.startsWith("SYN_");
    }

    private String l(SharedPreferences sharedPreferences) {
        return sharedPreferences.getString("crashlytics.installation.id", null);
    }

    private String m(String str) {
        return str.replaceAll(h, "");
    }

    public String f() {
        return this.c;
    }

    public String g() {
        return this.a.a(this.b);
    }

    public String h() {
        return String.format(Locale.US, "%s/%s", m(Build.MANUFACTURER), m(Build.MODEL));
    }

    public String i() {
        return m(Build.VERSION.INCREMENTAL);
    }

    public String j() {
        return m(Build.VERSION.RELEASE);
    }

    public w(Context context, String str, y5.d dVar, s sVar) {
        if (context != null) {
            if (str != null) {
                this.b = context;
                this.c = str;
                this.f520d = dVar;
                this.f521e = sVar;
                this.a = new y();
                return;
            }
            throw new IllegalArgumentException("appIdentifier must not be null");
        }
        throw new IllegalArgumentException("appContext must not be null");
    }
}
