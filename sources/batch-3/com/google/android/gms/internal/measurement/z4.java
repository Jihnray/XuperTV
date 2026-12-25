package com.google.android.gms.internal.measurement;

import com.bytedance.boost_multidex.BuildConfig;
import com.bytedance.boost_multidex.Constants;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class z4 extends f9 implements ma {
    public static final /* synthetic */ int zza = 0;
    private static final z4 zze;
    private boolean zzA;
    private long zzC;
    private int zzD;
    private boolean zzG;
    private int zzJ;
    private int zzK;
    private int zzL;
    private long zzN;
    private long zzO;
    private int zzR;
    private c5 zzT;
    private long zzV;
    private long zzW;
    private int zzZ;
    private boolean zzaa;
    private boolean zzac;
    private u4 zzad;
    private int zzf;
    private int zzg;
    private int zzh;
    private long zzk;
    private long zzl;
    private long zzm;
    private long zzn;
    private long zzo;
    private int zzt;
    private long zzx;
    private long zzy;
    private l9 zzi = f9.n();
    private l9 zzj = f9.n();
    private String zzp = BuildConfig.FLAVOR;
    private String zzq = BuildConfig.FLAVOR;
    private String zzr = BuildConfig.FLAVOR;
    private String zzs = BuildConfig.FLAVOR;
    private String zzu = BuildConfig.FLAVOR;
    private String zzv = BuildConfig.FLAVOR;
    private String zzw = BuildConfig.FLAVOR;
    private String zzz = BuildConfig.FLAVOR;
    private String zzB = BuildConfig.FLAVOR;
    private String zzE = BuildConfig.FLAVOR;
    private String zzF = BuildConfig.FLAVOR;
    private l9 zzH = f9.n();
    private String zzI = BuildConfig.FLAVOR;
    private String zzM = BuildConfig.FLAVOR;
    private String zzP = BuildConfig.FLAVOR;
    private String zzQ = BuildConfig.FLAVOR;
    private String zzS = BuildConfig.FLAVOR;
    private j9 zzU = f9.k();
    private String zzX = BuildConfig.FLAVOR;
    private String zzY = BuildConfig.FLAVOR;
    private String zzab = BuildConfig.FLAVOR;
    private String zzae = BuildConfig.FLAVOR;
    private l9 zzaf = f9.n();
    private String zzag = BuildConfig.FLAVOR;

    static /* synthetic */ void C0(z4 z4Var) {
        z4Var.zzg &= -8193;
        z4Var.zzae = zze.zzae;
    }

    static /* synthetic */ void L0(z4 z4Var, long j) {
        z4Var.zzf |= 2;
        z4Var.zzk = j;
    }

    static /* synthetic */ void M0(z4 z4Var, long j) {
        z4Var.zzf |= 4;
        z4Var.zzl = j;
    }

    static /* synthetic */ void N0(z4 z4Var, long j) {
        z4Var.zzf |= 8;
        z4Var.zzm = j;
    }

    static /* synthetic */ void O(z4 z4Var) {
        z4Var.zzf &= Integer.MAX_VALUE;
        z4Var.zzP = zze.zzP;
    }

    static /* synthetic */ void O0(z4 z4Var, long j) {
        z4Var.zzf |= 16;
        z4Var.zzn = j;
    }

    static /* synthetic */ void P0(z4 z4Var) {
        z4Var.zzf &= -17;
        z4Var.zzn = 0L;
    }

    static /* synthetic */ void Q(z4 z4Var, int i) {
        z4Var.zzg |= 2;
        z4Var.zzR = i;
    }

    static /* synthetic */ void Q0(z4 z4Var, long j) {
        z4Var.zzf |= 32;
        z4Var.zzo = j;
    }

    static /* synthetic */ void R0(z4 z4Var) {
        z4Var.zzf &= -33;
        z4Var.zzo = 0L;
    }

    static /* synthetic */ void S0(z4 z4Var, String str) {
        z4Var.zzf |= 64;
        z4Var.zzp = "android";
    }

    static /* synthetic */ void U0(z4 z4Var) {
        z4Var.zzf &= -129;
        z4Var.zzq = zze.zzq;
    }

    static /* synthetic */ void W(z4 z4Var, long j) {
        z4Var.zzg |= 16;
        z4Var.zzV = j;
    }

    static /* synthetic */ void W0(z4 z4Var) {
        z4Var.zzf &= -257;
        z4Var.zzr = zze.zzr;
    }

    static /* synthetic */ void X(z4 z4Var, long j) {
        z4Var.zzg |= 32;
        z4Var.zzW = j;
    }

    static /* synthetic */ void Y(z4 z4Var, String str) {
        z4Var.zzg |= 128;
        z4Var.zzY = str;
    }

    static /* synthetic */ void Y0(z4 z4Var, int i) {
        z4Var.zzf |= 1024;
        z4Var.zzt = i;
    }

    static /* synthetic */ void c0(z4 z4Var, long j) {
        z4Var.zzf |= 16384;
        z4Var.zzx = j;
    }

    static /* synthetic */ void d0(z4 z4Var, long j) {
        z4Var.zzf |= 32768;
        z4Var.zzy = 73000L;
    }

    static /* synthetic */ void f0(z4 z4Var) {
        z4Var.zzf &= -65537;
        z4Var.zzz = zze.zzz;
    }

    static /* synthetic */ void g0(z4 z4Var, boolean z) {
        z4Var.zzf |= 131072;
        z4Var.zzA = z;
    }

    static /* synthetic */ void h0(z4 z4Var) {
        z4Var.zzf &= -131073;
        z4Var.zzA = false;
    }

    static /* synthetic */ void j0(z4 z4Var) {
        z4Var.zzf &= -262145;
        z4Var.zzB = zze.zzB;
    }

    static /* synthetic */ void k0(z4 z4Var, long j) {
        z4Var.zzf |= 524288;
        z4Var.zzC = j;
    }

    static /* synthetic */ void l0(z4 z4Var, int i) {
        z4Var.zzf |= 1048576;
        z4Var.zzD = i;
    }

    static /* synthetic */ void m0(z4 z4Var, String str) {
        z4Var.zzf |= 2097152;
        z4Var.zzE = str;
    }

    static /* synthetic */ void n0(z4 z4Var) {
        z4Var.zzf &= -2097153;
        z4Var.zzE = zze.zzE;
    }

    static /* synthetic */ void p0(z4 z4Var, boolean z) {
        z4Var.zzf |= 8388608;
        z4Var.zzG = z;
    }

    static /* synthetic */ void t0(z4 z4Var, int i) {
        z4Var.zzf |= 33554432;
        z4Var.zzJ = i;
    }

    static /* synthetic */ void u0(z4 z4Var, int i) {
        z4Var.zzf |= 1;
        z4Var.zzh = 1;
    }

    static /* synthetic */ void v0(z4 z4Var) {
        z4Var.zzf &= -268435457;
        z4Var.zzM = zze.zzM;
    }

    static /* synthetic */ void w0(z4 z4Var, long j) {
        z4Var.zzf |= 536870912;
        z4Var.zzN = j;
    }

    public final String A() {
        return this.zzr;
    }

    public final boolean A0() {
        return (this.zzf & 1048576) != 0;
    }

    public final long A1() {
        return this.zzN;
    }

    public final String B() {
        return this.zzP;
    }

    public final long B1() {
        return this.zzC;
    }

    public final String C() {
        return this.zzI;
    }

    public final long C1() {
        return this.zzV;
    }

    public final String D() {
        return this.zzF;
    }

    public final long D1() {
        return this.zzm;
    }

    public final long E1() {
        return this.zzx;
    }

    public final String F() {
        return this.zzE;
    }

    public final long F1() {
        return this.zzo;
    }

    public final String G() {
        return this.zzq;
    }

    public final long G1() {
        return this.zzn;
    }

    public final String H() {
        return this.zzp;
    }

    public final long H1() {
        return this.zzl;
    }

    public final String I() {
        return this.zzz;
    }

    public final long I1() {
        return this.zzk;
    }

    public final String J() {
        return this.zzae;
    }

    public final long J1() {
        return this.zzy;
    }

    public final String K() {
        return this.zzs;
    }

    public final List L() {
        return this.zzH;
    }

    public final List M() {
        return this.zzi;
    }

    public final List N() {
        return this.zzj;
    }

    public final String O1() {
        return this.zzS;
    }

    public final String P1() {
        return this.zzv;
    }

    public final String Q1() {
        return this.zzB;
    }

    public final String R1() {
        return this.zzu;
    }

    public final int a0() {
        return this.zzJ;
    }

    public final int b1() {
        return this.zzD;
    }

    public final boolean e1() {
        return (this.zzf & 536870912) != 0;
    }

    public final boolean f1() {
        return (this.zzg & 128) != 0;
    }

    public final boolean g1() {
        return (this.zzf & 524288) != 0;
    }

    public final boolean h1() {
        return (this.zzg & 16) != 0;
    }

    public final boolean i1() {
        return (this.zzf & 8) != 0;
    }

    public final boolean j1() {
        return (this.zzf & 16384) != 0;
    }

    public final boolean k1() {
        return (this.zzf & 131072) != 0;
    }

    public final boolean l1() {
        return (this.zzf & 32) != 0;
    }

    public final boolean m1() {
        return (this.zzf & 16) != 0;
    }

    public final boolean n1() {
        return (this.zzf & 1) != 0;
    }

    public final boolean o1() {
        return (this.zzg & 2) != 0;
    }

    public final boolean p1() {
        return (this.zzf & 8388608) != 0;
    }

    public final boolean q1() {
        return (this.zzg & Constants.BUFFER_SIZE) != 0;
    }

    public final boolean r1() {
        return (this.zzf & 4) != 0;
    }

    public final boolean s1() {
        return (this.zzf & 1024) != 0;
    }

    public final boolean t1() {
        return (this.zzf & 2) != 0;
    }

    public final boolean u1() {
        return (this.zzf & 32768) != 0;
    }

    public final int w1() {
        return this.zzh;
    }

    public final boolean x0() {
        return this.zzA;
    }

    public final int x1() {
        return this.zzR;
    }

    public final String y() {
        return this.zzw;
    }

    public final boolean y0() {
        return this.zzG;
    }

    public final int y1() {
        return this.zzt;
    }

    public final String z() {
        return this.zzY;
    }

    public final boolean z0() {
        return (this.zzf & 33554432) != 0;
    }

    static {
        z4 z4Var = new z4();
        zze = z4Var;
        f9.s(z4.class, z4Var);
    }

    static /* synthetic */ void D0(z4 z4Var, Iterable iterable) {
        l9 l9Var = z4Var.zzaf;
        if (!l9Var.d()) {
            z4Var.zzaf = f9.o(l9Var);
        }
        n7.h(iterable, z4Var.zzaf);
    }

    public static y4 L1() {
        return (y4) zze.t();
    }

    static /* synthetic */ void U(z4 z4Var, Iterable iterable) {
        j9 j9Var = z4Var.zzU;
        if (!j9Var.d()) {
            int size = j9Var.size();
            z4Var.zzU = j9Var.j(size == 0 ? 10 : size + size);
        }
        n7.h(iterable, z4Var.zzU);
    }

    private final void c1() {
        l9 l9Var = this.zzi;
        if (l9Var.d()) {
            return;
        }
        this.zzi = f9.o(l9Var);
    }

    private final void d1() {
        l9 l9Var = this.zzj;
        if (l9Var.d()) {
            return;
        }
        this.zzj = f9.o(l9Var);
    }

    static /* synthetic */ void q0(z4 z4Var, Iterable iterable) {
        l9 l9Var = z4Var.zzH;
        if (!l9Var.d()) {
            z4Var.zzH = f9.o(l9Var);
        }
        n7.h(iterable, z4Var.zzH);
    }

    public final o4 K1(int i) {
        return (o4) this.zzi.get(i);
    }

    public final i5 N1(int i) {
        return (i5) this.zzj.get(i);
    }

    public final int v1() {
        return this.zzi.size();
    }

    @Override // com.google.android.gms.internal.measurement.f9
    protected final Object w(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return f9.q(zze, "\u00014\u0000\u0002\u0001A4\u0000\u0005\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဂ\u0001\u0005ဂ\u0002\u0006ဂ\u0003\u0007ဂ\u0005\bဈ\u0006\tဈ\u0007\nဈ\b\u000bဈ\t\fင\n\rဈ\u000b\u000eဈ\f\u0010ဈ\r\u0011ဂ\u000e\u0012ဂ\u000f\u0013ဈ\u0010\u0014ဇ\u0011\u0015ဈ\u0012\u0016ဂ\u0013\u0017င\u0014\u0018ဈ\u0015\u0019ဈ\u0016\u001aဂ\u0004\u001cဇ\u0017\u001d\u001b\u001eဈ\u0018\u001fင\u0019 င\u001a!င\u001b\"ဈ\u001c#ဂ\u001d$ဂ\u001e%ဈ\u001f&ဈ 'င!)ဈ\",ဉ#-\u001d.ဂ$/ဂ%2ဈ&4ဈ'5ဌ(7ဇ)9ဈ*:ဇ+;ဉ,?ဈ-@\u001aAဈ.", new Object[]{"zzf", "zzg", "zzh", "zzi", o4.class, "zzj", i5.class, "zzk", "zzl", "zzm", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzA", "zzB", "zzC", "zzD", "zzE", "zzF", "zzn", "zzG", "zzH", k4.class, "zzI", "zzJ", "zzK", "zzL", "zzM", "zzN", "zzO", "zzP", "zzQ", "zzR", "zzS", "zzT", "zzU", "zzV", "zzW", "zzX", "zzY", "zzZ", g4.a, "zzaa", "zzab", "zzac", "zzad", "zzae", "zzaf", "zzag"});
        }
        if (i2 == 3) {
            return new z4();
        }
        f4 f4Var = null;
        if (i2 == 4) {
            return new y4(f4Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zze;
    }

    public final int z1() {
        return this.zzj.size();
    }

    private z4() {
    }

    static /* synthetic */ void B0(z4 z4Var, String str) {
        str.getClass();
        z4Var.zzg |= Constants.BUFFER_SIZE;
        z4Var.zzae = str;
    }

    static /* synthetic */ void F0(z4 z4Var, String str) {
        str.getClass();
        z4Var.zzg |= 16384;
        z4Var.zzag = str;
    }

    static /* synthetic */ void G0(z4 z4Var, int i) {
        z4Var.c1();
        z4Var.zzi.remove(i);
    }

    static /* synthetic */ void H0(z4 z4Var, int i, i5 i5Var) {
        i5Var.getClass();
        z4Var.d1();
        z4Var.zzj.set(i, i5Var);
    }

    static /* synthetic */ void I0(z4 z4Var, i5 i5Var) {
        i5Var.getClass();
        z4Var.d1();
        z4Var.zzj.add(i5Var);
    }

    static /* synthetic */ void J0(z4 z4Var, Iterable iterable) {
        z4Var.d1();
        n7.h(iterable, z4Var.zzj);
    }

    static /* synthetic */ void K0(z4 z4Var, int i) {
        z4Var.d1();
        z4Var.zzj.remove(i);
    }

    static /* synthetic */ void R(z4 z4Var, int i, o4 o4Var) {
        o4Var.getClass();
        z4Var.c1();
        z4Var.zzi.set(i, o4Var);
    }

    static /* synthetic */ void S(z4 z4Var, String str) {
        str.getClass();
        z4Var.zzg |= 4;
        z4Var.zzS = str;
    }

    static /* synthetic */ void T(z4 z4Var, c5 c5Var) {
        c5Var.getClass();
        z4Var.zzT = c5Var;
        z4Var.zzg |= 8;
    }

    static /* synthetic */ void T0(z4 z4Var, String str) {
        str.getClass();
        z4Var.zzf |= 128;
        z4Var.zzq = str;
    }

    static /* synthetic */ void V(z4 z4Var, o4 o4Var) {
        o4Var.getClass();
        z4Var.c1();
        z4Var.zzi.add(o4Var);
    }

    static /* synthetic */ void V0(z4 z4Var, String str) {
        str.getClass();
        z4Var.zzf |= 256;
        z4Var.zzr = str;
    }

    static /* synthetic */ void X0(z4 z4Var, String str) {
        str.getClass();
        z4Var.zzf |= 512;
        z4Var.zzs = str;
    }

    static /* synthetic */ void Z(z4 z4Var, Iterable iterable) {
        z4Var.c1();
        n7.h(iterable, z4Var.zzi);
    }

    static /* synthetic */ void Z0(z4 z4Var, String str) {
        str.getClass();
        z4Var.zzf |= 2048;
        z4Var.zzu = str;
    }

    static /* synthetic */ void a1(z4 z4Var, String str) {
        str.getClass();
        z4Var.zzf |= 4096;
        z4Var.zzv = str;
    }

    static /* synthetic */ void b0(z4 z4Var, String str) {
        str.getClass();
        z4Var.zzf |= Constants.BUFFER_SIZE;
        z4Var.zzw = str;
    }

    static /* synthetic */ void e0(z4 z4Var, String str) {
        str.getClass();
        z4Var.zzf |= 65536;
        z4Var.zzz = str;
    }

    static /* synthetic */ void i0(z4 z4Var, String str) {
        str.getClass();
        z4Var.zzf |= 262144;
        z4Var.zzB = str;
    }

    static /* synthetic */ void o0(z4 z4Var, String str) {
        str.getClass();
        z4Var.zzf |= 4194304;
        z4Var.zzF = str;
    }

    static /* synthetic */ void s0(z4 z4Var, String str) {
        str.getClass();
        z4Var.zzf |= 16777216;
        z4Var.zzI = str;
    }
}
