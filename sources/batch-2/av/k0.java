package av;

import android.os.Looper;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-76c066f466f80a91fc50aa6040cd7a059c8b7b7d0853a33e3034b10dd66376bf */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k0 implements Runnable {
    public final /* synthetic */ int a;

    public /* synthetic */ k0(int i) {
        this.a = i;
    }

    private final void a() {
        try {
            d1.p();
            Object obj = d1.g;
            synchronized (obj) {
                d1.p = false;
                obj.notifyAll();
            }
        } catch (Throwable th) {
            try {
                th.getMessage();
            } finally {
                Object obj2 = d1.g;
                synchronized (obj2) {
                    d1.p = false;
                    obj2.notifyAll();
                }
            }
        }
    }

    private final void b() {
        synchronized (d1.d) {
            try {
                if (d1.k > 0 || !TextUtils.isEmpty(d1.m)) {
                    d1.m();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        c8.r rVar;
        switch (this.a) {
            case 0:
                synchronized (l0.f244b) {
                    Object obj = l0.a;
                    synchronized (obj) {
                        if (l0.f && !l0.o()) {
                            if (l0.i > 0 && System.currentTimeMillis() - l0.i < 12000) {
                                l0.h = false;
                                obj.notifyAll();
                                return;
                            }
                            l0.h = true;
                            c8.r rVar2 = null;
                            try {
                                boolean zU = l0.u();
                                synchronized (obj) {
                                    try {
                                        l0.h = false;
                                        if (!zU) {
                                            l0.i = System.currentTimeMillis();
                                        } else if (l0.f && l0.w == 0 && !TextUtils.isEmpty(l0.l) && !l0.l.equals(l0.u) && !l0.l.equals(l0.v) && (rVar = (c8.r) l0.f247x.get()) != null) {
                                            l0.v = l0.l;
                                            rVar2 = rVar;
                                        }
                                        obj.notifyAll();
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                    break;
                                }
                            } catch (Throwable th2) {
                                try {
                                    th2.getMessage();
                                    synchronized (l0.a) {
                                        l0.h = false;
                                        l0.i = System.currentTimeMillis();
                                        l0.a.notifyAll();
                                    }
                                } catch (Throwable th3) {
                                    Object obj2 = l0.a;
                                    synchronized (obj2) {
                                        l0.h = false;
                                        l0.i = System.currentTimeMillis();
                                        obj2.notifyAll();
                                        throw th3;
                                    }
                                }
                                break;
                            }
                            if (rVar2 != null) {
                                if (Looper.myLooper() == Looper.getMainLooper()) {
                                    try {
                                        rVar2.L2(false);
                                        break;
                                    } catch (Throwable unused) {
                                    }
                                } else {
                                    l0.f245c.post(new a(rVar2, 8));
                                }
                            }
                            return;
                        }
                        l0.h = false;
                        obj.notifyAll();
                        return;
                    }
                }
            case 1:
                try {
                    d1.a(false);
                    return;
                } catch (Throwable th4) {
                    th4.getMessage();
                    return;
                }
            case 2:
                a();
                return;
            case 3:
                b();
                return;
            default:
                d1.a.execute(new k0(3));
                return;
        }
    }
}
