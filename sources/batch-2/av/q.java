package av;

import android.os.Handler;
import android.os.Looper;
import antlr.Version;
import core.request.result.GetAuthInfoResult;
import core.request.result.GetAuthInfoResultData;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-76c066f466f80a91fc50aa6040cd7a059c8b7b7d0853a33e3034b10dd66376bf */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class q {
    public static final Handler a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f266b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final WeakHashMap f267c = new WeakHashMap();

    public static void a(r6.r rVar) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            rVar.n3(false);
        } else {
            a.post(new a(rVar, 2));
        }
    }

    public static void b(c8.r rVar, int i) {
        if (rVar == null) {
            return;
        }
        GetAuthInfoResult getAuthInfoResultG = ab.a.a.g();
        GetAuthInfoResultData data = getAuthInfoResultG != null ? getAuthInfoResultG.getData() : null;
        if (data != null) {
            data.setHasFreeAuth("1");
            if (i > 0 && data.getRemainingDays() <= 0) {
                data.setRemainingDays(i);
            }
            if ("1".equals(data.getUserIdentity())) {
                data.setUserIdentity(Version.patchlevel);
            }
        }
        rVar.L2(false);
        rVar.g2();
    }

    public static void c(r6.r rVar) {
        if (rVar == null) {
            return;
        }
        synchronized (f266b) {
            try {
                WeakHashMap weakHashMap = f267c;
                p pVar = (p) weakHashMap.get(rVar);
                if (pVar == null) {
                    pVar = new p();
                    weakHashMap.put(rVar, pVar);
                }
                pVar.a = true;
                if (pVar.f262b) {
                    return;
                }
                pVar.f262b = true;
                o oVar = pVar.f263c;
                pVar.f263c = null;
                if (oVar != null) {
                    a.removeCallbacks(oVar);
                }
                a(rVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void d(r6.r rVar, long j) {
        o oVar;
        o oVar2;
        boolean z;
        if (rVar == null) {
            return;
        }
        synchronized (f266b) {
            try {
                WeakHashMap weakHashMap = f267c;
                p pVar = (p) weakHashMap.get(rVar);
                if (pVar == null) {
                    pVar = new p();
                    weakHashMap.put(rVar, pVar);
                }
                if (pVar.f262b) {
                    return;
                }
                if (pVar.a) {
                    z = true;
                    pVar.f262b = true;
                    oVar = pVar.f263c;
                    oVar2 = null;
                    pVar.f263c = null;
                } else {
                    oVar = pVar.f263c;
                    z = false;
                    oVar2 = new o(pVar, rVar, 0);
                    pVar.f263c = oVar2;
                }
                if (oVar != null) {
                    a.removeCallbacks(oVar);
                }
                if (z) {
                    a(rVar);
                    return;
                }
                if (oVar2 != null) {
                    if (j < 0) {
                        j = 0;
                    }
                    if (!d1.o && j < 12000) {
                        j = 12000;
                    }
                    a.postDelayed(oVar2, Math.min(j, 15000L));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean e() {
        eb.e0 e0Var = eb.e0.a;
        if (!e0Var.E()) {
            return false;
        }
        g7.f fVar = g7.f.a;
        ArrayList arrayListX = fVar.x();
        if (arrayListX != null && !arrayListX.isEmpty() && fVar.v() != null) {
            return true;
        }
        e0Var.W(false);
        e0Var.f0(false);
        return false;
    }
}
