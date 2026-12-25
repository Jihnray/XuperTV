package m2;

import android.text.TextUtils;
import me.jessyan.autosize.BuildConfig;
import me.v;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class n {
    public static final n a = new n();
    private static final td.f b = td.g.a(a.e);

    private n() {
    }

    static final class a extends kotlin.jvm.internal.l implements ee.a<String> {
        public static final a e = new a();

        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final String invoke() {
            String string;
            String strC = gf.b.c();
            if (strC == null || (string = v.f0(strC).toString()) == null) {
                return BuildConfig.FLAVOR;
            }
            return string;
        }
    }

    public final String a() {
        return (String) b.getValue();
    }

    public final boolean b() {
        if (k2.a.a.a().n() == 2) {
            return false;
        }
        return !TextUtils.isEmpty(a());
    }

    public final boolean c() {
        int iN = k2.a.a.a().n();
        return iN == 2 || (iN == 3 && TextUtils.isEmpty(a()));
    }
}
