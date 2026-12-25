package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import java.io.ByteArrayInputStream;
import java.math.BigInteger;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicLong;
import javax.security.auth.x500.X500Principal;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class o9 extends k5 {
    private static final String[] g = {"firebase_", "google_", "ga_"};
    private static final String[] h = {"_err"};
    private SecureRandom c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicLong f127d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f128e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Integer f129f;

    private final Object g0(int i, Object obj, boolean z, boolean z2) {
        if (obj == null) {
            return null;
        }
        if ((obj instanceof Long) || (obj instanceof Double)) {
            return obj;
        }
        if (obj instanceof Integer) {
            return Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Byte) {
            return Long.valueOf(((Byte) obj).byteValue());
        }
        if (obj instanceof Short) {
            return Long.valueOf(((Short) obj).shortValue());
        }
        if (obj instanceof Boolean) {
            return Long.valueOf(true != ((Boolean) obj).booleanValue() ? 0L : 1L);
        }
        if (obj instanceof Float) {
            return Double.valueOf(((Float) obj).doubleValue());
        }
        if ((obj instanceof String) || (obj instanceof Character) || (obj instanceof CharSequence)) {
            return r(obj.toString(), i, z);
        }
        if (!z2 || (!(obj instanceof Bundle[]) && !(obj instanceof Parcelable[]))) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Parcelable parcelable : (Parcelable[]) obj) {
            if (parcelable instanceof Bundle) {
                Bundle bundleU0 = u0((Bundle) parcelable);
                if (!bundleU0.isEmpty()) {
                    arrayList.add(bundleU0);
                }
            }
        }
        return arrayList.toArray(new Bundle[arrayList.size()]);
    }

    private static boolean i0(Context context, String str) {
        ServiceInfo serviceInfo;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (serviceInfo = packageManager.getServiceInfo(new ComponentName(context, str), 0)) == null || !serviceInfo.enabled) {
                return false;
            }
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    static MessageDigest t() {
        for (int i = 0; i < 2; i++) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                if (messageDigest != null) {
                    return messageDigest;
                }
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        return null;
    }

    final boolean M(String str, int i, String str2) {
        if (str2 == null) {
            ((j5) this).a.b().s().b("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.codePointCount(0, str2.length()) <= i) {
            return true;
        }
        ((j5) this).a.b().s().d("Name is too long. Type, maximum supported length, name", str, Integer.valueOf(i), str2);
        return false;
    }

    final boolean N(String str, String[] strArr, String[] strArr2, String str2) {
        if (str2 == null) {
            ((j5) this).a.b().s().b("Name is required and can't be null. Type", str);
            return false;
        }
        a4.n.i(str2);
        String[] strArr3 = g;
        for (int i = 0; i < 3; i++) {
            if (str2.startsWith(strArr3[i])) {
                ((j5) this).a.b().s().c("Name starts with reserved prefix. Type, name", str, str2);
                return false;
            }
        }
        if (strArr == null || !h0(str2, strArr)) {
            return true;
        }
        if (strArr2 != null && h0(str2, strArr2)) {
            return true;
        }
        ((j5) this).a.b().s().c("Name is reserved. Type, name", str, str2);
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00af */
    final int O(String str, String str2, String str3, Object obj, Bundle bundle, List list, boolean z, boolean z2) {
        int i;
        int i2;
        int size;
        h();
        if (!U(obj)) {
            i = 0;
        } else {
            if (!z2) {
                return 21;
            }
            if (!h0(str3, r4.r.c)) {
                return 20;
            }
            b8 b8VarL = ((j5) this).a.L();
            b8VarL.h();
            b8VarL.i();
            if (b8VarL.B() && ((j5) b8VarL).a.N().o0() < 200900) {
                return 25;
            }
            ((j5) this).a.z();
            boolean z3 = obj instanceof Parcelable[];
            if (z3) {
                size = ((Parcelable[]) obj).length;
            } else if (obj instanceof ArrayList) {
                size = ((ArrayList) obj).size();
            } else {
                i = 0;
            }
            if (size > 200) {
                ((j5) this).a.b().x().d("Parameter array is too long; discarded. Value kind, name, array length", "param", str3, Integer.valueOf(size));
                ((j5) this).a.z();
                if (z3) {
                    Parcelable[] parcelableArr = (Parcelable[]) obj;
                    if (parcelableArr.length > 200) {
                        bundle.putParcelableArray(str3, (Parcelable[]) Arrays.copyOf(parcelableArr, 200));
                    }
                } else if (obj instanceof ArrayList) {
                    ArrayList arrayList = (ArrayList) obj;
                    if (arrayList.size() > 200) {
                        bundle.putParcelableArrayList(str3, new ArrayList<>(arrayList.subList(0, 200)));
                    }
                }
                i = 17;
            } else {
                i = 0;
            }
        }
        if (W(str2) || W(str3)) {
            ((j5) this).a.z();
            i2 = 256;
        } else {
            ((j5) this).a.z();
            i2 = 100;
        }
        if (P("param", str3, i2, obj)) {
            return i;
        }
        if (!z2) {
            return 4;
        }
        if (obj instanceof Bundle) {
            K(str, str2, str3, (Bundle) obj, list, z);
        } else if (obj instanceof Parcelable[]) {
            for (Parcelable parcelable : (Parcelable[]) obj) {
                if (!(parcelable instanceof Bundle)) {
                    ((j5) this).a.b().x().c("All Parcelable[] elements must be of type Bundle. Value type, name", parcelable.getClass(), str3);
                    return 4;
                }
                K(str, str2, str3, (Bundle) parcelable, list, z);
            }
        } else {
            if (!(obj instanceof ArrayList)) {
                return 4;
            }
            ArrayList arrayList2 = (ArrayList) obj;
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                Object obj2 = arrayList2.get(i3);
                if (!(obj2 instanceof Bundle)) {
                    ((j5) this).a.b().x().c("All ArrayList elements must be of type Bundle. Value type, name", obj2 != null ? obj2.getClass() : "null", str3);
                    return 4;
                }
                K(str, str2, str3, (Bundle) obj2, list, z);
            }
        }
        return i;
    }

    final boolean P(String str, String str2, int i, Object obj) {
        if (obj != null && !(obj instanceof Long) && !(obj instanceof Float) && !(obj instanceof Integer) && !(obj instanceof Byte) && !(obj instanceof Short) && !(obj instanceof Boolean) && !(obj instanceof Double)) {
            if (!(obj instanceof String) && !(obj instanceof Character) && !(obj instanceof CharSequence)) {
                return false;
            }
            String string = obj.toString();
            if (string.codePointCount(0, string.length()) > i) {
                ((j5) this).a.b().x().d("Value is too long; discarded. Value kind, name, value length", str, str2, Integer.valueOf(string.length()));
                return false;
            }
        }
        return true;
    }

    final boolean Q(String str, String str2) {
        if (str2 == null) {
            ((j5) this).a.b().s().b("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.length() == 0) {
            ((j5) this).a.b().s().b("Name is required and can't be empty. Type", str);
            return false;
        }
        int iCodePointAt = str2.codePointAt(0);
        if (!Character.isLetter(iCodePointAt)) {
            if (iCodePointAt != 95) {
                ((j5) this).a.b().s().c("Name must start with a letter or _ (underscore). Type, name", str, str2);
                return false;
            }
            iCodePointAt = 95;
        }
        int length = str2.length();
        int iCharCount = Character.charCount(iCodePointAt);
        while (iCharCount < length) {
            int iCodePointAt2 = str2.codePointAt(iCharCount);
            if (iCodePointAt2 != 95 && !Character.isLetterOrDigit(iCodePointAt2)) {
                ((j5) this).a.b().s().c("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt2);
        }
        return true;
    }

    final boolean R(String str, String str2) {
        if (str2 == null) {
            ((j5) this).a.b().s().b("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.length() == 0) {
            ((j5) this).a.b().s().b("Name is required and can't be empty. Type", str);
            return false;
        }
        int iCodePointAt = str2.codePointAt(0);
        if (!Character.isLetter(iCodePointAt)) {
            ((j5) this).a.b().s().c("Name must start with a letter. Type, name", str, str2);
            return false;
        }
        int length = str2.length();
        int iCharCount = Character.charCount(iCodePointAt);
        while (iCharCount < length) {
            int iCodePointAt2 = str2.codePointAt(iCharCount);
            if (iCodePointAt2 != 95 && !Character.isLetterOrDigit(iCodePointAt2)) {
                ((j5) this).a.b().s().c("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt2);
        }
        return true;
    }

    protected final boolean j() {
        return true;
    }

    public final String r(String str, int i, boolean z) {
        if (str == null) {
            return null;
        }
        if (str.codePointCount(0, str.length()) <= i) {
            return str;
        }
        if (z) {
            return String.valueOf(str.substring(0, str.offsetByCodePoints(0, i))).concat("...");
        }
        return null;
    }

    public final long s0(long j, long j2) {
        return (j + (j2 * 60000)) / 86400000;
    }

    final Bundle t0(Uri uri) {
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        String queryParameter4;
        String queryParameter5;
        String queryParameter6;
        String queryParameter7;
        if (uri != null) {
            try {
                if (uri.isHierarchical()) {
                    queryParameter = uri.getQueryParameter("utm_campaign");
                    queryParameter2 = uri.getQueryParameter("utm_source");
                    queryParameter3 = uri.getQueryParameter("utm_medium");
                    queryParameter4 = uri.getQueryParameter("gclid");
                    queryParameter5 = uri.getQueryParameter("utm_id");
                    queryParameter6 = uri.getQueryParameter("dclid");
                    queryParameter7 = uri.getQueryParameter("srsltid");
                } else {
                    queryParameter = null;
                    queryParameter2 = null;
                    queryParameter3 = null;
                    queryParameter4 = null;
                    queryParameter5 = null;
                    queryParameter6 = null;
                    queryParameter7 = null;
                }
                if (TextUtils.isEmpty(queryParameter) && TextUtils.isEmpty(queryParameter2) && TextUtils.isEmpty(queryParameter3) && TextUtils.isEmpty(queryParameter4) && TextUtils.isEmpty(queryParameter5) && TextUtils.isEmpty(queryParameter6) && TextUtils.isEmpty(queryParameter7)) {
                    return null;
                }
                Bundle bundle = new Bundle();
                if (!TextUtils.isEmpty(queryParameter)) {
                    bundle.putString("campaign", queryParameter);
                }
                if (!TextUtils.isEmpty(queryParameter2)) {
                    bundle.putString("source", queryParameter2);
                }
                if (!TextUtils.isEmpty(queryParameter3)) {
                    bundle.putString("medium", queryParameter3);
                }
                if (!TextUtils.isEmpty(queryParameter4)) {
                    bundle.putString("gclid", queryParameter4);
                }
                String queryParameter8 = uri.getQueryParameter("utm_term");
                if (!TextUtils.isEmpty(queryParameter8)) {
                    bundle.putString("term", queryParameter8);
                }
                String queryParameter9 = uri.getQueryParameter("utm_content");
                if (!TextUtils.isEmpty(queryParameter9)) {
                    bundle.putString("content", queryParameter9);
                }
                String queryParameter10 = uri.getQueryParameter("aclid");
                if (!TextUtils.isEmpty(queryParameter10)) {
                    bundle.putString("aclid", queryParameter10);
                }
                String queryParameter11 = uri.getQueryParameter("cp1");
                if (!TextUtils.isEmpty(queryParameter11)) {
                    bundle.putString("cp1", queryParameter11);
                }
                String queryParameter12 = uri.getQueryParameter("anid");
                if (!TextUtils.isEmpty(queryParameter12)) {
                    bundle.putString("anid", queryParameter12);
                }
                if (!TextUtils.isEmpty(queryParameter5)) {
                    bundle.putString("campaign_id", queryParameter5);
                }
                if (!TextUtils.isEmpty(queryParameter6)) {
                    bundle.putString("dclid", queryParameter6);
                }
                String queryParameter13 = uri.getQueryParameter("utm_source_platform");
                if (!TextUtils.isEmpty(queryParameter13)) {
                    bundle.putString("source_platform", queryParameter13);
                }
                String queryParameter14 = uri.getQueryParameter("utm_creative_format");
                if (!TextUtils.isEmpty(queryParameter14)) {
                    bundle.putString("creative_format", queryParameter14);
                }
                String queryParameter15 = uri.getQueryParameter("utm_marketing_tactic");
                if (!TextUtils.isEmpty(queryParameter15)) {
                    bundle.putString("marketing_tactic", queryParameter15);
                }
                if (!TextUtils.isEmpty(queryParameter7)) {
                    bundle.putString("srsltid", queryParameter7);
                }
                return bundle;
            } catch (UnsupportedOperationException e8) {
                ((j5) this).a.b().w().b("Install referrer url isn't a hierarchical URI", e8);
            }
        }
        return null;
    }

    public static boolean a0(String str) {
        return !h[0].equals(str);
    }

    static final boolean d0(Bundle bundle, int i) {
        if (bundle.getLong("_err") != 0) {
            return false;
        }
        bundle.putLong("_err", i);
        return true;
    }

    private final int f0(String str) {
        if ("_ldl".equals(str)) {
            ((j5) this).a.z();
            return 2048;
        }
        if ("_id".equals(str)) {
            ((j5) this).a.z();
            return 256;
        }
        if ("_lgclid".equals(str)) {
            ((j5) this).a.z();
            return 100;
        }
        ((j5) this).a.z();
        return 36;
    }

    public static ArrayList v(List list) {
        if (list == null) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            Bundle bundle = new Bundle();
            bundle.putString("app_id", dVar.a);
            bundle.putString("origin", dVar.b);
            bundle.putLong("creation_timestamp", dVar.f48d);
            bundle.putString("name", dVar.c.b);
            r4.p.b(bundle, a4.n.i(dVar.c.f()));
            bundle.putBoolean("active", dVar.f49e);
            String str = dVar.f50f;
            if (str != null) {
                bundle.putString("trigger_event_name", str);
            }
            v vVar = dVar.g;
            if (vVar != null) {
                bundle.putString("timed_out_event_name", vVar.a);
                t tVar = vVar.b;
                if (tVar != null) {
                    bundle.putBundle("timed_out_event_params", tVar.i());
                }
            }
            bundle.putLong("trigger_timeout", dVar.h);
            v vVar2 = dVar.i;
            if (vVar2 != null) {
                bundle.putString("triggered_event_name", vVar2.a);
                t tVar2 = vVar2.b;
                if (tVar2 != null) {
                    bundle.putBundle("triggered_event_params", tVar2.i());
                }
            }
            bundle.putLong("triggered_timestamp", dVar.c.c);
            bundle.putLong("time_to_live", dVar.j);
            v vVar3 = dVar.f51k;
            if (vVar3 != null) {
                bundle.putString("expired_event_name", vVar3.a);
                t tVar3 = vVar3.b;
                if (tVar3 != null) {
                    bundle.putBundle("expired_event_params", tVar3.i());
                }
            }
            arrayList.add(bundle);
        }
        return arrayList;
    }

    public static void y(u6 u6Var, Bundle bundle, boolean z) {
        if (bundle != null && u6Var != null) {
            if (!bundle.containsKey("_sc") || z) {
                String str = u6Var.a;
                if (str != null) {
                    bundle.putString("_sn", str);
                } else {
                    bundle.remove("_sn");
                }
                String str2 = u6Var.b;
                if (str2 != null) {
                    bundle.putString("_sc", str2);
                } else {
                    bundle.remove("_sc");
                }
                bundle.putLong("_si", u6Var.c);
                return;
            }
            z = false;
        }
        if (bundle != null && u6Var == null && z) {
            bundle.remove("_sn");
            bundle.remove("_sc");
            bundle.remove("_si");
        }
    }

    final void A(n3 n3Var, int i) {
        int i2 = 0;
        for (String str : new TreeSet(n3Var.f112d.keySet())) {
            if (X(str) && (i2 = i2 + 1) > i) {
                ((j5) this).a.b().s().c("Event can't contain more than " + i + " params", ((j5) this).a.D().d(n3Var.a), ((j5) this).a.D().b(n3Var.f112d));
                d0(n3Var.f112d, 5);
                n3Var.f112d.remove(str);
            }
        }
    }

    final void B(n9 n9Var, String str, int i, String str2, String str3, int i2) {
        Bundle bundle = new Bundle();
        d0(bundle, i);
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            bundle.putString(str2, str3);
        }
        if (i == 6 || i == 7 || i == 2) {
            bundle.putLong("_el", i2);
        }
        n9Var.a(str, "_err", bundle);
    }

    final void C(Bundle bundle, String str, Object obj) {
        if (bundle == null) {
            return;
        }
        if (obj instanceof Long) {
            bundle.putLong(str, ((Long) obj).longValue());
            return;
        }
        if (obj instanceof String) {
            bundle.putString(str, String.valueOf(obj));
            return;
        }
        if (obj instanceof Double) {
            bundle.putDouble(str, ((Double) obj).doubleValue());
        } else if (obj instanceof Bundle[]) {
            bundle.putParcelableArray(str, (Bundle[]) obj);
        } else if (str != null) {
            ((j5) this).a.b().x().c("Not putting event parameter. Invalid value type. name, type", ((j5) this).a.D().e(str), obj != null ? obj.getClass().getSimpleName() : null);
        }
    }

    public final void D(com.google.android.gms.internal.measurement.k1 k1Var, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("r", z);
        try {
            k1Var.a(bundle);
        } catch (RemoteException e8) {
            ((j5) this).a.b().w().b("Error returning boolean value to wrapper", e8);
        }
    }

    public final void E(com.google.android.gms.internal.measurement.k1 k1Var, ArrayList arrayList) {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("r", arrayList);
        try {
            k1Var.a(bundle);
        } catch (RemoteException e8) {
            ((j5) this).a.b().w().b("Error returning bundle list to wrapper", e8);
        }
    }

    public final void G(com.google.android.gms.internal.measurement.k1 k1Var, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("r", bArr);
        try {
            k1Var.a(bundle);
        } catch (RemoteException e8) {
            ((j5) this).a.b().w().b("Error returning byte array to wrapper", e8);
        }
    }

    public final void H(com.google.android.gms.internal.measurement.k1 k1Var, int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("r", i);
        try {
            k1Var.a(bundle);
        } catch (RemoteException e8) {
            ((j5) this).a.b().w().b("Error returning int value to wrapper", e8);
        }
    }

    public final void I(com.google.android.gms.internal.measurement.k1 k1Var, long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("r", j);
        try {
            k1Var.a(bundle);
        } catch (RemoteException e8) {
            ((j5) this).a.b().w().b("Error returning long value to wrapper", e8);
        }
    }

    public final void J(com.google.android.gms.internal.measurement.k1 k1Var, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("r", str);
        try {
            k1Var.a(bundle);
        } catch (RemoteException e8) {
            ((j5) this).a.b().w().b("Error returning string value to wrapper", e8);
        }
    }

    final void K(String str, String str2, String str3, Bundle bundle, List list, boolean z) {
        int i;
        int iO;
        if (bundle == null) {
            return;
        }
        ((j5) this).a.z();
        int i2 = 0;
        for (String str4 : new TreeSet(bundle.keySet())) {
            if (list == null || !list.contains(str4)) {
                int iM0 = !z ? m0(str4) : 0;
                if (iM0 == 0) {
                    iM0 = l0(str4);
                }
                i = iM0;
            } else {
                i = 0;
            }
            if (i != 0) {
                x(bundle, i, str4, str4, i == 3 ? str4 : null);
                bundle.remove(str4);
            } else {
                if (U(bundle.get(str4))) {
                    ((j5) this).a.b().x().d("Nested Bundle parameters are not allowed; discarded. event name, param name, child param name", str2, str3, str4);
                    iO = 22;
                } else {
                    iO = O(str, str2, str4, bundle.get(str4), bundle, list, z, false);
                }
                if (iO != 0 && !"_ev".equals(str4)) {
                    x(bundle, iO, str4, str4, bundle.get(str4));
                    bundle.remove(str4);
                } else if (X(str4) && !h0(str4, r4.r.d) && (i2 = i2 + 1) > 0) {
                    ((j5) this).a.b().s().c("Item cannot contain custom parameters", ((j5) this).a.D().d(str2), ((j5) this).a.D().b(bundle));
                    d0(bundle, 23);
                    bundle.remove(str4);
                }
            }
        }
    }

    final boolean U(Object obj) {
        return (obj instanceof Parcelable[]) || (obj instanceof ArrayList) || (obj instanceof Bundle);
    }

    final boolean V(Context context, String str) {
        Signature[] signatureArr;
        X500Principal x500Principal = new X500Principal("CN=Android Debug,O=Android,C=US");
        try {
            PackageInfo packageInfoE = g4.e.a(context).e(str, 64);
            if (packageInfoE == null || (signatureArr = packageInfoE.signatures) == null || signatureArr.length <= 0) {
                return true;
            }
            return ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(signatureArr[0].toByteArray()))).getSubjectX500Principal().equals(x500Principal);
        } catch (PackageManager.NameNotFoundException e8) {
            ((j5) this).a.b().r().b("Package name not found", e8);
            return true;
        } catch (CertificateException e9) {
            ((j5) this).a.b().r().b("Error obtaining certificate", e9);
            return true;
        }
    }

    final byte[] c0(Parcelable parcelable) {
        if (parcelable == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelable.writeToParcel(parcelObtain, 0);
            return parcelObtain.marshall();
        } finally {
            parcelObtain.recycle();
        }
    }

    final int j0(String str, Object obj) {
        return "_ldl".equals(str) ? P("user property referrer", str, f0(str), obj) : P("user property", str, f0(str), obj) ? 0 : 7;
    }

    final int k0(String str) {
        if (!Q("event", str)) {
            return 2;
        }
        if (!N("event", r4.q.a, r4.q.b, str)) {
            return 13;
        }
        ((j5) this).a.z();
        return !M("event", 40, str) ? 2 : 0;
    }

    final int l0(String str) {
        if (!Q("event param", str)) {
            return 3;
        }
        if (!N("event param", null, null, str)) {
            return 14;
        }
        ((j5) this).a.z();
        return !M("event param", 40, str) ? 3 : 0;
    }

    final int m0(String str) {
        if (!R("event param", str)) {
            return 3;
        }
        if (!N("event param", null, null, str)) {
            return 14;
        }
        ((j5) this).a.z();
        return !M("event param", 40, str) ? 3 : 0;
    }

    final int n0(String str) {
        if (!Q("user property", str)) {
            return 6;
        }
        if (!N("user property", r4.s.a, null, str)) {
            return 15;
        }
        ((j5) this).a.z();
        return !M("user property", 24, str) ? 6 : 0;
    }

    final Object o(String str, Object obj) {
        int i = 256;
        if ("_ev".equals(str)) {
            ((j5) this).a.z();
            return g0(256, obj, true, true);
        }
        if (W(str)) {
            ((j5) this).a.z();
        } else {
            ((j5) this).a.z();
            i = 100;
        }
        return g0(i, obj, false, true);
    }

    @EnsuresNonNull({"this.apkVersion"})
    public final int o0() {
        if (this.f129f == null) {
            this.f129f = Integer.valueOf(x3.j.f().a(((j5) this).a.f()) / 1000);
        }
        return this.f129f.intValue();
    }

    final Object p(String str, Object obj) {
        return "_ldl".equals(str) ? g0(f0(str), obj, true, false) : g0(f0(str), obj, false, false);
    }

    final String q() {
        byte[] bArr = new byte[16];
        u().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
    }

    public final long r0() {
        long andIncrement;
        long j;
        if (this.f127d.get() != 0) {
            synchronized (this.f127d) {
                this.f127d.compareAndSet(-1L, 1L);
                andIncrement = this.f127d.getAndIncrement();
            }
            return andIncrement;
        }
        synchronized (this.f127d) {
            long jNextLong = new Random(System.nanoTime() ^ ((j5) this).a.c().currentTimeMillis()).nextLong();
            int i = this.f128e + 1;
            this.f128e = i;
            j = jNextLong + ((long) i);
        }
        return j;
    }

    final Bundle u0(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            for (String str : bundle.keySet()) {
                Object objO = o(str, bundle.get(str));
                if (objO == null) {
                    ((j5) this).a.b().x().b("Param value can't be null", ((j5) this).a.D().e(str));
                } else {
                    C(bundle2, str, objO);
                }
            }
        }
        return bundle2;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00c3 */
    /* JADX WARN: Code duplicated, block: B:41:0x00c7 */
    /* JADX WARN: Code duplicated, block: B:51:0x0109 */
    /* JADX WARN: Instruction removed from duplicated block: B:41:0x00c7, please report this as an issue */
    final Bundle v0(String str, String str2, Bundle bundle, List list, boolean z) {
        int i;
        int i2;
        String str3;
        int i3;
        boolean zH0 = h0(str2, r4.q.d);
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = new Bundle(bundle);
        int iM = ((j5) this).a.z().m();
        int i4 = 0;
        for (String str4 : new TreeSet(bundle.keySet())) {
            if (list == null || !list.contains(str4)) {
                int iM0 = !z ? m0(str4) : 0;
                if (iM0 == 0) {
                    iM0 = l0(str4);
                }
                i = iM0;
            } else {
                i = 0;
            }
            if (i != 0) {
                x(bundle2, i, str4, str4, i == 3 ? str4 : null);
                bundle2.remove(str4);
                i2 = iM;
            } else {
                i2 = iM;
                int iO = O(str, str2, str4, bundle.get(str4), bundle2, list, z, zH0);
                if (iO == 17) {
                    x(bundle2, 17, str4, str4, Boolean.FALSE);
                } else {
                    if (iO != 0) {
                        str3 = str4;
                        if (!"_ev".equals(str3)) {
                            x(bundle2, iO, iO == 21 ? str2 : str3, str3, bundle.get(str3));
                            bundle2.remove(str3);
                        }
                    }
                    if (!X(str3)) {
                        i3 = i4 + 1;
                        if (i3 > i2) {
                            ((j5) this).a.b().s().c("Event can't contain more than " + i2 + " params", ((j5) this).a.D().d(str2), ((j5) this).a.D().b(bundle));
                            d0(bundle2, 5);
                            bundle2.remove(str3);
                        }
                        i4 = i3;
                    }
                }
                str3 = str4;
                if (!X(str3)) {
                    i3 = i4 + 1;
                    if (i3 > i2) {
                        ((j5) this).a.b().s().c("Event can't contain more than " + i2 + " params", ((j5) this).a.D().d(str2), ((j5) this).a.D().b(bundle));
                        d0(bundle2, 5);
                        bundle2.remove(str3);
                    }
                    i4 = i3;
                }
            }
            iM = i2;
        }
        return bundle2;
    }

    final void w(Bundle bundle, long j) {
        long j2 = bundle.getLong("_et");
        if (j2 != 0) {
            ((j5) this).a.b().w().b("Params already contained engagement", Long.valueOf(j2));
        } else {
            j2 = 0;
        }
        bundle.putLong("_et", j + j2);
    }

    final void z(Bundle bundle, Bundle bundle2) {
        if (bundle2 == null) {
            return;
        }
        for (String str : bundle2.keySet()) {
            if (!bundle.containsKey(str)) {
                ((j5) this).a.N().C(bundle, str, bundle2.get(str));
            }
        }
    }

    o9(q4 q4Var) {
        super(q4Var);
        this.f129f = null;
        this.f127d = new AtomicLong(0L);
    }

    static boolean W(String str) {
        if (!TextUtils.isEmpty(str) && str.startsWith("_")) {
            return true;
        }
        return false;
    }

    static boolean X(String str) {
        a4.n.e(str);
        if (str.charAt(0) == '_' && !str.equals("_ep")) {
            return false;
        }
        return true;
    }

    static boolean Y(Context context) {
        ActivityInfo receiverInfo;
        a4.n.i(context);
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (receiverInfo = packageManager.getReceiverInfo(new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementReceiver"), 0)) == null || !receiverInfo.enabled) {
                return false;
            }
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    static boolean Z(Context context, boolean z) {
        a4.n.i(context);
        if (Build.VERSION.SDK_INT >= 24) {
            return i0(context, "com.google.android.gms.measurement.AppMeasurementJobService");
        }
        return i0(context, "com.google.android.gms.measurement.AppMeasurementService");
    }

    static final boolean e0(String str) {
        a4.n.i(str);
        return str.matches("^(1:\\d+:android:[a-f0-9]+|ca-app-pub-.*)$");
    }

    private static boolean h0(String str, String[] strArr) {
        a4.n.i(strArr);
        for (String str2 : strArr) {
            if (r4.e0.a(str, str2)) {
                return true;
            }
        }
        return false;
    }

    static long q0(byte[] bArr) {
        boolean z;
        a4.n.i(bArr);
        int length = bArr.length;
        int i = 0;
        if (length > 0) {
            z = true;
        } else {
            z = false;
        }
        a4.n.l(z);
        long j = 0;
        for (int i2 = length - 1; i2 >= 0 && i2 >= bArr.length - 8; i2--) {
            j += (((long) bArr[i2]) & 255) << i;
            i += 8;
        }
        return j;
    }

    public final void F(com.google.android.gms.internal.measurement.k1 k1Var, Bundle bundle) {
        try {
            k1Var.a(bundle);
        } catch (RemoteException e8) {
            ((j5) this).a.b().w().b("Error returning bundle value to wrapper", e8);
        }
    }

    final boolean L(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            if (!e0(str)) {
                if (((j5) this).a.q()) {
                    ((j5) this).a.b().s().b("Invalid google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI. provided id", m3.z(str));
                }
                return false;
            }
            return true;
        }
        if (!TextUtils.isEmpty(str2)) {
            if (!e0(str2)) {
                ((j5) this).a.b().s().b("Invalid admob_app_id. Analytics disabled.", m3.z(str2));
                return false;
            }
            return true;
        }
        if (((j5) this).a.q()) {
            ((j5) this).a.b().s().a("Missing google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI");
        }
        return false;
    }

    final boolean S(String str) {
        h();
        if (g4.e.a(((j5) this).a.f()).a(str) == 0) {
            return true;
        }
        ((j5) this).a.b().q().b("Permission not granted", str);
        return false;
    }

    final boolean T(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String strU = ((j5) this).a.z().u();
        ((j5) this).a.d();
        return strU.equals(str);
    }

    final boolean b0(String str, String str2, String str3, String str4) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        boolean zIsEmpty2 = TextUtils.isEmpty(str2);
        if (!zIsEmpty && !zIsEmpty2) {
            a4.n.i(str);
            if (!str.equals(str2)) {
                return true;
            }
            return false;
        }
        if (zIsEmpty && zIsEmpty2) {
            if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
                if (!str3.equals(str4)) {
                    return true;
                }
                return false;
            }
            if (!TextUtils.isEmpty(str4)) {
                return true;
            }
            return false;
        }
        if (!zIsEmpty) {
            if (TextUtils.isEmpty(str4)) {
                return false;
            }
            if (TextUtils.isEmpty(str3) || !str3.equals(str4)) {
                return true;
            }
            return false;
        }
        if (TextUtils.isEmpty(str3) || !str3.equals(str4)) {
            return true;
        }
        return false;
    }

    protected final void i() {
        h();
        SecureRandom secureRandom = new SecureRandom();
        long jNextLong = secureRandom.nextLong();
        if (jNextLong == 0) {
            jNextLong = secureRandom.nextLong();
            if (jNextLong == 0) {
                ((j5) this).a.b().w().a("Utils falling back to Random for random id");
            }
        }
        this.f127d.set(jNextLong);
    }

    public final int p0(int i) {
        return x3.j.f().h(((j5) this).a.f(), 12451000);
    }

    public final URL s(long j, String str, String str2, long j2) {
        try {
            a4.n.e(str2);
            a4.n.e(str);
            String strConcat = String.format("https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=%s&rdid=%s&bundleid=%s&retry=%s", String.format("v%s.%s", 73000L, Integer.valueOf(o0())), str2, str, Long.valueOf(j2));
            if (str.equals(((j5) this).a.z().v())) {
                strConcat = strConcat.concat("&ddl_test=1");
            }
            return new URL(strConcat);
        } catch (IllegalArgumentException | MalformedURLException e8) {
            ((j5) this).a.b().r().b("Failed to create BOW URL for Deferred Deep Link. exception", e8.getMessage());
            return null;
        }
    }

    @EnsuresNonNull({"this.secureRandom"})
    final SecureRandom u() {
        h();
        if (this.c == null) {
            this.c = new SecureRandom();
        }
        return this.c;
    }

    final v w0(String str, String str2, Bundle bundle, String str3, long j, boolean z, boolean z2) {
        Bundle bundle2;
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        if (k0(str2) == 0) {
            if (bundle != null) {
                bundle2 = new Bundle(bundle);
            } else {
                bundle2 = new Bundle();
            }
            Bundle bundle3 = bundle2;
            bundle3.putString("_o", str3);
            Bundle bundleV0 = v0(str, str2, bundle3, e4.e.b("_o"), true);
            if (z) {
                bundleV0 = u0(bundleV0);
            }
            a4.n.i(bundleV0);
            return new v(str2, new t(bundleV0), str3, j);
        }
        ((j5) this).a.b().r().b("Invalid conditional property event name", ((j5) this).a.D().f(str2));
        throw new IllegalArgumentException();
    }

    final void x(Bundle bundle, int i, String str, String str2, Object obj) {
        if (d0(bundle, i)) {
            ((j5) this).a.z();
            bundle.putString("_ev", r(str, 40, true));
            if (obj != null) {
                a4.n.i(bundle);
                if ((obj instanceof String) || (obj instanceof CharSequence)) {
                    bundle.putLong("_el", obj.toString().length());
                }
            }
        }
    }
}
