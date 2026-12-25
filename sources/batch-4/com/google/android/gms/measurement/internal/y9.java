package com.google.android.gms.measurement.internal;

import android.util.Log;
import com.google.android.gms.internal.measurement.ad;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class y9 extends z9 {
    private final com.google.android.gms.internal.measurement.e3 g;
    final /* synthetic */ b h;

    final boolean c() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02ef */
    /* JADX WARN: Code duplicated, block: B:106:0x02fd */
    /* JADX WARN: Code duplicated, block: B:108:0x0303 */
    /* JADX WARN: Code duplicated, block: B:109:0x0316 */
    /* JADX WARN: Code duplicated, block: B:111:0x031c */
    /* JADX WARN: Code duplicated, block: B:113:0x0324 */
    /* JADX WARN: Code duplicated, block: B:116:0x0330 */
    /* JADX WARN: Code duplicated, block: B:122:0x0393 */
    /* JADX WARN: Code duplicated, block: B:123:0x03c0 */
    /* JADX WARN: Code duplicated, block: B:158:0x0163 */
    /* JADX WARN: Code duplicated, block: B:159:0x013b */
    /* JADX WARN: Code duplicated, block: B:160:0x0204 */
    /* JADX WARN: Code duplicated, block: B:161:0x0186 */
    /* JADX WARN: Code duplicated, block: B:162:0x01a4 */
    /* JADX WARN: Code duplicated, block: B:163:0x018c */
    /* JADX WARN: Code duplicated, block: B:164:0x01c2 */
    /* JADX WARN: Code duplicated, block: B:165:0x01d4 */
    /* JADX WARN: Code duplicated, block: B:166:0x01aa */
    /* JADX WARN: Code duplicated, block: B:168:0x0170 */
    /* JADX WARN: Code duplicated, block: B:172:0x03eb */
    /* JADX WARN: Code duplicated, block: B:173:0x0231 */
    /* JADX WARN: Code duplicated, block: B:174:0x02a7 */
    /* JADX WARN: Code duplicated, block: B:175:0x025f */
    /* JADX WARN: Code duplicated, block: B:176:0x03ed */
    /* JADX WARN: Code duplicated, block: B:177:0x02a3 */
    /* JADX WARN: Code duplicated, block: B:178:0x02b1 */
    /* JADX WARN: Code duplicated, block: B:179:0x03ed */
    /* JADX WARN: Code duplicated, block: B:180:0x02f5 */
    /* JADX WARN: Code duplicated, block: B:181:0x0259 */
    /* JADX WARN: Code duplicated, block: B:182:0x02f9 */
    /* JADX WARN: Code duplicated, block: B:183:0x02ab */
    /* JADX WARN: Code duplicated, block: B:184:0x0391 */
    /* JADX WARN: Code duplicated, block: B:185:0x0366 */
    /* JADX WARN: Code duplicated, block: B:186:0x033a */
    /* JADX WARN: Code duplicated, block: B:187:0x03ed */
    /* JADX WARN: Code duplicated, block: B:188:0x0336 */
    /* JADX WARN: Code duplicated, block: B:190:0x020c */
    /* JADX WARN: Code duplicated, block: B:191:0x020c */
    /* JADX WARN: Code duplicated, block: B:192:0x020c */
    /* JADX WARN: Code duplicated, block: B:40:0x0118 */
    /* JADX WARN: Code duplicated, block: B:43:0x012b */
    /* JADX WARN: Code duplicated, block: B:46:0x015b */
    /* JADX WARN: Code duplicated, block: B:50:0x0176 */
    /* JADX WARN: Code duplicated, block: B:56:0x0196 */
    /* JADX WARN: Code duplicated, block: B:57:0x019f */
    /* JADX WARN: Code duplicated, block: B:63:0x01b4 */
    /* JADX WARN: Code duplicated, block: B:64:0x01bd */
    /* JADX WARN: Code duplicated, block: B:68:0x01c8 */
    /* JADX WARN: Code duplicated, block: B:73:0x0212 */
    /* JADX WARN: Code duplicated, block: B:78:0x0226 */
    /* JADX WARN: Code duplicated, block: B:82:0x0251 */
    /* JADX WARN: Code duplicated, block: B:87:0x028b */
    /* JADX WARN: Code duplicated, block: B:90:0x029d */
    /* JADX WARN: Code duplicated, block: B:98:0x02dd */
    final boolean k(Long l2, Long l3, com.google.android.gms.internal.measurement.o4 o4Var, long j, r rVar, boolean z) {
        HashSet hashSet;
        Iterator it;
        l.a aVar;
        Iterator it2;
        Iterator it3;
        com.google.android.gms.internal.measurement.g3 g3Var;
        boolean z2;
        String strC;
        Object obj;
        Boolean boolH;
        Boolean boolG;
        String str;
        Boolean boolI;
        com.google.android.gms.internal.measurement.s4 s4Var;
        Long lValueOf;
        Double dValueOf;
        com.google.android.gms.internal.measurement.g3 g3Var2;
        ad.c();
        boolean zB = ((j5) this.h).a.z().B(((z9) this).a, c3.Y);
        long j2 = this.g.L() ? rVar.f159e : j;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        Boolean bool = null;
        if (Log.isLoggable(((j5) this.h).a.b().C(), 2)) {
            ((j5) this.h).a.b().v().d("Evaluating filter. audience, filter, event", Integer.valueOf(((z9) this).b), this.g.N() ? Integer.valueOf(this.g.z()) : null, ((j5) this.h).a.D().d(this.g.F()));
            ((j5) this.h).a.b().v().b("Filter definition", this.h.b.g0().E(this.g));
        }
        if (!this.g.N() || this.g.z() > 256) {
            ((j5) this.h).a.b().w().c("Invalid event filter ID. appId, id", m3.z(((z9) this).a), String.valueOf(this.g.N() ? Integer.valueOf(this.g.z()) : null));
            return false;
        }
        boolean z3 = this.g.J() || this.g.K() || this.g.L();
        if (z && !z3) {
            ((j5) this.h).a.b().v().c("Event filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", Integer.valueOf(((z9) this).b), this.g.N() ? Integer.valueOf(this.g.z()) : null);
            return true;
        }
        com.google.android.gms.internal.measurement.e3 e3Var = this.g;
        String strG = o4Var.G();
        if (!e3Var.M()) {
            hashSet = new HashSet();
            it = e3Var.G().iterator();
            while (true) {
                if (it.hasNext()) {
                    aVar = new l.a();
                    it2 = o4Var.H().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            it3 = e3Var.G().iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    bool = Boolean.TRUE;
                                    break;
                                }
                                g3Var = (com.google.android.gms.internal.measurement.g3) it3.next();
                                if (g3Var.G() || !g3Var.F()) {
                                    z2 = false;
                                } else {
                                    z2 = true;
                                }
                                strC = g3Var.C();
                                if (strC.isEmpty()) {
                                    obj = aVar.get(strC);
                                    if (obj instanceof Long) {
                                        if (obj instanceof Double) {
                                            if (obj instanceof String) {
                                                if (obj == null) {
                                                    ((j5) this.h).a.b().w().c("Unknown param type. event, param", ((j5) this.h).a.D().d(strG), ((j5) this.h).a.D().e(strC));
                                                    break;
                                                }
                                                ((j5) this.h).a.b().v().c("Missing param for filter. event, param", ((j5) this.h).a.D().d(strG), ((j5) this.h).a.D().e(strC));
                                                bool = Boolean.FALSE;
                                                break;
                                            }
                                            if (g3Var.J()) {
                                                if (g3Var.H()) {
                                                    ((j5) this.h).a.b().w().c("No filter for String param. event, param", ((j5) this.h).a.D().d(strG), ((j5) this.h).a.D().e(strC));
                                                    break;
                                                }
                                                str = (String) obj;
                                                if (j9.N(str)) {
                                                    ((j5) this.h).a.b().w().c("Invalid param value for number filter. event, param", ((j5) this.h).a.D().d(strG), ((j5) this.h).a.D().e(strC));
                                                    break;
                                                }
                                                boolI = z9.i(str, g3Var.A());
                                            } else {
                                                boolI = z9.f((String) obj, g3Var.B(), ((j5) this.h).a.b());
                                            }
                                            if (boolI != null) {
                                                break;
                                            }
                                            if (boolI.booleanValue() == z2) {
                                                bool = Boolean.FALSE;
                                                break;
                                            }
                                        } else {
                                            if (g3Var.H()) {
                                                ((j5) this.h).a.b().w().c("No number filter for double param. event, param", ((j5) this.h).a.D().d(strG), ((j5) this.h).a.D().e(strC));
                                                break;
                                            }
                                            boolG = z9.g(((Double) obj).doubleValue(), g3Var.A());
                                            if (boolG != null) {
                                                break;
                                            }
                                            if (boolG.booleanValue() == z2) {
                                                bool = Boolean.FALSE;
                                                break;
                                            }
                                        }
                                    } else {
                                        if (g3Var.H()) {
                                            ((j5) this.h).a.b().w().c("No number filter for long param. event, param", ((j5) this.h).a.D().d(strG), ((j5) this.h).a.D().e(strC));
                                            break;
                                        }
                                        boolH = z9.h(((Long) obj).longValue(), g3Var.A());
                                        if (boolH != null) {
                                            break;
                                        }
                                        if (boolH.booleanValue() == z2) {
                                            bool = Boolean.FALSE;
                                            break;
                                        }
                                    }
                                } else {
                                    ((j5) this.h).a.b().w().b("Event has empty param name. event", ((j5) this.h).a.D().d(strG));
                                    break;
                                }
                            }
                        } else {
                            s4Var = (com.google.android.gms.internal.measurement.s4) it2.next();
                            if (!hashSet.contains(s4Var.F())) {
                                if (s4Var.V()) {
                                    if (s4Var.T()) {
                                        if (s4Var.X()) {
                                            ((j5) this.h).a.b().w().c("Unknown value for param. event, param", ((j5) this.h).a.D().d(strG), ((j5) this.h).a.D().e(s4Var.F()));
                                            break;
                                        }
                                        aVar.put(s4Var.F(), s4Var.G());
                                    } else {
                                        String strF = s4Var.F();
                                        if (s4Var.T()) {
                                            dValueOf = Double.valueOf(s4Var.y());
                                        } else {
                                            dValueOf = null;
                                        }
                                        aVar.put(strF, dValueOf);
                                    }
                                } else {
                                    String strF2 = s4Var.F();
                                    if (s4Var.V()) {
                                        lValueOf = Long.valueOf(s4Var.B());
                                    } else {
                                        lValueOf = null;
                                    }
                                    aVar.put(strF2, lValueOf);
                                }
                            }
                        }
                    }
                } else {
                    g3Var2 = (com.google.android.gms.internal.measurement.g3) it.next();
                    if (g3Var2.C().isEmpty()) {
                        ((j5) this.h).a.b().w().b("null or empty param name in filter. event", ((j5) this.h).a.D().d(strG));
                        break;
                    }
                    hashSet.add(g3Var2.C());
                }
            }
        } else {
            Boolean boolH2 = z9.h(j2, e3Var.D());
            if (boolH2 != null) {
                if (boolH2.booleanValue()) {
                    hashSet = new HashSet();
                    it = e3Var.G().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            aVar = new l.a();
                            it2 = o4Var.H().iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    it3 = e3Var.G().iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            bool = Boolean.TRUE;
                                            break;
                                        }
                                        g3Var = (com.google.android.gms.internal.measurement.g3) it3.next();
                                        if (g3Var.G()) {
                                            z2 = false;
                                        } else {
                                            z2 = false;
                                        }
                                        strC = g3Var.C();
                                        if (strC.isEmpty()) {
                                            obj = aVar.get(strC);
                                            if (obj instanceof Long) {
                                                if (obj instanceof Double) {
                                                    if (obj instanceof String) {
                                                        if (obj == null) {
                                                            ((j5) this.h).a.b().w().c("Unknown param type. event, param", ((j5) this.h).a.D().d(strG), ((j5) this.h).a.D().e(strC));
                                                            break;
                                                        }
                                                        ((j5) this.h).a.b().v().c("Missing param for filter. event, param", ((j5) this.h).a.D().d(strG), ((j5) this.h).a.D().e(strC));
                                                        bool = Boolean.FALSE;
                                                        break;
                                                    }
                                                    if (g3Var.J()) {
                                                        if (g3Var.H()) {
                                                            ((j5) this.h).a.b().w().c("No filter for String param. event, param", ((j5) this.h).a.D().d(strG), ((j5) this.h).a.D().e(strC));
                                                            break;
                                                        }
                                                        str = (String) obj;
                                                        if (j9.N(str)) {
                                                            ((j5) this.h).a.b().w().c("Invalid param value for number filter. event, param", ((j5) this.h).a.D().d(strG), ((j5) this.h).a.D().e(strC));
                                                            break;
                                                        }
                                                        boolI = z9.i(str, g3Var.A());
                                                    } else {
                                                        boolI = z9.f((String) obj, g3Var.B(), ((j5) this.h).a.b());
                                                    }
                                                    if (boolI != null) {
                                                        break;
                                                        break;
                                                    }
                                                    if (boolI.booleanValue() == z2) {
                                                        bool = Boolean.FALSE;
                                                        break;
                                                    }
                                                } else if (g3Var.H()) {
                                                    boolG = z9.g(((Double) obj).doubleValue(), g3Var.A());
                                                    if (boolG != null) {
                                                        break;
                                                        break;
                                                    }
                                                    if (boolG.booleanValue() == z2) {
                                                        bool = Boolean.FALSE;
                                                        break;
                                                    }
                                                } else {
                                                    ((j5) this.h).a.b().w().c("No number filter for double param. event, param", ((j5) this.h).a.D().d(strG), ((j5) this.h).a.D().e(strC));
                                                    break;
                                                }
                                            } else if (g3Var.H()) {
                                                boolH = z9.h(((Long) obj).longValue(), g3Var.A());
                                                if (boolH != null) {
                                                    break;
                                                    break;
                                                }
                                                if (boolH.booleanValue() == z2) {
                                                    bool = Boolean.FALSE;
                                                    break;
                                                }
                                            } else {
                                                ((j5) this.h).a.b().w().c("No number filter for long param. event, param", ((j5) this.h).a.D().d(strG), ((j5) this.h).a.D().e(strC));
                                                break;
                                            }
                                        } else {
                                            ((j5) this.h).a.b().w().b("Event has empty param name. event", ((j5) this.h).a.D().d(strG));
                                            break;
                                        }
                                    }
                                } else {
                                    s4Var = (com.google.android.gms.internal.measurement.s4) it2.next();
                                    if (!hashSet.contains(s4Var.F())) {
                                        if (s4Var.V()) {
                                            if (s4Var.T()) {
                                                if (s4Var.X()) {
                                                    ((j5) this.h).a.b().w().c("Unknown value for param. event, param", ((j5) this.h).a.D().d(strG), ((j5) this.h).a.D().e(s4Var.F()));
                                                    break;
                                                }
                                                aVar.put(s4Var.F(), s4Var.G());
                                            } else {
                                                String strF3 = s4Var.F();
                                                if (s4Var.T()) {
                                                    dValueOf = Double.valueOf(s4Var.y());
                                                } else {
                                                    dValueOf = null;
                                                }
                                                aVar.put(strF3, dValueOf);
                                            }
                                        } else {
                                            String strF4 = s4Var.F();
                                            if (s4Var.V()) {
                                                lValueOf = Long.valueOf(s4Var.B());
                                            } else {
                                                lValueOf = null;
                                            }
                                            aVar.put(strF4, lValueOf);
                                        }
                                    }
                                }
                            }
                        } else {
                            g3Var2 = (com.google.android.gms.internal.measurement.g3) it.next();
                            if (g3Var2.C().isEmpty()) {
                                ((j5) this.h).a.b().w().b("null or empty param name in filter. event", ((j5) this.h).a.D().d(strG));
                                break;
                            }
                            hashSet.add(g3Var2.C());
                        }
                    }
                } else {
                    bool = Boolean.FALSE;
                }
            }
        }
        ((j5) this.h).a.b().v().b("Event filter result", bool == null ? "null" : bool);
        if (bool == null) {
            return false;
        }
        Boolean bool2 = Boolean.TRUE;
        ((z9) this).c = bool2;
        if (!bool.booleanValue()) {
            return true;
        }
        ((z9) this).d = bool2;
        if (z3 && o4Var.T()) {
            Long lValueOf2 = Long.valueOf(o4Var.B());
            if (this.g.K()) {
                if (zB && this.g.M()) {
                    lValueOf2 = l2;
                }
                ((z9) this).f = lValueOf2;
            } else {
                if (zB && this.g.M()) {
                    lValueOf2 = l3;
                }
                ((z9) this).e = lValueOf2;
            }
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    y9(b bVar, String str, int i, com.google.android.gms.internal.measurement.e3 e3Var) {
        super(str, i);
        this.h = bVar;
        this.g = e3Var;
    }

    final int a() {
        return this.g.z();
    }

    final boolean b() {
        return this.g.M();
    }
}
