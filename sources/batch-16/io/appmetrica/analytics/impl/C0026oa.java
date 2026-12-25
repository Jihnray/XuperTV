package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;
import io.appmetrica.analytics.coreapi.internal.identifiers.PlatformIdentifiers;
import io.appmetrica.analytics.coreapi.internal.system.PermissionExtractor;
import io.appmetrica.analytics.coreutils.internal.ReferenceHolder;
import io.appmetrica.analytics.coreutils.internal.reflection.ReflectionUtils;
import io.appmetrica.analytics.coreutils.internal.services.UtilityServiceProvider;
import io.appmetrica.analytics.coreutils.internal.services.WaitForActivationDelayBarrier;
import io.appmetrica.analytics.coreutils.internal.system.SystemPropertiesHelper;
import io.appmetrica.analytics.locationapi.internal.LocationClient;
import java.io.File;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.oa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0026oa {
    public static volatile C0026oa I;
    public volatile N9 C;
    public C0281zk H;
    public final Context a;
    public volatile mg b;
    public volatile F6 c;
    public volatile S2 e;
    public volatile C0010nj f;
    public volatile U g;
    public volatile b2 h;
    public volatile PlatformIdentifiers i;
    public volatile C0160uf j;
    public volatile A3 k;
    public volatile af l;
    public volatile Bo m;
    public volatile fj n;
    public volatile Gb o;
    public Bl p;
    public volatile C0258yk r;
    public volatile Lb w;
    public volatile C0060pn x;
    public volatile C0166ul y;
    public volatile C0205wd z;
    public final C0001na q = new C0001na();
    public final Tc s = new Tc();
    public final Vc t = new Vc();
    public final im u = new im();
    public final fk v = new fk();
    public final Pd A = new Pd();
    public final UtilityServiceProvider B = new UtilityServiceProvider();
    public final C0011nk D = new C0011nk();
    public final ReferenceHolder E = new ReferenceHolder();
    public final C0236xk F = new C0236xk();
    public final j G = new j();
    public final lk d = new lk();

    public static void a(Context context) {
        if (I == null) {
            synchronized (C0026oa.class) {
                if (I == null) {
                    I = new C0026oa(context.getApplicationContext());
                }
            }
        }
    }

    public final synchronized Bo D() {
        if (this.m == null) {
            this.m = new Bo(this.a);
        }
        return this.m;
    }

    public final synchronized L2 z() {
        if (this.p == null) {
            Bl bl = new Bl(this.a);
            this.p = bl;
            this.u.a(bl);
        }
        return this.p;
    }

    public static C0026oa k() {
        return I;
    }

    public final im A() {
        return this.u;
    }

    public final C0281zk B() {
        File file;
        C0281zk c0281zk = this.H;
        if (c0281zk == null) {
            synchronized (this) {
                c0281zk = this.H;
                if (c0281zk == null) {
                    Context context = this.a;
                    String systemProperty = SystemPropertiesHelper.readSystemProperty("ro.yndx.metrica.db.dir");
                    String systemProperty2 = SystemPropertiesHelper.readSystemProperty("debug.yndx.iaa.db.dir");
                    if (me.l.j(systemProperty)) {
                        systemProperty = systemProperty2;
                    }
                    if (me.l.j(systemProperty)) {
                        file = null;
                    } else {
                        file = new File(systemProperty, context.getPackageName());
                        try {
                            file.mkdirs();
                        } catch (Exception unused) {
                            file = null;
                        }
                    }
                    c0281zk = new C0281zk(file);
                    this.H = c0281zk;
                }
            }
        }
        return c0281zk;
    }

    public final C0060pn C() {
        C0060pn c0060pn = this.x;
        if (c0060pn == null) {
            synchronized (this) {
                c0060pn = this.x;
                if (c0060pn == null) {
                    c0060pn = new C0060pn(this.a);
                    this.x = c0060pn;
                }
            }
        }
        return c0060pn;
    }

    public final void E() {
        if (this.j == null) {
            synchronized (this) {
                if (this.j == null) {
                    Rm rmA = Qm.a(ef.class);
                    Context context = this.a;
                    Sm sm = (Sm) rmA;
                    ProtobufStateStorage protobufStateStorageA = sm.a(context, sm.a(context));
                    ef efVar = (ef) protobufStateStorageA.read();
                    this.j = new C0160uf(this.a, protobufStateStorageA, new lf(), new cf(efVar), new C0137tf(), new kf(this.a), new C0052pf(k().y()), new ff(), efVar, "[PreloadInfoStorage]");
                }
            }
        }
    }

    public final j b() {
        return this.G;
    }

    public final U c() {
        U u = this.g;
        if (u == null) {
            synchronized (this) {
                u = this.g;
                if (u == null) {
                    u = new U(this.a, this.d.a(), this.u.b());
                    this.u.a(u);
                    this.g = u;
                }
            }
        }
        return u;
    }

    public final b2 d() {
        b2 b2Var = this.h;
        if (b2Var == null) {
            synchronized (this) {
                b2Var = this.h;
                if (b2Var == null) {
                    b2Var = new b2(this.a, c2.a());
                    this.h = b2Var;
                }
            }
        }
        return b2Var;
    }

    public final A3 f() {
        if (this.k == null) {
            synchronized (this) {
                if (this.k == null) {
                    Rm rmA = Qm.a(C0125t3.class);
                    Context context = this.a;
                    Sm sm = (Sm) rmA;
                    ProtobufStateStorage protobufStateStorageA = sm.a(context, sm.a(context));
                    this.k = new A3(this.a, protobufStateStorageA, new B3(), new C0019o3(), new E3(), new Ui(this.a), new C3(y()), new C0043p3(), (C0125t3) protobufStateStorageA.read(), "[ClidsInfoStorage]");
                }
            }
        }
        return this.k;
    }

    public final Context g() {
        return this.a;
    }

    public final F6 h() {
        if (this.c == null) {
            synchronized (this) {
                if (this.c == null) {
                    this.c = new F6(new E6(y()));
                }
            }
        }
        return this.c;
    }

    public final N9 i() {
        N9 n9 = this.C;
        if (n9 == null) {
            synchronized (this) {
                n9 = this.C;
                if (n9 == null) {
                    n9 = new N9(this.a);
                    this.C = n9;
                }
            }
        }
        return n9;
    }

    public final PermissionExtractor j() {
        C0166ul c0166ul = this.y;
        if (c0166ul != null) {
            return c0166ul;
        }
        synchronized (this) {
            C0166ul c0166ul2 = this.y;
            if (c0166ul2 != null) {
                return c0166ul2;
            }
            C0166ul c0166ul3 = new C0166ul(p().c.getAskForPermissionStrategy());
            this.y = c0166ul3;
            return c0166ul3;
        }
    }

    public final Gb l() {
        Gb gb = this.o;
        if (gb == null) {
            synchronized (this) {
                gb = this.o;
                if (gb == null) {
                    gb = new Gb(new P2(this.a, this.d.a()), new h2());
                    this.o = gb;
                }
            }
        }
        return gb;
    }

    public final Lb m() {
        Lb nb = this.w;
        if (nb == null) {
            synchronized (this) {
                nb = this.w;
                if (nb == null) {
                    Context context = this.a;
                    LocationClient locationClient = (LocationClient) ReflectionUtils.loadAndInstantiateClassWithDefaultConstructor("io.appmetrica.analytics.location.internal.LocationClientImpl", LocationClient.class);
                    nb = locationClient == null ? new Nb() : new Mb(context, new Tb(), locationClient);
                    this.w = nb;
                }
            }
        }
        return nb;
    }

    public final Vc o() {
        return this.t;
    }

    public final C0258yk p() {
        C0258yk c0258yk = this.r;
        if (c0258yk == null) {
            synchronized (this) {
                c0258yk = this.r;
                if (c0258yk == null) {
                    c0258yk = new C0258yk();
                    this.r = c0258yk;
                }
            }
        }
        return c0258yk;
    }

    public final C0205wd q() {
        C0205wd c0205wd = this.z;
        if (c0205wd == null) {
            synchronized (this) {
                c0205wd = this.z;
                if (c0205wd == null) {
                    c0205wd = new C0205wd(this.a, new oo());
                    this.z = c0205wd;
                }
            }
        }
        return c0205wd;
    }

    public final Pd r() {
        return this.A;
    }

    public final PlatformIdentifiers s() {
        PlatformIdentifiers platformIdentifiers = this.i;
        if (platformIdentifiers == null) {
            synchronized (this) {
                platformIdentifiers = this.i;
                if (platformIdentifiers == null) {
                    platformIdentifiers = new PlatformIdentifiers(c(), d());
                    this.i = platformIdentifiers;
                }
            }
        }
        return platformIdentifiers;
    }

    public final mg u() {
        if (this.b == null) {
            synchronized (this) {
                if (this.b == null) {
                    this.b = new mg(this.a, I.D().c);
                }
            }
        }
        return this.b;
    }

    public final fj v() {
        fj fjVar = this.n;
        if (fjVar == null) {
            synchronized (this) {
                fjVar = this.n;
                if (fjVar == null) {
                    fjVar = new fj(this.a);
                    this.n = fjVar;
                }
            }
        }
        return fjVar;
    }

    public final lk w() {
        return this.d;
    }

    public final C0236xk x() {
        return this.F;
    }

    public final af y() {
        if (this.l == null) {
            synchronized (this) {
                if (this.l == null) {
                    this.l = new af(B().d(this.a));
                }
            }
        }
        return this.l;
    }

    public C0026oa(Context context) {
        this.a = context;
    }

    public final h2 e() {
        return l().b;
    }

    public final Lb n() {
        return m();
    }

    public final C0160uf t() {
        E();
        return this.j;
    }

    public final WaitForActivationDelayBarrier a() {
        return this.B.getActivationBarrier();
    }
}
