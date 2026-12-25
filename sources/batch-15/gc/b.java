package gc;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.titans.entity.RangerPlayTag;
import java.util.HashMap;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class b {
    public static final b a = new b();
    private static final String b = "MediaPlayerSwitchUtils";
    private static int c = -1;
    private static int d = -1;
    private static HashMap<String, Integer> e = new HashMap<>();
    private static yb.b f;
    private static SharedPreferences g;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[yb.b.values().length];
            try {
                iArr[yb.b.d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[yb.b.c.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[yb.b.e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    private b() {
    }

    private final yb.b p(int i) {
        if (i == 1) {
            return yb.b.d;
        }
        if (i != 2) {
            return i != 3 ? yb.b.c : yb.b.e;
        }
        return yb.b.c;
    }

    public final boolean j(int i) {
        return i == 110 || i == 910 || i == 707 || i == 735;
    }

    public final boolean k(int i) {
        return i == 62 || i == 728;
    }

    public final boolean l(int i) {
        return i == 753 || i == 754 || i == 758 || i == 759 || i == 760 || i == 764 || i == 766 || i == 777 || i == 780 || i == 782 || i == 783 || i == 790 || i == 791 || i == 798 || i == 899;
    }

    private final int q(yb.b bVar) {
        int i = a.a[bVar.ordinal()];
        if (i != 1) {
            return (i == 2 || i != 3) ? 2 : 3;
        }
        return 1;
    }

    public final yb.b a(String str) {
        k.f(str, "channelCode");
        Integer numValueOf = e.get(str);
        if (numValueOf == null) {
            SharedPreferences sharedPreferences = g;
            if (sharedPreferences == null) {
                k.u("mSp");
                sharedPreferences = null;
            }
            numValueOf = Integer.valueOf(sharedPreferences.getInt("MediaPlayerTypeKey" + str, -1));
            if (numValueOf.intValue() == -1) {
                numValueOf = Build.VERSION.SDK_INT > 22 ? 2 : 1;
            }
            e.put(str, numValueOf);
        }
        return p(numValueOf.intValue());
    }

    public final yb.b b() {
        return f;
    }

    public final yb.b c(String str, String str2) {
        k.f(str, "buss");
        k.f(str2, "programCode");
        if (k.a(str, RangerPlayTag.VOD.getValue())) {
            return h();
        }
        return k.a(str, RangerPlayTag.RECORD.getValue()) ? g() : a(str2);
    }

    public final HashMap<String, Integer> d() {
        return e;
    }

    public final int e() {
        return d;
    }

    public final int f() {
        return c;
    }

    public final yb.b g() {
        if (d == -1) {
            SharedPreferences sharedPreferences = g;
            if (sharedPreferences == null) {
                k.u("mSp");
                sharedPreferences = null;
            }
            int i = sharedPreferences.getInt("MediaPlayerTypeKey" + RangerPlayTag.RECORD.getValue(), -1);
            d = i;
            if (i == -1) {
                d = Build.VERSION.SDK_INT > 22 ? 2 : 1;
            }
        }
        return p(d);
    }

    public final yb.b h() {
        if (c == -1) {
            SharedPreferences sharedPreferences = g;
            if (sharedPreferences == null) {
                k.u("mSp");
                sharedPreferences = null;
            }
            int i = sharedPreferences.getInt("MediaPlayerTypeKey" + RangerPlayTag.VOD.getValue(), -1);
            c = i;
            if (i == -1) {
                c = Build.VERSION.SDK_INT > 22 ? 2 : 1;
            }
        }
        return p(c);
    }

    public final void i(Context context) {
        k.f(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("playerSwitch", 0);
        k.e(sharedPreferences, "context.getSharedPrefere…me, Context.MODE_PRIVATE)");
        g = sharedPreferences;
    }

    public final void m(String str, String str2) {
        k.f(str, "buss");
        k.f(str2, "programCode");
        RangerPlayTag rangerPlayTag = RangerPlayTag.VOD;
        SharedPreferences sharedPreferences = null;
        if (k.a(str, rangerPlayTag.getValue())) {
            SharedPreferences sharedPreferences2 = g;
            if (sharedPreferences2 == null) {
                k.u("mSp");
            } else {
                sharedPreferences = sharedPreferences2;
            }
            sharedPreferences.edit().putInt("MediaPlayerTypeKey" + rangerPlayTag.getValue(), c).apply();
            return;
        }
        RangerPlayTag rangerPlayTag2 = RangerPlayTag.RECORD;
        if (k.a(str, rangerPlayTag2.getValue())) {
            SharedPreferences sharedPreferences3 = g;
            if (sharedPreferences3 == null) {
                k.u("mSp");
            } else {
                sharedPreferences = sharedPreferences3;
            }
            sharedPreferences.edit().putInt("MediaPlayerTypeKey" + rangerPlayTag2.getValue(), d).apply();
            return;
        }
        SharedPreferences sharedPreferences4 = g;
        if (sharedPreferences4 == null) {
            k.u("mSp");
        } else {
            sharedPreferences = sharedPreferences4;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        String str3 = "MediaPlayerTypeKey" + str2;
        Integer num = e.get(str2);
        if (num == null) {
            num = -1;
        }
        editorEdit.putInt(str3, num.intValue()).apply();
    }

    public final void n(yb.b bVar) {
        f = bVar;
    }

    public final void o(String str, String str2, yb.b bVar) {
        k.f(str, "buss");
        k.f(str2, "programCode");
        k.f(bVar, "playerType");
        if (k.a(str, RangerPlayTag.VOD.getValue())) {
            c = q(bVar);
        } else if (k.a(str, RangerPlayTag.RECORD.getValue())) {
            d = q(bVar);
        } else {
            e.put(str2, Integer.valueOf(q(bVar)));
        }
    }
}
