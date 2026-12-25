package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Sk {
    public final Y4 a;
    public final Rk b;
    public final X4 c;
    public final g d;
    public final g e;
    public Ek f;
    public int g = 0;

    public final synchronized long a() {
        Ek ek;
        ek = this.f;
        return ek == null ? 10000000000L : ek.d - 1;
    }

    public final void b(Ek ek, Q5 q5) {
        if (ek.g && ek.d > 0) {
            X4 x4 = this.c;
            Q5 q5A = Q5.a(q5, cb.EVENT_TYPE_ALIVE);
            Uk uk = new Uk();
            uk.a = ek.d;
            uk.d = ek.c.a;
            long andIncrement = ek.f.getAndIncrement();
            Vk vk = ek.b;
            vk.a(Vk.g, Long.valueOf(ek.f.get()));
            vk.b();
            uk.b = andIncrement;
            uk.c = TimeUnit.MILLISECONDS.toSeconds(Math.max(ek.i - ek.e, ek.j));
            x4.a.n.a(q5A, uk);
            if (ek.g) {
                ek.g = false;
                Vk vk2 = ek.b;
                vk2.a(Vk.i, Boolean.FALSE);
                vk2.b();
            }
        }
        PublicLogger publicLogger = this.a.m;
        int iOrdinal = ek.c.a.ordinal();
        if (iOrdinal == 0) {
            publicLogger.info("Finish foreground session", new Object[0]);
        } else if (iOrdinal == 1) {
            publicLogger.info("Finish background session", new Object[0]);
        }
        synchronized (ek) {
            Vk vk3 = ek.b;
            vk3.getClass();
            vk3.c = new gb();
            vk3.b();
            ek.h = null;
        }
    }

    public final synchronized void c(Q5 q5) {
        if (this.g == 0) {
            Ek ekB = this.d.b();
            if (a(ekB, q5)) {
                this.f = ekB;
                this.g = 3;
            } else {
                Ek ekB2 = this.e.b();
                if (a(ekB2, q5)) {
                    this.f = ekB2;
                    this.g = 2;
                } else {
                    this.f = null;
                    this.g = 1;
                }
            }
        }
        int iA = L7.a(this.g);
        if (iA == 0) {
            this.f = a(q5);
        } else if (iA == 1) {
            b(this.f, q5);
            this.f = a(q5);
        } else if (iA == 2) {
            if (a(this.f, q5)) {
                Ek ek = this.f;
                long j = q5.i;
                ek.i = j;
                Vk vk = ek.b;
                vk.a(Vk.d, Long.valueOf(j));
                vk.b();
            } else {
                this.f = a(q5);
            }
        }
    }

    public Sk(Y4 y4, Rk rk, X4 x4, ia iaVar, A2 a2) {
        this.a = y4;
        this.c = x4;
        this.d = iaVar;
        this.e = a2;
        this.b = rk;
    }

    public final Ek a(Q5 q5) {
        this.a.m.info("Start foreground session", new Object[0]);
        long j = q5.i;
        g gVar = this.d;
        Fk fk = new Fk(j, q5.j);
        gVar.getClass();
        Ek ekA = gVar.a(fk);
        this.g = 3;
        ((l5) this.a.p).e();
        X4 x4 = this.c;
        x4.a.n.a(Q5.a(q5, C0026oa.I.i()), a(ekA, j));
        return ekA;
    }

    public static Uk a(Ek ek, long j) {
        Uk uk = new Uk();
        uk.a = ek.d;
        long andIncrement = ek.f.getAndIncrement();
        Vk vk = ek.b;
        vk.a(Vk.g, Long.valueOf(ek.f.get()));
        vk.b();
        uk.b = andIncrement;
        Vk vk2 = ek.b;
        long j2 = j - ek.e;
        ek.j = j2;
        vk2.a(Vk.e, Long.valueOf(j2));
        uk.c = TimeUnit.MILLISECONDS.toSeconds(ek.j);
        uk.d = ek.c.a;
        return uk;
    }

    public final synchronized Ek b(Q5 q5) {
        if (this.g == 0) {
            Ek ekB = this.d.b();
            if (a(ekB, q5)) {
                this.f = ekB;
                this.g = 3;
            } else {
                Ek ekB2 = this.e.b();
                if (a(ekB2, q5)) {
                    this.f = ekB2;
                    this.g = 2;
                } else {
                    this.f = null;
                    this.g = 1;
                }
            }
        }
        if (this.g != 1 && !a(this.f, q5)) {
            this.g = 1;
            this.f = null;
        }
        int iA = L7.a(this.g);
        if (iA == 1) {
            Ek ek = this.f;
            long j = q5.i;
            ek.i = j;
            Vk vk = ek.b;
            vk.a(Vk.d, Long.valueOf(j));
            vk.b();
            return this.f;
        }
        if (iA != 2) {
            this.a.m.info("Start background session", new Object[0]);
            this.g = 2;
            long j2 = q5.i;
            g gVar = this.e;
            Fk fk = new Fk(j2, q5.j);
            gVar.getClass();
            Ek ekA = gVar.a(fk);
            if (this.a.t.c()) {
                X4 x4 = this.c;
                x4.a.n.a(Q5.a(q5, C0026oa.I.i()), a(ekA, q5.i));
            } else {
                int i = q5.d;
                cb cbVar = cb.EVENT_TYPE_UNDEFINED;
                if (i == 6145) {
                    X4 x5 = this.c;
                    x5.a.n.a(q5, a(ekA, j2));
                    X4 x6 = this.c;
                    x6.a.n.a(Q5.a(q5, C0026oa.I.i()), a(ekA, j2));
                }
            }
            this.f = ekA;
            return ekA;
        }
        return this.f;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x013b */
    public final boolean a(Ek ek, Q5 q5) {
        boolean z;
        boolean z2;
        if (ek == null) {
            return false;
        }
        long j = q5.i;
        boolean z3 = ek.d >= 0;
        if (ek.h == null) {
            synchronized (ek) {
                if (ek.h == null) {
                    try {
                        String asString = ek.a.e.a(ek.d, ek.c.a).getAsString("report_request_parameters");
                        if (!TextUtils.isEmpty(asString)) {
                            ek.h = new Tk(new JSONObject(asString));
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
        }
        Tk tk = ek.h;
        if (tk != null) {
            lh lhVar = (lh) ek.a.k.a();
            Boolean[] boolArr = new Boolean[7];
            boolArr[0] = Boolean.valueOf(TextUtils.equals(lhVar.getAnalyticsSdkVersionName(), tk.a));
            boolArr[1] = Boolean.valueOf(TextUtils.equals(lhVar.getAnalyticsSdkBuildNumber(), tk.b));
            boolArr[2] = Boolean.valueOf(TextUtils.equals(lhVar.getAppVersion(), tk.c));
            boolArr[3] = Boolean.valueOf(TextUtils.equals(lhVar.getAppBuildNumber(), tk.d));
            boolArr[4] = Boolean.valueOf(TextUtils.equals(lhVar.getOsVersion(), tk.e));
            boolArr[5] = Boolean.valueOf(tk.f == lhVar.getOsApiLevel());
            boolArr[6] = Boolean.valueOf(tk.g == lhVar.r);
            List listH = ud.j.h(boolArr);
            if (!(listH instanceof Collection) || !listH.isEmpty()) {
                Iterator it = listH.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (!((Boolean) it.next()).booleanValue()) {
                            z = false;
                        }
                    }
                }
            }
            z = true;
        } else {
            z = false;
        }
        long jElapsedRealtime = ek.k.elapsedRealtime();
        long j2 = ek.i;
        boolean z4 = jElapsedRealtime < j2;
        long j3 = j - j2;
        long j4 = j - ek.e;
        if (z4) {
            z2 = true;
        } else {
            TimeUnit timeUnit = TimeUnit.SECONDS;
            Hk hk = ek.c;
            int iIntValue = ((lh) ek.a.k.a()).f;
            Integer num = hk.d;
            if (num != null) {
                iIntValue = num.intValue();
            }
            if (j3 >= timeUnit.toMillis(iIntValue) || j4 >= timeUnit.toMillis(Ik.a)) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        boolean z5 = !z2;
        if (z3 && z && z5) {
            return true;
        }
        b(ek, q5);
        return false;
    }
}
