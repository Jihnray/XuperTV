package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.internal.measurement.ce;
import com.google.android.gms.internal.measurement.kd;
import com.google.android.gms.internal.measurement.uc;
import com.google.android.gms.internal.measurement.zd;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.math.BigInteger;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class g9 implements l5 {
    private static volatile g9 F;
    private final Map A;
    private final Map B;
    private u6 C;
    private String D;
    private final k4 a;
    private final r3 b;
    private l c;
    private t3 d;
    private u8 e;
    private b f;
    private final j9 g;
    private t6 h;
    private d8 i;
    private final x8 j;
    private d4 k;
    private final q4 l;
    private boolean n;
    long o;
    private List p;
    private int q;
    private int r;
    private boolean s;
    private boolean t;
    private boolean u;
    private FileLock v;
    private FileChannel w;
    private List x;
    private List y;
    private long z;
    private boolean m = false;
    private final n9 E = new d9(this);

    private final void L(com.google.android.gms.internal.measurement.y4 y4Var, long j, boolean z) {
        m9 m9Var;
        String str = true != z ? "_lte" : "_se";
        l lVar = this.c;
        R(lVar);
        m9 m9VarX = lVar.X(y4Var.l0(), str);
        if (m9VarX == null || m9VarX.e == null) {
            m9Var = new m9(y4Var.l0(), "auto", str, c().currentTimeMillis(), Long.valueOf(j));
        } else {
            m9Var = new m9(y4Var.l0(), "auto", str, c().currentTimeMillis(), Long.valueOf(((Long) m9VarX.e).longValue() + j));
        }
        com.google.android.gms.internal.measurement.h5 h5VarB = com.google.android.gms.internal.measurement.i5.B();
        h5VarB.y(str);
        h5VarB.z(c().currentTimeMillis());
        h5VarB.v(((Long) m9Var.e).longValue());
        com.google.android.gms.internal.measurement.i5 i5Var = (com.google.android.gms.internal.measurement.i5) h5VarB.n();
        int iW = j9.w(y4Var, str);
        if (iW >= 0) {
            y4Var.i0(iW, i5Var);
        } else {
            y4Var.B0(i5Var);
        }
        if (j > 0) {
            l lVar2 = this.c;
            R(lVar2);
            lVar2.x(m9Var);
            b().v().c("Updated engagement user property. scope, value", true != z ? "lifetime" : "session-scoped", m9Var.e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0383 */
    /* JADX WARN: Code duplicated, block: B:108:0x039b */
    /* JADX WARN: Code duplicated, block: B:110:0x03b5 */
    /* JADX WARN: Code duplicated, block: B:114:0x03cd */
    /* JADX WARN: Code duplicated, block: B:116:0x03dd */
    /* JADX WARN: Code duplicated, block: B:117:0x03df */
    /* JADX WARN: Code duplicated, block: B:119:0x03ef */
    /* JADX WARN: Code duplicated, block: B:123:0x03f6 */
    /* JADX WARN: Code duplicated, block: B:124:0x03f8 */
    /* JADX WARN: Code duplicated, block: B:131:0x042d */
    /* JADX WARN: Code duplicated, block: B:132:0x042e */
    /* JADX WARN: Code duplicated, block: B:134:0x043f */
    /* JADX WARN: Code duplicated, block: B:137:0x0446 */
    /* JADX WARN: Code duplicated, block: B:139:0x0450 */
    /* JADX WARN: Code duplicated, block: B:141:0x0470 */
    /* JADX WARN: Code duplicated, block: B:144:0x047d */
    /* JADX WARN: Code duplicated, block: B:146:0x048e */
    /* JADX WARN: Code duplicated, block: B:154:0x04c2 */
    /* JADX WARN: Code duplicated, block: B:155:0x04ca */
    /* JADX WARN: Code duplicated, block: B:156:0x04cd */
    /* JADX WARN: Code duplicated, block: B:158:0x04dc */
    /* JADX WARN: Code duplicated, block: B:160:0x04ef */
    /* JADX WARN: Code duplicated, block: B:168:0x0520 */
    /* JADX WARN: Code duplicated, block: B:169:0x0527 */
    /* JADX WARN: Code duplicated, block: B:180:0x0578 */
    /* JADX WARN: Code duplicated, block: B:182:0x0583 */
    /* JADX WARN: Code duplicated, block: B:184:0x0589 */
    /* JADX WARN: Code duplicated, block: B:185:0x0592 */
    /* JADX WARN: Code duplicated, block: B:287:0x0903 */
    /* JADX WARN: Code duplicated, block: B:373:0x0b97 */
    /* JADX WARN: Code duplicated, block: B:433:0x03f0 */
    /* JADX WARN: Code duplicated, block: B:435:0x0456 */
    /* JADX WARN: Code duplicated, block: B:447:0x05a2 */
    /* JADX WARN: Code duplicated, block: B:59:0x01d9 */
    private final boolean N(String str, long j) {
        int i;
        int i2;
        com.google.android.gms.internal.measurement.y4 y4Var;
        e9 e9Var;
        long j2;
        int iR;
        com.google.android.gms.internal.measurement.s4 s4VarN;
        Long lValueOf;
        String str2;
        String str3;
        int i3;
        int i4;
        com.google.android.gms.internal.measurement.y4 y4Var2;
        com.google.android.gms.internal.measurement.n4 n4Var;
        com.google.android.gms.internal.measurement.n4 n4Var2;
        com.google.android.gms.internal.measurement.y4 y4Var3;
        int i5;
        com.google.android.gms.internal.measurement.n4 n4Var3;
        int i6;
        com.google.android.gms.internal.measurement.n4 n4Var4;
        ArrayList arrayList;
        int i7;
        int i8;
        int i9;
        String strG;
        int iCharCount;
        int iCodePointAt;
        byte b;
        String str4 = "_npa";
        String str5 = "_ai";
        l lVar = this.c;
        R(lVar);
        lVar.e0();
        try {
            e9 e9Var2 = new e9(this, null);
            l lVar2 = this.c;
            R(lVar2);
            lVar2.G(null, j, this.z, e9Var2);
            List list = e9Var2.c;
            if (list != null && !list.isEmpty()) {
                com.google.android.gms.internal.measurement.y4 y4Var4 = (com.google.android.gms.internal.measurement.y4) e9Var2.a.u();
                y4Var4.G0();
                com.google.android.gms.internal.measurement.n4 n4Var5 = null;
                com.google.android.gms.internal.measurement.n4 n4Var6 = null;
                int i10 = 0;
                int i11 = 0;
                int i12 = -1;
                int i13 = -1;
                int i14 = 0;
                while (true) {
                    i = i14;
                    i2 = i11;
                    com.google.android.gms.internal.measurement.n4 n4Var7 = n4Var5;
                    if (i10 >= e9Var2.c.size()) {
                        break;
                    }
                    com.google.android.gms.internal.measurement.n4 n4Var8 = (com.google.android.gms.internal.measurement.n4) ((com.google.android.gms.internal.measurement.o4) e9Var2.c.get(i10)).u();
                    k4 k4Var = this.a;
                    R(k4Var);
                    String str6 = str4;
                    if (k4Var.F(e9Var2.a.P1(), n4Var8.I())) {
                        b().w().c("Dropping blocked raw event. appId", m3.z(e9Var2.a.P1()), this.l.D().d(n4Var8.I()));
                        k4 k4Var2 = this.a;
                        R(k4Var2);
                        if (!k4Var2.D(e9Var2.a.P1())) {
                            k4 k4Var3 = this.a;
                            R(k4Var3);
                            if (!k4Var3.G(e9Var2.a.P1()) && !"_err".equals(n4Var8.I())) {
                                h0().B(this.E, e9Var2.a.P1(), 11, "_ev", n4Var8.I(), 0);
                            }
                        }
                        str2 = str5;
                        y4Var3 = y4Var4;
                        i6 = i10;
                        i14 = i;
                        i11 = i2;
                        n4Var5 = n4Var7;
                    } else {
                        if (n4Var8.I().equals(r4.q.a(str5))) {
                            n4Var8.B(str5);
                            b().v().a("Renaming ad_impression to _ai");
                            if (Log.isLoggable(b().C(), 5)) {
                                int i15 = 0;
                                while (i15 < n4Var8.q()) {
                                    String str7 = str5;
                                    if ("ad_platform".equals(n4Var8.H(i15).F()) && !n4Var8.H(i15).G().isEmpty() && "admob".equalsIgnoreCase(n4Var8.H(i15).G())) {
                                        b().x().a("AdMob ad impression logged from app. Potentially duplicative.");
                                    }
                                    i15++;
                                    str5 = str7;
                                }
                            }
                        }
                        str2 = str5;
                        k4 k4Var4 = this.a;
                        R(k4Var4);
                        boolean zE = k4Var4.E(e9Var2.a.P1(), n4Var8.I());
                        if (zE) {
                            str3 = "_et";
                            i3 = i10;
                            i4 = i12;
                        } else {
                            R(this.g);
                            String strI = n4Var8.I();
                            a4.n.e(strI);
                            i3 = i10;
                            int iHashCode = strI.hashCode();
                            i4 = i12;
                            str3 = "_et";
                            if (iHashCode != 94660) {
                                if (iHashCode != 95025) {
                                    if (iHashCode == 95027 && strI.equals("_ui")) {
                                        b = 1;
                                    } else {
                                        b = -1;
                                    }
                                } else if (strI.equals("_ug")) {
                                    b = 2;
                                } else {
                                    b = -1;
                                }
                            } else if (strI.equals("_in")) {
                                b = 0;
                            } else {
                                b = -1;
                            }
                            if (b != 0 && b != 1 && b != 2) {
                                y4Var2 = y4Var4;
                                n4Var = n4Var6;
                                zE = false;
                            }
                            if (zE) {
                                arrayList = new ArrayList(n4Var8.J());
                                i8 = -1;
                                i9 = -1;
                                for (i7 = 0; i7 < arrayList.size(); i7++) {
                                    if ("value".equals(((com.google.android.gms.internal.measurement.s4) arrayList.get(i7)).F())) {
                                        i8 = i7;
                                    } else if ("currency".equals(((com.google.android.gms.internal.measurement.s4) arrayList.get(i7)).F())) {
                                        i9 = i7;
                                    }
                                }
                                if (i8 != -1) {
                                    if (!((com.google.android.gms.internal.measurement.s4) arrayList.get(i8)).V() || ((com.google.android.gms.internal.measurement.s4) arrayList.get(i8)).T()) {
                                        if (i9 == -1) {
                                            strG = ((com.google.android.gms.internal.measurement.s4) arrayList.get(i9)).G();
                                            if (strG.length() == 3) {
                                                iCharCount = 0;
                                                while (iCharCount < strG.length()) {
                                                    iCodePointAt = strG.codePointAt(iCharCount);
                                                    if (Character.isLetter(iCodePointAt)) {
                                                        iCharCount += Character.charCount(iCodePointAt);
                                                    }
                                                }
                                            }
                                        }
                                        b().x().a("Value parameter discarded. You must also supply a 3-letter ISO_4217 currency code in the currency parameter.");
                                        n4Var8.A(i8);
                                        H(n4Var8, "_c");
                                        G(n4Var8, 19, "currency");
                                        break;
                                    }
                                    b().x().a("Value must be specified with a numeric type.");
                                    n4Var8.A(i8);
                                    H(n4Var8, "_c");
                                    G(n4Var8, 18, "value");
                                }
                            }
                            if ("_e".equals(n4Var8.I())) {
                                R(this.g);
                                if (j9.n((com.google.android.gms.internal.measurement.o4) n4Var8.n(), "_fr") == null) {
                                    y4Var3 = y4Var2;
                                    i12 = i4;
                                    n4Var6 = n4Var;
                                } else if (n4Var != null || Math.abs(n4Var.t() - n4Var8.t()) > 1000) {
                                    y4Var3 = y4Var2;
                                    n4Var7 = n4Var8;
                                    i12 = i2;
                                    n4Var6 = n4Var;
                                } else {
                                    com.google.android.gms.internal.measurement.n4 n4Var9 = (com.google.android.gms.internal.measurement.n4) n4Var.k();
                                    if (P(n4Var8, n4Var9)) {
                                        y4Var3 = y4Var2;
                                        y4Var3.M(i13, n4Var9);
                                        i12 = i4;
                                        n4Var4 = null;
                                        n4Var6 = null;
                                    } else {
                                        y4Var3 = y4Var2;
                                        n4Var4 = n4Var8;
                                        i12 = i2;
                                        n4Var6 = n4Var;
                                    }
                                    n4Var7 = n4Var4;
                                }
                            } else {
                                y4Var3 = y4Var2;
                                if ("_vs".equals(n4Var8.I())) {
                                    R(this.g);
                                    if (j9.n((com.google.android.gms.internal.measurement.o4) n4Var8.n(), str3) == null) {
                                        i12 = i4;
                                        n4Var6 = n4Var;
                                    } else if (n4Var7 != null || Math.abs(n4Var7.t() - n4Var8.t()) > 1000) {
                                        i12 = i4;
                                        n4Var6 = n4Var8;
                                        i13 = i2;
                                    } else {
                                        com.google.android.gms.internal.measurement.n4 n4Var10 = (com.google.android.gms.internal.measurement.n4) n4Var7.k();
                                        if (P(n4Var10, n4Var8)) {
                                            i5 = i4;
                                            y4Var3.M(i5, n4Var10);
                                            n4Var3 = null;
                                            n4Var7 = null;
                                        } else {
                                            i5 = i4;
                                            n4Var3 = n4Var8;
                                            i13 = i2;
                                        }
                                        n4Var6 = n4Var3;
                                        i12 = i5;
                                    }
                                } else {
                                    i12 = i4;
                                    n4Var6 = n4Var;
                                }
                            }
                            i6 = i3;
                            e9Var2.c.set(i6, (com.google.android.gms.internal.measurement.o4) n4Var8.n());
                            i11 = i2 + 1;
                            y4Var3.z0(n4Var8);
                            i14 = i;
                            n4Var5 = n4Var7;
                        }
                        int i16 = 0;
                        boolean z = false;
                        boolean z2 = false;
                        while (true) {
                            y4Var2 = y4Var4;
                            if (i16 >= n4Var8.q()) {
                                break;
                            }
                            if ("_c".equals(n4Var8.H(i16).F())) {
                                com.google.android.gms.internal.measurement.r4 r4Var = (com.google.android.gms.internal.measurement.r4) n4Var8.H(i16).u();
                                n4Var2 = n4Var6;
                                r4Var.B(1L);
                                n4Var8.D(i16, (com.google.android.gms.internal.measurement.s4) r4Var.n());
                                z = true;
                            } else {
                                n4Var2 = n4Var6;
                                if ("_r".equals(n4Var8.H(i16).F())) {
                                    com.google.android.gms.internal.measurement.r4 r4Var2 = (com.google.android.gms.internal.measurement.r4) n4Var8.H(i16).u();
                                    r4Var2.B(1L);
                                    n4Var8.D(i16, (com.google.android.gms.internal.measurement.s4) r4Var2.n());
                                    z2 = true;
                                }
                            }
                            i16++;
                            y4Var4 = y4Var2;
                            n4Var6 = n4Var2;
                        }
                        n4Var = n4Var6;
                        if (!z && zE) {
                            b().v().b("Marking event as conversion", this.l.D().d(n4Var8.I()));
                            com.google.android.gms.internal.measurement.r4 r4VarC = com.google.android.gms.internal.measurement.s4.C();
                            r4VarC.C("_c");
                            r4VarC.B(1L);
                            n4Var8.v(r4VarC);
                        }
                        if (!z2) {
                            b().v().b("Marking event as real-time", this.l.D().d(n4Var8.I()));
                            com.google.android.gms.internal.measurement.r4 r4VarC2 = com.google.android.gms.internal.measurement.s4.C();
                            r4VarC2.C("_r");
                            r4VarC2.B(1L);
                            n4Var8.v(r4VarC2);
                        }
                        l lVar3 = this.c;
                        R(lVar3);
                        if (lVar3.T(F(), e9Var2.a.P1(), false, false, false, false, true).e > U().o(e9Var2.a.P1(), c3.p)) {
                            H(n4Var8, "_r");
                        } else {
                            i = 1;
                        }
                        if (o9.X(n4Var8.I()) && zE) {
                            l lVar4 = this.c;
                            R(lVar4);
                            if (lVar4.T(F(), e9Var2.a.P1(), false, false, true, false, false).c > U().o(e9Var2.a.P1(), c3.o)) {
                                b().w().b("Too many conversions. Not logging as conversion. appId", m3.z(e9Var2.a.P1()));
                                com.google.android.gms.internal.measurement.r4 r4Var3 = null;
                                boolean z3 = false;
                                int i17 = -1;
                                for (int i18 = 0; i18 < n4Var8.q(); i18++) {
                                    com.google.android.gms.internal.measurement.s4 s4VarH = n4Var8.H(i18);
                                    if ("_c".equals(s4VarH.F())) {
                                        r4Var3 = (com.google.android.gms.internal.measurement.r4) s4VarH.u();
                                        i17 = i18;
                                    } else if ("_err".equals(s4VarH.F())) {
                                        z3 = true;
                                    }
                                }
                                if (z3) {
                                    if (r4Var3 != null) {
                                        n4Var8.A(i17);
                                    } else {
                                        r4Var3 = null;
                                        if (r4Var3 != null) {
                                            com.google.android.gms.internal.measurement.r4 r4Var4 = (com.google.android.gms.internal.measurement.r4) r4Var3.k();
                                            r4Var4.C("_err");
                                            r4Var4.B(10L);
                                            n4Var8.D(i17, (com.google.android.gms.internal.measurement.s4) r4Var4.n());
                                        } else {
                                            b().r().b("Did not find conversion parameter. appId", m3.z(e9Var2.a.P1()));
                                        }
                                    }
                                } else if (r4Var3 != null) {
                                    com.google.android.gms.internal.measurement.r4 r4Var5 = (com.google.android.gms.internal.measurement.r4) r4Var3.k();
                                    r4Var5.C("_err");
                                    r4Var5.B(10L);
                                    n4Var8.D(i17, (com.google.android.gms.internal.measurement.s4) r4Var5.n());
                                } else {
                                    b().r().b("Did not find conversion parameter. appId", m3.z(e9Var2.a.P1()));
                                }
                            }
                        }
                        if (zE) {
                            arrayList = new ArrayList(n4Var8.J());
                            i8 = -1;
                            i9 = -1;
                            while (i7 < arrayList.size()) {
                                if ("value".equals(((com.google.android.gms.internal.measurement.s4) arrayList.get(i7)).F())) {
                                    i8 = i7;
                                } else if ("currency".equals(((com.google.android.gms.internal.measurement.s4) arrayList.get(i7)).F())) {
                                    i9 = i7;
                                }
                            }
                            if (i8 != -1) {
                                if (((com.google.android.gms.internal.measurement.s4) arrayList.get(i8)).V()) {
                                }
                                if (i9 == -1) {
                                    strG = ((com.google.android.gms.internal.measurement.s4) arrayList.get(i9)).G();
                                    if (strG.length() == 3) {
                                        iCharCount = 0;
                                        while (iCharCount < strG.length()) {
                                            iCodePointAt = strG.codePointAt(iCharCount);
                                            if (Character.isLetter(iCodePointAt)) {
                                                iCharCount += Character.charCount(iCodePointAt);
                                            }
                                        }
                                    }
                                }
                                b().x().a("Value parameter discarded. You must also supply a 3-letter ISO_4217 currency code in the currency parameter.");
                                n4Var8.A(i8);
                                H(n4Var8, "_c");
                                G(n4Var8, 19, "currency");
                                break;
                            }
                        }
                        if ("_e".equals(n4Var8.I())) {
                            R(this.g);
                            if (j9.n((com.google.android.gms.internal.measurement.o4) n4Var8.n(), "_fr") == null) {
                                y4Var3 = y4Var2;
                                i12 = i4;
                                n4Var6 = n4Var;
                            } else if (n4Var != null) {
                                y4Var3 = y4Var2;
                                n4Var7 = n4Var8;
                                i12 = i2;
                                n4Var6 = n4Var;
                            } else {
                                y4Var3 = y4Var2;
                                n4Var7 = n4Var8;
                                i12 = i2;
                                n4Var6 = n4Var;
                            }
                        } else {
                            y4Var3 = y4Var2;
                            if ("_vs".equals(n4Var8.I())) {
                                R(this.g);
                                if (j9.n((com.google.android.gms.internal.measurement.o4) n4Var8.n(), str3) == null) {
                                    i12 = i4;
                                    n4Var6 = n4Var;
                                } else if (n4Var7 != null) {
                                    i12 = i4;
                                    n4Var6 = n4Var8;
                                    i13 = i2;
                                } else {
                                    i12 = i4;
                                    n4Var6 = n4Var8;
                                    i13 = i2;
                                }
                            } else {
                                i12 = i4;
                                n4Var6 = n4Var;
                            }
                        }
                        i6 = i3;
                        e9Var2.c.set(i6, (com.google.android.gms.internal.measurement.o4) n4Var8.n());
                        i11 = i2 + 1;
                        y4Var3.z0(n4Var8);
                        i14 = i;
                        n4Var5 = n4Var7;
                    }
                    i10 = i6 + 1;
                    y4Var4 = y4Var3;
                    str4 = str6;
                    str5 = str2;
                }
                String str8 = str4;
                com.google.android.gms.internal.measurement.y4 y4Var5 = y4Var4;
                long jLongValue = 0;
                int i19 = i2;
                int i20 = 0;
                while (i20 < i19) {
                    com.google.android.gms.internal.measurement.o4 o4VarT0 = y4Var5.t0(i20);
                    if ("_e".equals(o4VarT0.G())) {
                        R(this.g);
                        if (j9.n(o4VarT0, "_fr") != null) {
                            y4Var5.q(i20);
                            i19--;
                            i20--;
                        } else {
                            R(this.g);
                            s4VarN = j9.n(o4VarT0, "_et");
                            if (s4VarN == null) {
                                if (s4VarN.V()) {
                                    lValueOf = Long.valueOf(s4VarN.B());
                                } else {
                                    lValueOf = null;
                                }
                                if (lValueOf == null && lValueOf.longValue() > 0) {
                                    jLongValue += lValueOf.longValue();
                                }
                            }
                        }
                    } else {
                        R(this.g);
                        s4VarN = j9.n(o4VarT0, "_et");
                        if (s4VarN == null) {
                            if (s4VarN.V()) {
                                lValueOf = Long.valueOf(s4VarN.B());
                            } else {
                                lValueOf = null;
                            }
                            if (lValueOf == null) {
                            }
                        }
                    }
                    i20++;
                }
                L(y4Var5, jLongValue, false);
                Iterator it = y4Var5.o0().iterator();
                while (it.hasNext()) {
                    if ("_s".equals(((com.google.android.gms.internal.measurement.o4) it.next()).G())) {
                        l lVar5 = this.c;
                        R(lVar5);
                        lVar5.m(y4Var5.l0(), "_se");
                        break;
                    }
                }
                if (j9.w(y4Var5, "_sid") >= 0) {
                    L(y4Var5, jLongValue, true);
                } else {
                    int iW = j9.w(y4Var5, "_se");
                    if (iW >= 0) {
                        y4Var5.s(iW);
                        b().r().b("Session engagement user property is in the bundle without session ID. appId", m3.z(e9Var2.a.P1()));
                    }
                }
                j9 j9Var = this.g;
                R(j9Var);
                ((j5) j9Var).a.b().v().a("Checking account type status for ad personalization signals");
                k4 k4Var5 = ((v8) j9Var).b.a;
                R(k4Var5);
                if (k4Var5.B(y4Var5.l0())) {
                    l lVar6 = ((v8) j9Var).b.c;
                    R(lVar6);
                    m5 m5VarR = lVar6.R(y4Var5.l0());
                    if (m5VarR != null && m5VarR.I() && ((j5) j9Var).a.A().s()) {
                        ((j5) j9Var).a.b().q().a("Turning off ad personalization due to account type");
                        com.google.android.gms.internal.measurement.h5 h5VarB = com.google.android.gms.internal.measurement.i5.B();
                        h5VarB.y(str8);
                        h5VarB.z(((j5) j9Var).a.A().o());
                        h5VarB.v(1L);
                        com.google.android.gms.internal.measurement.i5 i5Var = (com.google.android.gms.internal.measurement.i5) h5VarB.n();
                        int i21 = 0;
                        while (true) {
                            if (i21 >= y4Var5.q0()) {
                                y4Var5.B0(i5Var);
                                break;
                            }
                            if (str8.equals(y4Var5.k0(i21).D())) {
                                y4Var5.i0(i21, i5Var);
                                break;
                            }
                            i21++;
                        }
                    }
                }
                y4Var5.e0(Long.MAX_VALUE);
                y4Var5.K(Long.MIN_VALUE);
                for (int i22 = 0; i22 < y4Var5.V(); i22++) {
                    com.google.android.gms.internal.measurement.o4 o4VarT1 = y4Var5.t0(i22);
                    if (o4VarT1.B() < y4Var5.s0()) {
                        y4Var5.e0(o4VarT1.B());
                    }
                    if (o4VarT1.B() > y4Var5.r0()) {
                        y4Var5.K(o4VarT1.B());
                    }
                }
                y4Var5.O0();
                y4Var5.D0();
                b bVar = this.f;
                R(bVar);
                y4Var5.u0(bVar.m(y4Var5.l0(), y4Var5.o0(), y4Var5.p0(), Long.valueOf(y4Var5.s0()), Long.valueOf(y4Var5.r0())));
                if (U().F(e9Var2.a.P1())) {
                    HashMap map = new HashMap();
                    ArrayList arrayList2 = new ArrayList();
                    SecureRandom secureRandomU = h0().u();
                    int i23 = 0;
                    while (i23 < y4Var5.V()) {
                        com.google.android.gms.internal.measurement.n4 n4Var11 = (com.google.android.gms.internal.measurement.n4) y4Var5.t0(i23).u();
                        if (n4Var11.I().equals("_ep")) {
                            R(this.g);
                            String str9 = (String) j9.o((com.google.android.gms.internal.measurement.o4) n4Var11.n(), "_en");
                            r rVarV = (r) map.get(str9);
                            if (rVarV == null) {
                                l lVar7 = this.c;
                                R(lVar7);
                                rVarV = lVar7.V(e9Var2.a.P1(), (String) a4.n.i(str9));
                                if (rVarV != null) {
                                    map.put(str9, rVarV);
                                }
                            }
                            if (rVarV != null && rVarV.i == null) {
                                Long l = rVarV.j;
                                if (l != null && l.longValue() > 1) {
                                    R(this.g);
                                    j9.P(n4Var11, "_sr", rVarV.j);
                                }
                                Boolean bool = rVarV.k;
                                if (bool != null && bool.booleanValue()) {
                                    R(this.g);
                                    j9.P(n4Var11, "_efs", 1L);
                                }
                                arrayList2.add((com.google.android.gms.internal.measurement.o4) n4Var11.n());
                            }
                            y4Var5.M(i23, n4Var11);
                        } else {
                            k4 k4Var6 = this.a;
                            R(k4Var6);
                            String strP1 = e9Var2.a.P1();
                            String strE = k4Var6.e(strP1, "measurement.account.time_zone_offset_minutes");
                            if (TextUtils.isEmpty(strE)) {
                                j2 = 0;
                            } else {
                                try {
                                    j2 = Long.parseLong(strE);
                                } catch (NumberFormatException e) {
                                    ((j5) k4Var6).a.b().w().c("Unable to parse timezone offset. appId", m3.z(strP1), e);
                                    j2 = 0;
                                }
                            }
                            long jS0 = h0().s0(n4Var11.t(), j2);
                            com.google.android.gms.internal.measurement.o4 o4Var = (com.google.android.gms.internal.measurement.o4) n4Var11.n();
                            Long l2 = 1L;
                            long j3 = j2;
                            if (!TextUtils.isEmpty("_dbg")) {
                                Iterator it2 = o4Var.H().iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        com.google.android.gms.internal.measurement.s4 s4Var = (com.google.android.gms.internal.measurement.s4) it2.next();
                                        Iterator it3 = it2;
                                        if ("_dbg".equals(s4Var.F())) {
                                            if (l2.equals(Long.valueOf(s4Var.B()))) {
                                                iR = 1;
                                                break;
                                            }
                                        } else {
                                            it2 = it3;
                                        }
                                    }
                                    k4 k4Var7 = this.a;
                                    R(k4Var7);
                                    iR = k4Var7.r(e9Var2.a.P1(), n4Var11.I());
                                    break;
                                }
                            }
                            k4 k4Var8 = this.a;
                            R(k4Var8);
                            iR = k4Var8.r(e9Var2.a.P1(), n4Var11.I());
                            break;
                            if (iR <= 0) {
                                b().w().c("Sample rate must be positive. event, rate", n4Var11.I(), Integer.valueOf(iR));
                                arrayList2.add((com.google.android.gms.internal.measurement.o4) n4Var11.n());
                                y4Var5.M(i23, n4Var11);
                            } else {
                                r rVarA = (r) map.get(n4Var11.I());
                                if (rVarA == null) {
                                    l lVar8 = this.c;
                                    R(lVar8);
                                    rVarA = lVar8.V(e9Var2.a.P1(), n4Var11.I());
                                    if (rVarA == null) {
                                        b().w().c("Event being bundled has no eventAggregate. appId, eventName", e9Var2.a.P1(), n4Var11.I());
                                        rVarA = new r(e9Var2.a.P1(), n4Var11.I(), 1L, 1L, 1L, n4Var11.t(), 0L, null, null, null, null);
                                    }
                                }
                                R(this.g);
                                Long l3 = (Long) j9.o((com.google.android.gms.internal.measurement.o4) n4Var11.n(), "_eid");
                                Boolean boolValueOf = Boolean.valueOf(l3 != null);
                                if (iR == 1) {
                                    arrayList2.add((com.google.android.gms.internal.measurement.o4) n4Var11.n());
                                    if (boolValueOf.booleanValue() && (rVarA.i != null || rVarA.j != null || rVarA.k != null)) {
                                        map.put(n4Var11.I(), rVarA.a(null, null, null));
                                    }
                                    y4Var5.M(i23, n4Var11);
                                } else {
                                    if (secureRandomU.nextInt(iR) == 0) {
                                        R(this.g);
                                        Long lValueOf2 = Long.valueOf(iR);
                                        j9.P(n4Var11, "_sr", lValueOf2);
                                        arrayList2.add((com.google.android.gms.internal.measurement.o4) n4Var11.n());
                                        if (boolValueOf.booleanValue()) {
                                            rVarA = rVarA.a(null, lValueOf2, null);
                                        }
                                        map.put(n4Var11.I(), rVarA.b(n4Var11.t(), jS0));
                                        e9Var2 = e9Var2;
                                    } else {
                                        Long l4 = rVarA.h;
                                        if ((l4 != null ? l4.longValue() : h0().s0(n4Var11.s(), j3)) != jS0) {
                                            R(this.g);
                                            j9.P(n4Var11, "_efs", 1L);
                                            R(this.g);
                                            Long lValueOf3 = Long.valueOf(iR);
                                            j9.P(n4Var11, "_sr", lValueOf3);
                                            arrayList2.add((com.google.android.gms.internal.measurement.o4) n4Var11.n());
                                            if (boolValueOf.booleanValue()) {
                                                rVarA = rVarA.a(null, lValueOf3, Boolean.TRUE);
                                            }
                                            map.put(n4Var11.I(), rVarA.b(n4Var11.t(), jS0));
                                        } else if (boolValueOf.booleanValue()) {
                                            map.put(n4Var11.I(), rVarA.a(l3, null, null));
                                        }
                                    }
                                    y4Var5.M(i23, n4Var11);
                                }
                            }
                            i23++;
                            y4Var5 = y4Var5;
                            secureRandomU = secureRandomU;
                            e9Var2 = e9Var2;
                        }
                        e9Var2 = e9Var2;
                        secureRandomU = secureRandomU;
                        i23 = i23;
                        y4Var5 = y4Var5;
                        i23++;
                        y4Var5 = y4Var5;
                        secureRandomU = secureRandomU;
                        e9Var2 = e9Var2;
                    }
                    y4Var = y4Var5;
                    e9 e9Var3 = e9Var2;
                    if (arrayList2.size() < y4Var.V()) {
                        y4Var.G0();
                        y4Var.v0(arrayList2);
                    }
                    for (Map.Entry entry : map.entrySet()) {
                        l lVar9 = this.c;
                        R(lVar9);
                        lVar9.q((r) entry.getValue());
                    }
                    e9Var = e9Var3;
                } else {
                    y4Var = y4Var5;
                    e9Var = e9Var2;
                }
                String strP2 = e9Var.a.P1();
                l lVar10 = this.c;
                R(lVar10);
                m5 m5VarR2 = lVar10.R(strP2);
                if (m5VarR2 == null) {
                    b().r().b("Bundling raw events w/o app info. appId", m3.z(e9Var.a.P1()));
                } else if (y4Var.V() > 0) {
                    long jX = m5VarR2.X();
                    if (jX != 0) {
                        y4Var.X(jX);
                    } else {
                        y4Var.K0();
                    }
                    long jZ = m5VarR2.Z();
                    if (jZ != 0) {
                        jX = jZ;
                    }
                    if (jX != 0) {
                        y4Var.Y(jX);
                    } else {
                        y4Var.L0();
                    }
                    m5VarR2.e();
                    y4Var.B((int) m5VarR2.Y());
                    m5VarR2.C(y4Var.s0());
                    m5VarR2.z(y4Var.r0());
                    String strC0 = m5VarR2.c0();
                    if (strC0 != null) {
                        y4Var.R(strC0);
                    } else {
                        y4Var.H0();
                    }
                    l lVar11 = this.c;
                    R(lVar11);
                    lVar11.p(m5VarR2);
                }
                if (y4Var.V() > 0) {
                    this.l.d();
                    k4 k4Var9 = this.a;
                    R(k4Var9);
                    com.google.android.gms.internal.measurement.a4 a4VarT = k4Var9.t(e9Var.a.P1());
                    if (a4VarT != null && a4VarT.R()) {
                        y4Var.D(a4VarT.A());
                    } else if (e9Var.a.D().isEmpty()) {
                        y4Var.D(-1L);
                    } else {
                        b().w().b("Did not find measurement config or missing version info. appId", m3.z(e9Var.a.P1()));
                    }
                    l lVar12 = this.c;
                    R(lVar12);
                    com.google.android.gms.internal.measurement.z4 z4Var = (com.google.android.gms.internal.measurement.z4) y4Var.n();
                    lVar12.h();
                    lVar12.i();
                    a4.n.i(z4Var);
                    a4.n.e(z4Var.P1());
                    a4.n.l(z4Var.i1());
                    lVar12.h0();
                    long jCurrentTimeMillis = ((j5) lVar12).a.c().currentTimeMillis();
                    long jD1 = z4Var.D1();
                    ((j5) lVar12).a.z();
                    if (jD1 >= jCurrentTimeMillis - h.i()) {
                        long jD2 = z4Var.D1();
                        ((j5) lVar12).a.z();
                        if (jD2 > h.i() + jCurrentTimeMillis) {
                            ((j5) lVar12).a.b().w().d("Storing bundle outside of the max uploading time span. appId, now, timestamp", m3.z(z4Var.P1()), Long.valueOf(jCurrentTimeMillis), Long.valueOf(z4Var.D1()));
                        }
                    } else {
                        ((j5) lVar12).a.b().w().d("Storing bundle outside of the max uploading time span. appId, now, timestamp", m3.z(z4Var.P1()), Long.valueOf(jCurrentTimeMillis), Long.valueOf(z4Var.D1()));
                    }
                    byte[] bArrJ = z4Var.j();
                    try {
                        j9 j9Var2 = ((v8) lVar12).b.g;
                        R(j9Var2);
                        byte[] bArrO = j9Var2.O(bArrJ);
                        ((j5) lVar12).a.b().v().b("Saving bundle, size", Integer.valueOf(bArrO.length));
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("app_id", z4Var.P1());
                        contentValues.put("bundle_end_timestamp", Long.valueOf(z4Var.D1()));
                        contentValues.put("data", bArrO);
                        contentValues.put("has_realtime", Integer.valueOf(i));
                        if (z4Var.o1()) {
                            contentValues.put("retry_count", Integer.valueOf(z4Var.x1()));
                        }
                        try {
                            if (lVar12.P().insert("queue", null, contentValues) == -1) {
                                ((j5) lVar12).a.b().r().b("Failed to insert bundle (got -1). appId", m3.z(z4Var.P1()));
                            }
                        } catch (SQLiteException e2) {
                            ((j5) lVar12).a.b().r().c("Error storing bundle. appId", m3.z(z4Var.P1()), e2);
                        }
                    } catch (IOException e3) {
                        ((j5) lVar12).a.b().r().c("Data loss. Failed to serialize bundle. appId", m3.z(z4Var.P1()), e3);
                    }
                }
                l lVar13 = this.c;
                R(lVar13);
                List list2 = e9Var.b;
                a4.n.i(list2);
                lVar13.h();
                lVar13.i();
                StringBuilder sb = new StringBuilder("rowid in (");
                for (int i24 = 0; i24 < list2.size(); i24++) {
                    if (i24 != 0) {
                        sb.append(",");
                    }
                    sb.append(((Long) list2.get(i24)).longValue());
                }
                sb.append(")");
                int iDelete = lVar13.P().delete("raw_events", sb.toString(), null);
                if (iDelete != list2.size()) {
                    ((j5) lVar13).a.b().r().c("Deleted fewer rows from raw events table than expected", Integer.valueOf(iDelete), Integer.valueOf(list2.size()));
                }
                l lVar14 = this.c;
                R(lVar14);
                try {
                    lVar14.P().execSQL("delete from raw_events_metadata where app_id=? and metadata_fingerprint not in (select distinct metadata_fingerprint from raw_events where app_id=?)", new String[]{strP2, strP2});
                } catch (SQLiteException e4) {
                    ((j5) lVar14).a.b().r().c("Failed to remove unused event metadata. appId", m3.z(strP2), e4);
                }
                l lVar15 = this.c;
                R(lVar15);
                lVar15.o();
                l lVar16 = this.c;
                R(lVar16);
                lVar16.f0();
                return true;
            }
            l lVar17 = this.c;
            R(lVar17);
            lVar17.o();
            l lVar18 = this.c;
            R(lVar18);
            lVar18.f0();
            return false;
        } catch (Throwable th) {
            l lVar19 = this.c;
            R(lVar19);
            lVar19.f0();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:212:0x0745 */
    /* JADX WARN: Code duplicated, block: B:42:0x0166 */
    /* JADX WARN: Code duplicated, block: B:46:0x017a */
    /* JADX WARN: Code duplicated, block: B:48:0x0191 */
    /* JADX WARN: Code duplicated, block: B:60:0x01e2 */
    /* JADX WARN: Code duplicated, block: B:63:0x01f2 */
    /* JADX WARN: Code duplicated, block: B:65:0x0201 */
    /* JADX WARN: Code duplicated, block: B:67:0x0213 */
    /* JADX WARN: Code duplicated, block: B:69:0x0219 */
    /* JADX WARN: Code duplicated, block: B:70:0x021a */
    /* JADX WARN: Code duplicated, block: B:72:0x0242 */
    /* JADX WARN: Code duplicated, block: B:86:0x02c0 */
    final void D(v vVar, t9 t9Var) {
        String strO;
        long jLongValue;
        String upperCase;
        String strConcat;
        m9 m9VarX;
        l lVar;
        int iO;
        SQLiteException e;
        m9 m9Var;
        Object obj;
        SQLiteDatabase sQLiteDatabaseP;
        String[] strArr;
        m9 m9Var2;
        l lVar2;
        Object obj2;
        double dDoubleValue;
        long length;
        String str;
        SQLiteException e2;
        String str2;
        long jDelete;
        r rVarC;
        ArrayList arrayList;
        int i;
        String str3 = "metadata_fingerprint";
        a4.n.i(t9Var);
        a4.n.e(t9Var.a);
        long jNanoTime = System.nanoTime();
        a().h();
        g();
        String str4 = t9Var.a;
        R(this.g);
        if (j9.m(vVar, t9Var)) {
            if (!t9Var.h) {
                S(t9Var);
                return;
            }
            k4 k4Var = this.a;
            R(k4Var);
            String str5 = "_err";
            if (k4Var.F(str4, vVar.a)) {
                b().w().c("Dropping blocked event. appId", m3.z(str4), this.l.D().d(vVar.a));
                k4 k4Var2 = this.a;
                R(k4Var2);
                if (!k4Var2.D(str4)) {
                    k4 k4Var3 = this.a;
                    R(k4Var3);
                    if (!k4Var3.G(str4)) {
                        if ("_err".equals(vVar.a)) {
                            return;
                        }
                        h0().B(this.E, str4, 11, "_ev", vVar.a, 0);
                        return;
                    }
                }
                l lVar3 = this.c;
                R(lVar3);
                m5 m5VarR = lVar3.R(str4);
                if (m5VarR != null) {
                    long jAbs = Math.abs(c().currentTimeMillis() - Math.max(m5VarR.V(), m5VarR.M()));
                    U();
                    if (jAbs > ((Long) c3.A.a(null)).longValue()) {
                        b().q().a("Fetching config for blocked app");
                        i(m5VarR);
                        return;
                    }
                    return;
                }
                return;
            }
            n3 n3VarB = n3.b(vVar);
            h0().A(n3VarB, U().n(str4));
            v vVarA = n3VarB.a();
            if (Log.isLoggable(b().C(), 2)) {
                b().v().b("Logging event", this.l.D().c(vVarA));
            }
            l lVar4 = this.c;
            R(lVar4);
            lVar4.e0();
            try {
                S(t9Var);
                boolean z = "ecommerce_purchase".equals(vVarA.a) || "purchase".equals(vVarA.a) || "refund".equals(vVarA.a);
                if ("_iap".equals(vVarA.a)) {
                    strO = vVarA.b.o("currency");
                    if (z) {
                        dDoubleValue = vVarA.b.k("value").doubleValue() * 1000000.0d;
                        if (dDoubleValue == 0.0d) {
                            double dLongValue = vVarA.b.l("value").longValue();
                            Double.isNaN(dLongValue);
                            dDoubleValue = dLongValue * 1000000.0d;
                        }
                        if (dDoubleValue <= 9.223372036854776E18d || dDoubleValue < -9.223372036854776E18d) {
                            b().w().c("Data lost. Currency value is too big. appId", m3.z(str4), Double.valueOf(dDoubleValue));
                            l lVar5 = this.c;
                            R(lVar5);
                            lVar5.o();
                            l lVar6 = this.c;
                            R(lVar6);
                            lVar6.f0();
                            return;
                        }
                        jLongValue = Math.round(dDoubleValue);
                        if ("refund".equals(vVarA.a)) {
                            jLongValue = -jLongValue;
                        }
                    } else {
                        jLongValue = vVarA.b.l("value").longValue();
                    }
                    if (TextUtils.isEmpty(strO)) {
                        str3 = "metadata_fingerprint";
                        str5 = "_err";
                        obj = null;
                    } else {
                        upperCase = strO.toUpperCase(Locale.US);
                        if (upperCase.matches("[A-Z]{3}")) {
                            strConcat = "_ltv_".concat(upperCase);
                            l lVar7 = this.c;
                            R(lVar7);
                            m9VarX = lVar7.X(str4, strConcat);
                            if (m9VarX != null) {
                                obj2 = m9VarX.e;
                                if (obj2 instanceof Long) {
                                    obj = null;
                                    m9Var = new m9(str4, vVarA.c, strConcat, c().currentTimeMillis(), Long.valueOf(((Long) obj2).longValue() + jLongValue));
                                } else {
                                    lVar = this.c;
                                    R(lVar);
                                    iO = U().o(str4, c3.F) - 1;
                                    a4.n.e(str4);
                                    lVar.h();
                                    lVar.i();
                                    try {
                                        sQLiteDatabaseP = lVar.P();
                                        strArr = new String[3];
                                        try {
                                            strArr[0] = str4;
                                            strArr[1] = str4;
                                            strArr[2] = String.valueOf(iO);
                                            sQLiteDatabaseP.execSQL("delete from user_attributes where app_id=? and name in (select name from user_attributes where app_id=? and name like '_ltv_%' order by set_timestamp desc limit ?,10);", strArr);
                                        } catch (SQLiteException e3) {
                                            e = e3;
                                            ((j5) lVar).a.b().r().c("Error pruning currencies. appId", m3.z(str4), e);
                                        }
                                    } catch (SQLiteException e4) {
                                        e = e4;
                                    }
                                    obj = null;
                                    m9Var = new m9(str4, vVarA.c, strConcat, c().currentTimeMillis(), Long.valueOf(jLongValue));
                                }
                            } else {
                                lVar = this.c;
                                R(lVar);
                                iO = U().o(str4, c3.F) - 1;
                                a4.n.e(str4);
                                lVar.h();
                                lVar.i();
                                try {
                                    sQLiteDatabaseP = lVar.P();
                                    strArr = new String[3];
                                    try {
                                        strArr[0] = str4;
                                        strArr[1] = str4;
                                        strArr[2] = String.valueOf(iO);
                                        sQLiteDatabaseP.execSQL("delete from user_attributes where app_id=? and name in (select name from user_attributes where app_id=? and name like '_ltv_%' order by set_timestamp desc limit ?,10);", strArr);
                                    } catch (SQLiteException e5) {
                                        e = e5;
                                        ((j5) lVar).a.b().r().c("Error pruning currencies. appId", m3.z(str4), e);
                                    }
                                } catch (SQLiteException e6) {
                                    e = e6;
                                }
                                obj = null;
                                m9Var = new m9(str4, vVarA.c, strConcat, c().currentTimeMillis(), Long.valueOf(jLongValue));
                            }
                            m9Var2 = m9Var;
                            lVar2 = this.c;
                            R(lVar2);
                            if (!lVar2.x(m9Var2)) {
                                b().r().d("Too many unique user properties are set. Ignoring user property. appId", m3.z(str4), this.l.D().f(m9Var2.c), m9Var2.e);
                                h0().B(this.E, str4, 9, null, null, 0);
                            }
                        } else {
                            str3 = "metadata_fingerprint";
                            str5 = "_err";
                            obj = null;
                        }
                    }
                } else if (z) {
                    z = true;
                    strO = vVarA.b.o("currency");
                    if (z) {
                        dDoubleValue = vVarA.b.k("value").doubleValue() * 1000000.0d;
                        if (dDoubleValue == 0.0d) {
                            double dLongValue2 = vVarA.b.l("value").longValue();
                            Double.isNaN(dLongValue2);
                            dDoubleValue = dLongValue2 * 1000000.0d;
                        }
                        if (dDoubleValue <= 9.223372036854776E18d) {
                        }
                        b().w().c("Data lost. Currency value is too big. appId", m3.z(str4), Double.valueOf(dDoubleValue));
                        l lVar8 = this.c;
                        R(lVar8);
                        lVar8.o();
                        l lVar9 = this.c;
                        R(lVar9);
                        lVar9.f0();
                        return;
                    }
                    jLongValue = vVarA.b.l("value").longValue();
                    if (TextUtils.isEmpty(strO)) {
                        upperCase = strO.toUpperCase(Locale.US);
                        if (upperCase.matches("[A-Z]{3}")) {
                            strConcat = "_ltv_".concat(upperCase);
                            l lVar10 = this.c;
                            R(lVar10);
                            m9VarX = lVar10.X(str4, strConcat);
                            if (m9VarX != null) {
                                obj2 = m9VarX.e;
                                if (obj2 instanceof Long) {
                                    lVar = this.c;
                                    R(lVar);
                                    iO = U().o(str4, c3.F) - 1;
                                    a4.n.e(str4);
                                    lVar.h();
                                    lVar.i();
                                    try {
                                        sQLiteDatabaseP = lVar.P();
                                        strArr = new String[3];
                                        try {
                                            strArr[0] = str4;
                                            strArr[1] = str4;
                                            strArr[2] = String.valueOf(iO);
                                            sQLiteDatabaseP.execSQL("delete from user_attributes where app_id=? and name in (select name from user_attributes where app_id=? and name like '_ltv_%' order by set_timestamp desc limit ?,10);", strArr);
                                        } catch (SQLiteException e7) {
                                            e = e7;
                                            ((j5) lVar).a.b().r().c("Error pruning currencies. appId", m3.z(str4), e);
                                        }
                                    } catch (SQLiteException e8) {
                                        e = e8;
                                    }
                                    obj = null;
                                    m9Var = new m9(str4, vVarA.c, strConcat, c().currentTimeMillis(), Long.valueOf(jLongValue));
                                } else {
                                    obj = null;
                                    m9Var = new m9(str4, vVarA.c, strConcat, c().currentTimeMillis(), Long.valueOf(((Long) obj2).longValue() + jLongValue));
                                }
                            } else {
                                lVar = this.c;
                                R(lVar);
                                iO = U().o(str4, c3.F) - 1;
                                a4.n.e(str4);
                                lVar.h();
                                lVar.i();
                                try {
                                    sQLiteDatabaseP = lVar.P();
                                    strArr = new String[3];
                                    try {
                                        strArr[0] = str4;
                                        strArr[1] = str4;
                                        strArr[2] = String.valueOf(iO);
                                        sQLiteDatabaseP.execSQL("delete from user_attributes where app_id=? and name in (select name from user_attributes where app_id=? and name like '_ltv_%' order by set_timestamp desc limit ?,10);", strArr);
                                    } catch (SQLiteException e9) {
                                        e = e9;
                                        ((j5) lVar).a.b().r().c("Error pruning currencies. appId", m3.z(str4), e);
                                    }
                                } catch (SQLiteException e10) {
                                    e = e10;
                                }
                                obj = null;
                                m9Var = new m9(str4, vVarA.c, strConcat, c().currentTimeMillis(), Long.valueOf(jLongValue));
                            }
                            m9Var2 = m9Var;
                            lVar2 = this.c;
                            R(lVar2);
                            if (!lVar2.x(m9Var2)) {
                                b().r().d("Too many unique user properties are set. Ignoring user property. appId", m3.z(str4), this.l.D().f(m9Var2.c), m9Var2.e);
                                h0().B(this.E, str4, 9, null, null, 0);
                            }
                        } else {
                            str3 = "metadata_fingerprint";
                            str5 = "_err";
                            obj = null;
                        }
                    } else {
                        str3 = "metadata_fingerprint";
                        str5 = "_err";
                        obj = null;
                    }
                } else {
                    str3 = "metadata_fingerprint";
                    str5 = "_err";
                    obj = null;
                }
                boolean zX = o9.X(vVarA.a);
                boolean zEquals = str5.equals(vVarA.a);
                h0();
                t tVar = vVarA.b;
                if (tVar == null) {
                    length = 0;
                } else {
                    s sVar = new s(tVar);
                    length = 0;
                    while (sVar.hasNext()) {
                        Object objM = tVar.m(sVar.a());
                        if (objM instanceof Parcelable[]) {
                            length += (long) ((Parcelable[]) objM).length;
                        }
                    }
                }
                l lVar11 = this.c;
                R(lVar11);
                j jVarU = lVar11.U(F(), str4, length + 1, true, zX, false, zEquals, false);
                long j = jVarU.b;
                U();
                long jIntValue = j - ((long) ((Integer) c3.l.a(obj)).intValue());
                if (jIntValue > 0) {
                    if (jIntValue % 1000 == 1) {
                        b().r().c("Data loss. Too many events logged. appId, count", m3.z(str4), Long.valueOf(jVarU.b));
                    }
                    l lVar12 = this.c;
                    R(lVar12);
                    lVar12.o();
                    l lVar13 = this.c;
                    R(lVar13);
                    lVar13.f0();
                    return;
                }
                if (zX) {
                    long j2 = jVarU.a;
                    U();
                    long jIntValue2 = j2 - ((long) ((Integer) c3.n.a(obj)).intValue());
                    if (jIntValue2 > 0) {
                        if (jIntValue2 % 1000 == 1) {
                            b().r().c("Data loss. Too many public events logged. appId, count", m3.z(str4), Long.valueOf(jVarU.a));
                        }
                        h0().B(this.E, str4, 16, "_ev", vVarA.a, 0);
                        l lVar14 = this.c;
                        R(lVar14);
                        lVar14.o();
                        l lVar15 = this.c;
                        R(lVar15);
                        lVar15.f0();
                        return;
                    }
                }
                if (zEquals) {
                    str = str4;
                    long jMax = jVarU.d - ((long) Math.max(0, Math.min(1000000, U().o(t9Var.a, c3.m))));
                    if (jMax > 0) {
                        if (jMax == 1) {
                            b().r().c("Too many error events logged. appId, count", m3.z(str), Long.valueOf(jVarU.d));
                        }
                        l lVar16 = this.c;
                        R(lVar16);
                        lVar16.o();
                        l lVar17 = this.c;
                        R(lVar17);
                        lVar17.f0();
                        return;
                    }
                } else {
                    str = str4;
                }
                Bundle bundleI = vVarA.b.i();
                h0().C(bundleI, "_o", vVarA.c);
                String str6 = str;
                if (h0().T(str6)) {
                    h0().C(bundleI, "_dbg", 1L);
                    h0().C(bundleI, "_r", 1L);
                }
                if ("_s".equals(vVarA.a)) {
                    l lVar18 = this.c;
                    R(lVar18);
                    m9 m9VarX2 = lVar18.X(t9Var.a, "_sno");
                    if (m9VarX2 != null && (m9VarX2.e instanceof Long)) {
                        h0().C(bundleI, "_sno", m9VarX2.e);
                    }
                }
                l lVar19 = this.c;
                R(lVar19);
                a4.n.e(str6);
                lVar19.h();
                lVar19.i();
                try {
                    try {
                        str2 = "raw_events";
                        try {
                            jDelete = lVar19.P().delete(str2, "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)", new String[]{str6, String.valueOf(Math.max(0, Math.min(1000000, ((j5) lVar19).a.z().o(str6, c3.q))))});
                        } catch (SQLiteException e11) {
                            e2 = e11;
                            ((j5) lVar19).a.b().r().c("Error deleting over the limit events. appId", m3.z(str6), e2);
                            jDelete = 0;
                        }
                    } catch (SQLiteException e12) {
                        e2 = e12;
                        str2 = "raw_events";
                    }
                } catch (SQLiteException e13) {
                    e2 = e13;
                    str2 = "raw_events";
                }
                if (jDelete > 0) {
                    b().w().c("Data lost. Too many events stored on disk, deleted. appId", m3.z(str6), Long.valueOf(jDelete));
                }
                q4 q4Var = this.l;
                String str7 = vVarA.c;
                String str8 = vVarA.a;
                long j3 = vVarA.d;
                String str9 = str2;
                q qVar = new q(q4Var, str7, str6, str8, j3, 0L, bundleI);
                l lVar20 = this.c;
                R(lVar20);
                r rVarV = lVar20.V(str6, qVar.b);
                if (rVarV == null) {
                    l lVar21 = this.c;
                    R(lVar21);
                    if (lVar21.O(str6) >= U().l(str6) && zX) {
                        b().r().d("Too many event names used, ignoring event. appId, name, supported count", m3.z(str6), this.l.D().d(qVar.b), Integer.valueOf(U().l(str6)));
                        h0().B(this.E, str6, 8, null, null, 0);
                        l lVar22 = this.c;
                        R(lVar22);
                        lVar22.f0();
                        return;
                    }
                    rVarC = new r(str6, qVar.b, 0L, 0L, 0L, qVar.d, 0L, null, null, null, null);
                } else {
                    qVar = qVar.a(this.l, rVarV.f);
                    rVarC = rVarV.c(qVar.d);
                }
                l lVar23 = this.c;
                R(lVar23);
                lVar23.q(rVarC);
                a().h();
                g();
                a4.n.i(qVar);
                a4.n.i(t9Var);
                a4.n.e(qVar.a);
                a4.n.a(qVar.a.equals(t9Var.a));
                com.google.android.gms.internal.measurement.y4 y4VarL1 = com.google.android.gms.internal.measurement.z4.L1();
                y4VarL1.Z(1);
                y4VarL1.U("android");
                if (!TextUtils.isEmpty(t9Var.a)) {
                    y4VarL1.u(t9Var.a);
                }
                if (!TextUtils.isEmpty(t9Var.d)) {
                    y4VarL1.y(t9Var.d);
                }
                if (!TextUtils.isEmpty(t9Var.c)) {
                    y4VarL1.z(t9Var.c);
                }
                ce.c();
                if (U().B(null, c3.t0) && !TextUtils.isEmpty(t9Var.x)) {
                    y4VarL1.d0(t9Var.x);
                }
                long j4 = t9Var.j;
                if (j4 != -2147483648L) {
                    y4VarL1.A((int) j4);
                }
                y4VarL1.Q(t9Var.e);
                if (!TextUtils.isEmpty(t9Var.b)) {
                    y4VarL1.O(t9Var.b);
                }
                y4VarL1.F(V((String) a4.n.i(t9Var.a)).c(r4.b.b(t9Var.v)).h());
                if (y4VarL1.m0().isEmpty() && !TextUtils.isEmpty(t9Var.q)) {
                    y4VarL1.t(t9Var.q);
                }
                long j5 = t9Var.f;
                if (j5 != 0) {
                    y4VarL1.G(j5);
                }
                y4VarL1.J(t9Var.s);
                j9 j9Var = this.g;
                R(j9Var);
                Map mapC = c3.c(((v8) j9Var).b.l.f());
                if (mapC == null || mapC.isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList();
                    int iIntValue = ((Integer) c3.Q.a(null)).intValue();
                    for (Map.Entry entry : mapC.entrySet()) {
                        if (((String) entry.getKey()).startsWith("measurement.id.")) {
                            try {
                                int i2 = Integer.parseInt((String) entry.getValue());
                                if (i2 != 0) {
                                    arrayList.add(Integer.valueOf(i2));
                                    if (arrayList.size() >= iIntValue) {
                                        ((j5) j9Var).a.b().w().b("Too many experiment IDs. Number of IDs", Integer.valueOf(arrayList.size()));
                                        break;
                                    }
                                    continue;
                                } else {
                                    continue;
                                }
                            } catch (NumberFormatException e14) {
                                ((j5) j9Var).a.b().w().b("Experiment ID NumberFormatException", e14);
                            }
                        }
                    }
                    if (arrayList.isEmpty()) {
                        arrayList = null;
                    }
                }
                if (arrayList != null) {
                    y4VarL1.w0(arrayList);
                }
                r4.b bVarC = V((String) a4.n.i(t9Var.a)).c(r4.b.b(t9Var.v));
                r4.a aVar = r4.a.b;
                if (bVarC.i(aVar) && t9Var.o) {
                    Pair pairN = this.i.n(t9Var.a, bVarC);
                    if (!TextUtils.isEmpty((CharSequence) pairN.first) && t9Var.o) {
                        y4VarL1.a0((String) pairN.first);
                        Object obj3 = pairN.second;
                        if (obj3 != null) {
                            y4VarL1.S(((Boolean) obj3).booleanValue());
                        }
                    }
                }
                this.l.A().k();
                y4VarL1.H(Build.MODEL);
                this.l.A().k();
                y4VarL1.T(Build.VERSION.RELEASE);
                y4VarL1.f0((int) this.l.A().p());
                y4VarL1.j0(this.l.A().q());
                if (this.l.o()) {
                    y4VarL1.l0();
                    if (!TextUtils.isEmpty(null)) {
                        y4VarL1.I(null);
                    }
                }
                l lVar24 = this.c;
                R(lVar24);
                m5 m5VarR2 = lVar24.R(t9Var.a);
                if (m5VarR2 == null) {
                    m5VarR2 = new m5(this.l, t9Var.a);
                    m5VarR2.h(i0(bVarC));
                    m5VarR2.v(t9Var.k);
                    m5VarR2.w(t9Var.b);
                    if (bVarC.i(aVar)) {
                        m5VarR2.F(this.i.o(t9Var.a, t9Var.o));
                    }
                    m5VarR2.B(0L);
                    m5VarR2.C(0L);
                    m5VarR2.z(0L);
                    m5VarR2.j(t9Var.c);
                    m5VarR2.k(t9Var.j);
                    m5VarR2.i(t9Var.d);
                    m5VarR2.x(t9Var.e);
                    m5VarR2.s(t9Var.f);
                    m5VarR2.D(t9Var.h);
                    m5VarR2.t(t9Var.s);
                    l lVar25 = this.c;
                    R(lVar25);
                    lVar25.p(m5VarR2);
                }
                if (bVarC.i(r4.a.c) && !TextUtils.isEmpty(m5VarR2.e0())) {
                    y4VarL1.v((String) a4.n.i(m5VarR2.e0()));
                }
                if (!TextUtils.isEmpty(m5VarR2.h0())) {
                    y4VarL1.N((String) a4.n.i(m5VarR2.h0()));
                }
                l lVar26 = this.c;
                R(lVar26);
                List listC0 = lVar26.c0(t9Var.a);
                for (int i3 = 0; i3 < listC0.size(); i3++) {
                    com.google.android.gms.internal.measurement.h5 h5VarB = com.google.android.gms.internal.measurement.i5.B();
                    h5VarB.y(((m9) listC0.get(i3)).c);
                    h5VarB.z(((m9) listC0.get(i3)).d);
                    j9 j9Var2 = this.g;
                    R(j9Var2);
                    j9Var2.K(h5VarB, ((m9) listC0.get(i3)).e);
                    y4VarL1.A0(h5VarB);
                }
                try {
                    l lVar27 = this.c;
                    R(lVar27);
                    com.google.android.gms.internal.measurement.z4 z4Var = (com.google.android.gms.internal.measurement.z4) y4VarL1.n();
                    lVar27.h();
                    lVar27.i();
                    a4.n.i(z4Var);
                    a4.n.e(z4Var.P1());
                    byte[] bArrJ = z4Var.j();
                    j9 j9Var3 = ((v8) lVar27).b.g;
                    R(j9Var3);
                    long jX = j9Var3.x(bArrJ);
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("app_id", z4Var.P1());
                    String str10 = str3;
                    contentValues.put(str10, Long.valueOf(jX));
                    contentValues.put("metadata", bArrJ);
                    try {
                        lVar27.P().insertWithOnConflict("raw_events_metadata", null, contentValues, 4);
                        l lVar28 = this.c;
                        R(lVar28);
                        s sVar2 = new s(qVar.f);
                        while (true) {
                            if (!sVar2.hasNext()) {
                                k4 k4Var4 = this.a;
                                R(k4Var4);
                                boolean zE = k4Var4.E(qVar.a, qVar.b);
                                l lVar29 = this.c;
                                R(lVar29);
                                j jVarT = lVar29.T(F(), qVar.a, false, false, false, false, false);
                                if (!zE || jVarT.e >= U().o(qVar.a, c3.p)) {
                                    i = 0;
                                    break;
                                }
                            } else if ("_r".equals(sVar2.a())) {
                            }
                            i = 1;
                            break;
                        }
                        lVar28.h();
                        lVar28.i();
                        a4.n.i(qVar);
                        a4.n.e(qVar.a);
                        j9 j9Var4 = ((v8) lVar28).b.g;
                        R(j9Var4);
                        byte[] bArrJ2 = j9Var4.B(qVar).j();
                        ContentValues contentValues2 = new ContentValues();
                        contentValues2.put("app_id", qVar.a);
                        contentValues2.put("name", qVar.b);
                        contentValues2.put("timestamp", Long.valueOf(qVar.d));
                        contentValues2.put(str10, Long.valueOf(jX));
                        contentValues2.put("data", bArrJ2);
                        contentValues2.put("realtime", Integer.valueOf(i));
                        try {
                            if (lVar28.P().insert(str9, null, contentValues2) == -1) {
                                ((j5) lVar28).a.b().r().b("Failed to insert raw event (got -1). appId", m3.z(qVar.a));
                            } else {
                                this.o = 0L;
                            }
                        } catch (SQLiteException e15) {
                            ((j5) lVar28).a.b().r().c("Error storing raw event. appId", m3.z(qVar.a), e15);
                        }
                    } catch (SQLiteException e16) {
                        ((j5) lVar27).a.b().r().c("Error storing raw event metadata. appId", m3.z(z4Var.P1()), e16);
                        throw e16;
                    }
                } catch (IOException e17) {
                    b().r().c("Data loss. Failed to insert raw event metadata. appId", m3.z(y4VarL1.l0()), e17);
                }
                l lVar30 = this.c;
                R(lVar30);
                lVar30.o();
                l lVar31 = this.c;
                R(lVar31);
                lVar31.f0();
                M();
                b().v().b("Background event processing time, ms", Long.valueOf(((System.nanoTime() - jNanoTime) + 500000) / 1000000));
            } catch (Throwable th) {
                l lVar32 = this.c;
                R(lVar32);
                lVar32.f0();
                throw th;
            }
        }
    }

    final q4 c0() {
        return this.l;
    }

    public final c d() {
        throw null;
    }

    public final d8 e0() {
        return this.i;
    }

    final void m() {
        this.r++;
    }

    final void r() {
        this.q++;
    }

    private final t9 I(String str) {
        l lVar = this.c;
        R(lVar);
        m5 m5VarR = lVar.R(str);
        if (m5VarR == null || TextUtils.isEmpty(m5VarR.g0())) {
            b().q().b("No app data available; dropping", str);
            return null;
        }
        Boolean boolJ = J(m5VarR);
        if (boolJ != null && !boolJ.booleanValue()) {
            b().r().b("App version does not match; dropping. appId", m3.z(str));
            return null;
        }
        String strI0 = m5VarR.i0();
        String strG0 = m5VarR.g0();
        long jL = m5VarR.L();
        String strF0 = m5VarR.f0();
        long jW = m5VarR.W();
        long jT = m5VarR.T();
        boolean zJ = m5VarR.J();
        String strH0 = m5VarR.h0();
        m5VarR.A();
        return new t9(str, strI0, strG0, jL, strF0, jW, jT, null, zJ, false, strH0, 0L, 0L, 0, m5VarR.I(), false, m5VarR.b0(), m5VarR.a0(), m5VarR.U(), m5VarR.c(), null, V(str).h(), "", null);
    }

    private final void M() {
        long jMax;
        long jMax2;
        a().h();
        g();
        if (this.o > 0) {
            long jAbs = 3600000 - Math.abs(c().elapsedRealtime() - this.o);
            if (jAbs > 0) {
                b().v().b("Upload has been suspended. Will update scheduling later in approximately ms", Long.valueOf(jAbs));
                Z().c();
                u8 u8Var = this.e;
                R(u8Var);
                u8Var.m();
                return;
            }
            this.o = 0L;
        }
        if (!this.l.r() || !O()) {
            b().v().a("Nothing to upload or uploading impossible");
            Z().c();
            u8 u8Var2 = this.e;
            R(u8Var2);
            u8Var2.m();
            return;
        }
        long jCurrentTimeMillis = c().currentTimeMillis();
        U();
        long jMax3 = Math.max(0L, ((Long) c3.B.a(null)).longValue());
        l lVar = this.c;
        R(lVar);
        boolean z = true;
        if (!lVar.t()) {
            l lVar2 = this.c;
            R(lVar2);
            if (!lVar2.s()) {
                z = false;
            }
        }
        if (z) {
            String strU = U().u();
            if (TextUtils.isEmpty(strU) || ".none.".equals(strU)) {
                U();
                jMax = Math.max(0L, ((Long) c3.v.a(null)).longValue());
            } else {
                U();
                jMax = Math.max(0L, ((Long) c3.w.a(null)).longValue());
            }
        } else {
            U();
            jMax = Math.max(0L, ((Long) c3.u.a(null)).longValue());
        }
        long jA = this.i.g.a();
        long jA2 = this.i.h.a();
        l lVar3 = this.c;
        R(lVar3);
        boolean z2 = z;
        long jM = lVar3.M();
        l lVar4 = this.c;
        R(lVar4);
        long jMax4 = Math.max(jM, lVar4.N());
        if (jMax4 != 0) {
            long jAbs2 = jCurrentTimeMillis - Math.abs(jMax4 - jCurrentTimeMillis);
            long jAbs3 = Math.abs(jA - jCurrentTimeMillis);
            long jAbs4 = jCurrentTimeMillis - Math.abs(jA2 - jCurrentTimeMillis);
            long jMax5 = Math.max(jCurrentTimeMillis - jAbs3, jAbs4);
            jMax2 = jAbs2 + jMax3;
            if (z2 && jMax5 > 0) {
                jMax2 = Math.min(jAbs2, jMax5) + jMax;
            }
            j9 j9Var = this.g;
            R(j9Var);
            if (!j9Var.M(jMax5, jMax)) {
                jMax2 = jMax5 + jMax;
            }
            if (jAbs4 != 0 && jAbs4 >= jAbs2) {
                int i = 0;
                while (true) {
                    U();
                    if (i >= Math.min(20, Math.max(0, ((Integer) c3.D.a(null)).intValue()))) {
                        jMax2 = 0;
                        break;
                    }
                    U();
                    jMax2 += Math.max(0L, ((Long) c3.C.a(null)).longValue()) * (1 << i);
                    if (jMax2 > jAbs4) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        } else {
            jMax2 = 0;
            break;
        }
        if (jMax2 == 0) {
            b().v().a("Next upload time is 0");
            Z().c();
            u8 u8Var3 = this.e;
            R(u8Var3);
            u8Var3.m();
            return;
        }
        r3 r3Var = this.b;
        R(r3Var);
        if (!r3Var.m()) {
            b().v().a("No network");
            Z().b();
            u8 u8Var4 = this.e;
            R(u8Var4);
            u8Var4.m();
            return;
        }
        long jA3 = this.i.f.a();
        U();
        long jMax6 = Math.max(0L, ((Long) c3.s.a(null)).longValue());
        j9 j9Var2 = this.g;
        R(j9Var2);
        if (!j9Var2.M(jA3, jMax6)) {
            jMax2 = Math.max(jMax2, jA3 + jMax6);
        }
        Z().c();
        long jCurrentTimeMillis2 = jMax2 - c().currentTimeMillis();
        if (jCurrentTimeMillis2 <= 0) {
            U();
            jCurrentTimeMillis2 = Math.max(0L, ((Long) c3.x.a(null)).longValue());
            this.i.g.b(c().currentTimeMillis());
        }
        b().v().b("Upload scheduled in approximately ms", Long.valueOf(jCurrentTimeMillis2));
        u8 u8Var5 = this.e;
        R(u8Var5);
        u8Var5.n(jCurrentTimeMillis2);
    }

    private static final boolean Q(t9 t9Var) {
        return (TextUtils.isEmpty(t9Var.b) && TextUtils.isEmpty(t9Var.q)) ? false : true;
    }

    private static final w8 R(w8 w8Var) {
        if (w8Var == null) {
            throw new IllegalStateException("Upload Component not created");
        }
        if (w8Var.k()) {
            return w8Var;
        }
        throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(w8Var.getClass())));
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00e3 */
    /* JADX WARN: Code duplicated, block: B:40:0x00e5 */
    /* JADX WARN: Code duplicated, block: B:43:0x0103 */
    /* JADX WARN: Code duplicated, block: B:44:0x0118 */
    final void B(k9 k9Var, t9 t9Var) {
        r rVarV;
        long jLongValue;
        a().h();
        g();
        if (Q(t9Var)) {
            if (!t9Var.h) {
                S(t9Var);
                return;
            }
            int iN0 = h0().n0(k9Var.b);
            if (iN0 != 0) {
                o9 o9VarH0 = h0();
                String str = k9Var.b;
                U();
                String strR = o9VarH0.r(str, 24, true);
                String str2 = k9Var.b;
                h0().B(this.E, t9Var.a, iN0, "_ev", strR, str2 != null ? str2.length() : 0);
                return;
            }
            int iJ0 = h0().j0(k9Var.b, k9Var.f());
            if (iJ0 != 0) {
                o9 o9VarH1 = h0();
                String str3 = k9Var.b;
                U();
                String strR2 = o9VarH1.r(str3, 24, true);
                Object objF = k9Var.f();
                h0().B(this.E, t9Var.a, iJ0, "_ev", strR2, (objF == null || !((objF instanceof String) || (objF instanceof CharSequence))) ? 0 : objF.toString().length());
                return;
            }
            Object objP = h0().p(k9Var.b, k9Var.f());
            if (objP == null) {
                return;
            }
            if ("_sid".equals(k9Var.b)) {
                long j = k9Var.c;
                String str4 = k9Var.f;
                String str5 = (String) a4.n.i(t9Var.a);
                l lVar = this.c;
                R(lVar);
                m9 m9VarX = lVar.X(str5, "_sno");
                if (m9VarX != null) {
                    Object obj = m9VarX.e;
                    if (obj instanceof Long) {
                        jLongValue = ((Long) obj).longValue();
                    } else {
                        if (m9VarX != null) {
                            b().w().b("Retrieved last session number from database does not contain a valid (long) value", m9VarX.e);
                        }
                        l lVar2 = this.c;
                        R(lVar2);
                        rVarV = lVar2.V(str5, "_s");
                        if (rVarV != null) {
                            jLongValue = rVarV.c;
                            b().v().b("Backfill the session number. Last used session number", Long.valueOf(jLongValue));
                        } else {
                            jLongValue = 0;
                        }
                    }
                } else {
                    if (m9VarX != null) {
                        b().w().b("Retrieved last session number from database does not contain a valid (long) value", m9VarX.e);
                    }
                    l lVar3 = this.c;
                    R(lVar3);
                    rVarV = lVar3.V(str5, "_s");
                    if (rVarV != null) {
                        jLongValue = rVarV.c;
                        b().v().b("Backfill the session number. Last used session number", Long.valueOf(jLongValue));
                    } else {
                        jLongValue = 0;
                    }
                }
                B(new k9("_sno", j, Long.valueOf(jLongValue + 1), str4), t9Var);
            }
            m9 m9Var = new m9((String) a4.n.i(t9Var.a), (String) a4.n.i(k9Var.f), k9Var.b, k9Var.c, objP);
            b().v().c("Setting user property", this.l.D().f(m9Var.c), objP);
            l lVar4 = this.c;
            R(lVar4);
            lVar4.e0();
            try {
                if ("_id".equals(m9Var.c)) {
                    l lVar5 = this.c;
                    R(lVar5);
                    m9 m9VarX2 = lVar5.X(t9Var.a, "_id");
                    if (m9VarX2 != null && !m9Var.e.equals(m9VarX2.e)) {
                        l lVar6 = this.c;
                        R(lVar6);
                        lVar6.m(t9Var.a, "_lair");
                    }
                }
                S(t9Var);
                l lVar7 = this.c;
                R(lVar7);
                boolean zX = lVar7.x(m9Var);
                l lVar8 = this.c;
                R(lVar8);
                lVar8.o();
                if (!zX) {
                    b().r().c("Too many unique user properties are set. Ignoring user property", this.l.D().f(m9Var.c), m9Var.e);
                    h0().B(this.E, t9Var.a, 9, null, null, 0);
                }
            } finally {
                l lVar9 = this.c;
                R(lVar9);
                lVar9.f0();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0274 */
    /* JADX WARN: Code duplicated, block: B:133:0x02b5 */
    /* JADX WARN: Code duplicated, block: B:135:0x02c1 */
    /* JADX WARN: Code duplicated, block: B:138:0x02cb */
    /* JADX WARN: Code duplicated, block: B:143:0x02e7 */
    /* JADX WARN: Code duplicated, block: B:146:0x02ee */
    /* JADX WARN: Code duplicated, block: B:148:0x0302 */
    /* JADX WARN: Code duplicated, block: B:149:0x0303 */
    /* JADX WARN: Code duplicated, block: B:155:0x0331 */
    /* JADX WARN: Code duplicated, block: B:158:0x033f */
    /* JADX WARN: Code duplicated, block: B:161:0x0365 */
    /* JADX WARN: Code duplicated, block: B:163:0x039f */
    /* JADX WARN: Code duplicated, block: B:165:0x03a4 */
    /* JADX WARN: Code duplicated, block: B:167:0x03ac */
    /* JADX WARN: Code duplicated, block: B:170:0x03b4 */
    /* JADX WARN: Code duplicated, block: B:173:0x03c3 */
    /* JADX WARN: Code duplicated, block: B:177:0x03f2 */
    /* JADX WARN: Code duplicated, block: B:178:0x0403 */
    /* JADX WARN: Code duplicated, block: B:181:0x0426 */
    /* JADX WARN: Code duplicated, block: B:183:0x0437 */
    /* JADX WARN: Code duplicated, block: B:184:0x046d */
    /* JADX WARN: Code duplicated, block: B:185:0x0477 */
    /* JADX WARN: Code duplicated, block: B:188:0x0492 */
    /* JADX WARN: Code duplicated, block: B:189:0x04a1 */
    /* JADX WARN: Code duplicated, block: B:192:0x04b4 */
    /* JADX WARN: Code duplicated, block: B:199:0x051a */
    /* JADX WARN: Code duplicated, block: B:224:0x058f */
    /* JADX WARN: Code duplicated, block: B:226:0x059a */
    /* JADX WARN: Code duplicated, block: B:266:0x02e4 */
    /* JADX WARN: Code duplicated, block: B:267:0x02df */
    /* JADX WARN: Code duplicated, block: B:268:? */
    /* JADX WARN: Code duplicated, block: B:275:0x03d9 */
    /* JADX WARN: Code duplicated, block: B:278:0x027f */
    /* JADX WARN: Code duplicated, block: B:280:0x01e2 */
    /* JADX WARN: Code duplicated, block: B:62:0x0160 */
    /* JADX WARN: Code duplicated, block: B:63:0x0162 */
    /* JADX WARN: Code duplicated, block: B:66:0x0168 */
    /* JADX WARN: Code duplicated, block: B:67:0x016a */
    /* JADX WARN: Code duplicated, block: B:73:0x01a7 */
    /* JADX WARN: Code duplicated, block: B:76:0x01b2 */
    /* JADX WARN: Code duplicated, block: B:94:0x0209 */
    /* JADX WARN: Code duplicated, block: B:99:0x023a */
    /* JADX WARN: Instruction removed from duplicated block: B:183:0x0437, please report this as an issue */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x05a3: MOVE (r9 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]) (LINE:1419), block:B:229:0x05a3 */
    final void C() {
        Throwable th;
        Cursor cursor;
        Cursor cursor2;
        SQLiteException e;
        Cursor cursorRawQuery;
        String string;
        m5 m5VarR;
        Throwable th2;
        SQLiteException e2;
        Cursor cursorRawQuery2;
        int iO;
        int iMax;
        l lVar;
        boolean z;
        boolean z2;
        Throwable th3;
        Cursor cursor3;
        SQLiteException e3;
        long j;
        Cursor cursorQuery;
        List listEmptyList;
        com.google.android.gms.internal.measurement.v4 v4VarY;
        int size;
        ArrayList arrayList;
        boolean z3;
        boolean zI;
        boolean zI2;
        boolean zB;
        int i;
        long j2;
        String strD;
        byte[] bArrJ;
        x8 x8Var;
        String string2;
        String strW;
        com.google.android.gms.internal.measurement.y4 y4Var;
        Iterator it;
        String strI;
        int i2;
        com.google.android.gms.internal.measurement.z4 z4Var;
        com.google.android.gms.internal.measurement.z4 z4Var2;
        ArrayList arrayList2;
        int length;
        long j3;
        IOException e4;
        byte[] blob;
        IOException e5;
        GZIPInputStream gZIPInputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        byte[] bArr;
        int i3;
        byte[] byteArray;
        com.google.android.gms.internal.measurement.y4 y4Var2;
        a().h();
        g();
        int i4 = 1;
        this.u = true;
        int i5 = 0;
        try {
            this.l.d();
            Boolean boolJ = this.l.L().J();
            if (boolJ == null) {
                b().w().a("Upload data called on the client side before use of service was decided");
                this.u = false;
            } else if (boolJ.booleanValue()) {
                b().r().a("Upload called in the client side when service should be used");
                this.u = false;
            } else if (this.o > 0) {
                M();
                this.u = false;
            } else {
                a().h();
                if (this.x != null) {
                    b().v().a("Uploading requested multiple times");
                    this.u = false;
                } else {
                    r3 r3Var = this.b;
                    R(r3Var);
                    if (r3Var.m()) {
                        long jCurrentTimeMillis = c().currentTimeMillis();
                        Cursor cursor4 = null;
                        int iO2 = U().o(null, c3.R);
                        U();
                        long jI = jCurrentTimeMillis - h.I();
                        for (int i6 = 0; i6 < iO2 && N(null, jI); i6++) {
                        }
                        long jA = this.i.g.a();
                        if (jA != 0) {
                            b().q().b("Uploading events. Elapsed time since last upload attempt (ms)", Long.valueOf(Math.abs(jCurrentTimeMillis - jA)));
                        }
                        l lVar2 = this.c;
                        R(lVar2);
                        String strZ = lVar2.Z();
                        long j4 = -1;
                        if (TextUtils.isEmpty(strZ)) {
                            try {
                                this.z = -1L;
                                l lVar3 = this.c;
                                R(lVar3);
                                U();
                                long jI2 = jCurrentTimeMillis - h.I();
                                lVar3.h();
                                lVar3.i();
                                try {
                                    cursorRawQuery = lVar3.P().rawQuery("select app_id from apps where app_id in (select distinct app_id from raw_events) and config_fetched_time < ? order by failed_config_fetch_time limit 1;", new String[]{String.valueOf(jI2)});
                                    try {
                                        if (cursorRawQuery.moveToFirst()) {
                                            string = cursorRawQuery.getString(0);
                                            cursorRawQuery.close();
                                        } else {
                                            ((j5) lVar3).a.b().v().a("No expired configs for apps with pending events");
                                            cursorRawQuery.close();
                                            string = null;
                                        }
                                    } catch (SQLiteException e6) {
                                        e = e6;
                                        ((j5) lVar3).a.b().r().b("Error selecting expired configs", e);
                                        if (cursorRawQuery != null) {
                                        }
                                        string = null;
                                        if (!TextUtils.isEmpty(string)) {
                                            l lVar4 = this.c;
                                            R(lVar4);
                                            m5VarR = lVar4.R(string);
                                            if (m5VarR != null) {
                                                i(m5VarR);
                                            }
                                        }
                                        this.u = false;
                                        K();
                                    }
                                } catch (SQLiteException e7) {
                                    e = e7;
                                    cursorRawQuery = null;
                                } catch (Throwable th4) {
                                    th = th4;
                                    cursor2 = null;
                                    if (cursor2 != null) {
                                        cursor2.close();
                                    }
                                    throw th;
                                }
                                if (!TextUtils.isEmpty(string)) {
                                    l lVar5 = this.c;
                                    R(lVar5);
                                    m5VarR = lVar5.R(string);
                                    if (m5VarR != null) {
                                        i(m5VarR);
                                    }
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                cursor2 = cursor;
                            }
                        } else {
                            if (this.z == -1) {
                                try {
                                    l lVar6 = this.c;
                                    R(lVar6);
                                    try {
                                        cursorRawQuery2 = lVar6.P().rawQuery("select rowid from raw_events order by rowid desc limit 1;", null);
                                        try {
                                            if (cursorRawQuery2.moveToFirst()) {
                                                j4 = cursorRawQuery2.getLong(0);
                                            }
                                        } catch (SQLiteException e8) {
                                            e2 = e8;
                                            ((j5) lVar6).a.b().r().b("Error querying raw events", e2);
                                            if (cursorRawQuery2 != null) {
                                            }
                                            this.z = j4;
                                            iO = U().o(strZ, c3.h);
                                            iMax = Math.max(0, U().o(strZ, c3.i));
                                            lVar = this.c;
                                            R(lVar);
                                            lVar.h();
                                            lVar.i();
                                            if (iO > 0) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            a4.n.a(z);
                                            if (iMax > 0) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            a4.n.a(z2);
                                            a4.n.e(strZ);
                                            try {
                                                try {
                                                    cursorQuery = lVar.P().query("queue", new String[]{"rowid", "data", "retry_count"}, "app_id=?", new String[]{strZ}, null, null, "rowid", String.valueOf(iO));
                                                    try {
                                                        if (cursorQuery.moveToFirst()) {
                                                            arrayList2 = new ArrayList();
                                                            length = 0;
                                                            while (true) {
                                                                try {
                                                                    j3 = cursorQuery.getLong(i5);
                                                                    try {
                                                                        blob = cursorQuery.getBlob(i4);
                                                                        j9 j9Var = ((v8) lVar).b.g;
                                                                        R(j9Var);
                                                                        try {
                                                                            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(blob);
                                                                            gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
                                                                            byteArrayOutputStream = new ByteArrayOutputStream();
                                                                            bArr = new byte[1024];
                                                                            j = jCurrentTimeMillis;
                                                                            while (true) {
                                                                                try {
                                                                                    i3 = gZIPInputStream.read(bArr);
                                                                                    if (i3 <= 0) {
                                                                                        break;
                                                                                    } else {
                                                                                        byteArrayOutputStream.write(bArr, 0, i3);
                                                                                    }
                                                                                } catch (IOException e9) {
                                                                                    e5 = e9;
                                                                                    try {
                                                                                        ((j5) j9Var).a.b().r().b("Failed to ungzip content", e5);
                                                                                        throw e5;
                                                                                    } catch (IOException e10) {
                                                                                        e4 = e10;
                                                                                        ((j5) lVar).a.b().r().c("Failed to unzip queued bundle. appId", m3.z(strZ), e4);
                                                                                        if (cursorQuery.moveToNext()) {
                                                                                            break;
                                                                                            break;
                                                                                        } else {
                                                                                            break;
                                                                                            break;
                                                                                        }
                                                                                        cursorQuery.close();
                                                                                        listEmptyList = arrayList2;
                                                                                        if (!listEmptyList.isEmpty()) {
                                                                                            if (V(strZ).i(r4.a.b)) {
                                                                                                it = listEmptyList.iterator();
                                                                                                while (true) {
                                                                                                    if (!it.hasNext()) {
                                                                                                        strI = null;
                                                                                                        break;
                                                                                                    }
                                                                                                    z4Var2 = (com.google.android.gms.internal.measurement.z4) ((Pair) it.next()).first;
                                                                                                    if (!z4Var2.I().isEmpty()) {
                                                                                                        strI = z4Var2.I();
                                                                                                        break;
                                                                                                    }
                                                                                                }
                                                                                                if (strI != null) {
                                                                                                    for (i2 = 0; i2 < listEmptyList.size(); i2++) {
                                                                                                        z4Var = (com.google.android.gms.internal.measurement.z4) ((Pair) listEmptyList.get(i2)).first;
                                                                                                        if (z4Var.I().isEmpty()) {
                                                                                                            listEmptyList = listEmptyList.subList(0, i2);
                                                                                                            break;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            v4VarY = com.google.android.gms.internal.measurement.x4.y();
                                                                                            size = listEmptyList.size();
                                                                                            arrayList = new ArrayList(listEmptyList.size());
                                                                                            if (U().C(strZ)) {
                                                                                                z3 = false;
                                                                                            } else {
                                                                                                z3 = false;
                                                                                            }
                                                                                            zI = V(strZ).i(r4.a.b);
                                                                                            zI2 = V(strZ).i(r4.a.c);
                                                                                            ce.c();
                                                                                            zB = U().B(null, c3.t0);
                                                                                            i = 0;
                                                                                            while (i < size) {
                                                                                                y4Var = (com.google.android.gms.internal.measurement.y4) ((com.google.android.gms.internal.measurement.z4) ((Pair) listEmptyList.get(i)).first).u();
                                                                                                arrayList.add((Long) ((Pair) listEmptyList.get(i)).second);
                                                                                                U().q();
                                                                                                y4Var.h0(73000L);
                                                                                                long j5 = j;
                                                                                                y4Var.g0(j5);
                                                                                                this.l.d();
                                                                                                y4Var.c0(false);
                                                                                                if (!z3) {
                                                                                                    y4Var.F0();
                                                                                                }
                                                                                                if (!zI) {
                                                                                                    y4Var.M0();
                                                                                                    y4Var.I0();
                                                                                                }
                                                                                                if (!zI2) {
                                                                                                    y4Var.C0();
                                                                                                }
                                                                                                h(strZ, y4Var);
                                                                                                if (!zB) {
                                                                                                    y4Var.N0();
                                                                                                }
                                                                                                if (U().B(strZ, c3.V)) {
                                                                                                    byte[] bArrJ2 = ((com.google.android.gms.internal.measurement.z4) y4Var.n()).j();
                                                                                                    j9 j9Var2 = this.g;
                                                                                                    R(j9Var2);
                                                                                                    y4Var.C(j9Var2.x(bArrJ2));
                                                                                                }
                                                                                                v4VarY.q(y4Var);
                                                                                                i++;
                                                                                                j = j5;
                                                                                            }
                                                                                            j2 = j;
                                                                                            if (Log.isLoggable(b().C(), 2)) {
                                                                                                j9 j9Var3 = this.g;
                                                                                                R(j9Var3);
                                                                                                strD = j9Var3.D((com.google.android.gms.internal.measurement.x4) v4VarY.n());
                                                                                            } else {
                                                                                                strD = null;
                                                                                            }
                                                                                            R(this.g);
                                                                                            bArrJ = ((com.google.android.gms.internal.measurement.x4) v4VarY.n()).j();
                                                                                            x8Var = this.j;
                                                                                            zd.c();
                                                                                            if (((j5) x8Var).a.z().B(strZ, c3.p0)) {
                                                                                                k4 k4Var = ((v8) x8Var).b.a;
                                                                                                R(k4Var);
                                                                                                strW = k4Var.w(strZ);
                                                                                                if (TextUtils.isEmpty(strW)) {
                                                                                                    string2 = (String) c3.r.a(null);
                                                                                                } else {
                                                                                                    Uri uri = Uri.parse((String) c3.r.a(null));
                                                                                                    Uri.Builder builderBuildUpon = uri.buildUpon();
                                                                                                    builderBuildUpon.authority(strW + "." + uri.getAuthority());
                                                                                                    string2 = builderBuildUpon.build().toString();
                                                                                                }
                                                                                            } else {
                                                                                                string2 = (String) c3.r.a(null);
                                                                                            }
                                                                                            try {
                                                                                                URL url = new URL(string2);
                                                                                                a4.n.a(!arrayList.isEmpty());
                                                                                                if (this.x != null) {
                                                                                                    b().r().a("Set uploading progress before finishing the previous upload");
                                                                                                } else {
                                                                                                    this.x = new ArrayList(arrayList);
                                                                                                }
                                                                                                this.i.h.b(j2);
                                                                                                b().v().d("Uploading data. app, uncompressed size, data", size > 0 ? v4VarY.s(0).P1() : "?", Integer.valueOf(bArrJ.length), strD);
                                                                                                this.t = true;
                                                                                                r3 r3Var2 = this.b;
                                                                                                R(r3Var2);
                                                                                                z8 z8Var = new z8(this, strZ);
                                                                                                r3Var2.h();
                                                                                                r3Var2.i();
                                                                                                a4.n.i(url);
                                                                                                a4.n.i(bArrJ);
                                                                                                a4.n.i(z8Var);
                                                                                                ((j5) r3Var2).a.a().y(new q3(r3Var2, strZ, url, bArrJ, null, z8Var));
                                                                                            } catch (MalformedURLException unused) {
                                                                                                b().r().c("Failed to parse upload URL. Not uploading. appId", m3.z(strZ), string2);
                                                                                            }
                                                                                        }
                                                                                        this.u = false;
                                                                                        K();
                                                                                    }
                                                                                }
                                                                            }
                                                                            gZIPInputStream.close();
                                                                            byteArrayInputStream.close();
                                                                            byteArray = byteArrayOutputStream.toByteArray();
                                                                            if (arrayList2.isEmpty()) {
                                                                            }
                                                                            try {
                                                                                y4Var2 = (com.google.android.gms.internal.measurement.y4) j9.C(com.google.android.gms.internal.measurement.z4.L1(), byteArray);
                                                                                if (!cursorQuery.isNull(2)) {
                                                                                    y4Var2.b0(cursorQuery.getInt(2));
                                                                                }
                                                                                length += byteArray.length;
                                                                                arrayList2.add(Pair.create((com.google.android.gms.internal.measurement.z4) y4Var2.n(), Long.valueOf(j3)));
                                                                            } catch (IOException e11) {
                                                                                ((j5) lVar).a.b().r().c("Failed to merge queued bundle. appId", m3.z(strZ), e11);
                                                                            }
                                                                            if (cursorQuery.moveToNext()) {
                                                                                break;
                                                                                break;
                                                                            } else {
                                                                                break;
                                                                                break;
                                                                            }
                                                                            jCurrentTimeMillis = j;
                                                                            i4 = 1;
                                                                            i5 = 0;
                                                                        } catch (IOException e12) {
                                                                            e5 = e12;
                                                                            j = jCurrentTimeMillis;
                                                                        }
                                                                    } catch (IOException e13) {
                                                                        e4 = e13;
                                                                        j = jCurrentTimeMillis;
                                                                    }
                                                                } catch (SQLiteException e14) {
                                                                    e3 = e14;
                                                                    ((j5) lVar).a.b().r().c("Error querying bundles. appId", m3.z(strZ), e3);
                                                                    listEmptyList = Collections.emptyList();
                                                                    if (cursorQuery != null) {
                                                                        cursorQuery.close();
                                                                    }
                                                                }
                                                            }
                                                            cursorQuery.close();
                                                            listEmptyList = arrayList2;
                                                        } else {
                                                            listEmptyList = Collections.emptyList();
                                                            cursorQuery.close();
                                                            j = jCurrentTimeMillis;
                                                        }
                                                    } catch (SQLiteException e15) {
                                                        e3 = e15;
                                                        j = jCurrentTimeMillis;
                                                    }
                                                } catch (Throwable th6) {
                                                    th3 = th6;
                                                    cursor3 = cursorRawQuery2;
                                                    if (cursor3 != null) {
                                                        cursor3.close();
                                                    }
                                                    throw th3;
                                                }
                                            } catch (SQLiteException e16) {
                                                e3 = e16;
                                                j = jCurrentTimeMillis;
                                                cursorQuery = null;
                                            } catch (Throwable th7) {
                                                th3 = th7;
                                                cursor3 = null;
                                                if (cursor3 != null) {
                                                    cursor3.close();
                                                }
                                                throw th3;
                                            }
                                            if (!listEmptyList.isEmpty()) {
                                                if (V(strZ).i(r4.a.b)) {
                                                    it = listEmptyList.iterator();
                                                    while (true) {
                                                        if (!it.hasNext()) {
                                                            strI = null;
                                                            break;
                                                        }
                                                        z4Var2 = (com.google.android.gms.internal.measurement.z4) ((Pair) it.next()).first;
                                                        if (!z4Var2.I().isEmpty()) {
                                                            strI = z4Var2.I();
                                                            break;
                                                        }
                                                    }
                                                    if (strI != null) {
                                                        while (i2 < listEmptyList.size()) {
                                                            z4Var = (com.google.android.gms.internal.measurement.z4) ((Pair) listEmptyList.get(i2)).first;
                                                            if (z4Var.I().isEmpty()) {
                                                                listEmptyList = listEmptyList.subList(0, i2);
                                                                break;
                                                            }
                                                        }
                                                    }
                                                }
                                                v4VarY = com.google.android.gms.internal.measurement.x4.y();
                                                size = listEmptyList.size();
                                                arrayList = new ArrayList(listEmptyList.size());
                                                if (U().C(strZ)) {
                                                    z3 = false;
                                                } else {
                                                    z3 = false;
                                                }
                                                zI = V(strZ).i(r4.a.b);
                                                zI2 = V(strZ).i(r4.a.c);
                                                ce.c();
                                                zB = U().B(null, c3.t0);
                                                i = 0;
                                                while (i < size) {
                                                    y4Var = (com.google.android.gms.internal.measurement.y4) ((com.google.android.gms.internal.measurement.z4) ((Pair) listEmptyList.get(i)).first).u();
                                                    arrayList.add((Long) ((Pair) listEmptyList.get(i)).second);
                                                    U().q();
                                                    y4Var.h0(73000L);
                                                    long j6 = j;
                                                    y4Var.g0(j6);
                                                    this.l.d();
                                                    y4Var.c0(false);
                                                    if (!z3) {
                                                        y4Var.F0();
                                                    }
                                                    if (!zI) {
                                                        y4Var.M0();
                                                        y4Var.I0();
                                                    }
                                                    if (!zI2) {
                                                        y4Var.C0();
                                                    }
                                                    h(strZ, y4Var);
                                                    if (!zB) {
                                                        y4Var.N0();
                                                    }
                                                    if (U().B(strZ, c3.V)) {
                                                        byte[] bArrJ3 = ((com.google.android.gms.internal.measurement.z4) y4Var.n()).j();
                                                        j9 j9Var4 = this.g;
                                                        R(j9Var4);
                                                        y4Var.C(j9Var4.x(bArrJ3));
                                                    }
                                                    v4VarY.q(y4Var);
                                                    i++;
                                                    j = j6;
                                                }
                                                j2 = j;
                                                if (Log.isLoggable(b().C(), 2)) {
                                                    j9 j9Var5 = this.g;
                                                    R(j9Var5);
                                                    strD = j9Var5.D((com.google.android.gms.internal.measurement.x4) v4VarY.n());
                                                } else {
                                                    strD = null;
                                                }
                                                R(this.g);
                                                bArrJ = ((com.google.android.gms.internal.measurement.x4) v4VarY.n()).j();
                                                x8Var = this.j;
                                                zd.c();
                                                if (((j5) x8Var).a.z().B(strZ, c3.p0)) {
                                                    k4 k4Var2 = ((v8) x8Var).b.a;
                                                    R(k4Var2);
                                                    strW = k4Var2.w(strZ);
                                                    if (TextUtils.isEmpty(strW)) {
                                                        Uri uri2 = Uri.parse((String) c3.r.a(null));
                                                        Uri.Builder builderBuildUpon2 = uri2.buildUpon();
                                                        builderBuildUpon2.authority(strW + "." + uri2.getAuthority());
                                                        string2 = builderBuildUpon2.build().toString();
                                                    } else {
                                                        string2 = (String) c3.r.a(null);
                                                    }
                                                } else {
                                                    string2 = (String) c3.r.a(null);
                                                }
                                                try {
                                                    URL url2 = new URL(string2);
                                                    a4.n.a(!arrayList.isEmpty());
                                                    if (this.x != null) {
                                                        b().r().a("Set uploading progress before finishing the previous upload");
                                                    } else {
                                                        this.x = new ArrayList(arrayList);
                                                    }
                                                    this.i.h.b(j2);
                                                    b().v().d("Uploading data. app, uncompressed size, data", size > 0 ? v4VarY.s(0).P1() : "?", Integer.valueOf(bArrJ.length), strD);
                                                    this.t = true;
                                                    r3 r3Var3 = this.b;
                                                    R(r3Var3);
                                                    z8 z8Var2 = new z8(this, strZ);
                                                    r3Var3.h();
                                                    r3Var3.i();
                                                    a4.n.i(url2);
                                                    a4.n.i(bArrJ);
                                                    a4.n.i(z8Var2);
                                                    ((j5) r3Var3).a.a().y(new q3(r3Var3, strZ, url2, bArrJ, null, z8Var2));
                                                } catch (MalformedURLException unused2) {
                                                    b().r().c("Failed to parse upload URL. Not uploading. appId", m3.z(strZ), string2);
                                                }
                                            }
                                            this.u = false;
                                            K();
                                        }
                                    } catch (SQLiteException e17) {
                                        e2 = e17;
                                        cursorRawQuery2 = null;
                                    } catch (Throwable th8) {
                                        th2 = th8;
                                        if (cursor4 != null) {
                                            cursor4.close();
                                        }
                                        throw th2;
                                    }
                                    cursorRawQuery2.close();
                                    this.z = j4;
                                } catch (Throwable th9) {
                                    th2 = th9;
                                    cursor4 = cursorRawQuery2;
                                }
                            }
                            iO = U().o(strZ, c3.h);
                            iMax = Math.max(0, U().o(strZ, c3.i));
                            lVar = this.c;
                            R(lVar);
                            lVar.h();
                            lVar.i();
                            if (iO > 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            a4.n.a(z);
                            if (iMax > 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            a4.n.a(z2);
                            a4.n.e(strZ);
                            try {
                                try {
                                    cursorQuery = lVar.P().query("queue", new String[]{"rowid", "data", "retry_count"}, "app_id=?", new String[]{strZ}, null, null, "rowid", String.valueOf(iO));
                                    try {
                                        if (cursorQuery.moveToFirst()) {
                                            listEmptyList = Collections.emptyList();
                                            cursorQuery.close();
                                            j = jCurrentTimeMillis;
                                        } else {
                                            arrayList2 = new ArrayList();
                                            length = 0;
                                            while (true) {
                                                try {
                                                    j3 = cursorQuery.getLong(i5);
                                                    try {
                                                        blob = cursorQuery.getBlob(i4);
                                                        j9 j9Var6 = ((v8) lVar).b.g;
                                                        R(j9Var6);
                                                        try {
                                                            ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(blob);
                                                            gZIPInputStream = new GZIPInputStream(byteArrayInputStream2);
                                                            byteArrayOutputStream = new ByteArrayOutputStream();
                                                            bArr = new byte[1024];
                                                            j = jCurrentTimeMillis;
                                                            while (true) {
                                                                try {
                                                                    i3 = gZIPInputStream.read(bArr);
                                                                    if (i3 <= 0) {
                                                                        break;
                                                                        break;
                                                                    }
                                                                    byteArrayOutputStream.write(bArr, 0, i3);
                                                                } catch (IOException e18) {
                                                                    e5 = e18;
                                                                    try {
                                                                        ((j5) j9Var6).a.b().r().b("Failed to ungzip content", e5);
                                                                        throw e5;
                                                                    } catch (IOException e19) {
                                                                        e4 = e19;
                                                                        ((j5) lVar).a.b().r().c("Failed to unzip queued bundle. appId", m3.z(strZ), e4);
                                                                        if (cursorQuery.moveToNext()) {
                                                                            break;
                                                                            break;
                                                                        } else {
                                                                            break;
                                                                            break;
                                                                        }
                                                                        cursorQuery.close();
                                                                        listEmptyList = arrayList2;
                                                                        if (!listEmptyList.isEmpty()) {
                                                                            if (V(strZ).i(r4.a.b)) {
                                                                                it = listEmptyList.iterator();
                                                                                while (true) {
                                                                                    if (!it.hasNext()) {
                                                                                        strI = null;
                                                                                        break;
                                                                                    }
                                                                                    z4Var2 = (com.google.android.gms.internal.measurement.z4) ((Pair) it.next()).first;
                                                                                    if (!z4Var2.I().isEmpty()) {
                                                                                        strI = z4Var2.I();
                                                                                        break;
                                                                                    }
                                                                                }
                                                                                if (strI != null) {
                                                                                    for (i2 = 0; i2 < listEmptyList.size(); i2++) {
                                                                                        z4Var = (com.google.android.gms.internal.measurement.z4) ((Pair) listEmptyList.get(i2)).first;
                                                                                        if (z4Var.I().isEmpty()) {
                                                                                            listEmptyList = listEmptyList.subList(0, i2);
                                                                                            break;
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            v4VarY = com.google.android.gms.internal.measurement.x4.y();
                                                                            size = listEmptyList.size();
                                                                            arrayList = new ArrayList(listEmptyList.size());
                                                                            if (U().C(strZ)) {
                                                                                z3 = false;
                                                                            } else {
                                                                                z3 = false;
                                                                            }
                                                                            zI = V(strZ).i(r4.a.b);
                                                                            zI2 = V(strZ).i(r4.a.c);
                                                                            ce.c();
                                                                            zB = U().B(null, c3.t0);
                                                                            i = 0;
                                                                            while (i < size) {
                                                                                y4Var = (com.google.android.gms.internal.measurement.y4) ((com.google.android.gms.internal.measurement.z4) ((Pair) listEmptyList.get(i)).first).u();
                                                                                arrayList.add((Long) ((Pair) listEmptyList.get(i)).second);
                                                                                U().q();
                                                                                y4Var.h0(73000L);
                                                                                long j7 = j;
                                                                                y4Var.g0(j7);
                                                                                this.l.d();
                                                                                y4Var.c0(false);
                                                                                if (!z3) {
                                                                                    y4Var.F0();
                                                                                }
                                                                                if (!zI) {
                                                                                    y4Var.M0();
                                                                                    y4Var.I0();
                                                                                }
                                                                                if (!zI2) {
                                                                                    y4Var.C0();
                                                                                }
                                                                                h(strZ, y4Var);
                                                                                if (!zB) {
                                                                                    y4Var.N0();
                                                                                }
                                                                                if (U().B(strZ, c3.V)) {
                                                                                    byte[] bArrJ4 = ((com.google.android.gms.internal.measurement.z4) y4Var.n()).j();
                                                                                    j9 j9Var7 = this.g;
                                                                                    R(j9Var7);
                                                                                    y4Var.C(j9Var7.x(bArrJ4));
                                                                                }
                                                                                v4VarY.q(y4Var);
                                                                                i++;
                                                                                j = j7;
                                                                            }
                                                                            j2 = j;
                                                                            if (Log.isLoggable(b().C(), 2)) {
                                                                                j9 j9Var8 = this.g;
                                                                                R(j9Var8);
                                                                                strD = j9Var8.D((com.google.android.gms.internal.measurement.x4) v4VarY.n());
                                                                            } else {
                                                                                strD = null;
                                                                            }
                                                                            R(this.g);
                                                                            bArrJ = ((com.google.android.gms.internal.measurement.x4) v4VarY.n()).j();
                                                                            x8Var = this.j;
                                                                            zd.c();
                                                                            if (((j5) x8Var).a.z().B(strZ, c3.p0)) {
                                                                                k4 k4Var3 = ((v8) x8Var).b.a;
                                                                                R(k4Var3);
                                                                                strW = k4Var3.w(strZ);
                                                                                if (TextUtils.isEmpty(strW)) {
                                                                                    string2 = (String) c3.r.a(null);
                                                                                } else {
                                                                                    Uri uri3 = Uri.parse((String) c3.r.a(null));
                                                                                    Uri.Builder builderBuildUpon3 = uri3.buildUpon();
                                                                                    builderBuildUpon3.authority(strW + "." + uri3.getAuthority());
                                                                                    string2 = builderBuildUpon3.build().toString();
                                                                                }
                                                                            } else {
                                                                                string2 = (String) c3.r.a(null);
                                                                            }
                                                                            try {
                                                                                URL url3 = new URL(string2);
                                                                                a4.n.a(!arrayList.isEmpty());
                                                                                if (this.x != null) {
                                                                                    b().r().a("Set uploading progress before finishing the previous upload");
                                                                                } else {
                                                                                    this.x = new ArrayList(arrayList);
                                                                                }
                                                                                this.i.h.b(j2);
                                                                                b().v().d("Uploading data. app, uncompressed size, data", size > 0 ? v4VarY.s(0).P1() : "?", Integer.valueOf(bArrJ.length), strD);
                                                                                this.t = true;
                                                                                r3 r3Var4 = this.b;
                                                                                R(r3Var4);
                                                                                z8 z8Var3 = new z8(this, strZ);
                                                                                r3Var4.h();
                                                                                r3Var4.i();
                                                                                a4.n.i(url3);
                                                                                a4.n.i(bArrJ);
                                                                                a4.n.i(z8Var3);
                                                                                ((j5) r3Var4).a.a().y(new q3(r3Var4, strZ, url3, bArrJ, null, z8Var3));
                                                                            } catch (MalformedURLException unused3) {
                                                                                b().r().c("Failed to parse upload URL. Not uploading. appId", m3.z(strZ), string2);
                                                                            }
                                                                        }
                                                                        this.u = false;
                                                                        K();
                                                                    }
                                                                }
                                                            }
                                                            gZIPInputStream.close();
                                                            byteArrayInputStream2.close();
                                                            byteArray = byteArrayOutputStream.toByteArray();
                                                            if (arrayList2.isEmpty() && byteArray.length + length > iMax) {
                                                                break;
                                                            }
                                                            try {
                                                                y4Var2 = (com.google.android.gms.internal.measurement.y4) j9.C(com.google.android.gms.internal.measurement.z4.L1(), byteArray);
                                                                if (!cursorQuery.isNull(2)) {
                                                                    y4Var2.b0(cursorQuery.getInt(2));
                                                                }
                                                                length += byteArray.length;
                                                                arrayList2.add(Pair.create((com.google.android.gms.internal.measurement.z4) y4Var2.n(), Long.valueOf(j3)));
                                                            } catch (IOException e110) {
                                                                ((j5) lVar).a.b().r().c("Failed to merge queued bundle. appId", m3.z(strZ), e110);
                                                            }
                                                            if (cursorQuery.moveToNext() || length > iMax) {
                                                                break;
                                                                break;
                                                            } else {
                                                                jCurrentTimeMillis = j;
                                                                i4 = 1;
                                                                i5 = 0;
                                                            }
                                                        } catch (IOException e111) {
                                                            e5 = e111;
                                                            j = jCurrentTimeMillis;
                                                        }
                                                    } catch (IOException e112) {
                                                        e4 = e112;
                                                        j = jCurrentTimeMillis;
                                                    }
                                                } catch (SQLiteException e113) {
                                                    e3 = e113;
                                                    ((j5) lVar).a.b().r().c("Error querying bundles. appId", m3.z(strZ), e3);
                                                    listEmptyList = Collections.emptyList();
                                                    if (cursorQuery != null) {
                                                        cursorQuery.close();
                                                    }
                                                }
                                            }
                                            cursorQuery.close();
                                            listEmptyList = arrayList2;
                                        }
                                    } catch (SQLiteException e114) {
                                        e3 = e114;
                                        j = jCurrentTimeMillis;
                                    }
                                } catch (Throwable th10) {
                                    th3 = th10;
                                    cursor3 = cursorRawQuery2;
                                    if (cursor3 != null) {
                                        cursor3.close();
                                    }
                                    throw th3;
                                }
                            } catch (SQLiteException e115) {
                                e3 = e115;
                                j = jCurrentTimeMillis;
                                cursorQuery = null;
                            } catch (Throwable th11) {
                                th3 = th11;
                                cursor3 = null;
                                if (cursor3 != null) {
                                    cursor3.close();
                                }
                                throw th3;
                            }
                            if (!listEmptyList.isEmpty()) {
                                if (V(strZ).i(r4.a.b)) {
                                    it = listEmptyList.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            strI = null;
                                            break;
                                        }
                                        z4Var2 = (com.google.android.gms.internal.measurement.z4) ((Pair) it.next()).first;
                                        if (!z4Var2.I().isEmpty()) {
                                            strI = z4Var2.I();
                                            break;
                                        }
                                    }
                                    if (strI != null) {
                                        while (i2 < listEmptyList.size()) {
                                            z4Var = (com.google.android.gms.internal.measurement.z4) ((Pair) listEmptyList.get(i2)).first;
                                            if (z4Var.I().isEmpty() && !z4Var.I().equals(strI)) {
                                                listEmptyList = listEmptyList.subList(0, i2);
                                                break;
                                            }
                                        }
                                    }
                                }
                                v4VarY = com.google.android.gms.internal.measurement.x4.y();
                                size = listEmptyList.size();
                                arrayList = new ArrayList(listEmptyList.size());
                                if (U().C(strZ) || !V(strZ).i(r4.a.b)) {
                                    z3 = false;
                                } else {
                                    z3 = true;
                                }
                                zI = V(strZ).i(r4.a.b);
                                zI2 = V(strZ).i(r4.a.c);
                                ce.c();
                                zB = U().B(null, c3.t0);
                                i = 0;
                                while (i < size) {
                                    y4Var = (com.google.android.gms.internal.measurement.y4) ((com.google.android.gms.internal.measurement.z4) ((Pair) listEmptyList.get(i)).first).u();
                                    arrayList.add((Long) ((Pair) listEmptyList.get(i)).second);
                                    U().q();
                                    y4Var.h0(73000L);
                                    long j8 = j;
                                    y4Var.g0(j8);
                                    this.l.d();
                                    y4Var.c0(false);
                                    if (!z3) {
                                        y4Var.F0();
                                    }
                                    if (!zI) {
                                        y4Var.M0();
                                        y4Var.I0();
                                    }
                                    if (!zI2) {
                                        y4Var.C0();
                                    }
                                    h(strZ, y4Var);
                                    if (!zB) {
                                        y4Var.N0();
                                    }
                                    if (U().B(strZ, c3.V)) {
                                        byte[] bArrJ5 = ((com.google.android.gms.internal.measurement.z4) y4Var.n()).j();
                                        j9 j9Var9 = this.g;
                                        R(j9Var9);
                                        y4Var.C(j9Var9.x(bArrJ5));
                                    }
                                    v4VarY.q(y4Var);
                                    i++;
                                    j = j8;
                                }
                                j2 = j;
                                if (Log.isLoggable(b().C(), 2)) {
                                    j9 j9Var10 = this.g;
                                    R(j9Var10);
                                    strD = j9Var10.D((com.google.android.gms.internal.measurement.x4) v4VarY.n());
                                } else {
                                    strD = null;
                                }
                                R(this.g);
                                bArrJ = ((com.google.android.gms.internal.measurement.x4) v4VarY.n()).j();
                                x8Var = this.j;
                                zd.c();
                                if (((j5) x8Var).a.z().B(strZ, c3.p0)) {
                                    k4 k4Var4 = ((v8) x8Var).b.a;
                                    R(k4Var4);
                                    strW = k4Var4.w(strZ);
                                    if (TextUtils.isEmpty(strW)) {
                                        Uri uri4 = Uri.parse((String) c3.r.a(null));
                                        Uri.Builder builderBuildUpon4 = uri4.buildUpon();
                                        builderBuildUpon4.authority(strW + "." + uri4.getAuthority());
                                        string2 = builderBuildUpon4.build().toString();
                                    } else {
                                        string2 = (String) c3.r.a(null);
                                    }
                                } else {
                                    string2 = (String) c3.r.a(null);
                                }
                                try {
                                    URL url4 = new URL(string2);
                                    a4.n.a(!arrayList.isEmpty());
                                    if (this.x != null) {
                                        b().r().a("Set uploading progress before finishing the previous upload");
                                    } else {
                                        this.x = new ArrayList(arrayList);
                                    }
                                    this.i.h.b(j2);
                                    b().v().d("Uploading data. app, uncompressed size, data", size > 0 ? v4VarY.s(0).P1() : "?", Integer.valueOf(bArrJ.length), strD);
                                    this.t = true;
                                    r3 r3Var5 = this.b;
                                    R(r3Var5);
                                    z8 z8Var4 = new z8(this, strZ);
                                    r3Var5.h();
                                    r3Var5.i();
                                    a4.n.i(url4);
                                    a4.n.i(bArrJ);
                                    a4.n.i(z8Var4);
                                    ((j5) r3Var5).a.a().y(new q3(r3Var5, strZ, url4, bArrJ, null, z8Var4));
                                } catch (MalformedURLException unused4) {
                                    b().r().c("Failed to parse upload URL. Not uploading. appId", m3.z(strZ), string2);
                                }
                            }
                        }
                        this.u = false;
                    } else {
                        b().v().a("Network not connected, ignoring upload request");
                        M();
                        this.u = false;
                    }
                }
            }
            K();
        } catch (Throwable th12) {
            this.u = false;
            K();
            throw th12;
        }
    }

    public final b T() {
        b bVar = this.f;
        R(bVar);
        return bVar;
    }

    public final h U() {
        return ((q4) a4.n.i(this.l)).z();
    }

    final r4.b V(String str) {
        String string;
        r4.b bVar = r4.b.b;
        a().h();
        g();
        r4.b bVar2 = (r4.b) this.A.get(str);
        if (bVar2 != null) {
            return bVar2;
        }
        l lVar = this.c;
        R(lVar);
        a4.n.i(str);
        lVar.h();
        lVar.i();
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = lVar.P().rawQuery("select consent_state from consent_settings where app_id=? limit 1;", new String[]{str});
                if (cursorRawQuery.moveToFirst()) {
                    string = cursorRawQuery.getString(0);
                    cursorRawQuery.close();
                } else {
                    cursorRawQuery.close();
                    string = "G1";
                }
                r4.b bVarB = r4.b.b(string);
                A(str, bVarB);
                return bVarB;
            } catch (SQLiteException e) {
                ((j5) lVar).a.b().r().c("Database error", "select consent_state from consent_settings where app_id=? limit 1;", e);
                throw e;
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    public final l W() {
        l lVar = this.c;
        R(lVar);
        return lVar;
    }

    public final h3 X() {
        return this.l.D();
    }

    public final r3 Y() {
        r3 r3Var = this.b;
        R(r3Var);
        return r3Var;
    }

    public final t3 Z() {
        t3 t3Var = this.d;
        if (t3Var != null) {
            return t3Var;
        }
        throw new IllegalStateException("Network broadcast receiver not created");
    }

    public final o4 a() {
        return ((q4) a4.n.i(this.l)).a();
    }

    public final k4 a0() {
        k4 k4Var = this.a;
        R(k4Var);
        return k4Var;
    }

    public final m3 b() {
        return ((q4) a4.n.i(this.l)).b();
    }

    public final e4.d c() {
        return ((q4) a4.n.i(this.l)).c();
    }

    public final t6 d0() {
        t6 t6Var = this.h;
        R(t6Var);
        return t6Var;
    }

    public final Context f() {
        return this.l.f();
    }

    final void g() {
        if (!this.m) {
            throw new IllegalStateException("UploadController is not initialized");
        }
    }

    public final j9 g0() {
        j9 j9Var = this.g;
        R(j9Var);
        return j9Var;
    }

    public final o9 h0() {
        return ((q4) a4.n.i(this.l)).N();
    }

    final String i0(r4.b bVar) {
        if (!bVar.i(r4.a.c)) {
            return null;
        }
        byte[] bArr = new byte[16];
        h0().u().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
    }

    final void j(v vVar, t9 t9Var) {
        v vVar2;
        List<d> listB0;
        List<d> listB1;
        List<d> listB2;
        String str;
        a4.n.i(t9Var);
        a4.n.e(t9Var.a);
        a().h();
        g();
        String str2 = t9Var.a;
        long j = vVar.d;
        n3 n3VarB = n3.b(vVar);
        a().h();
        u6 u6Var = null;
        if (this.C != null && (str = this.D) != null && str.equals(str2)) {
            u6Var = this.C;
        }
        o9.y(u6Var, n3VarB.d, false);
        v vVarA = n3VarB.a();
        R(this.g);
        if (j9.m(vVarA, t9Var)) {
            if (!t9Var.h) {
                S(t9Var);
                return;
            }
            List list = t9Var.t;
            if (list == null) {
                vVar2 = vVarA;
            } else if (!list.contains(vVarA.a)) {
                b().q().d("Dropping non-safelisted event. appId, event name, origin", str2, vVarA.a, vVarA.c);
                return;
            } else {
                Bundle bundleI = vVarA.b.i();
                bundleI.putLong("ga_safelisted", 1L);
                vVar2 = new v(vVarA.a, new t(bundleI), vVarA.c, vVarA.d);
            }
            l lVar = this.c;
            R(lVar);
            lVar.e0();
            try {
                l lVar2 = this.c;
                R(lVar2);
                a4.n.e(str2);
                lVar2.h();
                lVar2.i();
                if (j < 0) {
                    ((j5) lVar2).a.b().w().c("Invalid time querying timed out conditional properties", m3.z(str2), Long.valueOf(j));
                    listB0 = Collections.emptyList();
                } else {
                    listB0 = lVar2.b0("active=0 and app_id=? and abs(? - creation_timestamp) > trigger_timeout", new String[]{str2, String.valueOf(j)});
                }
                for (d dVar : listB0) {
                    if (dVar != null) {
                        b().v().d("User property timed out", dVar.a, this.l.D().f(dVar.c.b), dVar.c.f());
                        v vVar3 = dVar.g;
                        if (vVar3 != null) {
                            D(new v(vVar3, j), t9Var);
                        }
                        l lVar3 = this.c;
                        R(lVar3);
                        lVar3.J(str2, dVar.c.b);
                    }
                }
                l lVar4 = this.c;
                R(lVar4);
                a4.n.e(str2);
                lVar4.h();
                lVar4.i();
                if (j < 0) {
                    ((j5) lVar4).a.b().w().c("Invalid time querying expired conditional properties", m3.z(str2), Long.valueOf(j));
                    listB1 = Collections.emptyList();
                } else {
                    listB1 = lVar4.b0("active<>0 and app_id=? and abs(? - triggered_timestamp) > time_to_live", new String[]{str2, String.valueOf(j)});
                }
                ArrayList arrayList = new ArrayList(listB1.size());
                for (d dVar2 : listB1) {
                    if (dVar2 != null) {
                        b().v().d("User property expired", dVar2.a, this.l.D().f(dVar2.c.b), dVar2.c.f());
                        l lVar5 = this.c;
                        R(lVar5);
                        lVar5.m(str2, dVar2.c.b);
                        v vVar4 = dVar2.k;
                        if (vVar4 != null) {
                            arrayList.add(vVar4);
                        }
                        l lVar6 = this.c;
                        R(lVar6);
                        lVar6.J(str2, dVar2.c.b);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    D(new v((v) it.next(), j), t9Var);
                }
                l lVar7 = this.c;
                R(lVar7);
                String str3 = vVar2.a;
                a4.n.e(str2);
                a4.n.e(str3);
                lVar7.h();
                lVar7.i();
                if (j < 0) {
                    ((j5) lVar7).a.b().w().d("Invalid time querying triggered conditional properties", m3.z(str2), ((j5) lVar7).a.D().d(str3), Long.valueOf(j));
                    listB2 = Collections.emptyList();
                } else {
                    listB2 = lVar7.b0("active=0 and app_id=? and trigger_event_name=? and abs(? - creation_timestamp) <= trigger_timeout", new String[]{str2, str3, String.valueOf(j)});
                }
                ArrayList arrayList2 = new ArrayList(listB2.size());
                for (d dVar3 : listB2) {
                    if (dVar3 != null) {
                        k9 k9Var = dVar3.c;
                        m9 m9Var = new m9((String) a4.n.i(dVar3.a), dVar3.b, k9Var.b, j, a4.n.i(k9Var.f()));
                        l lVar8 = this.c;
                        R(lVar8);
                        if (lVar8.x(m9Var)) {
                            b().v().d("User property triggered", dVar3.a, this.l.D().f(m9Var.c), m9Var.e);
                        } else {
                            b().r().d("Too many active user properties, ignoring", m3.z(dVar3.a), this.l.D().f(m9Var.c), m9Var.e);
                        }
                        v vVar5 = dVar3.i;
                        if (vVar5 != null) {
                            arrayList2.add(vVar5);
                        }
                        dVar3.c = new k9(m9Var);
                        dVar3.e = true;
                        l lVar9 = this.c;
                        R(lVar9);
                        lVar9.w(dVar3);
                    }
                }
                D(vVar2, t9Var);
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    D(new v((v) it2.next(), j), t9Var);
                }
                l lVar10 = this.c;
                R(lVar10);
                lVar10.o();
            } finally {
                l lVar11 = this.c;
                R(lVar11);
                lVar11.f0();
            }
        }
    }

    final void k(v vVar, String str) {
        l lVar = this.c;
        R(lVar);
        m5 m5VarR = lVar.R(str);
        if (m5VarR == null || TextUtils.isEmpty(m5VarR.g0())) {
            b().q().b("No app data available; dropping event", str);
            return;
        }
        Boolean boolJ = J(m5VarR);
        if (boolJ == null) {
            if (!"_ui".equals(vVar.a)) {
                b().w().b("Could not find package. appId", m3.z(str));
            }
        } else if (!boolJ.booleanValue()) {
            b().r().b("App version does not match; dropping event. appId", m3.z(str));
            return;
        }
        String strI0 = m5VarR.i0();
        String strG0 = m5VarR.g0();
        long jL = m5VarR.L();
        String strF0 = m5VarR.f0();
        long jW = m5VarR.W();
        long jT = m5VarR.T();
        boolean zJ = m5VarR.J();
        String strH0 = m5VarR.h0();
        m5VarR.A();
        l(vVar, new t9(str, strI0, strG0, jL, strF0, jW, jT, null, zJ, false, strH0, 0L, 0L, 0, m5VarR.I(), false, m5VarR.b0(), m5VarR.a0(), m5VarR.U(), m5VarR.c(), null, V(str).h(), "", null));
    }

    final void l(v vVar, t9 t9Var) {
        a4.n.e(t9Var.a);
        n3 n3VarB = n3.b(vVar);
        o9 o9VarH0 = h0();
        Bundle bundle = n3VarB.d;
        l lVar = this.c;
        R(lVar);
        o9VarH0.z(bundle, lVar.Q(t9Var.a));
        h0().A(n3VarB, U().n(t9Var.a));
        v vVarA = n3VarB.a();
        if ("_cmp".equals(vVarA.a) && "referrer API v2".equals(vVarA.b.o("_cis"))) {
            String strO = vVarA.b.o("gclid");
            if (!TextUtils.isEmpty(strO)) {
                B(new k9("_lgclid", vVarA.d, strO, "auto"), t9Var);
            }
        }
        j(vVarA, t9Var);
    }

    /* JADX WARN: Code duplicated, block: B:160:0x04dd */
    final void q(t9 t9Var) {
        String str;
        String str2;
        String str3;
        r rVarV;
        boolean z;
        int i;
        PackageInfo packageInfoE;
        int i2;
        int i3;
        PackageManager.NameNotFoundException e;
        String str4;
        ApplicationInfo applicationInfoC;
        boolean z2;
        RuntimeException e2;
        SQLiteException e3;
        a().h();
        g();
        a4.n.i(t9Var);
        a4.n.e(t9Var.a);
        if (Q(t9Var)) {
            l lVar = this.c;
            R(lVar);
            m5 m5VarR = lVar.R(t9Var.a);
            if (m5VarR != null && TextUtils.isEmpty(m5VarR.i0()) && !TextUtils.isEmpty(t9Var.b)) {
                m5VarR.l(0L);
                l lVar2 = this.c;
                R(lVar2);
                lVar2.p(m5VarR);
                k4 k4Var = this.a;
                R(k4Var);
                k4Var.A(t9Var.a);
            }
            if (!t9Var.h) {
                S(t9Var);
                return;
            }
            long jCurrentTimeMillis = t9Var.m;
            if (jCurrentTimeMillis == 0) {
                jCurrentTimeMillis = c().currentTimeMillis();
            }
            this.l.A().r();
            int i4 = t9Var.n;
            if (i4 != 0 && i4 != 1) {
                b().w().c("Incorrect app type, assuming installed app. appId, appType", m3.z(t9Var.a), Integer.valueOf(i4));
                i4 = 0;
            }
            l lVar3 = this.c;
            R(lVar3);
            lVar3.e0();
            try {
                l lVar4 = this.c;
                R(lVar4);
                m9 m9VarX = lVar4.X(t9Var.a, "_npa");
                if (m9VarX != null && !"auto".equals(m9VarX.b)) {
                    str = "_sysu";
                    str2 = "_sys";
                } else if (t9Var.r != null) {
                    str = "_sysu";
                    str2 = "_sys";
                    k9 k9Var = new k9("_npa", jCurrentTimeMillis, Long.valueOf(true != t9Var.r.booleanValue() ? 0L : 1L), "auto");
                    if (m9VarX == null || !m9VarX.e.equals(k9Var.d)) {
                        B(k9Var, t9Var);
                    }
                } else {
                    str = "_sysu";
                    str2 = "_sys";
                    if (m9VarX != null) {
                        u(new k9("_npa", jCurrentTimeMillis, null, "auto"), t9Var);
                    }
                }
                l lVar5 = this.c;
                R(lVar5);
                m5 m5VarR2 = lVar5.R((String) a4.n.i(t9Var.a));
                if (m5VarR2 == null || !h0().b0(t9Var.b, m5VarR2.i0(), t9Var.q, m5VarR2.b0())) {
                    str3 = "_pfo";
                } else {
                    b().w().b("New GMP App Id passed in. Removing cached database data. appId", m3.z(m5VarR2.d0()));
                    l lVar6 = this.c;
                    R(lVar6);
                    String strD0 = m5VarR2.d0();
                    lVar6.i();
                    lVar6.h();
                    a4.n.e(strD0);
                    try {
                        SQLiteDatabase sQLiteDatabaseP = lVar6.P();
                        String[] strArr = {strD0};
                        int iDelete = sQLiteDatabaseP.delete("events", "app_id=?", strArr) + sQLiteDatabaseP.delete("user_attributes", "app_id=?", strArr) + sQLiteDatabaseP.delete("conditional_properties", "app_id=?", strArr) + sQLiteDatabaseP.delete("apps", "app_id=?", strArr) + sQLiteDatabaseP.delete("raw_events", "app_id=?", strArr) + sQLiteDatabaseP.delete("raw_events_metadata", "app_id=?", strArr) + sQLiteDatabaseP.delete("event_filters", "app_id=?", strArr) + sQLiteDatabaseP.delete("property_filters", "app_id=?", strArr) + sQLiteDatabaseP.delete("audience_filter_values", "app_id=?", strArr) + sQLiteDatabaseP.delete("consent_settings", "app_id=?", strArr);
                        kd.c();
                        str3 = "_pfo";
                        try {
                            if (((j5) lVar6).a.z().B(null, c3.D0)) {
                                iDelete += sQLiteDatabaseP.delete("default_event_params", "app_id=?", strArr);
                            }
                            if (iDelete > 0) {
                                ((j5) lVar6).a.b().v().c("Deleted application data. app, records", strD0, Integer.valueOf(iDelete));
                            }
                        } catch (SQLiteException e4) {
                            e3 = e4;
                            ((j5) lVar6).a.b().r().c("Error deleting application data. appId, error", m3.z(strD0), e3);
                        }
                    } catch (SQLiteException e5) {
                        e3 = e5;
                        str3 = "_pfo";
                    }
                    m5VarR2 = null;
                }
                if (m5VarR2 != null) {
                    boolean z3 = (m5VarR2.L() == -2147483648L || m5VarR2.L() == t9Var.j) ? false : true;
                    String strG0 = m5VarR2.g0();
                    if (z3 | ((m5VarR2.L() != -2147483648L || strG0 == null || strG0.equals(t9Var.c)) ? false : true)) {
                        Bundle bundle = new Bundle();
                        bundle.putString("_pv", strG0);
                        j(new v("_au", new t(bundle), "auto", jCurrentTimeMillis), t9Var);
                    }
                }
                S(t9Var);
                if (i4 == 0) {
                    l lVar7 = this.c;
                    R(lVar7);
                    rVarV = lVar7.V(t9Var.a, "_f");
                    z = false;
                } else {
                    l lVar8 = this.c;
                    R(lVar8);
                    rVarV = lVar8.V(t9Var.a, "_v");
                    z = true;
                }
                if (rVarV == null) {
                    long j = ((jCurrentTimeMillis / 3600000) + 1) * 3600000;
                    if (z) {
                        B(new k9("_fvt", jCurrentTimeMillis, Long.valueOf(j), "auto"), t9Var);
                        a().h();
                        g();
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("_c", 1L);
                        bundle2.putLong("_r", 1L);
                        bundle2.putLong("_et", 1L);
                        if (t9Var.p) {
                            bundle2.putLong("_dac", 1L);
                        }
                        l(new v("_v", new t(bundle2), "auto", jCurrentTimeMillis), t9Var);
                    } else {
                        B(new k9("_fot", jCurrentTimeMillis, Long.valueOf(j), "auto"), t9Var);
                        a().h();
                        d4 d4Var = (d4) a4.n.i(this.k);
                        String str5 = t9Var.a;
                        if (str5 == null || str5.isEmpty()) {
                            i = 0;
                            d4Var.a.b().y().a("Install Referrer Reporter was called with invalid app package name");
                        } else {
                            d4Var.a.a().h();
                            if (d4Var.a()) {
                                c4 c4Var = new c4(d4Var, str5);
                                d4Var.a.a().h();
                                Intent intent = new Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
                                intent.setComponent(new ComponentName("com.android.vending", "com.google.android.finsky.externalreferrer.GetInstallReferrerService"));
                                PackageManager packageManager = d4Var.a.f().getPackageManager();
                                if (packageManager == null) {
                                    d4Var.a.b().y().a("Failed to obtain Package Manager to verify binding conditions for Install Referrer");
                                    i = 0;
                                } else {
                                    i = 0;
                                    List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
                                    if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                                        d4Var.a.b().u().a("Play Service for fetching Install Referrer is unavailable on device");
                                    } else {
                                        ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
                                        if (serviceInfo != null) {
                                            String str6 = serviceInfo.packageName;
                                            if (serviceInfo.name != null && "com.android.vending".equals(str6) && d4Var.a()) {
                                                try {
                                                    try {
                                                        d4Var.a.b().v().b("Install Referrer Service is", true != d4.b.b().a(d4Var.a.f(), new Intent(intent), c4Var, 1) ? "not available" : "available");
                                                    } catch (RuntimeException e6) {
                                                        e2 = e6;
                                                        d4Var.a.b().r().b("Exception occurred while binding to Install Referrer Service", e2.getMessage());
                                                    }
                                                } catch (RuntimeException e7) {
                                                    e2 = e7;
                                                }
                                            } else {
                                                d4Var.a.b().w().a("Play Store version 8.3.73 or higher required for Install Referrer");
                                            }
                                        }
                                    }
                                }
                            } else {
                                d4Var.a.b().u().a("Install Referrer Reporter is not available");
                                i = 0;
                            }
                        }
                        a().h();
                        g();
                        Bundle bundle3 = new Bundle();
                        bundle3.putLong("_c", 1L);
                        bundle3.putLong("_r", 1L);
                        bundle3.putLong("_uwa", 0L);
                        String str7 = str3;
                        bundle3.putLong(str7, 0L);
                        String str8 = str2;
                        bundle3.putLong(str8, 0L);
                        bundle3.putLong(str, 0L);
                        bundle3.putLong("_et", 1L);
                        if (t9Var.p) {
                            bundle3.putLong("_dac", 1L);
                        }
                        String str9 = (String) a4.n.i(t9Var.a);
                        l lVar9 = this.c;
                        R(lVar9);
                        a4.n.e(str9);
                        lVar9.h();
                        lVar9.i();
                        long jL = lVar9.L(str9, "first_open_count");
                        if (this.l.f().getPackageManager() == null) {
                            b().r().b("PackageManager is null, first open report might be inaccurate. appId", m3.z(str9));
                        } else {
                            try {
                                packageInfoE = g4.e.a(this.l.f()).e(str9, i);
                            } catch (PackageManager.NameNotFoundException e8) {
                                b().r().c("Package info is null, first open report might be inaccurate. appId", m3.z(str9), e8);
                                packageInfoE = null;
                            }
                            if (packageInfoE != null) {
                                long j2 = packageInfoE.firstInstallTime;
                                if (j2 != 0) {
                                    if (j2 != packageInfoE.lastUpdateTime) {
                                        if (!U().B(null, c3.d0)) {
                                            bundle3.putLong("_uwa", 1L);
                                        } else if (jL == 0) {
                                            bundle3.putLong("_uwa", 1L);
                                            jL = 0;
                                        }
                                        z2 = false;
                                    } else {
                                        z2 = true;
                                    }
                                    i2 = 1;
                                    i3 = 0;
                                    B(new k9("_fi", jCurrentTimeMillis, Long.valueOf(true != z2 ? 0L : 1L), "auto"), t9Var);
                                } else {
                                    i2 = 1;
                                    i3 = 0;
                                }
                            } else {
                                i2 = 1;
                                i3 = 0;
                            }
                            try {
                                str4 = str9;
                                try {
                                    applicationInfoC = g4.e.a(this.l.f()).c(str4, i3);
                                } catch (PackageManager.NameNotFoundException e9) {
                                    e = e9;
                                    b().r().c("Application info is null, first open report might be inaccurate. appId", m3.z(str4), e);
                                    applicationInfoC = null;
                                }
                            } catch (PackageManager.NameNotFoundException e10) {
                                e = e10;
                                str4 = str9;
                            }
                            if (applicationInfoC != null) {
                                if ((i2 & applicationInfoC.flags) != 0) {
                                    bundle3.putLong(str8, 1L);
                                }
                                if ((applicationInfoC.flags & 128) != 0) {
                                    bundle3.putLong(str, 1L);
                                }
                            }
                        }
                        if (jL >= 0) {
                            bundle3.putLong(str7, jL);
                        }
                        l(new v("_f", new t(bundle3), "auto", jCurrentTimeMillis), t9Var);
                    }
                } else if (t9Var.i) {
                    l(new v("_cd", new t(new Bundle()), "auto", jCurrentTimeMillis), t9Var);
                }
                l lVar10 = this.c;
                R(lVar10);
                lVar10.o();
                l lVar11 = this.c;
                R(lVar11);
                lVar11.f0();
            } catch (Throwable th) {
                l lVar12 = this.c;
                R(lVar12);
                lVar12.f0();
                throw th;
            }
        }
    }

    final void s(d dVar) {
        t9 t9VarI = I((String) a4.n.i(dVar.a));
        if (t9VarI != null) {
            t(dVar, t9VarI);
        }
    }

    final void v(t9 t9Var) {
        if (this.x != null) {
            ArrayList arrayList = new ArrayList();
            this.y = arrayList;
            arrayList.addAll(this.x);
        }
        l lVar = this.c;
        R(lVar);
        String str = (String) a4.n.i(t9Var.a);
        a4.n.e(str);
        lVar.h();
        lVar.i();
        try {
            SQLiteDatabase sQLiteDatabaseP = lVar.P();
            String[] strArr = {str};
            int iDelete = sQLiteDatabaseP.delete("apps", "app_id=?", strArr) + sQLiteDatabaseP.delete("events", "app_id=?", strArr) + sQLiteDatabaseP.delete("user_attributes", "app_id=?", strArr) + sQLiteDatabaseP.delete("conditional_properties", "app_id=?", strArr) + sQLiteDatabaseP.delete("raw_events", "app_id=?", strArr) + sQLiteDatabaseP.delete("raw_events_metadata", "app_id=?", strArr) + sQLiteDatabaseP.delete("queue", "app_id=?", strArr) + sQLiteDatabaseP.delete("audience_filter_values", "app_id=?", strArr) + sQLiteDatabaseP.delete("main_event_params", "app_id=?", strArr) + sQLiteDatabaseP.delete("default_event_params", "app_id=?", strArr);
            if (iDelete > 0) {
                ((j5) lVar).a.b().v().c("Reset analytics data. app, records", str, Integer.valueOf(iDelete));
            }
        } catch (SQLiteException e) {
            ((j5) lVar).a.b().r().c("Error resetting analytics data. appId, error", m3.z(str), e);
        }
        if (t9Var.h) {
            q(t9Var);
        }
    }

    final void y(d dVar) {
        t9 t9VarI = I((String) a4.n.i(dVar.a));
        if (t9VarI != null) {
            z(dVar, t9VarI);
        }
    }

    g9(i9 i9Var, q4 q4Var) {
        a4.n.i(i9Var);
        this.l = q4.H(i9Var.a, null, null);
        this.z = -1L;
        this.j = new x8(this);
        j9 j9Var = new j9(this);
        j9Var.j();
        this.g = j9Var;
        r3 r3Var = new r3(this);
        r3Var.j();
        this.b = r3Var;
        k4 k4Var = new k4(this);
        k4Var.j();
        this.a = k4Var;
        this.A = new HashMap();
        this.B = new HashMap();
        a().z(new y8(this, i9Var));
    }

    static final void G(com.google.android.gms.internal.measurement.n4 n4Var, int i, String str) {
        List listJ = n4Var.J();
        for (int i2 = 0; i2 < listJ.size(); i2++) {
            if ("_err".equals(((com.google.android.gms.internal.measurement.s4) listJ.get(i2)).F())) {
                return;
            }
        }
        com.google.android.gms.internal.measurement.r4 r4VarC = com.google.android.gms.internal.measurement.s4.C();
        r4VarC.C("_err");
        r4VarC.B(Long.valueOf(i).longValue());
        com.google.android.gms.internal.measurement.s4 s4Var = (com.google.android.gms.internal.measurement.s4) r4VarC.n();
        com.google.android.gms.internal.measurement.r4 r4VarC2 = com.google.android.gms.internal.measurement.s4.C();
        r4VarC2.C("_ev");
        r4VarC2.D(str);
        com.google.android.gms.internal.measurement.s4 s4Var2 = (com.google.android.gms.internal.measurement.s4) r4VarC2.n();
        n4Var.y(s4Var);
        n4Var.y(s4Var2);
    }

    static final void H(com.google.android.gms.internal.measurement.n4 n4Var, String str) {
        List listJ = n4Var.J();
        for (int i = 0; i < listJ.size(); i++) {
            if (str.equals(((com.google.android.gms.internal.measurement.s4) listJ.get(i)).F())) {
                n4Var.A(i);
                return;
            }
        }
    }

    private final Boolean J(m5 m5Var) {
        try {
            if (m5Var.L() != -2147483648L) {
                if (m5Var.L() == g4.e.a(this.l.f()).e(m5Var.d0(), 0).versionCode) {
                    return Boolean.TRUE;
                }
            } else {
                String str = g4.e.a(this.l.f()).e(m5Var.d0(), 0).versionName;
                String strG0 = m5Var.g0();
                if (strG0 != null && strG0.equals(str)) {
                    return Boolean.TRUE;
                }
            }
            return Boolean.FALSE;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    private final void K() {
        a().h();
        if (!this.s && !this.t && !this.u) {
            b().v().a("Stopping uploading service(s)");
            List list = this.p;
            if (list == null) {
                return;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
            ((List) a4.n.i(this.p)).clear();
            return;
        }
        b().v().d("Not stopping services. fetch, network, upload", Boolean.valueOf(this.s), Boolean.valueOf(this.t), Boolean.valueOf(this.u));
    }

    private final boolean O() {
        a().h();
        g();
        l lVar = this.c;
        R(lVar);
        if (!lVar.r()) {
            l lVar2 = this.c;
            R(lVar2);
            if (TextUtils.isEmpty(lVar2.Z())) {
                return false;
            }
            return true;
        }
        return true;
    }

    private final boolean P(com.google.android.gms.internal.measurement.n4 n4Var, com.google.android.gms.internal.measurement.n4 n4Var2) {
        String strG;
        a4.n.a("_e".equals(n4Var.I()));
        R(this.g);
        com.google.android.gms.internal.measurement.s4 s4VarN = j9.n((com.google.android.gms.internal.measurement.o4) n4Var.n(), "_sc");
        String strG2 = null;
        if (s4VarN == null) {
            strG = null;
        } else {
            strG = s4VarN.G();
        }
        R(this.g);
        com.google.android.gms.internal.measurement.s4 s4VarN2 = j9.n((com.google.android.gms.internal.measurement.o4) n4Var2.n(), "_pc");
        if (s4VarN2 != null) {
            strG2 = s4VarN2.G();
        }
        if (strG2 != null && strG2.equals(strG)) {
            a4.n.a("_e".equals(n4Var.I()));
            R(this.g);
            com.google.android.gms.internal.measurement.s4 s4VarN3 = j9.n((com.google.android.gms.internal.measurement.o4) n4Var.n(), "_et");
            if (s4VarN3 != null && s4VarN3.V() && s4VarN3.B() > 0) {
                long jB = s4VarN3.B();
                R(this.g);
                com.google.android.gms.internal.measurement.s4 s4VarN4 = j9.n((com.google.android.gms.internal.measurement.o4) n4Var2.n(), "_et");
                if (s4VarN4 != null && s4VarN4.B() > 0) {
                    jB += s4VarN4.B();
                }
                R(this.g);
                j9.P(n4Var2, "_et", Long.valueOf(jB));
                R(this.g);
                j9.P(n4Var, "_fr", 1L);
                return true;
            }
            return true;
        }
        return false;
    }

    public static g9 f0(Context context) {
        a4.n.i(context);
        a4.n.i(context.getApplicationContext());
        if (F == null) {
            synchronized (g9.class) {
                if (F == null) {
                    F = new g9((i9) a4.n.i(new i9(context)), null);
                }
            }
        }
        return F;
    }

    static /* bridge */ /* synthetic */ void k0(g9 g9Var, i9 i9Var) {
        g9Var.a().h();
        g9Var.k = new d4(g9Var);
        l lVar = new l(g9Var);
        lVar.j();
        g9Var.c = lVar;
        g9Var.U().z((g) a4.n.i(g9Var.a));
        d8 d8Var = new d8(g9Var);
        d8Var.j();
        g9Var.i = d8Var;
        b bVar = new b(g9Var);
        bVar.j();
        g9Var.f = bVar;
        t6 t6Var = new t6(g9Var);
        t6Var.j();
        g9Var.h = t6Var;
        u8 u8Var = new u8(g9Var);
        u8Var.j();
        g9Var.e = u8Var;
        g9Var.d = new t3(g9Var);
        if (g9Var.q != g9Var.r) {
            g9Var.b().r().c("Not all upload components initialized", Integer.valueOf(g9Var.q), Integer.valueOf(g9Var.r));
        }
        g9Var.m = true;
    }

    final void A(String str, r4.b bVar) {
        a().h();
        g();
        this.A.put(str, bVar);
        l lVar = this.c;
        R(lVar);
        a4.n.i(str);
        a4.n.i(bVar);
        lVar.h();
        lVar.i();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("consent_state", bVar.h());
        try {
            if (lVar.P().insertWithOnConflict("consent_settings", null, contentValues, 5) == -1) {
                ((j5) lVar).a.b().r().b("Failed to insert/update consent setting (got -1). appId", m3.z(str));
            }
        } catch (SQLiteException e) {
            ((j5) lVar).a.b().r().c("Error storing consent setting. appId, error", m3.z(str), e);
        }
    }

    final boolean E() {
        a().h();
        FileLock fileLock = this.v;
        if (fileLock != null && fileLock.isValid()) {
            b().v().a("Storage concurrent access okay");
            return true;
        }
        ((j5) this.c).a.z();
        try {
            FileChannel channel = new RandomAccessFile(new File(this.l.f().getFilesDir(), "google_app_measurement.db"), "rw").getChannel();
            this.w = channel;
            FileLock fileLockTryLock = channel.tryLock();
            this.v = fileLockTryLock;
            if (fileLockTryLock != null) {
                b().v().a("Storage concurrent access okay");
                return true;
            }
            b().r().a("Storage concurrent data access panic");
            return false;
        } catch (FileNotFoundException e) {
            b().r().b("Failed to acquire storage lock", e);
            return false;
        } catch (IOException e2) {
            b().r().b("Failed to access storage lock file", e2);
            return false;
        } catch (OverlappingFileLockException e3) {
            b().w().b("Storage lock already acquired", e3);
            return false;
        }
    }

    final long F() {
        long jCurrentTimeMillis = c().currentTimeMillis();
        d8 d8Var = this.i;
        d8Var.i();
        d8Var.h();
        long jA = d8Var.i.a();
        if (jA == 0) {
            jA = ((long) ((j5) d8Var).a.N().u().nextInt(86400000)) + 1;
            d8Var.i.b(jA);
        }
        return ((((jCurrentTimeMillis + jA) / 1000) / 60) / 60) / 24;
    }

    final m5 S(t9 t9Var) {
        String strO;
        a().h();
        g();
        a4.n.i(t9Var);
        a4.n.e(t9Var.a);
        zd.c();
        if (U().B(t9Var.a, c3.v0) && !t9Var.w.isEmpty()) {
            this.B.put(t9Var.a, new f9(this, t9Var.w, null));
        }
        l lVar = this.c;
        R(lVar);
        m5 m5VarR = lVar.R(t9Var.a);
        r4.b bVarC = V(t9Var.a).c(r4.b.b(t9Var.v));
        r4.a aVar = r4.a.b;
        if (bVarC.i(aVar)) {
            strO = this.i.o(t9Var.a, t9Var.o);
        } else {
            strO = "";
        }
        if (m5VarR == null) {
            m5VarR = new m5(this.l, t9Var.a);
            if (bVarC.i(r4.a.c)) {
                m5VarR.h(i0(bVarC));
            }
            if (bVarC.i(aVar)) {
                m5VarR.F(strO);
            }
        } else if (bVarC.i(aVar) && strO != null && !strO.equals(m5VarR.a())) {
            m5VarR.F(strO);
            if (t9Var.o && !"00000000-0000-0000-0000-000000000000".equals(this.i.n(t9Var.a, bVarC).first)) {
                m5VarR.h(i0(bVarC));
                l lVar2 = this.c;
                R(lVar2);
                if (lVar2.X(t9Var.a, "_id") != null) {
                    l lVar3 = this.c;
                    R(lVar3);
                    if (lVar3.X(t9Var.a, "_lair") == null) {
                        m9 m9Var = new m9(t9Var.a, "auto", "_lair", c().currentTimeMillis(), 1L);
                        l lVar4 = this.c;
                        R(lVar4);
                        lVar4.x(m9Var);
                    }
                }
            }
        } else if (TextUtils.isEmpty(m5VarR.e0()) && bVarC.i(r4.a.c)) {
            m5VarR.h(i0(bVarC));
        }
        m5VarR.w(t9Var.b);
        m5VarR.f(t9Var.q);
        if (!TextUtils.isEmpty(t9Var.k)) {
            m5VarR.v(t9Var.k);
        }
        long j = t9Var.e;
        if (j != 0) {
            m5VarR.x(j);
        }
        if (!TextUtils.isEmpty(t9Var.c)) {
            m5VarR.j(t9Var.c);
        }
        m5VarR.k(t9Var.j);
        String str = t9Var.d;
        if (str != null) {
            m5VarR.i(str);
        }
        m5VarR.s(t9Var.f);
        m5VarR.D(t9Var.h);
        if (!TextUtils.isEmpty(t9Var.g)) {
            m5VarR.y(t9Var.g);
        }
        m5VarR.g(t9Var.o);
        m5VarR.E(t9Var.r);
        m5VarR.t(t9Var.s);
        ce.c();
        if (U().B(null, c3.t0)) {
            m5VarR.H(t9Var.x);
        }
        uc.c();
        if (U().B(null, c3.l0)) {
            m5VarR.G(t9Var.t);
        } else {
            uc.c();
            if (U().B(null, c3.k0)) {
                m5VarR.G(null);
            }
        }
        if (m5VarR.K()) {
            l lVar5 = this.c;
            R(lVar5);
            lVar5.p(m5VarR);
        }
        return m5VarR;
    }

    final void e() {
        a().h();
        g();
        if (!this.n) {
            this.n = true;
            if (E()) {
                FileChannel fileChannel = this.w;
                a().h();
                int i = 0;
                if (fileChannel != null && fileChannel.isOpen()) {
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
                    try {
                        fileChannel.position(0L);
                        int i2 = fileChannel.read(byteBufferAllocate);
                        if (i2 != 4) {
                            if (i2 != -1) {
                                b().w().b("Unexpected data length. Bytes read", Integer.valueOf(i2));
                            }
                        } else {
                            byteBufferAllocate.flip();
                            i = byteBufferAllocate.getInt();
                        }
                    } catch (IOException e) {
                        b().r().b("Failed to read from channel", e);
                    }
                } else {
                    b().r().a("Bad channel to read from");
                }
                int iP = this.l.B().p();
                a().h();
                if (i > iP) {
                    b().r().c("Panic: can't downgrade version. Previous, current version", Integer.valueOf(i), Integer.valueOf(iP));
                    return;
                }
                if (i < iP) {
                    FileChannel fileChannel2 = this.w;
                    a().h();
                    if (fileChannel2 != null && fileChannel2.isOpen()) {
                        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(4);
                        byteBufferAllocate2.putInt(iP);
                        byteBufferAllocate2.flip();
                        try {
                            fileChannel2.truncate(0L);
                            fileChannel2.write(byteBufferAllocate2);
                            fileChannel2.force(true);
                            if (fileChannel2.size() != 4) {
                                b().r().b("Error writing to channel. Bytes written", Long.valueOf(fileChannel2.size()));
                            }
                            b().v().c("Storage version upgraded. Previous, current version", Integer.valueOf(i), Integer.valueOf(iP));
                            return;
                        } catch (IOException e2) {
                            b().r().b("Failed to write to channel", e2);
                        }
                    } else {
                        b().r().a("Bad channel to read from");
                    }
                    b().r().c("Storage version upgrade failed. Previous, current version", Integer.valueOf(i), Integer.valueOf(iP));
                }
            }
        }
    }

    final void h(String str, com.google.android.gms.internal.measurement.y4 y4Var) {
        int iW;
        int iIndexOf;
        zd.c();
        if (U().B(str, c3.o0)) {
            k4 k4Var = this.a;
            R(k4Var);
            Set setY = k4Var.y(str);
            if (setY != null) {
                y4Var.x0(setY);
            }
        }
        if (U().B(str, c3.q0)) {
            k4 k4Var2 = this.a;
            R(k4Var2);
            if (k4Var2.J(str)) {
                y4Var.E0();
            }
            k4 k4Var3 = this.a;
            R(k4Var3);
            if (k4Var3.M(str)) {
                if (U().B(str, c3.A0)) {
                    String strN0 = y4Var.n0();
                    if (!TextUtils.isEmpty(strN0) && (iIndexOf = strN0.indexOf(".")) != -1) {
                        y4Var.T(strN0.substring(0, iIndexOf));
                    }
                } else {
                    y4Var.J0();
                }
            }
        }
        if (U().B(str, c3.r0)) {
            k4 k4Var4 = this.a;
            R(k4Var4);
            if (k4Var4.N(str) && (iW = j9.w(y4Var, "_id")) != -1) {
                y4Var.s(iW);
            }
        }
        if (U().B(str, c3.s0)) {
            k4 k4Var5 = this.a;
            R(k4Var5);
            if (k4Var5.L(str)) {
                y4Var.F0();
            }
        }
        if (U().B(str, c3.v0)) {
            k4 k4Var6 = this.a;
            R(k4Var6);
            if (k4Var6.I(str)) {
                y4Var.C0();
                if (U().B(str, c3.w0)) {
                    f9 f9Var = (f9) this.B.get(str);
                    if (f9Var == null || f9Var.b + U().r(str, c3.T) < c().elapsedRealtime()) {
                        f9Var = new f9(this, null);
                        this.B.put(str, f9Var);
                    }
                    y4Var.L(f9Var.a);
                }
            }
        }
        if (U().B(str, c3.x0)) {
            k4 k4Var7 = this.a;
            R(k4Var7);
            if (k4Var7.K(str)) {
                y4Var.N0();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0131 */
    final void i(m5 m5Var) {
        l.a aVar;
        l.a aVar2;
        a().h();
        if (TextUtils.isEmpty(m5Var.i0()) && TextUtils.isEmpty(m5Var.b0())) {
            n((String) a4.n.i(m5Var.d0()), 204, null, null, null);
            return;
        }
        x8 x8Var = this.j;
        Uri.Builder builder = new Uri.Builder();
        String strI0 = m5Var.i0();
        if (TextUtils.isEmpty(strI0)) {
            strI0 = m5Var.b0();
        }
        l.a aVar3 = null;
        Uri.Builder builderAppendQueryParameter = builder.scheme((String) c3.f.a(null)).encodedAuthority((String) c3.g.a(null)).path("config/app/".concat(String.valueOf(strI0))).appendQueryParameter("platform", "android");
        ((j5) x8Var).a.z().q();
        builderAppendQueryParameter.appendQueryParameter("gmp_version", String.valueOf(73000L)).appendQueryParameter("runtime_version", "0");
        zd.c();
        if (!((j5) x8Var).a.z().B(m5Var.d0(), c3.m0)) {
            builder.appendQueryParameter("app_instance_id", m5Var.e0());
        }
        String string = builder.build().toString();
        try {
            String str = (String) a4.n.i(m5Var.d0());
            URL url = new URL(string);
            b().v().b("Fetching remote configuration", str);
            k4 k4Var = this.a;
            R(k4Var);
            com.google.android.gms.internal.measurement.a4 a4VarT = k4Var.t(str);
            k4 k4Var2 = this.a;
            R(k4Var2);
            String strV = k4Var2.v(str);
            if (a4VarT != null) {
                if (!TextUtils.isEmpty(strV)) {
                    aVar2 = new l.a();
                    aVar2.put("If-Modified-Since", strV);
                } else {
                    aVar2 = null;
                }
                zd.c();
                if (U().B(null, c3.y0)) {
                    k4 k4Var3 = this.a;
                    R(k4Var3);
                    String strU = k4Var3.u(str);
                    if (!TextUtils.isEmpty(strU)) {
                        if (aVar2 == null) {
                            aVar2 = new l.a();
                        }
                        aVar3 = aVar2;
                        aVar3.put("If-None-Match", strU);
                        aVar = aVar3;
                    } else {
                        aVar = aVar2;
                    }
                } else {
                    aVar = aVar2;
                }
            } else {
                aVar = aVar3;
            }
            this.s = true;
            r3 r3Var = this.b;
            R(r3Var);
            a9 a9Var = new a9(this);
            r3Var.h();
            r3Var.i();
            a4.n.i(url);
            a4.n.i(a9Var);
            ((j5) r3Var).a.a().y(new q3(r3Var, str, url, null, aVar, a9Var));
        } catch (MalformedURLException unused) {
            b().r().c("Failed to parse config URL. Not fetching. appId", m3.z(m5Var.d0()), string);
        }
    }

    final String j0(t9 t9Var) {
        try {
            return (String) a().s(new b9(this, t9Var)).get(30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            b().r().c("Failed to get app instance id. appId", m3.z(t9Var.a), e);
            return null;
        }
    }

    final void l0(Runnable runnable) {
        a().h();
        if (this.p == null) {
            this.p = new ArrayList();
        }
        this.p.add(runnable);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0046 */
    /* JADX WARN: Code duplicated, block: B:14:0x0048 */
    /* JADX WARN: Code duplicated, block: B:45:0x0107 */
    /* JADX WARN: Code duplicated, block: B:61:0x0142 */
    /* JADX WARN: Code duplicated, block: B:63:0x0157 */
    /* JADX WARN: Code duplicated, block: B:64:0x0166 */
    /* JADX WARN: Code duplicated, block: B:67:0x0183 */
    /* JADX WARN: Code duplicated, block: B:70:0x018d */
    final void n(String str, int i, Throwable th, byte[] bArr, Map map) {
        boolean z;
        List list;
        String str2;
        String str3;
        l lVar;
        r3 r3Var;
        List list2;
        a().h();
        g();
        a4.n.e(str);
        try {
            if (bArr == null) {
                bArr = new byte[0];
            }
            k3 k3VarV = b().v();
            Integer numValueOf = Integer.valueOf(bArr.length);
            k3VarV.b("onConfigFetched. Response size", numValueOf);
            l lVar2 = this.c;
            R(lVar2);
            lVar2.e0();
            try {
                l lVar3 = this.c;
                R(lVar3);
                m5 m5VarR = lVar3.R(str);
                if (i != 200 && i != 204) {
                    if (i == 304) {
                        i = 304;
                        if (th == null) {
                            z = true;
                        } else {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                } else if (th == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (m5VarR == null) {
                    b().w().b("App does not exist in onConfigFetched. appId", m3.z(str));
                    l lVar4 = this.c;
                    R(lVar4);
                    lVar4.o();
                    lVar = this.c;
                    R(lVar);
                } else if (!z && i != 404) {
                    m5VarR.u(c().currentTimeMillis());
                    l lVar5 = this.c;
                    R(lVar5);
                    lVar5.p(m5VarR);
                    b().v().c("Fetching config failed. code, error", Integer.valueOf(i), th);
                    k4 k4Var = this.a;
                    R(k4Var);
                    k4Var.z(str);
                    this.i.h.b(c().currentTimeMillis());
                    if (i == 503 || i == 429) {
                        this.i.f.b(c().currentTimeMillis());
                    }
                    M();
                    l lVar6 = this.c;
                    R(lVar6);
                    lVar6.o();
                    lVar = this.c;
                    R(lVar);
                } else {
                    if (map != null) {
                        list = (List) map.get("Last-Modified");
                    } else {
                        list = null;
                    }
                    if (list != null && !list.isEmpty()) {
                        str2 = (String) list.get(0);
                    } else {
                        str2 = null;
                    }
                    zd.c();
                    if (U().B(null, c3.y0)) {
                        if (map != null) {
                            list2 = (List) map.get("ETag");
                        } else {
                            list2 = null;
                        }
                        if (list2 != null && !list2.isEmpty()) {
                            str3 = (String) list2.get(0);
                        } else {
                            str3 = null;
                        }
                    } else {
                        str3 = null;
                    }
                    if (i != 404 && i != 304) {
                        k4 k4Var2 = this.a;
                        R(k4Var2);
                        if (!k4Var2.H(str, bArr, str2, str3)) {
                            lVar = this.c;
                            R(lVar);
                        } else {
                            m5VarR.l(c().currentTimeMillis());
                            l lVar7 = this.c;
                            R(lVar7);
                            lVar7.p(m5VarR);
                            if (i == 404) {
                                b().x().b("Config not found. Using empty config. appId", str);
                            } else {
                                b().v().c("Successfully fetched config. Got network response. code, size", Integer.valueOf(i), numValueOf);
                            }
                            r3Var = this.b;
                            R(r3Var);
                            if (!r3Var.m()) {
                                M();
                            } else {
                                M();
                            }
                            l lVar8 = this.c;
                            R(lVar8);
                            lVar8.o();
                            lVar = this.c;
                            R(lVar);
                        }
                    } else {
                        k4 k4Var3 = this.a;
                        R(k4Var3);
                        if (k4Var3.t(str) == null) {
                            k4 k4Var4 = this.a;
                            R(k4Var4);
                            if (!k4Var4.H(str, null, null, null)) {
                                lVar = this.c;
                                R(lVar);
                            } else {
                                m5VarR.l(c().currentTimeMillis());
                                l lVar9 = this.c;
                                R(lVar9);
                                lVar9.p(m5VarR);
                                if (i == 404) {
                                    b().x().b("Config not found. Using empty config. appId", str);
                                } else {
                                    b().v().c("Successfully fetched config. Got network response. code, size", Integer.valueOf(i), numValueOf);
                                }
                                r3Var = this.b;
                                R(r3Var);
                                if (!r3Var.m() && O()) {
                                    C();
                                } else {
                                    M();
                                }
                                l lVar10 = this.c;
                                R(lVar10);
                                lVar10.o();
                                lVar = this.c;
                                R(lVar);
                            }
                        } else {
                            m5VarR.l(c().currentTimeMillis());
                            l lVar11 = this.c;
                            R(lVar11);
                            lVar11.p(m5VarR);
                            if (i == 404) {
                                b().x().b("Config not found. Using empty config. appId", str);
                            } else {
                                b().v().c("Successfully fetched config. Got network response. code, size", Integer.valueOf(i), numValueOf);
                            }
                            r3Var = this.b;
                            R(r3Var);
                            if (!r3Var.m()) {
                                M();
                            } else {
                                M();
                            }
                            l lVar12 = this.c;
                            R(lVar12);
                            lVar12.o();
                            lVar = this.c;
                            R(lVar);
                        }
                    }
                }
                lVar.f0();
                this.s = false;
                K();
            } catch (Throwable th2) {
                l lVar13 = this.c;
                R(lVar13);
                lVar13.f0();
                throw th2;
            }
        } catch (Throwable th3) {
            this.s = false;
            K();
            throw th3;
        }
    }

    final void o(boolean z) {
        M();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x006a */
    /* JADX WARN: Code duplicated, block: B:39:0x00e8 */
    /* JADX WARN: Code duplicated, block: B:46:0x012a */
    /* JADX WARN: Code duplicated, block: B:48:0x014f */
    /* JADX WARN: Code duplicated, block: B:50:0x0153 */
    /* JADX WARN: Code duplicated, block: B:64:0x0026 */
    /* JADX WARN: Code duplicated, block: B:65:0x0099 */
    /* JADX WARN: Code duplicated, block: B:67:0x0098 */
    final void p(int i, Throwable th, byte[] bArr, String str) {
        r3 r3Var;
        l lVar;
        long jLongValue;
        a().h();
        g();
        try {
            if (bArr == null) {
                bArr = new byte[0];
            }
            List<Long> list = (List) a4.n.i(this.x);
            this.x = null;
            if (i != 200) {
                if (i == 204) {
                    i = 204;
                    if (th == null) {
                        try {
                            this.i.g.b(c().currentTimeMillis());
                            this.i.h.b(0L);
                            M();
                            b().v().c("Successful upload. Got network response. code, size", Integer.valueOf(i), Integer.valueOf(bArr.length));
                            l lVar2 = this.c;
                            R(lVar2);
                            lVar2.e0();
                            try {
                                for (Long l : list) {
                                    try {
                                        lVar = this.c;
                                        R(lVar);
                                        jLongValue = l.longValue();
                                        lVar.h();
                                        lVar.i();
                                        try {
                                            if (lVar.P().delete("queue", "rowid=?", new String[]{String.valueOf(jLongValue)}) == 1) {
                                                throw new SQLiteException("Deleted fewer rows from queue than expected");
                                            }
                                        } catch (SQLiteException e) {
                                            ((j5) lVar).a.b().r().b("Failed to delete a bundle in a queue table", e);
                                            throw e;
                                        }
                                    } catch (SQLiteException e2) {
                                        List list2 = this.y;
                                        if (list2 == null || !list2.contains(l)) {
                                            throw e2;
                                        }
                                    }
                                }
                                l lVar3 = this.c;
                                R(lVar3);
                                lVar3.o();
                                l lVar4 = this.c;
                                R(lVar4);
                                lVar4.f0();
                                this.y = null;
                                r3Var = this.b;
                                R(r3Var);
                                if (!r3Var.m()) {
                                    this.z = -1L;
                                    M();
                                } else {
                                    this.z = -1L;
                                    M();
                                }
                                this.o = 0L;
                            } catch (Throwable th2) {
                                l lVar5 = this.c;
                                R(lVar5);
                                lVar5.f0();
                                throw th2;
                            }
                        } catch (SQLiteException e3) {
                            b().r().b("Database error while trying to delete uploaded bundles", e3);
                            this.o = c().elapsedRealtime();
                            b().v().b("Disable upload, time", Long.valueOf(this.o));
                        }
                    } else {
                        b().v().c("Network upload failed. Will retry later. code, error", Integer.valueOf(i), th);
                        this.i.h.b(c().currentTimeMillis());
                        if (i != 503) {
                            this.i.f.b(c().currentTimeMillis());
                        } else {
                            this.i.f.b(c().currentTimeMillis());
                        }
                        l lVar6 = this.c;
                        R(lVar6);
                        lVar6.g0(list);
                        M();
                    }
                } else {
                    b().v().c("Network upload failed. Will retry later. code, error", Integer.valueOf(i), th);
                    this.i.h.b(c().currentTimeMillis());
                    if (i != 503) {
                        this.i.f.b(c().currentTimeMillis());
                    } else {
                        this.i.f.b(c().currentTimeMillis());
                    }
                    l lVar7 = this.c;
                    R(lVar7);
                    lVar7.g0(list);
                    M();
                }
            } else if (th == null) {
                try {
                    this.i.g.b(c().currentTimeMillis());
                    this.i.h.b(0L);
                    M();
                    b().v().c("Successful upload. Got network response. code, size", Integer.valueOf(i), Integer.valueOf(bArr.length));
                    l lVar8 = this.c;
                    R(lVar8);
                    lVar8.e0();
                    try {
                        while (r9.hasNext()) {
                            try {
                                lVar = this.c;
                                R(lVar);
                                jLongValue = l.longValue();
                                lVar.h();
                                lVar.i();
                                try {
                                    if (lVar.P().delete("queue", "rowid=?", new String[]{String.valueOf(jLongValue)}) == 1) {
                                        throw new SQLiteException("Deleted fewer rows from queue than expected");
                                    }
                                } catch (SQLiteException e4) {
                                    ((j5) lVar).a.b().r().b("Failed to delete a bundle in a queue table", e4);
                                    throw e4;
                                }
                            } catch (SQLiteException e5) {
                                List list3 = this.y;
                                if (list3 == null || !list3.contains(l)) {
                                    throw e5;
                                }
                            }
                        }
                        l lVar9 = this.c;
                        R(lVar9);
                        lVar9.o();
                        l lVar10 = this.c;
                        R(lVar10);
                        lVar10.f0();
                        this.y = null;
                        r3Var = this.b;
                        R(r3Var);
                        if (!r3Var.m() && O()) {
                            C();
                        } else {
                            this.z = -1L;
                            M();
                        }
                        this.o = 0L;
                    } catch (Throwable th3) {
                        l lVar11 = this.c;
                        R(lVar11);
                        lVar11.f0();
                        throw th3;
                    }
                } catch (SQLiteException e6) {
                    b().r().b("Database error while trying to delete uploaded bundles", e6);
                    this.o = c().elapsedRealtime();
                    b().v().b("Disable upload, time", Long.valueOf(this.o));
                }
            } else {
                b().v().c("Network upload failed. Will retry later. code, error", Integer.valueOf(i), th);
                this.i.h.b(c().currentTimeMillis());
                if (i != 503 || i == 429) {
                    this.i.f.b(c().currentTimeMillis());
                }
                l lVar12 = this.c;
                R(lVar12);
                lVar12.g0(list);
                M();
            }
            this.t = false;
            K();
        } catch (Throwable th4) {
            this.t = false;
            K();
            throw th4;
        }
    }

    final void t(d dVar, t9 t9Var) {
        Bundle bundleI;
        a4.n.i(dVar);
        a4.n.e(dVar.a);
        a4.n.i(dVar.c);
        a4.n.e(dVar.c.b);
        a().h();
        g();
        if (!Q(t9Var)) {
            return;
        }
        if (t9Var.h) {
            l lVar = this.c;
            R(lVar);
            lVar.e0();
            try {
                S(t9Var);
                String str = (String) a4.n.i(dVar.a);
                l lVar2 = this.c;
                R(lVar2);
                d dVarS = lVar2.S(str, dVar.c.b);
                if (dVarS != null) {
                    b().q().c("Removing conditional user property", dVar.a, this.l.D().f(dVar.c.b));
                    l lVar3 = this.c;
                    R(lVar3);
                    lVar3.J(str, dVar.c.b);
                    if (dVarS.e) {
                        l lVar4 = this.c;
                        R(lVar4);
                        lVar4.m(str, dVar.c.b);
                    }
                    v vVar = dVar.k;
                    if (vVar != null) {
                        t tVar = vVar.b;
                        if (tVar != null) {
                            bundleI = tVar.i();
                        } else {
                            bundleI = null;
                        }
                        D((v) a4.n.i(h0().w0(str, ((v) a4.n.i(dVar.k)).a, bundleI, dVarS.b, dVar.k.d, true, true)), t9Var);
                    }
                } else {
                    b().w().c("Conditional user property doesn't exist", m3.z(dVar.a), this.l.D().f(dVar.c.b));
                }
                l lVar5 = this.c;
                R(lVar5);
                lVar5.o();
                return;
            } finally {
                l lVar6 = this.c;
                R(lVar6);
                lVar6.f0();
            }
        }
        S(t9Var);
    }

    final void u(k9 k9Var, t9 t9Var) {
        long j;
        a().h();
        g();
        if (!Q(t9Var)) {
            return;
        }
        if (!t9Var.h) {
            S(t9Var);
            return;
        }
        if ("_npa".equals(k9Var.b) && t9Var.r != null) {
            b().q().a("Falling back to manifest metadata value for ad personalization");
            long jCurrentTimeMillis = c().currentTimeMillis();
            if (true != t9Var.r.booleanValue()) {
                j = 0;
            } else {
                j = 1;
            }
            B(new k9("_npa", jCurrentTimeMillis, Long.valueOf(j), "auto"), t9Var);
            return;
        }
        b().q().b("Removing user property", this.l.D().f(k9Var.b));
        l lVar = this.c;
        R(lVar);
        lVar.e0();
        try {
            S(t9Var);
            if ("_id".equals(k9Var.b)) {
                l lVar2 = this.c;
                R(lVar2);
                lVar2.m((String) a4.n.i(t9Var.a), "_lair");
            }
            l lVar3 = this.c;
            R(lVar3);
            lVar3.m((String) a4.n.i(t9Var.a), k9Var.b);
            l lVar4 = this.c;
            R(lVar4);
            lVar4.o();
            b().q().b("User property removed", this.l.D().f(k9Var.b));
        } finally {
            l lVar5 = this.c;
            R(lVar5);
            lVar5.f0();
        }
    }

    public final void w(String str, u6 u6Var) {
        a().h();
        String str2 = this.D;
        if (str2 != null && !str2.equals(str) && u6Var == null) {
            return;
        }
        this.D = str;
        this.C = u6Var;
    }

    protected final void x() {
        a().h();
        l lVar = this.c;
        R(lVar);
        lVar.h0();
        if (this.i.g.a() == 0) {
            this.i.g.b(c().currentTimeMillis());
        }
        M();
    }

    final void z(d dVar, t9 t9Var) {
        a4.n.i(dVar);
        a4.n.e(dVar.a);
        a4.n.i(dVar.b);
        a4.n.i(dVar.c);
        a4.n.e(dVar.c.b);
        a().h();
        g();
        if (!Q(t9Var)) {
            return;
        }
        if (!t9Var.h) {
            S(t9Var);
            return;
        }
        d dVar2 = new d(dVar);
        boolean z = false;
        dVar2.e = false;
        l lVar = this.c;
        R(lVar);
        lVar.e0();
        try {
            l lVar2 = this.c;
            R(lVar2);
            d dVarS = lVar2.S((String) a4.n.i(dVar2.a), dVar2.c.b);
            if (dVarS != null && !dVarS.b.equals(dVar2.b)) {
                b().w().d("Updating a conditional user property with different origin. name, origin, origin (from DB)", this.l.D().f(dVar2.c.b), dVar2.b, dVarS.b);
            }
            if (dVarS != null && dVarS.e) {
                dVar2.b = dVarS.b;
                dVar2.d = dVarS.d;
                dVar2.h = dVarS.h;
                dVar2.f = dVarS.f;
                dVar2.i = dVarS.i;
                dVar2.e = true;
                k9 k9Var = dVar2.c;
                dVar2.c = new k9(k9Var.b, dVarS.c.c, k9Var.f(), dVarS.c.f);
            } else if (TextUtils.isEmpty(dVar2.f)) {
                k9 k9Var2 = dVar2.c;
                dVar2.c = new k9(k9Var2.b, dVar2.d, k9Var2.f(), dVar2.c.f);
                dVar2.e = true;
                z = true;
            }
            if (dVar2.e) {
                k9 k9Var3 = dVar2.c;
                m9 m9Var = new m9((String) a4.n.i(dVar2.a), dVar2.b, k9Var3.b, k9Var3.c, a4.n.i(k9Var3.f()));
                l lVar3 = this.c;
                R(lVar3);
                if (lVar3.x(m9Var)) {
                    b().q().d("User property updated immediately", dVar2.a, this.l.D().f(m9Var.c), m9Var.e);
                } else {
                    b().r().d("(2)Too many active user properties, ignoring", m3.z(dVar2.a), this.l.D().f(m9Var.c), m9Var.e);
                }
                if (z && dVar2.i != null) {
                    D(new v(dVar2.i, dVar2.d), t9Var);
                }
            }
            l lVar4 = this.c;
            R(lVar4);
            if (lVar4.w(dVar2)) {
                b().q().d("Conditional property added", dVar2.a, this.l.D().f(dVar2.c.b), dVar2.c.f());
            } else {
                b().r().d("Too many conditional properties, ignoring", m3.z(dVar2.a), this.l.D().f(dVar2.c.b), dVar2.c.f());
            }
            l lVar5 = this.c;
            R(lVar5);
            lVar5.o();
        } finally {
            l lVar6 = this.c;
            R(lVar6);
            lVar6.f0();
        }
    }
}
