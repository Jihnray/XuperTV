package eb;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.request.bean.CouponQualificationEvent;
import core.request.result.AuthInfoList;
import core.request.result.GetAuthInfoResult;
import core.request.result.GetAuthInfoResultData;
import core.request.result.UserInfo;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e0 {
    private static UserInfo h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static boolean f544k;
    private static boolean m;
    private static boolean n;
    private static long r;
    private static int s;
    private static boolean t;
    public static final e0 a = new e0();
    private static String b = "";
    private static String c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f541d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static String f542e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static String f543f = "";
    private static String g = "";
    private static String i = "";
    private static String j = "";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static String f545l = "";
    private static String o = "";
    private static String p = "";
    private static String q = "";

    private e0() {
    }

    public final void resetSessionForRotation() {
        b = "";
        c = "";
        f541d = "";
        f542e = "";
        f543f = "";
        g = "";
        h = null;
        i = "";
        j = "";
        f544k = false;
        f545l = "";
        m = false;
        n = false;
        o = "";
        p = "";
        q = "";
        r = 0L;
        s = 0;
        t = false;
    }

    public final String A() {
        return c((String) k("verification_token", ""));
    }

    public final AuthInfoList B() {
        List authInfoList;
        List authInfoList2;
        GetAuthInfoResult getAuthInfoResultG = ab.a.a.g();
        GetAuthInfoResultData data = getAuthInfoResultG != null ? getAuthInfoResultG.getData() : null;
        if (data == null || (authInfoList = data.getAuthInfoList()) == null || authInfoList.size() <= 0 || (authInfoList2 = data.getAuthInfoList()) == null) {
            return null;
        }
        return (AuthInfoList) authInfoList2.get(0);
    }

    public final boolean C() {
        UserInfo userInfo = h;
        if (kotlin.jvm.internal.k.a(userInfo != null ? userInfo.getBindMobile() : null, "0")) {
            UserInfo userInfo2 = h;
            if (kotlin.jvm.internal.k.a(userInfo2 != null ? userInfo2.getBindMail() : null, "0")) {
                return true;
            }
        }
        return false;
    }

    public final boolean D() {
        GetAuthInfoResultData data;
        GetAuthInfoResultData data2;
        ab.a aVar = ab.a.a;
        GetAuthInfoResult getAuthInfoResultG = aVar.g();
        String bindMobile = null;
        if (kotlin.jvm.internal.k.a((getAuthInfoResultG == null || (data2 = getAuthInfoResultG.getData()) == null) ? null : data2.getBindMail(), "0")) {
            GetAuthInfoResult getAuthInfoResultG2 = aVar.g();
            if (getAuthInfoResultG2 != null && (data = getAuthInfoResultG2.getData()) != null) {
                bindMobile = data.getBindMobile();
            }
            if (kotlin.jvm.internal.k.a(bindMobile, "0") && m2.n.a.c()) {
                return true;
            }
        }
        return false;
    }

    public final boolean E() {
        return m;
    }

    public final boolean F() {
        UserInfo userInfo = h;
        if (userInfo != null) {
            if (kotlin.jvm.internal.k.a(userInfo != null ? userInfo.getUserIdentity() : null, "2")) {
                return true;
            }
        }
        return false;
    }

    public final boolean G() {
        return t;
    }

    public final boolean H() {
        return f544k;
    }

    public final boolean I() {
        return n;
    }

    public final boolean J() {
        UserInfo userInfo = h;
        if (userInfo != null) {
            if (!kotlin.jvm.internal.k.a(userInfo != null ? userInfo.getUserIdentity() : null, "4")) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0023 */
    /* JADX WARN: Code duplicated, block: B:12:0x002d */
    /* JADX WARN: Code duplicated, block: B:14:0x0031 */
    /* JADX WARN: Code duplicated, block: B:15:0x0036 */
    /* JADX WARN: Code duplicated, block: B:18:0x0040 */
    /* JADX WARN: Code duplicated, block: B:20:0x0044 */
    /* JADX WARN: Code duplicated, block: B:21:0x0049 */
    /* JADX WARN: Code duplicated, block: B:24:0x0050 */
    /* JADX WARN: Code duplicated, block: B:26:0x0054 */
    /* JADX WARN: Code duplicated, block: B:27:0x0059 */
    /* JADX WARN: Code duplicated, block: B:30:0x0060 */
    /* JADX WARN: Code duplicated, block: B:32:0x0064 */
    public final boolean K() {
        UserInfo userInfo;
        String accountType;
        UserInfo userInfo2;
        String accountType2;
        UserInfo userInfo3;
        String userIdentity;
        UserInfo userInfo4;
        k2.a aVar = k2.a.a;
        if (aVar.a().v()) {
            UserInfo userInfo5 = h;
            if (kotlin.jvm.internal.k.a("2", userInfo5 != null ? userInfo5.getAccountType() : null)) {
                userInfo3 = h;
                if (userInfo3 != null) {
                    userIdentity = userInfo3.getUserIdentity();
                } else {
                    userIdentity = null;
                }
                if (!kotlin.jvm.internal.k.a(userIdentity, "1")) {
                    userInfo4 = h;
                    if (kotlin.jvm.internal.k.a(userInfo4 != null ? userInfo4.getUserIdentity() : null, "2")) {
                    }
                }
                return true;
            }
            if (aVar.a().X()) {
                userInfo2 = h;
                if (userInfo2 != null) {
                    accountType2 = userInfo2.getAccountType();
                } else {
                    accountType2 = null;
                }
                if (!kotlin.jvm.internal.k.a("3", accountType2)) {
                    userInfo3 = h;
                    if (userInfo3 != null) {
                        userIdentity = userInfo3.getUserIdentity();
                    } else {
                        userIdentity = null;
                    }
                    if (!kotlin.jvm.internal.k.a(userIdentity, "1")) {
                        userInfo4 = h;
                        if (kotlin.jvm.internal.k.a(userInfo4 != null ? userInfo4.getUserIdentity() : null, "2")) {
                        }
                    }
                    return true;
                }
                userInfo = h;
                if (userInfo != null) {
                    accountType = userInfo.getAccountType();
                } else {
                    accountType = null;
                }
                if (kotlin.jvm.internal.k.a(accountType, "1")) {
                    userInfo3 = h;
                    if (userInfo3 != null) {
                        userIdentity = userInfo3.getUserIdentity();
                    } else {
                        userIdentity = null;
                    }
                    if (!kotlin.jvm.internal.k.a(userIdentity, "1")) {
                        userInfo4 = h;
                        if (kotlin.jvm.internal.k.a(userInfo4 != null ? userInfo4.getUserIdentity() : null, "2")) {
                        }
                    }
                    return true;
                }
            } else {
                userInfo = h;
                if (userInfo != null) {
                    accountType = userInfo.getAccountType();
                } else {
                    accountType = null;
                }
                if (kotlin.jvm.internal.k.a(accountType, "1")) {
                    userInfo3 = h;
                    if (userInfo3 != null) {
                        userIdentity = userInfo3.getUserIdentity();
                    } else {
                        userIdentity = null;
                    }
                    if (!kotlin.jvm.internal.k.a(userIdentity, "1")) {
                        userInfo4 = h;
                        if (kotlin.jvm.internal.k.a(userInfo4 != null ? userInfo4.getUserIdentity() : null, "2")) {
                        }
                    }
                    return true;
                }
            }
        } else if (aVar.a().X()) {
            userInfo = h;
            if (userInfo != null) {
                accountType = userInfo.getAccountType();
            } else {
                accountType = null;
            }
            if (kotlin.jvm.internal.k.a(accountType, "1")) {
                userInfo3 = h;
                if (userInfo3 != null) {
                    userIdentity = userInfo3.getUserIdentity();
                } else {
                    userIdentity = null;
                }
                if (!kotlin.jvm.internal.k.a(userIdentity, "1")) {
                    userInfo4 = h;
                    if (kotlin.jvm.internal.k.a(userInfo4 != null ? userInfo4.getUserIdentity() : null, "2")) {
                    }
                }
                return true;
            }
        } else {
            userInfo2 = h;
            if (userInfo2 != null) {
                accountType2 = userInfo2.getAccountType();
            } else {
                accountType2 = null;
            }
            if (!kotlin.jvm.internal.k.a("3", accountType2)) {
                userInfo3 = h;
                if (userInfo3 != null) {
                    userIdentity = userInfo3.getUserIdentity();
                } else {
                    userIdentity = null;
                }
                if (!kotlin.jvm.internal.k.a(userIdentity, "1")) {
                    userInfo4 = h;
                    if (kotlin.jvm.internal.k.a(userInfo4 != null ? userInfo4.getUserIdentity() : null, "2")) {
                    }
                }
                return true;
            }
            userInfo = h;
            if (userInfo != null) {
                accountType = userInfo.getAccountType();
            } else {
                accountType = null;
            }
            if (kotlin.jvm.internal.k.a(accountType, "1")) {
                userInfo3 = h;
                if (userInfo3 != null) {
                    userIdentity = userInfo3.getUserIdentity();
                } else {
                    userIdentity = null;
                }
                if (!kotlin.jvm.internal.k.a(userIdentity, "1")) {
                    userInfo4 = h;
                    if (kotlin.jvm.internal.k.a(userInfo4 != null ? userInfo4.getUserIdentity() : null, "2")) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final boolean L() {
        GetAuthInfoResult getAuthInfoResultG = ab.a.a.g();
        GetAuthInfoResultData data = getAuthInfoResultG != null ? getAuthInfoResultG.getData() : null;
        return kotlin.jvm.internal.k.a(data != null ? data.getChargeFlag() : null, "1") && kotlin.jvm.internal.k.a(data.getShowFlag(), "1");
    }

    public final boolean M() {
        GetAuthInfoResult getAuthInfoResultG = ab.a.a.g();
        GetAuthInfoResultData data = getAuthInfoResultG != null ? getAuthInfoResultG.getData() : null;
        if (k2.a.a.a().u()) {
            if (kotlin.jvm.internal.k.a(data != null ? data.getChargeFlag() : null, "1") && kotlin.jvm.internal.k.a(data.getRenewFlag(), "2")) {
                return true;
            }
        } else {
            if (kotlin.jvm.internal.k.a(data != null ? data.getChargeFlag() : null, "1") && kotlin.jvm.internal.k.a(data.getRenewFlag(), "1")) {
                return true;
            }
        }
        return false;
    }

    public final boolean N() {
        GetAuthInfoResult getAuthInfoResultG = ab.a.a.g();
        GetAuthInfoResultData data = getAuthInfoResultG != null ? getAuthInfoResultG.getData() : null;
        return kotlin.jvm.internal.k.a(data != null ? data.getChargeFlag() : null, "1") && kotlin.jvm.internal.k.a(data.getShowType(), "1");
    }

    public final boolean O() {
        GetAuthInfoResult getAuthInfoResultG = ab.a.a.g();
        GetAuthInfoResultData data = getAuthInfoResultG != null ? getAuthInfoResultG.getData() : null;
        if (k2.a.a.a().u()) {
            if (kotlin.jvm.internal.k.a(data != null ? data.getChargeFlag() : null, "1") && (kotlin.jvm.internal.k.a(data.getRenewFlag(), "2") || kotlin.jvm.internal.k.a(data.getShowType(), "1"))) {
                return true;
            }
        } else {
            if (kotlin.jvm.internal.k.a(data != null ? data.getChargeFlag() : null, "1") && (kotlin.jvm.internal.k.a(data.getRenewFlag(), "1") || kotlin.jvm.internal.k.a(data.getShowType(), "1"))) {
                return true;
            }
        }
        return false;
    }

    public final boolean P() {
        UserInfo userInfo = h;
        if (userInfo != null) {
            if (!kotlin.jvm.internal.k.a(userInfo != null ? userInfo.getUserIdentity() : null, "3")) {
                UserInfo userInfo2 = h;
                if (kotlin.jvm.internal.k.a(userInfo2 != null ? userInfo2.getUserIdentity() : null, "4")) {
                }
            }
            return true;
        }
        return false;
    }

    public final boolean Q() {
        UserInfo userInfo = h;
        if (userInfo != null) {
            if (kotlin.jvm.internal.k.a(userInfo != null ? userInfo.getUserIdentity() : null, "1")) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> void R(String str, T t2) {
        kotlin.jvm.internal.k.f(str, "key");
        SharedPreferences.Editor editorEdit = ua.c.b.a().getSharedPreferences("config", 0).edit();
        if (t2 instanceof Integer) {
            editorEdit.putInt(str, ((Number) t2).intValue());
        } else if (t2 instanceof String) {
            editorEdit.putString(str, (String) t2);
        } else if (t2 instanceof Float) {
            editorEdit.putFloat(str, ((Number) t2).floatValue());
        } else if (t2 instanceof Boolean) {
            editorEdit.putBoolean(str, ((Boolean) t2).booleanValue());
        } else {
            if (!(t2 instanceof Long)) {
                throw new IllegalArgumentException("不支持该类型的数据");
            }
            editorEdit.putLong(str, ((Number) t2).longValue());
        }
        editorEdit.apply();
    }

    public final void S(String str) {
        kotlin.jvm.internal.k.f(str, "accountType");
        R("account_type", kd.c.d(str, k2.a.a.a().o()));
    }

    public final void T(String str) {
        kotlin.jvm.internal.k.f(str, "<set-?>");
        q = str;
    }

    public final void U(String str) {
        kotlin.jvm.internal.k.f(str, "areaCode");
        R("area_code", kd.c.d(str, k2.a.a.a().o()));
    }

    public final void V(String str) {
        kotlin.jvm.internal.k.f(str, "areaFlag");
        R("area_flag", str);
    }

    public final void W(boolean z) {
        m = z;
    }

    public final void X(String str) {
        kotlin.jvm.internal.k.f(str, "<set-?>");
        g = str;
    }

    public final void Y(boolean z) {
        f544k = z;
    }

    public final void Z(boolean z) {
        t = z;
        re.c.d().m(new CouponQualificationEvent(t));
    }

    public final void a() {
        n0("");
        o0("");
        S("");
        p0("");
        U("");
        b();
        if (k2.a.a.a().x()) {
            m2.h hVar = m2.h.a;
            hVar.x(hVar.f(), "");
            hVar.x(hVar.j(), "");
            hVar.x(hVar.p(), "");
            hVar.x(hVar.g(), "");
            hVar.x(hVar.h(), "");
        }
    }

    public final void a0(String str) {
        kotlin.jvm.internal.k.f(str, "accountNumber");
        R("last_login_user_name", kd.c.d(str, k2.a.a.a().o()));
    }

    public final void b() {
        String str = b + "isHasCouponQualification";
        String str2 = b + "couponQualificationTime";
        String str3 = b + "couponQualificationInvalidTime";
        l2.a aVar = l2.a.a;
        ua.c.a aVar2 = ua.c.b;
        aVar.c(aVar2.a(), str, Boolean.FALSE);
        aVar.c(aVar2.a(), str2, "0");
        aVar.c(aVar2.a(), str3, "0");
    }

    public final void b0(String str) {
        kotlin.jvm.internal.k.f(str, "<set-?>");
        f545l = str;
    }

    public final String c(String str) {
        kotlin.jvm.internal.k.f(str, "string");
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String strB = kd.c.b(str, k2.a.a.a().o());
        if (TextUtils.isEmpty(strB)) {
            return "";
        }
        kotlin.jvm.internal.k.e(strB, "decrypt");
        return strB;
    }

    public final void c0(String str) {
        kotlin.jvm.internal.k.f(str, "<set-?>");
        c = str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0069, code lost:
    
        if (me.l.t(r0, "@", false, 2, null) != false) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String d() {
        /*
            r8 = this;
            java.lang.String r0 = "account_type"
            java.lang.String r1 = ""
            java.lang.Object r0 = r8.k(r0, r1)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = r8.c(r0)
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L1d
            int r4 = r0.length()
            if (r4 != 0) goto L1b
            goto L1d
        L1b:
            r4 = 0
            goto L1e
        L1d:
            r4 = 1
        L1e:
            if (r4 == 0) goto L6c
            java.lang.String r0 = r8.y()
            int r4 = r0.length()
            if (r4 != 0) goto L2b
            goto L2c
        L2b:
            r2 = 0
        L2c:
            if (r2 == 0) goto L2f
            return r1
        L2f:
            k2.a r1 = k2.a.a
            k2.b r1 = r1.a()
            boolean r1 = r1.O()
            java.lang.String r2 = "2"
            java.lang.String r4 = "1"
            r5 = 0
            r6 = 2
            java.lang.String r7 = "@"
            if (r1 == 0) goto L65
            java.lang.String r1 = "[0-9]*"
            java.util.regex.Pattern r1 = java.util.regex.Pattern.compile(r1)
            java.util.regex.Matcher r1 = r1.matcher(r0)
            boolean r1 = r1.matches()
            if (r1 == 0) goto L59
        L57:
            r0 = r4
            goto L78
        L59:
            boolean r0 = me.l.t(r0, r7, r3, r6, r5)
            if (r0 == 0) goto L61
        L5f:
            r0 = r2
            goto L78
        L61:
            java.lang.String r0 = "6"
            goto L78
        L65:
            boolean r0 = me.l.t(r0, r7, r3, r6, r5)
            if (r0 == 0) goto L57
            goto L5f
        L6c:
            java.lang.String r1 = "4"
            boolean r1 = kotlin.jvm.internal.k.a(r0, r1)
            if (r1 == 0) goto L78
            java.lang.String r0 = "5"
        L78:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: eb.e0.d():java.lang.String");
    }

    public final void d0(long j2) {
        r = j2;
    }

    public final List<AuthInfoList> e() {
        GetAuthInfoResult getAuthInfoResultG = ab.a.a.g();
        GetAuthInfoResultData data = getAuthInfoResultG != null ? getAuthInfoResultG.getData() : null;
        if (data != null) {
            return data.getAuthInfoList();
        }
        return null;
    }

    public final void e0(String str) {
        kotlin.jvm.internal.k.f(str, "<set-?>");
        o = str;
    }

    public final String f() {
        return q;
    }

    public final void f0(boolean z) {
        n = z;
    }

    public final String g() {
        return c((String) k("area_code", ""));
    }

    public final void g0(String str) {
        kotlin.jvm.internal.k.f(str, "portalCode");
        R("portal_code", kd.c.d(str, k2.a.a.a().o()));
    }

    public final String h() {
        String str = (String) k("area_flag", "");
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        List listT = me.l.T(str, new String[]{","}, false, 0, 6, null);
        if (!m2.i.e() || listT.size() <= 1) {
            return (!m2.i.d() || listT.size() <= 2) ? (String) listT.get(0) : (String) listT.get(2);
        }
        return (String) listT.get(1);
    }

    public final void h0(int i2) {
        s = i2;
    }

    public final String i() {
        return i;
    }

    public final void i0(String str) {
        kotlin.jvm.internal.k.f(str, "<set-?>");
        f542e = str;
    }

    public final String j() {
        return g;
    }

    public final void j0(String str) {
        kotlin.jvm.internal.k.f(str, "<set-?>");
        f543f = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> T k(String str, T t2) {
        kotlin.jvm.internal.k.f(str, "key");
        SharedPreferences sharedPreferences = ua.c.b.a().getSharedPreferences("config", 0);
        if (t2 instanceof Integer) {
            return (T) Integer.valueOf(sharedPreferences.getInt(str, ((Number) t2).intValue()));
        }
        if (t2 instanceof String) {
            return (T) sharedPreferences.getString(str, (String) t2);
        }
        if (t2 instanceof Float) {
            return (T) Float.valueOf(sharedPreferences.getFloat(str, ((Number) t2).floatValue()));
        }
        if (t2 instanceof Boolean) {
            return (T) Boolean.valueOf(sharedPreferences.getBoolean(str, ((Boolean) t2).booleanValue()));
        }
        if (t2 instanceof Long) {
            return (T) Long.valueOf(sharedPreferences.getLong(str, ((Number) t2).longValue()));
        }
        throw new IllegalArgumentException("不支持该类型的数据");
    }

    public final void k0(String str) {
        kotlin.jvm.internal.k.f(str, "<set-?>");
        p = str;
    }

    public final String l() {
        return c((String) k("last_login_user_name", ""));
    }

    public final void l0(UserInfo userInfo) {
        h = userInfo;
    }

    public final String m() {
        return f541d;
    }

    public final void m0(String str, String str2, String str3) {
        kotlin.jvm.internal.k.f(str, "userId");
        kotlin.jvm.internal.k.f(str2, "userToken");
        kotlin.jvm.internal.k.f(str3, "portalCode");
        b = str;
        c = str2;
        f541d = str3;
        jd.a.a.m(f541d);
        g0(f541d);
    }

    public final String n() {
        return f545l;
    }

    public final void n0(String str) {
        kotlin.jvm.internal.k.f(str, "accountNumber");
        R("user_name", kd.c.d(str, k2.a.a.a().o()));
    }

    public final String o() {
        return b;
    }

    public final void o0(String str) {
        kotlin.jvm.internal.k.f(str, "userPassword");
        if (str.length() > 32) {
            str = str.substring(0, 32);
            kotlin.jvm.internal.k.e(str, "this as java.lang.String…ing(startIndex, endIndex)");
        }
        R("user_password_new", str);
    }

    public final String p() {
        return c;
    }

    public final void p0(String str) {
        kotlin.jvm.internal.k.f(str, "verificationToken");
        R("verification_token", kd.c.d(str, k2.a.a.a().o()));
    }

    public final long q() {
        return r;
    }

    public final String r() {
        return o;
    }

    public final String s() {
        if (!TextUtils.isEmpty(f541d)) {
            return f541d;
        }
        String strC = c((String) k("portal_code", ""));
        f541d = strC;
        jd.a.a.m(f541d);
        return strC;
    }

    public final int t() {
        return s;
    }

    public final String u() {
        return f542e;
    }

    public final String v() {
        return f543f;
    }

    public final String w() {
        return p;
    }

    public final UserInfo x() {
        return h;
    }

    public final String y() {
        return c((String) k("user_name", ""));
    }

    public final String z() {
        String str = (String) k("user_password_new", "");
        return str.length() > 0 ? str : c((String) k("user_password", ""));
    }
}
