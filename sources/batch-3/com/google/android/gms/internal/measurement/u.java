package com.google.android.gms.internal.measurement;

import com.bytedance.boost_multidex.BuildConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class u implements Iterable, q {
    private final String a;

    @Override // com.google.android.gms.internal.measurement.q
    public final String f() {
        return this.a;
    }

    @Override // com.google.android.gms.internal.measurement.q
    public final Iterator i() {
        return new s(this);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new t(this);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x019b */
    /* JADX WARN: Code duplicated, block: B:104:0x01a6 */
    /* JADX WARN: Code duplicated, block: B:105:0x01bb */
    /* JADX WARN: Code duplicated, block: B:106:0x01d2 */
    /* JADX WARN: Code duplicated, block: B:107:0x01dc */
    /* JADX WARN: Code duplicated, block: B:108:0x01f3 */
    /* JADX WARN: Code duplicated, block: B:109:0x0209 */
    /* JADX WARN: Code duplicated, block: B:110:0x021e */
    /* JADX WARN: Code duplicated, block: B:112:0x022f */
    /* JADX WARN: Code duplicated, block: B:113:0x0249 */
    /* JADX WARN: Code duplicated, block: B:116:0x0253 */
    /* JADX WARN: Code duplicated, block: B:117:0x026b */
    /* JADX WARN: Code duplicated, block: B:119:0x029b */
    /* JADX WARN: Code duplicated, block: B:121:0x02ad */
    /* JADX WARN: Code duplicated, block: B:122:0x02be */
    /* JADX WARN: Code duplicated, block: B:124:0x02ca */
    /* JADX WARN: Code duplicated, block: B:125:0x02cf */
    /* JADX WARN: Code duplicated, block: B:127:0x02e4 */
    /* JADX WARN: Code duplicated, block: B:128:0x02fb */
    /* JADX WARN: Code duplicated, block: B:131:0x0304 */
    /* JADX WARN: Code duplicated, block: B:132:0x030b */
    /* JADX WARN: Code duplicated, block: B:138:0x0332 */
    /* JADX WARN: Code duplicated, block: B:141:0x0339 */
    /* JADX WARN: Code duplicated, block: B:143:0x033d */
    /* JADX WARN: Code duplicated, block: B:145:0x0351 */
    /* JADX WARN: Code duplicated, block: B:147:0x0363 */
    /* JADX WARN: Code duplicated, block: B:148:0x0377 */
    /* JADX WARN: Code duplicated, block: B:151:0x0383 */
    /* JADX WARN: Code duplicated, block: B:152:0x0391 */
    /* JADX WARN: Code duplicated, block: B:155:0x03a2 */
    /* JADX WARN: Code duplicated, block: B:156:0x03b5 */
    /* JADX WARN: Code duplicated, block: B:159:0x03c4 */
    /* JADX WARN: Code duplicated, block: B:160:0x03d2 */
    /* JADX WARN: Code duplicated, block: B:162:0x03ee */
    /* JADX WARN: Code duplicated, block: B:164:0x03ff */
    /* JADX WARN: Code duplicated, block: B:167:0x041d */
    /* JADX WARN: Code duplicated, block: B:168:0x042d */
    /* JADX WARN: Code duplicated, block: B:169:0x043a */
    /* JADX WARN: Code duplicated, block: B:171:0x044c */
    /* JADX WARN: Code duplicated, block: B:173:0x0462 */
    /* JADX WARN: Code duplicated, block: B:176:0x0476 */
    /* JADX WARN: Code duplicated, block: B:178:0x047a */
    /* JADX WARN: Code duplicated, block: B:180:0x04ca */
    /* JADX WARN: Code duplicated, block: B:182:0x04dc */
    /* JADX WARN: Code duplicated, block: B:183:0x04e0 */
    /* JADX WARN: Code duplicated, block: B:186:0x04fd */
    /* JADX WARN: Code duplicated, block: B:187:0x0517 */
    /* JADX WARN: Code duplicated, block: B:188:0x051b */
    /* JADX WARN: Code duplicated, block: B:191:0x052f */
    /* JADX WARN: Code duplicated, block: B:194:0x0545 */
    /* JADX WARN: Code duplicated, block: B:195:0x0548 */
    /* JADX WARN: Code duplicated, block: B:198:0x0561 */
    /* JADX WARN: Code duplicated, block: B:199:0x0564 */
    /* JADX WARN: Code duplicated, block: B:201:0x0578 */
    /* JADX WARN: Code duplicated, block: B:204:0x058d */
    /* JADX WARN: Code duplicated, block: B:207:0x05a4 */
    /* JADX WARN: Code duplicated, block: B:208:0x05a6 */
    /* JADX WARN: Code duplicated, block: B:211:0x05cf */
    /* JADX WARN: Code duplicated, block: B:213:0x05f5 */
    /* JADX WARN: Code duplicated, block: B:214:0x05f9 */
    /* JADX WARN: Code duplicated, block: B:222:0x061a */
    /* JADX WARN: Code duplicated, block: B:224:0x0626 */
    /* JADX WARN: Code duplicated, block: B:227:0x0634 */
    /* JADX WARN: Code duplicated, block: B:230:0x0655 */
    /* JADX WARN: Code duplicated, block: B:232:0x0667 */
    /* JADX WARN: Code duplicated, block: B:233:0x0680 */
    /* JADX WARN: Code duplicated, block: B:245:? */
    /* JADX WARN: Code duplicated, block: B:246:? */
    /* JADX WARN: Code duplicated, block: B:247:? */
    /* JADX WARN: Code duplicated, block: B:248:? */
    /* JADX WARN: Code duplicated, block: B:249:? */
    /* JADX WARN: Code duplicated, block: B:250:? */
    /* JADX WARN: Code duplicated, block: B:251:? */
    /* JADX WARN: Code duplicated, block: B:252:? */
    /* JADX WARN: Code duplicated, block: B:253:? */
    /* JADX WARN: Code duplicated, block: B:254:? */
    /* JADX WARN: Code duplicated, block: B:255:? */
    /* JADX WARN: Code duplicated, block: B:256:? */
    /* JADX WARN: Code duplicated, block: B:257:? */
    /* JADX WARN: Code duplicated, block: B:43:0x00d0 */
    /* JADX WARN: Code duplicated, block: B:44:0x00d2 */
    /* JADX WARN: Code duplicated, block: B:45:0x00d8 */
    /* JADX WARN: Code duplicated, block: B:47:0x00de */
    /* JADX WARN: Code duplicated, block: B:48:0x00e1 */
    /* JADX WARN: Code duplicated, block: B:50:0x00e7 */
    /* JADX WARN: Code duplicated, block: B:51:0x00e9 */
    /* JADX WARN: Code duplicated, block: B:53:0x00ef */
    /* JADX WARN: Code duplicated, block: B:54:0x00f2 */
    /* JADX WARN: Code duplicated, block: B:56:0x00f8 */
    /* JADX WARN: Code duplicated, block: B:57:0x00fb */
    /* JADX WARN: Code duplicated, block: B:59:0x0101 */
    /* JADX WARN: Code duplicated, block: B:60:0x0104 */
    /* JADX WARN: Code duplicated, block: B:62:0x010a */
    /* JADX WARN: Code duplicated, block: B:63:0x010c */
    /* JADX WARN: Code duplicated, block: B:65:0x0115 */
    /* JADX WARN: Code duplicated, block: B:66:0x0118 */
    /* JADX WARN: Code duplicated, block: B:68:0x011e */
    /* JADX WARN: Code duplicated, block: B:69:0x0121 */
    /* JADX WARN: Code duplicated, block: B:71:0x0127 */
    /* JADX WARN: Code duplicated, block: B:72:0x0129 */
    /* JADX WARN: Code duplicated, block: B:74:0x012f */
    /* JADX WARN: Code duplicated, block: B:75:0x0132 */
    /* JADX WARN: Code duplicated, block: B:77:0x0138 */
    /* JADX WARN: Code duplicated, block: B:78:0x013a */
    /* JADX WARN: Code duplicated, block: B:80:0x0140 */
    /* JADX WARN: Code duplicated, block: B:82:0x0145 */
    /* JADX WARN: Code duplicated, block: B:84:0x014b */
    /* JADX WARN: Code duplicated, block: B:85:0x0153 */
    /* JADX WARN: Code duplicated, block: B:87:0x015b */
    /* JADX WARN: Code duplicated, block: B:88:0x0161 */
    /* JADX WARN: Code duplicated, block: B:90:0x0169 */
    /* JADX WARN: Code duplicated, block: B:92:0x0170 */
    /* JADX WARN: Code duplicated, block: B:94:0x017a */
    /* JADX WARN: Code duplicated, block: B:95:0x017f */
    /* JADX WARN: Code duplicated, block: B:96:0x0182 */
    /* JADX WARN: Code duplicated, block: B:98:0x018e */
    /* JADX WARN: Code duplicated, block: B:99:0x0190 */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.q
    public final q m(String str, w4 w4Var, List list) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        byte b;
        String strF;
        String str7;
        String str8;
        int iA;
        u uVar;
        StringBuilder sb;
        int i;
        String str9;
        q qVarB;
        int i2;
        double dDoubleValue;
        q iVar;
        double dDoubleValue2;
        double dA;
        String strF2;
        q qVarB2;
        String str10;
        String str11;
        int iIndexOf;
        String str12;
        double dDoubleValue3;
        double dA2;
        double dMin;
        double length;
        double dA3;
        double dMin2;
        String str13;
        ArrayList arrayList;
        String strF3;
        long jD;
        String[] strArrSplit;
        int length2;
        int i3;
        int i4;
        String str14;
        w4 w4Var2;
        int iA2;
        int length3;
        if (!"charAt".equals(str) && !"concat".equals(str) && !"hasOwnProperty".equals(str) && !"indexOf".equals(str) && !"lastIndexOf".equals(str) && !"match".equals(str) && !"replace".equals(str) && !"search".equals(str) && !"slice".equals(str) && !"split".equals(str) && !"substring".equals(str) && !"toLowerCase".equals(str) && !"toLocaleLowerCase".equals(str) && !"toString".equals(str)) {
            str3 = "toUpperCase";
            str2 = "toLocaleUpperCase";
            if (!str3.equals(str) && !str2.equals(str)) {
                if (!"trim".equals(str)) {
                    throw new IllegalArgumentException(String.format("%s is not a String function", str));
                }
            }
            switch (str.hashCode()) {
                case -1789698943:
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                    if (str.equals(str5)) {
                        b = 2;
                    } else {
                        b = -1;
                    }
                    break;
                case -1776922004:
                    str4 = "charAt";
                    str6 = "toString";
                    if (str.equals(str6)) {
                        b = 14;
                        str5 = "hasOwnProperty";
                    } else {
                        str5 = "hasOwnProperty";
                        b = -1;
                    }
                    break;
                case -1464939364:
                    str4 = "charAt";
                    if (str.equals("toLocaleLowerCase")) {
                        b = 12;
                        str5 = "hasOwnProperty";
                        str6 = "toString";
                    }
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                    b = -1;
                    break;
                case -1361633751:
                    str4 = "charAt";
                    if (str.equals(str4)) {
                        str5 = "hasOwnProperty";
                        str6 = "toString";
                        b = 0;
                    } else {
                        str5 = "hasOwnProperty";
                        str6 = "toString";
                        b = -1;
                    }
                    break;
                case -1354795244:
                    if (str.equals("concat")) {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        str6 = "toString";
                        b = 1;
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        str6 = "toString";
                        b = -1;
                    }
                    break;
                case -1137582698:
                    if (str.equals("toLowerCase")) {
                        b = 13;
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        str6 = "toString";
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        str6 = "toString";
                        b = -1;
                    }
                    break;
                case -906336856:
                    if (str.equals("search")) {
                        b = 7;
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        str6 = "toString";
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        str6 = "toString";
                        b = -1;
                    }
                    break;
                case -726908483:
                    if (str.equals(str2)) {
                        b = 11;
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        str6 = "toString";
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        str6 = "toString";
                        b = -1;
                    }
                    break;
                case -467511597:
                    if (str.equals("lastIndexOf")) {
                        b = 4;
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        str6 = "toString";
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        str6 = "toString";
                        b = -1;
                    }
                    break;
                case -399551817:
                    if (str.equals(str3)) {
                        b = 15;
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        str6 = "toString";
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        str6 = "toString";
                        b = -1;
                    }
                    break;
                case 3568674:
                    if (str.equals("trim")) {
                        b = 16;
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        str6 = "toString";
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        str6 = "toString";
                        b = -1;
                    }
                    break;
                case 103668165:
                    if (str.equals("match")) {
                        b = 5;
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        str6 = "toString";
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        str6 = "toString";
                        b = -1;
                    }
                    break;
                case 109526418:
                    if (str.equals("slice")) {
                        b = 8;
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        str6 = "toString";
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        str6 = "toString";
                        b = -1;
                    }
                    break;
                case 109648666:
                    if (str.equals("split")) {
                        b = 9;
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        str6 = "toString";
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        str6 = "toString";
                        b = -1;
                    }
                    break;
                case 530542161:
                    if (str.equals("substring")) {
                        b = 10;
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        str6 = "toString";
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        str6 = "toString";
                        b = -1;
                    }
                    break;
                case 1094496948:
                    if (str.equals("replace")) {
                        b = 6;
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        str6 = "toString";
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        str6 = "toString";
                        b = -1;
                    }
                    break;
                case 1943291465:
                    if (str.equals("indexOf")) {
                        b = 3;
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        str6 = "toString";
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        str6 = "toString";
                        b = -1;
                    }
                    break;
                default:
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                    b = -1;
                    break;
            }
            strF = "undefined";
            str7 = str5;
            str8 = str4;
            switch (b) {
                case 0:
                    x5.j(str8, 1, list);
                    if (list.isEmpty()) {
                        iA = 0;
                    } else {
                        iA = (int) x5.a(w4Var.b((q) list.get(0)).a().doubleValue());
                    }
                    String str15 = this.a;
                    return (iA >= 0 || iA >= str15.length()) ? q.U : new u(String.valueOf(str15.charAt(iA)));
                case 1:
                    uVar = this;
                    if (!list.isEmpty()) {
                        sb = new StringBuilder(uVar.a);
                        for (i = 0; i < list.size(); i++) {
                            sb.append(w4Var.b((q) list.get(i)).f());
                        }
                        return new u(sb.toString());
                    }
                    return uVar;
                case 2:
                    x5.h(str7, 1, list);
                    str9 = this.a;
                    qVarB = w4Var.b((q) list.get(0));
                    if ("length".equals(qVarB.f())) {
                        return q.S;
                    }
                    double dDoubleValue4 = qVarB.a().doubleValue();
                    return (dDoubleValue4 == Math.floor(dDoubleValue4) || (i2 = (int) dDoubleValue4) < 0 || i2 >= str9.length()) ? q.T : q.S;
                case 3:
                    x5.j("indexOf", 2, list);
                    String str16 = this.a;
                    String strF4 = list.size() > 0 ? w4Var.b((q) list.get(0)).f() : "undefined";
                    if (list.size() < 2) {
                        dDoubleValue = 0.0d;
                    } else {
                        dDoubleValue = w4Var.b((q) list.get(1)).a().doubleValue();
                    }
                    iVar = new i(Double.valueOf(str16.indexOf(strF4, (int) x5.a(dDoubleValue))));
                    return iVar;
                case 4:
                    x5.j("lastIndexOf", 2, list);
                    String str17 = this.a;
                    String strF5 = list.size() > 0 ? w4Var.b((q) list.get(0)).f() : "undefined";
                    if (list.size() < 2) {
                        dDoubleValue2 = Double.NaN;
                    } else {
                        dDoubleValue2 = w4Var.b((q) list.get(1)).a().doubleValue();
                    }
                    if (Double.isNaN(dDoubleValue2)) {
                        dA = Double.POSITIVE_INFINITY;
                    } else {
                        dA = x5.a(dDoubleValue2);
                    }
                    iVar = new i(Double.valueOf(str17.lastIndexOf(strF5, (int) dA)));
                    return iVar;
                case 5:
                    x5.j("match", 1, list);
                    String str18 = this.a;
                    if (list.size() <= 0) {
                        strF2 = BuildConfig.FLAVOR;
                    } else {
                        strF2 = w4Var.b((q) list.get(0)).f();
                    }
                    Matcher matcher = Pattern.compile(strF2).matcher(str18);
                    return matcher.find() ? new f(Arrays.asList(new u(matcher.group()))) : q.O;
                case 6:
                    uVar = this;
                    x5.j("replace", 2, list);
                    qVarB2 = q.N;
                    if (!list.isEmpty()) {
                        strF = w4Var.b((q) list.get(0)).f();
                        if (list.size() > 1) {
                            qVarB2 = w4Var.b((q) list.get(1));
                        }
                    }
                    str10 = strF;
                    str11 = uVar.a;
                    iIndexOf = str11.indexOf(str10);
                    if (iIndexOf >= 0) {
                        if (qVarB2 instanceof j) {
                            qVarB2 = ((j) qVarB2).b(w4Var, Arrays.asList(new u(str10), new i(Double.valueOf(iIndexOf)), uVar));
                        }
                        iVar = new u(str11.substring(0, iIndexOf) + qVarB2.f() + str11.substring(iIndexOf + str10.length()));
                        return iVar;
                    }
                    return uVar;
                case 7:
                    x5.j("search", 1, list);
                    Matcher matcher2 = Pattern.compile(list.isEmpty() ? "undefined" : w4Var.b((q) list.get(0)).f()).matcher(this.a);
                    return matcher2.find() ? new i(Double.valueOf(matcher2.start())) : new i(Double.valueOf(-1.0d));
                case 8:
                    x5.j("slice", 2, list);
                    str12 = this.a;
                    if (list.isEmpty()) {
                        dDoubleValue3 = 0.0d;
                    } else {
                        dDoubleValue3 = w4Var.b((q) list.get(0)).a().doubleValue();
                    }
                    dA2 = x5.a(dDoubleValue3);
                    if (dA2 < 0.0d) {
                        double length4 = str12.length();
                        Double.isNaN(length4);
                        dMin = Math.max(length4 + dA2, 0.0d);
                    } else {
                        dMin = Math.min(dA2, str12.length());
                    }
                    int i5 = (int) dMin;
                    if (list.size() > 1) {
                        length = w4Var.b((q) list.get(1)).a().doubleValue();
                    } else {
                        length = str12.length();
                    }
                    dA3 = x5.a(length);
                    if (dA3 < 0.0d) {
                        double length5 = str12.length();
                        Double.isNaN(length5);
                        dMin2 = Math.max(length5 + dA3, 0.0d);
                    } else {
                        dMin2 = Math.min(dA3, str12.length());
                    }
                    iVar = new u(str12.substring(i5, Math.max(0, ((int) dMin2) - i5) + i5));
                    return iVar;
                case 9:
                    x5.j("split", 2, list);
                    str13 = this.a;
                    if (str13.length() == 0) {
                        return new f(Arrays.asList(this));
                    }
                    arrayList = new ArrayList();
                    if (list.isEmpty()) {
                        arrayList.add(this);
                    } else {
                        strF3 = w4Var.b((q) list.get(0)).f();
                        if (list.size() > 1) {
                            jD = x5.d(w4Var.b((q) list.get(1)).a().doubleValue());
                        } else {
                            jD = 2147483647L;
                        }
                        if (jD == 0) {
                            return new f();
                        }
                        strArrSplit = str13.split(Pattern.quote(strF3), ((int) jD) + 1);
                        length2 = strArrSplit.length;
                        if (strF3.isEmpty() || length2 <= 0) {
                            i3 = length2;
                            i4 = 0;
                        } else {
                            boolean zIsEmpty = strArrSplit[0].isEmpty();
                            i3 = length2 - 1;
                            i4 = zIsEmpty;
                            if (!strArrSplit[i3].isEmpty()) {
                                i3 = length2;
                                i4 = zIsEmpty;
                            }
                        }
                        if (length2 > jD) {
                            i3--;
                        }
                        while (i4 < i3) {
                            arrayList.add(new u(strArrSplit[i4]));
                            i4++;
                        }
                    }
                    return new f(arrayList);
                case 10:
                    x5.j("substring", 2, list);
                    str14 = this.a;
                    if (list.isEmpty()) {
                        w4Var2 = w4Var;
                        iA2 = 0;
                    } else {
                        w4Var2 = w4Var;
                        iA2 = (int) x5.a(w4Var2.b((q) list.get(0)).a().doubleValue());
                    }
                    if (list.size() > 1) {
                        length3 = (int) x5.a(w4Var2.b((q) list.get(1)).a().doubleValue());
                    } else {
                        length3 = str14.length();
                    }
                    int iMin = Math.min(Math.max(iA2, 0), str14.length());
                    int iMin2 = Math.min(Math.max(length3, 0), str14.length());
                    iVar = new u(str14.substring(Math.min(iMin, iMin2), Math.max(iMin, iMin2)));
                    return iVar;
                case 11:
                    x5.h(str2, 0, list);
                    return new u(this.a.toUpperCase());
                case 12:
                    x5.h("toLocaleLowerCase", 0, list);
                    return new u(this.a.toLowerCase());
                case 13:
                    x5.h("toLowerCase", 0, list);
                    return new u(this.a.toLowerCase(Locale.ENGLISH));
                case 14:
                    uVar = this;
                    x5.h(str6, 0, list);
                    return uVar;
                case 15:
                    x5.h(str3, 0, list);
                    return new u(this.a.toUpperCase(Locale.ENGLISH));
                case 16:
                    x5.h(str3, 0, list);
                    return new u(this.a.trim());
                default:
                    throw new IllegalArgumentException("Command not supported");
            }
        }
        str2 = "toLocaleUpperCase";
        str3 = "toUpperCase";
        switch (str.hashCode()) {
            case -1789698943:
                str4 = "charAt";
                str5 = "hasOwnProperty";
                str6 = "toString";
                if (str.equals(str5)) {
                    b = 2;
                } else {
                    b = -1;
                }
                break;
            case -1776922004:
                str4 = "charAt";
                str6 = "toString";
                if (str.equals(str6)) {
                    b = 14;
                    str5 = "hasOwnProperty";
                } else {
                    str5 = "hasOwnProperty";
                    b = -1;
                }
                break;
            case -1464939364:
                str4 = "charAt";
                if (str.equals("toLocaleLowerCase")) {
                    b = 12;
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                }
                str5 = "hasOwnProperty";
                str6 = "toString";
                b = -1;
                break;
            case -1361633751:
                str4 = "charAt";
                if (str.equals(str4)) {
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                    b = 0;
                } else {
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                    b = -1;
                }
                break;
            case -1354795244:
                if (str.equals("concat")) {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                    b = 1;
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                    b = -1;
                }
                break;
            case -1137582698:
                if (str.equals("toLowerCase")) {
                    b = 13;
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                    b = -1;
                }
                break;
            case -906336856:
                if (str.equals("search")) {
                    b = 7;
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                    b = -1;
                }
                break;
            case -726908483:
                if (str.equals(str2)) {
                    b = 11;
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                    b = -1;
                }
                break;
            case -467511597:
                if (str.equals("lastIndexOf")) {
                    b = 4;
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                    b = -1;
                }
                break;
            case -399551817:
                if (str.equals(str3)) {
                    b = 15;
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                    b = -1;
                }
                break;
            case 3568674:
                if (str.equals("trim")) {
                    b = 16;
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                    b = -1;
                }
                break;
            case 103668165:
                if (str.equals("match")) {
                    b = 5;
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                    b = -1;
                }
                break;
            case 109526418:
                if (str.equals("slice")) {
                    b = 8;
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                    b = -1;
                }
                break;
            case 109648666:
                if (str.equals("split")) {
                    b = 9;
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                    b = -1;
                }
                break;
            case 530542161:
                if (str.equals("substring")) {
                    b = 10;
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                    b = -1;
                }
                break;
            case 1094496948:
                if (str.equals("replace")) {
                    b = 6;
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                    b = -1;
                }
                break;
            case 1943291465:
                if (str.equals("indexOf")) {
                    b = 3;
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                    b = -1;
                }
                break;
            default:
                str4 = "charAt";
                str5 = "hasOwnProperty";
                str6 = "toString";
                b = -1;
                break;
        }
        strF = "undefined";
        str7 = str5;
        str8 = str4;
        switch (b) {
            case 0:
                x5.j(str8, 1, list);
                if (list.isEmpty()) {
                    iA = (int) x5.a(w4Var.b((q) list.get(0)).a().doubleValue());
                } else {
                    iA = 0;
                }
                String str19 = this.a;
                if (iA >= 0) {
                }
                break;
            case 1:
                uVar = this;
                if (!list.isEmpty()) {
                    sb = new StringBuilder(uVar.a);
                    while (i < list.size()) {
                        sb.append(w4Var.b((q) list.get(i)).f());
                    }
                    return new u(sb.toString());
                }
                return uVar;
            case 2:
                x5.h(str7, 1, list);
                str9 = this.a;
                qVarB = w4Var.b((q) list.get(0));
                if ("length".equals(qVarB.f())) {
                    return q.S;
                }
                double dDoubleValue5 = qVarB.a().doubleValue();
                if (dDoubleValue5 == Math.floor(dDoubleValue5)) {
                }
                break;
            case 3:
                x5.j("indexOf", 2, list);
                String str110 = this.a;
                String strF6 = list.size() > 0 ? w4Var.b((q) list.get(0)).f() : "undefined";
                if (list.size() < 2) {
                    dDoubleValue = 0.0d;
                } else {
                    dDoubleValue = w4Var.b((q) list.get(1)).a().doubleValue();
                }
                iVar = new i(Double.valueOf(str110.indexOf(strF6, (int) x5.a(dDoubleValue))));
                return iVar;
            case 4:
                x5.j("lastIndexOf", 2, list);
                String str111 = this.a;
                String strF7 = list.size() > 0 ? w4Var.b((q) list.get(0)).f() : "undefined";
                if (list.size() < 2) {
                    dDoubleValue2 = Double.NaN;
                } else {
                    dDoubleValue2 = w4Var.b((q) list.get(1)).a().doubleValue();
                }
                if (Double.isNaN(dDoubleValue2)) {
                    dA = Double.POSITIVE_INFINITY;
                } else {
                    dA = x5.a(dDoubleValue2);
                }
                iVar = new i(Double.valueOf(str111.lastIndexOf(strF7, (int) dA)));
                return iVar;
            case 5:
                x5.j("match", 1, list);
                String str112 = this.a;
                if (list.size() <= 0) {
                    strF2 = BuildConfig.FLAVOR;
                } else {
                    strF2 = w4Var.b((q) list.get(0)).f();
                }
                Matcher matcher3 = Pattern.compile(strF2).matcher(str112);
                if (matcher3.find()) {
                }
            case 6:
                uVar = this;
                x5.j("replace", 2, list);
                qVarB2 = q.N;
                if (!list.isEmpty()) {
                    strF = w4Var.b((q) list.get(0)).f();
                    if (list.size() > 1) {
                        qVarB2 = w4Var.b((q) list.get(1));
                    }
                }
                str10 = strF;
                str11 = uVar.a;
                iIndexOf = str11.indexOf(str10);
                if (iIndexOf >= 0) {
                    if (qVarB2 instanceof j) {
                        qVarB2 = ((j) qVarB2).b(w4Var, Arrays.asList(new u(str10), new i(Double.valueOf(iIndexOf)), uVar));
                    }
                    iVar = new u(str11.substring(0, iIndexOf) + qVarB2.f() + str11.substring(iIndexOf + str10.length()));
                    return iVar;
                }
                return uVar;
            case 7:
                x5.j("search", 1, list);
                Matcher matcher4 = Pattern.compile(list.isEmpty() ? "undefined" : w4Var.b((q) list.get(0)).f()).matcher(this.a);
                if (matcher4.find()) {
                }
            case 8:
                x5.j("slice", 2, list);
                str12 = this.a;
                if (list.isEmpty()) {
                    dDoubleValue3 = w4Var.b((q) list.get(0)).a().doubleValue();
                } else {
                    dDoubleValue3 = 0.0d;
                }
                dA2 = x5.a(dDoubleValue3);
                if (dA2 < 0.0d) {
                    double length6 = str12.length();
                    Double.isNaN(length6);
                    dMin = Math.max(length6 + dA2, 0.0d);
                } else {
                    dMin = Math.min(dA2, str12.length());
                }
                int i6 = (int) dMin;
                if (list.size() > 1) {
                    length = w4Var.b((q) list.get(1)).a().doubleValue();
                } else {
                    length = str12.length();
                }
                dA3 = x5.a(length);
                if (dA3 < 0.0d) {
                    double length7 = str12.length();
                    Double.isNaN(length7);
                    dMin2 = Math.max(length7 + dA3, 0.0d);
                } else {
                    dMin2 = Math.min(dA3, str12.length());
                }
                iVar = new u(str12.substring(i6, Math.max(0, ((int) dMin2) - i6) + i6));
                return iVar;
            case 9:
                x5.j("split", 2, list);
                str13 = this.a;
                if (str13.length() == 0) {
                    return new f(Arrays.asList(this));
                }
                arrayList = new ArrayList();
                if (list.isEmpty()) {
                    arrayList.add(this);
                } else {
                    strF3 = w4Var.b((q) list.get(0)).f();
                    if (list.size() > 1) {
                        jD = x5.d(w4Var.b((q) list.get(1)).a().doubleValue());
                    } else {
                        jD = 2147483647L;
                    }
                    if (jD == 0) {
                        return new f();
                    }
                    strArrSplit = str13.split(Pattern.quote(strF3), ((int) jD) + 1);
                    length2 = strArrSplit.length;
                    if (strF3.isEmpty()) {
                        i3 = length2;
                        i4 = 0;
                    } else {
                        i3 = length2;
                        i4 = 0;
                    }
                    if (length2 > jD) {
                        i3--;
                    }
                    while (i4 < i3) {
                        arrayList.add(new u(strArrSplit[i4]));
                        i4++;
                    }
                }
                return new f(arrayList);
            case 10:
                x5.j("substring", 2, list);
                str14 = this.a;
                if (list.isEmpty()) {
                    w4Var2 = w4Var;
                    iA2 = (int) x5.a(w4Var2.b((q) list.get(0)).a().doubleValue());
                } else {
                    w4Var2 = w4Var;
                    iA2 = 0;
                }
                if (list.size() > 1) {
                    length3 = (int) x5.a(w4Var2.b((q) list.get(1)).a().doubleValue());
                } else {
                    length3 = str14.length();
                }
                int iMin3 = Math.min(Math.max(iA2, 0), str14.length());
                int iMin4 = Math.min(Math.max(length3, 0), str14.length());
                iVar = new u(str14.substring(Math.min(iMin3, iMin4), Math.max(iMin3, iMin4)));
                return iVar;
            case 11:
                x5.h(str2, 0, list);
                return new u(this.a.toUpperCase());
            case 12:
                x5.h("toLocaleLowerCase", 0, list);
                return new u(this.a.toLowerCase());
            case 13:
                x5.h("toLowerCase", 0, list);
                return new u(this.a.toLowerCase(Locale.ENGLISH));
            case 14:
                uVar = this;
                x5.h(str6, 0, list);
                return uVar;
            case 15:
                x5.h(str3, 0, list);
                return new u(this.a.toUpperCase(Locale.ENGLISH));
            case 16:
                x5.h(str3, 0, list);
                return new u(this.a.trim());
            default:
                throw new IllegalArgumentException("Command not supported");
        }
    }

    @Override // com.google.android.gms.internal.measurement.q
    public final Double a() {
        if (this.a.isEmpty()) {
            return Double.valueOf(0.0d);
        }
        try {
            return Double.valueOf(this.a);
        } catch (NumberFormatException unused) {
            return Double.valueOf(Double.NaN);
        }
    }

    @Override // com.google.android.gms.internal.measurement.q
    public final q e() {
        return new u(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof u) {
            return this.a.equals(((u) obj).a);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.q
    public final Boolean h() {
        return Boolean.valueOf(!this.a.isEmpty());
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "\"" + this.a + "\"";
    }

    public u(String str) {
        if (str != null) {
            this.a = str;
            return;
        }
        throw new IllegalArgumentException("StringValue cannot be null.");
    }
}
