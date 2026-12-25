package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.ce;
import com.google.android.gms.internal.measurement.ka;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class j9 extends w8 {
    private static final void r(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("  ");
        }
    }

    static int w(com.google.android.gms.internal.measurement.y4 y4Var, String str) {
        if (y4Var != null) {
            for (int i = 0; i < y4Var.q0(); i++) {
                if (str.equals(y4Var.k0(i).D())) {
                    return i;
                }
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.measurement.internal.w8
    protected final boolean l() {
        return false;
    }

    final Parcelable z(byte[] bArr, Parcelable.Creator creator) {
        if (bArr == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.unmarshall(bArr, 0, bArr.length);
            parcelObtain.setDataPosition(0);
            return (Parcelable) creator.createFromParcel(parcelObtain);
        } catch (b4.b.a unused) {
            ((j5) this).a.b().r().a("Failed to load parcelable from buffer");
            return null;
        } finally {
            parcelObtain.recycle();
        }
    }

    static boolean N(String str) {
        return str != null && str.matches("([+-])?([0-9]+\\.?[0-9]*|[0-9]*\\.?[0-9]+)") && str.length() <= 310;
    }

    private final void p(StringBuilder sb, int i, List list) {
        if (list == null) {
            return;
        }
        int i2 = i + 1;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.google.android.gms.internal.measurement.s4 s4Var = (com.google.android.gms.internal.measurement.s4) it.next();
            if (s4Var != null) {
                r(sb, i2);
                sb.append("param {\n");
                u(sb, i2, "name", s4Var.W() ? ((j5) this).a.D().e(s4Var.F()) : null);
                u(sb, i2, "string_value", s4Var.X() ? s4Var.G() : null);
                u(sb, i2, "int_value", s4Var.V() ? Long.valueOf(s4Var.B()) : null);
                u(sb, i2, "double_value", s4Var.T() ? Double.valueOf(s4Var.y()) : null);
                if (s4Var.A() > 0) {
                    p(sb, i2, s4Var.H());
                }
                r(sb, i2);
                sb.append("}\n");
            }
        }
    }

    private final void q(StringBuilder sb, int i, com.google.android.gms.internal.measurement.g3 g3Var) {
        String str;
        if (g3Var == null) {
            return;
        }
        r(sb, i);
        sb.append("filter {\n");
        if (g3Var.G()) {
            u(sb, i, "complement", Boolean.valueOf(g3Var.F()));
        }
        if (g3Var.I()) {
            u(sb, i, "param_name", ((j5) this).a.D().e(g3Var.C()));
        }
        if (g3Var.J()) {
            int i2 = i + 1;
            com.google.android.gms.internal.measurement.s3 s3VarB = g3Var.B();
            if (s3VarB != null) {
                r(sb, i2);
                sb.append("string_filter {\n");
                if (s3VarB.H()) {
                    switch (s3VarB.I()) {
                        case 1:
                            str = "UNKNOWN_MATCH_TYPE";
                            break;
                        case 2:
                            str = "REGEXP";
                            break;
                        case 3:
                            str = "BEGINS_WITH";
                            break;
                        case 4:
                            str = "ENDS_WITH";
                            break;
                        case 5:
                            str = "PARTIAL";
                            break;
                        case 6:
                            str = "EXACT";
                            break;
                        default:
                            str = "IN_LIST";
                            break;
                    }
                    u(sb, i2, "match_type", str);
                }
                if (s3VarB.G()) {
                    u(sb, i2, "expression", s3VarB.B());
                }
                if (s3VarB.F()) {
                    u(sb, i2, "case_sensitive", Boolean.valueOf(s3VarB.D()));
                }
                if (s3VarB.y() > 0) {
                    r(sb, i2 + 1);
                    sb.append("expression_list {\n");
                    for (String str2 : s3VarB.C()) {
                        r(sb, i2 + 2);
                        sb.append(str2);
                        sb.append("\n");
                    }
                    sb.append("}\n");
                }
                r(sb, i2);
                sb.append("}\n");
            }
        }
        if (g3Var.H()) {
            v(sb, i + 1, "number_filter", g3Var.A());
        }
        r(sb, i);
        sb.append("}\n");
    }

    private static final String s(boolean z, boolean z2, boolean z3) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append("Dynamic ");
        }
        if (z2) {
            sb.append("Sequence ");
        }
        if (z3) {
            sb.append("Session-Scoped ");
        }
        return sb.toString();
    }

    private static final void t(StringBuilder sb, int i, String str, com.google.android.gms.internal.measurement.e5 e5Var) {
        if (e5Var == null) {
            return;
        }
        r(sb, 3);
        sb.append(str);
        sb.append(" {\n");
        if (e5Var.z() != 0) {
            r(sb, 4);
            sb.append("results: ");
            int i2 = 0;
            for (Long l2 : e5Var.J()) {
                int i3 = i2 + 1;
                if (i2 != 0) {
                    sb.append(", ");
                }
                sb.append(l2);
                i2 = i3;
            }
            sb.append('\n');
        }
        if (e5Var.B() != 0) {
            r(sb, 4);
            sb.append("status: ");
            int i4 = 0;
            for (Long l3 : e5Var.L()) {
                int i5 = i4 + 1;
                if (i4 != 0) {
                    sb.append(", ");
                }
                sb.append(l3);
                i4 = i5;
            }
            sb.append('\n');
        }
        if (e5Var.y() != 0) {
            r(sb, 4);
            sb.append("dynamic_filter_timestamps: {");
            int i6 = 0;
            for (com.google.android.gms.internal.measurement.m4 m4Var : e5Var.I()) {
                int i8 = i6 + 1;
                if (i6 != 0) {
                    sb.append(", ");
                }
                sb.append(m4Var.G() ? Integer.valueOf(m4Var.y()) : null);
                sb.append(":");
                sb.append(m4Var.F() ? Long.valueOf(m4Var.z()) : null);
                i6 = i8;
            }
            sb.append("}\n");
        }
        if (e5Var.A() != 0) {
            r(sb, 4);
            sb.append("sequence_filter_timestamps: {");
            int i9 = 0;
            for (com.google.android.gms.internal.measurement.g5 g5Var : e5Var.K()) {
                int i10 = i9 + 1;
                if (i9 != 0) {
                    sb.append(", ");
                }
                sb.append(g5Var.H() ? Integer.valueOf(g5Var.z()) : null);
                sb.append(": [");
                Iterator it = g5Var.D().iterator();
                int i11 = 0;
                while (it.hasNext()) {
                    long jLongValue = ((Long) it.next()).longValue();
                    int i12 = i11 + 1;
                    if (i11 != 0) {
                        sb.append(", ");
                    }
                    sb.append(jLongValue);
                    i11 = i12;
                }
                sb.append("]");
                i9 = i10;
            }
            sb.append("}\n");
        }
        r(sb, 3);
        sb.append("}\n");
    }

    private static final void u(StringBuilder sb, int i, String str, Object obj) {
        if (obj == null) {
            return;
        }
        r(sb, i + 1);
        sb.append(str);
        sb.append(": ");
        sb.append(obj);
        sb.append('\n');
    }

    private static final void v(StringBuilder sb, int i, String str, com.google.android.gms.internal.measurement.l3 l3Var) {
        String str2;
        if (l3Var == null) {
            return;
        }
        r(sb, i);
        sb.append(str);
        sb.append(" {\n");
        if (l3Var.F()) {
            int iK = l3Var.K();
            if (iK == 1) {
                str2 = "UNKNOWN_COMPARISON_TYPE";
            } else if (iK == 2) {
                str2 = "LESS_THAN";
            } else if (iK != 3) {
                str2 = iK != 4 ? "BETWEEN" : "EQUAL";
            } else {
                str2 = "GREATER_THAN";
            }
            u(sb, i, "comparison_type", str2);
        }
        if (l3Var.H()) {
            u(sb, i, "match_as_float", Boolean.valueOf(l3Var.D()));
        }
        if (l3Var.G()) {
            u(sb, i, "comparison_value", l3Var.A());
        }
        if (l3Var.J()) {
            u(sb, i, "min_comparison_value", l3Var.C());
        }
        if (l3Var.I()) {
            u(sb, i, "max_comparison_value", l3Var.B());
        }
        r(sb, i);
        sb.append("}\n");
    }

    final String D(com.google.android.gms.internal.measurement.x4 x4Var) {
        if (x4Var == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nbatch {\n");
        for (com.google.android.gms.internal.measurement.z4 z4Var : x4Var.B()) {
            if (z4Var != null) {
                r(sb, 1);
                sb.append("bundle {\n");
                if (z4Var.n1()) {
                    u(sb, 1, "protocol_version", Integer.valueOf(z4Var.w1()));
                }
                ce.c();
                if (((j5) this).a.z().B(null, c3.t0) && z4Var.q1()) {
                    u(sb, 1, "session_stitching_token", z4Var.J());
                }
                u(sb, 1, "platform", z4Var.H());
                if (z4Var.j1()) {
                    u(sb, 1, "gmp_version", Long.valueOf(z4Var.E1()));
                }
                if (z4Var.u1()) {
                    u(sb, 1, "uploading_gmp_version", Long.valueOf(z4Var.J1()));
                }
                if (z4Var.h1()) {
                    u(sb, 1, "dynamite_version", Long.valueOf(z4Var.C1()));
                }
                if (z4Var.e1()) {
                    u(sb, 1, "config_version", Long.valueOf(z4Var.A1()));
                }
                u(sb, 1, "gmp_app_id", z4Var.D());
                u(sb, 1, "admob_app_id", z4Var.O1());
                u(sb, 1, "app_id", z4Var.P1());
                u(sb, 1, "app_version", z4Var.y());
                if (z4Var.z0()) {
                    u(sb, 1, "app_version_major", Integer.valueOf(z4Var.a0()));
                }
                u(sb, 1, "firebase_instance_id", z4Var.C());
                if (z4Var.g1()) {
                    u(sb, 1, "dev_cert_hash", Long.valueOf(z4Var.B1()));
                }
                u(sb, 1, "app_store", z4Var.R1());
                if (z4Var.t1()) {
                    u(sb, 1, "upload_timestamp_millis", Long.valueOf(z4Var.I1()));
                }
                if (z4Var.r1()) {
                    u(sb, 1, "start_timestamp_millis", Long.valueOf(z4Var.H1()));
                }
                if (z4Var.i1()) {
                    u(sb, 1, "end_timestamp_millis", Long.valueOf(z4Var.D1()));
                }
                if (z4Var.m1()) {
                    u(sb, 1, "previous_bundle_start_timestamp_millis", Long.valueOf(z4Var.G1()));
                }
                if (z4Var.l1()) {
                    u(sb, 1, "previous_bundle_end_timestamp_millis", Long.valueOf(z4Var.F1()));
                }
                u(sb, 1, "app_instance_id", z4Var.Q1());
                u(sb, 1, "resettable_device_id", z4Var.I());
                u(sb, 1, "ds_id", z4Var.B());
                if (z4Var.k1()) {
                    u(sb, 1, "limited_ad_tracking", Boolean.valueOf(z4Var.x0()));
                }
                u(sb, 1, "os_version", z4Var.G());
                u(sb, 1, "device_model", z4Var.A());
                u(sb, 1, "user_default_language", z4Var.K());
                if (z4Var.s1()) {
                    u(sb, 1, "time_zone_offset_minutes", Integer.valueOf(z4Var.y1()));
                }
                if (z4Var.A0()) {
                    u(sb, 1, "bundle_sequential_index", Integer.valueOf(z4Var.b1()));
                }
                if (z4Var.p1()) {
                    u(sb, 1, "service_upload", Boolean.valueOf(z4Var.y0()));
                }
                u(sb, 1, "health_monitor", z4Var.F());
                if (z4Var.o1()) {
                    u(sb, 1, "retry_counter", Integer.valueOf(z4Var.x1()));
                }
                if (z4Var.f1()) {
                    u(sb, 1, "consent_signals", z4Var.z());
                }
                List<com.google.android.gms.internal.measurement.i5> listN = z4Var.N();
                if (listN != null) {
                    for (com.google.android.gms.internal.measurement.i5 i5Var : listN) {
                        if (i5Var != null) {
                            r(sb, 2);
                            sb.append("user_property {\n");
                            u(sb, 2, "set_timestamp_millis", i5Var.R() ? Long.valueOf(i5Var.A()) : null);
                            u(sb, 2, "name", ((j5) this).a.D().f(i5Var.D()));
                            u(sb, 2, "string_value", i5Var.F());
                            u(sb, 2, "int_value", i5Var.Q() ? Long.valueOf(i5Var.z()) : null);
                            u(sb, 2, "double_value", i5Var.O() ? Double.valueOf(i5Var.y()) : null);
                            r(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                List<com.google.android.gms.internal.measurement.k4> listL = z4Var.L();
                if (listL != null) {
                    for (com.google.android.gms.internal.measurement.k4 k4Var : listL) {
                        if (k4Var != null) {
                            r(sb, 2);
                            sb.append("audience_membership {\n");
                            if (k4Var.J()) {
                                u(sb, 2, "audience_id", Integer.valueOf(k4Var.y()));
                            }
                            if (k4Var.K()) {
                                u(sb, 2, "new_audience", Boolean.valueOf(k4Var.I()));
                            }
                            t(sb, 2, "current_data", k4Var.B());
                            if (k4Var.L()) {
                                t(sb, 2, "previous_data", k4Var.C());
                            }
                            r(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                List<com.google.android.gms.internal.measurement.o4> listM = z4Var.M();
                if (listM != null) {
                    for (com.google.android.gms.internal.measurement.o4 o4Var : listM) {
                        if (o4Var != null) {
                            r(sb, 2);
                            sb.append("event {\n");
                            u(sb, 2, "name", ((j5) this).a.D().d(o4Var.G()));
                            if (o4Var.T()) {
                                u(sb, 2, "timestamp_millis", Long.valueOf(o4Var.B()));
                            }
                            if (o4Var.S()) {
                                u(sb, 2, "previous_timestamp_millis", Long.valueOf(o4Var.A()));
                            }
                            if (o4Var.R()) {
                                u(sb, 2, "count", Integer.valueOf(o4Var.y()));
                            }
                            if (o4Var.z() != 0) {
                                p(sb, 2, o4Var.H());
                            }
                            r(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                r(sb, 1);
                sb.append("}\n");
            }
        }
        sb.append("}\n");
        return sb.toString();
    }

    final String E(com.google.android.gms.internal.measurement.e3 e3Var) {
        if (e3Var == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nevent_filter {\n");
        if (e3Var.N()) {
            u(sb, 0, "filter_id", Integer.valueOf(e3Var.z()));
        }
        u(sb, 0, "event_name", ((j5) this).a.D().d(e3Var.F()));
        String strS = s(e3Var.J(), e3Var.K(), e3Var.L());
        if (!strS.isEmpty()) {
            u(sb, 0, "filter_type", strS);
        }
        if (e3Var.M()) {
            v(sb, 1, "event_count_filter", e3Var.D());
        }
        if (e3Var.y() > 0) {
            sb.append("  filters {\n");
            Iterator it = e3Var.G().iterator();
            while (it.hasNext()) {
                q(sb, 2, (com.google.android.gms.internal.measurement.g3) it.next());
            }
        }
        r(sb, 1);
        sb.append("}\n}\n");
        return sb.toString();
    }

    final String F(com.google.android.gms.internal.measurement.n3 n3Var) {
        if (n3Var == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nproperty_filter {\n");
        if (n3Var.I()) {
            u(sb, 0, "filter_id", Integer.valueOf(n3Var.y()));
        }
        u(sb, 0, "property_name", ((j5) this).a.D().f(n3Var.C()));
        String strS = s(n3Var.F(), n3Var.G(), n3Var.H());
        if (!strS.isEmpty()) {
            u(sb, 0, "filter_type", strS);
        }
        q(sb, 1, n3Var.z());
        sb.append("}\n");
        return sb.toString();
    }

    final List G(List list, List list2) {
        int i;
        ArrayList arrayList = new ArrayList(list);
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            if (num.intValue() < 0) {
                ((j5) this).a.b().w().b("Ignoring negative bit index to be cleared", num);
            } else {
                int iIntValue = num.intValue() / 64;
                if (iIntValue >= arrayList.size()) {
                    ((j5) this).a.b().w().c("Ignoring bit index greater than bitSet size", num, Integer.valueOf(arrayList.size()));
                } else {
                    arrayList.set(iIntValue, Long.valueOf(((Long) arrayList.get(iIntValue)).longValue() & ((1 << (num.intValue() % 64)) ^ (-1))));
                }
            }
        }
        int size = arrayList.size();
        int size2 = arrayList.size() - 1;
        while (true) {
            int i2 = size2;
            i = size;
            size = i2;
            if (size < 0 || ((Long) arrayList.get(size)).longValue() != 0) {
                break;
            }
            size2 = size - 1;
        }
        return arrayList.subList(0, i);
    }

    final Map I(Bundle bundle, boolean z) {
        HashMap map = new HashMap();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            boolean z2 = obj instanceof Parcelable[];
            if (z2 || (obj instanceof ArrayList) || (obj instanceof Bundle)) {
                if (z) {
                    ArrayList arrayList = new ArrayList();
                    if (z2) {
                        for (Parcelable parcelable : (Parcelable[]) obj) {
                            if (parcelable instanceof Bundle) {
                                arrayList.add(I((Bundle) parcelable, false));
                            }
                        }
                    } else if (obj instanceof ArrayList) {
                        ArrayList arrayList2 = (ArrayList) obj;
                        int size = arrayList2.size();
                        for (int i = 0; i < size; i++) {
                            Object obj2 = arrayList2.get(i);
                            if (obj2 instanceof Bundle) {
                                arrayList.add(I((Bundle) obj2, false));
                            }
                        }
                    } else if (obj instanceof Bundle) {
                        arrayList.add(I((Bundle) obj, false));
                    }
                    map.put(str, arrayList);
                }
            } else if (obj != null) {
                map.put(str, obj);
            }
        }
        return map;
    }

    final boolean M(long j, long j2) {
        return j == 0 || j2 <= 0 || Math.abs(((j5) this).a.c().currentTimeMillis() - j) > j2;
    }

    final byte[] O(byte[] bArr) throws IOException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e8) {
            ((j5) this).a.b().r().b("Failed to gzip content", e8);
            throw e8;
        }
    }

    final Bundle y(Map map, boolean z) {
        Bundle bundle = new Bundle();
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Long) obj).longValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Double) obj).doubleValue());
            } else if (!(obj instanceof ArrayList)) {
                bundle.putString(str, obj.toString());
            } else if (z) {
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    arrayList2.add(y((Map) arrayList.get(i), false));
                }
                bundle.putParcelableArray(str, (Parcelable[]) arrayList2.toArray(new Parcelable[0]));
            }
        }
        return bundle;
    }

    j9(g9 g9Var) {
        super(g9Var);
    }

    static ka C(ka kaVar, byte[] bArr) {
        com.google.android.gms.internal.measurement.r8 r8VarA = com.google.android.gms.internal.measurement.r8.a();
        if (r8VarA != null) {
            return kaVar.x(bArr, r8VarA);
        }
        return kaVar.r(bArr);
    }

    static List H(BitSet bitSet) {
        int length = (bitSet.length() + 63) / 64;
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            long j = 0;
            for (int i2 = 0; i2 < 64; i2++) {
                int i3 = (i * 64) + i2;
                if (i3 >= bitSet.length()) {
                    break;
                }
                if (bitSet.get(i3)) {
                    j |= 1 << i2;
                }
            }
            arrayList.add(Long.valueOf(j));
        }
        return arrayList;
    }

    static boolean L(List list, int i) {
        if (i < list.size() * 64) {
            if (((1 << (i % 64)) & ((Long) list.get(i / 64)).longValue()) != 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    static final void P(com.google.android.gms.internal.measurement.n4 n4Var, String str, Object obj) {
        List listJ = n4Var.J();
        int i = 0;
        while (true) {
            if (i < listJ.size()) {
                if (str.equals(((com.google.android.gms.internal.measurement.s4) listJ.get(i)).F())) {
                    break;
                } else {
                    i++;
                }
            } else {
                i = -1;
                break;
            }
        }
        com.google.android.gms.internal.measurement.r4 r4VarC = com.google.android.gms.internal.measurement.s4.C();
        r4VarC.C(str);
        if (obj instanceof Long) {
            r4VarC.B(((Long) obj).longValue());
        }
        if (i >= 0) {
            n4Var.C(i, r4VarC);
        } else {
            n4Var.v(r4VarC);
        }
    }

    static final boolean m(v vVar, t9 t9Var) {
        a4.n.i(vVar);
        a4.n.i(t9Var);
        if (TextUtils.isEmpty(t9Var.b) && TextUtils.isEmpty(t9Var.q)) {
            return false;
        }
        return true;
    }

    static final com.google.android.gms.internal.measurement.s4 n(com.google.android.gms.internal.measurement.o4 o4Var, String str) {
        for (com.google.android.gms.internal.measurement.s4 s4Var : o4Var.H()) {
            if (s4Var.F().equals(str)) {
                return s4Var;
            }
        }
        return null;
    }

    static final Object o(com.google.android.gms.internal.measurement.o4 o4Var, String str) {
        com.google.android.gms.internal.measurement.s4 s4VarN = n(o4Var, str);
        if (s4VarN != null) {
            if (s4VarN.X()) {
                return s4VarN.G();
            }
            if (s4VarN.V()) {
                return Long.valueOf(s4VarN.B());
            }
            if (s4VarN.T()) {
                return Double.valueOf(s4VarN.y());
            }
            if (s4VarN.A() > 0) {
                List<com.google.android.gms.internal.measurement.s4> listH = s4VarN.H();
                ArrayList arrayList = new ArrayList();
                for (com.google.android.gms.internal.measurement.s4 s4Var : listH) {
                    if (s4Var != null) {
                        Bundle bundle = new Bundle();
                        for (com.google.android.gms.internal.measurement.s4 s4Var2 : s4Var.H()) {
                            if (s4Var2.X()) {
                                bundle.putString(s4Var2.F(), s4Var2.G());
                            } else if (s4Var2.V()) {
                                bundle.putLong(s4Var2.F(), s4Var2.B());
                            } else if (s4Var2.T()) {
                                bundle.putDouble(s4Var2.F(), s4Var2.y());
                            }
                        }
                        if (!bundle.isEmpty()) {
                            arrayList.add(bundle);
                        }
                    }
                }
                return (Bundle[]) arrayList.toArray(new Bundle[arrayList.size()]);
            }
            return null;
        }
        return null;
    }

    final v A(com.google.android.gms.internal.measurement.b bVar) {
        String string;
        Object obj;
        Bundle bundleY = y(bVar.e(), true);
        if (bundleY.containsKey("_o") && (obj = bundleY.get("_o")) != null) {
            string = obj.toString();
        } else {
            string = "app";
        }
        String str = string;
        String strB = r4.q.b(bVar.d());
        if (strB == null) {
            strB = bVar.d();
        }
        return new v(strB, new t(bundleY), str, bVar.a());
    }

    final com.google.android.gms.internal.measurement.o4 B(q qVar) {
        com.google.android.gms.internal.measurement.n4 n4VarC = com.google.android.gms.internal.measurement.o4.C();
        n4VarC.F(qVar.f144e);
        s sVar = new s(qVar.f145f);
        while (sVar.hasNext()) {
            String next = sVar.next();
            com.google.android.gms.internal.measurement.r4 r4VarC = com.google.android.gms.internal.measurement.s4.C();
            r4VarC.C(next);
            Object objM = qVar.f145f.m(next);
            a4.n.i(objM);
            J(r4VarC, objM);
            n4VarC.v(r4VarC);
        }
        return (com.google.android.gms.internal.measurement.o4) n4VarC.n();
    }

    final void J(com.google.android.gms.internal.measurement.r4 r4Var, Object obj) {
        a4.n.i(obj);
        r4Var.z();
        r4Var.v();
        r4Var.u();
        r4Var.y();
        if (obj instanceof String) {
            r4Var.D((String) obj);
            return;
        }
        if (obj instanceof Long) {
            r4Var.B(((Long) obj).longValue());
            return;
        }
        if (obj instanceof Double) {
            r4Var.A(((Double) obj).doubleValue());
            return;
        }
        if (obj instanceof Bundle[]) {
            ArrayList arrayList = new ArrayList();
            for (Bundle bundle : (Bundle[]) obj) {
                if (bundle != null) {
                    com.google.android.gms.internal.measurement.r4 r4VarC = com.google.android.gms.internal.measurement.s4.C();
                    for (String str : bundle.keySet()) {
                        com.google.android.gms.internal.measurement.r4 r4VarC2 = com.google.android.gms.internal.measurement.s4.C();
                        r4VarC2.C(str);
                        Object obj2 = bundle.get(str);
                        if (obj2 instanceof Long) {
                            r4VarC2.B(((Long) obj2).longValue());
                        } else if (obj2 instanceof String) {
                            r4VarC2.D((String) obj2);
                        } else if (obj2 instanceof Double) {
                            r4VarC2.A(((Double) obj2).doubleValue());
                        }
                        r4VarC.t(r4VarC2);
                    }
                    if (r4VarC.q() > 0) {
                        arrayList.add((com.google.android.gms.internal.measurement.s4) r4VarC.n());
                    }
                }
            }
            r4Var.s(arrayList);
            return;
        }
        ((j5) this).a.b().r().b("Ignoring invalid (type) event param value", obj);
    }

    final void K(com.google.android.gms.internal.measurement.h5 h5Var, Object obj) {
        a4.n.i(obj);
        h5Var.t();
        h5Var.s();
        h5Var.q();
        if (obj instanceof String) {
            h5Var.A((String) obj);
            return;
        }
        if (obj instanceof Long) {
            h5Var.v(((Long) obj).longValue());
        } else if (obj instanceof Double) {
            h5Var.u(((Double) obj).doubleValue());
        } else {
            ((j5) this).a.b().r().b("Ignoring invalid (type) user attribute value", obj);
        }
    }

    final long x(byte[] bArr) {
        a4.n.i(bArr);
        ((j5) this).a.N().h();
        MessageDigest messageDigestT = o9.t();
        if (messageDigestT == null) {
            ((j5) this).a.b().r().a("Failed to get MD5");
            return 0L;
        }
        return o9.q0(messageDigestT.digest(bArr));
    }
}
