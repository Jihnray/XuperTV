package com.google.android.gms.measurement.internal;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
abstract class z9 {
    final String a;
    final int b;
    Boolean c;
    Boolean d;
    Long e;
    Long f;

    z9(String str, int i) {
        this.a = str;
        this.b = i;
    }

    private static Boolean d(String str, int i, boolean z, String str2, List list, String str3, m3 m3Var) {
        if (i == 7) {
            if (list == null || list.isEmpty()) {
                return null;
            }
        } else if (str2 == null) {
            return null;
        }
        if (!z && i != 2) {
            str = str.toUpperCase(Locale.ENGLISH);
        }
        switch (i - 1) {
            case 1:
                if (str3 == null) {
                    return null;
                }
                try {
                    return Boolean.valueOf(Pattern.compile(str3, true != z ? 66 : 0).matcher(str).matches());
                } catch (PatternSyntaxException unused) {
                    if (m3Var != null) {
                        m3Var.w().b("Invalid regular expression in REGEXP audience filter. expression", str3);
                    }
                    return null;
                }
            case 2:
                return Boolean.valueOf(str.startsWith(str2));
            case 3:
                return Boolean.valueOf(str.endsWith(str2));
            case 4:
                return Boolean.valueOf(str.contains(str2));
            case 5:
                return Boolean.valueOf(str.equals(str2));
            case 6:
                if (list == null) {
                    return null;
                }
                return Boolean.valueOf(list.contains(str));
            default:
                return null;
        }
    }

    abstract int a();

    abstract boolean b();

    abstract boolean c();

    static Boolean g(double d, com.google.android.gms.internal.measurement.l3 l3Var) {
        try {
            return e(new BigDecimal(d), l3Var, Math.ulp(d));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    static Boolean h(long j, com.google.android.gms.internal.measurement.l3 l3Var) {
        try {
            return e(new BigDecimal(j), l3Var, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    static Boolean j(Boolean bool, boolean z) {
        if (bool == null) {
            return null;
        }
        return Boolean.valueOf(bool.booleanValue() != z);
    }

    static Boolean e(BigDecimal bigDecimal, com.google.android.gms.internal.measurement.l3 l3Var, double d) {
        BigDecimal bigDecimal2;
        BigDecimal bigDecimal3;
        BigDecimal bigDecimal4;
        a4.n.i(l3Var);
        if (l3Var.F()) {
            boolean z = true;
            if (l3Var.K() != 1) {
                if (l3Var.K() == 5) {
                    if (!l3Var.J() || !l3Var.I()) {
                        return null;
                    }
                } else if (!l3Var.G()) {
                    return null;
                }
                int iK = l3Var.K();
                if (l3Var.K() == 5) {
                    if (j9.N(l3Var.C()) && j9.N(l3Var.B())) {
                        try {
                            BigDecimal bigDecimal5 = new BigDecimal(l3Var.C());
                            bigDecimal4 = new BigDecimal(l3Var.B());
                            bigDecimal3 = bigDecimal5;
                            bigDecimal2 = null;
                        } catch (NumberFormatException unused) {
                        }
                    }
                    return null;
                }
                if (!j9.N(l3Var.A())) {
                    return null;
                }
                try {
                    bigDecimal2 = new BigDecimal(l3Var.A());
                    bigDecimal3 = null;
                    bigDecimal4 = null;
                } catch (NumberFormatException unused2) {
                }
                if (iK == 5) {
                    if (bigDecimal3 == null) {
                        return null;
                    }
                } else if (bigDecimal2 == null) {
                    return null;
                }
                int i = iK - 1;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4 || bigDecimal3 == null) {
                                return null;
                            }
                            if (bigDecimal.compareTo(bigDecimal3) < 0 || bigDecimal.compareTo(bigDecimal4) > 0) {
                                z = false;
                            }
                            return Boolean.valueOf(z);
                        }
                        if (bigDecimal2 == null) {
                            return null;
                        }
                        if (d != 0.0d) {
                            if (bigDecimal.compareTo(bigDecimal2.subtract(new BigDecimal(d).multiply(new BigDecimal(2)))) <= 0 || bigDecimal.compareTo(bigDecimal2.add(new BigDecimal(d).multiply(new BigDecimal(2)))) >= 0) {
                                z = false;
                            }
                            return Boolean.valueOf(z);
                        }
                        if (bigDecimal.compareTo(bigDecimal2) != 0) {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    }
                    if (bigDecimal2 == null) {
                        return null;
                    }
                    if (bigDecimal.compareTo(bigDecimal2) <= 0) {
                        z = false;
                    }
                    return Boolean.valueOf(z);
                }
                if (bigDecimal2 == null) {
                    return null;
                }
                if (bigDecimal.compareTo(bigDecimal2) >= 0) {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        }
        return null;
    }

    static Boolean f(String str, com.google.android.gms.internal.measurement.s3 s3Var, m3 m3Var) {
        String strB;
        List list;
        String str2;
        a4.n.i(s3Var);
        if (str == null || !s3Var.H() || s3Var.I() == 1) {
            return null;
        }
        if (s3Var.I() == 7) {
            if (s3Var.y() == 0) {
                return null;
            }
        } else if (!s3Var.G()) {
            return null;
        }
        int I = s3Var.I();
        boolean zD = s3Var.D();
        if (!zD && I != 2 && I != 7) {
            strB = s3Var.B().toUpperCase(Locale.ENGLISH);
        } else {
            strB = s3Var.B();
        }
        String str3 = strB;
        if (s3Var.y() == 0) {
            list = null;
        } else {
            List listC = s3Var.C();
            if (!zD) {
                ArrayList arrayList = new ArrayList(listC.size());
                Iterator it = listC.iterator();
                while (it.hasNext()) {
                    arrayList.add(((String) it.next()).toUpperCase(Locale.ENGLISH));
                }
                listC = Collections.unmodifiableList(arrayList);
            }
            list = listC;
        }
        if (I == 2) {
            str2 = str3;
        } else {
            str2 = null;
        }
        return d(str, I, zD, str3, list, str2, m3Var);
    }

    static Boolean i(String str, com.google.android.gms.internal.measurement.l3 l3Var) {
        if (!j9.N(str)) {
            return null;
        }
        try {
            return e(new BigDecimal(str), l3Var, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }
}
