package androidx.core.app;

import android.app.Person;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    CharSequence f1178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    IconCompat f1179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f1180c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f1181d;
    boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f1182f;

    public IconCompat a() {
        return this.f1179b;
    }

    public String b() {
        return this.f1181d;
    }

    public CharSequence c() {
        return this.f1178a;
    }

    public String d() {
        return this.f1180c;
    }

    public boolean e() {
        return this.e;
    }

    public boolean f() {
        return this.f1182f;
    }

    public String g() {
        String str = this.f1180c;
        if (str != null) {
            return str;
        }
        if (this.f1178a == null) {
            return "";
        }
        return "name:" + ((Object) this.f1178a);
    }

    public Person h() {
        return new Person.Builder().setName(c()).setIcon(a() != null ? a().p() : null).setUri(d()).setKey(b()).setBot(e()).setImportant(f()).build();
    }
}
