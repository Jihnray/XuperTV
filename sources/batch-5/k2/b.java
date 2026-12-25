package k2;

import android.content.Context;
import android.text.TextUtils;
import java.util.List;
import kotlin.jvm.internal.g;
import m2.n;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class b {
    public static final a a = new a(null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public abstract boolean A();

    public boolean C() {
        return true;
    }

    public boolean D() {
        return true;
    }

    public abstract boolean E();

    public abstract boolean F();

    public boolean G() {
        return true;
    }

    public boolean H() {
        return true;
    }

    public boolean I() {
        return false;
    }

    public boolean J() {
        return false;
    }

    public abstract boolean L();

    public abstract boolean M();

    public boolean N() {
        return false;
    }

    public abstract boolean O();

    public abstract boolean P();

    public boolean Q() {
        return false;
    }

    public boolean R() {
        return false;
    }

    public abstract boolean S();

    public abstract boolean T();

    public boolean U() {
        return false;
    }

    public abstract boolean V();

    public boolean W() {
        return false;
    }

    public boolean X() {
        return false;
    }

    public abstract String Y(String str);

    public int Z(int i8, int i9) {
        return i9 - i8;
    }

    public boolean a0() {
        return true;
    }

    public String b(String str) {
        return str == null ? "" : str;
    }

    public boolean b0() {
        return false;
    }

    public abstract String c();

    public abstract String d();

    public abstract String e();

    public abstract List<String> f();

    public abstract String g();

    public abstract String h();

    public abstract String i();

    public abstract String j(Context context);

    public abstract String k();

    public abstract String l();

    public abstract String m();

    public abstract int n();

    public abstract String o();

    public abstract boolean p();

    public boolean q() {
        return false;
    }

    public abstract boolean r();

    public abstract boolean s();

    public abstract boolean t(String str);

    public abstract boolean u();

    public abstract boolean v();

    public abstract boolean w();

    public boolean x() {
        return false;
    }

    public abstract boolean y();

    public boolean z() {
        return true;
    }

    public String a(String str) {
        if (str == null) {
            return n.a.c() ? "1" : "0";
        }
        return str;
    }

    public boolean B() {
        return T();
    }

    public boolean K(String str) {
        return !TextUtils.isEmpty(str);
    }
}
