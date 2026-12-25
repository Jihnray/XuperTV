package com.bumptech.glide;

import android.annotation.SuppressLint;
import android.content.Context;
import android.widget.ImageView;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class k<TranscodeType> extends b2.a<k<TranscodeType>> {
    protected static final b2.i X = (b2.i) ((b2.i) ((b2.i) new b2.i().f(m1.j.c)).e0(h.d)).m0(true);
    private final Context A;
    private final l B;
    private final Class<TranscodeType> C;
    private final c D;
    private final e E;
    private m<?, ? super TranscodeType> F;
    private Object G;
    private List<b2.h<TranscodeType>> H;
    private k<TranscodeType> I;
    private k<TranscodeType> J;
    private Float K;
    private boolean L = true;
    private boolean V;
    private boolean W;

    public <Y extends c2.j<TranscodeType>> Y B0(Y y) {
        return (Y) D0(y, null, f2.e.b());
    }

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;
        static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[h.values().length];
            b = iArr;
            try {
                iArr[h.d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[h.c.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[h.b.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[h.a.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            a = iArr2;
            try {
                iArr2[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[ImageView.ScaleType.FIT_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[ImageView.ScaleType.FIT_XY.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[ImageView.ScaleType.CENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    private b2.e K0(Object obj, c2.j<TranscodeType> jVar, b2.h<TranscodeType> hVar, b2.a<?> aVar, b2.f fVar, m<?, ? super TranscodeType> mVar, h hVar2, int i, int i2, Executor executor) {
        Context context = this.A;
        e eVar = this.E;
        return b2.k.y(context, eVar, obj, this.G, this.C, aVar, i, i2, hVar2, jVar, hVar, this.H, fVar, eVar.f(), mVar.b(), executor);
    }

    private b2.e v0(c2.j<TranscodeType> jVar, b2.h<TranscodeType> hVar, b2.a<?> aVar, Executor executor) {
        return w0(new Object(), jVar, hVar, null, this.F, aVar.A(), aVar.v(), aVar.u(), aVar, executor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private b2.e w0(Object obj, c2.j<TranscodeType> jVar, b2.h<TranscodeType> hVar, b2.f fVar, m<?, ? super TranscodeType> mVar, h hVar2, int i, int i2, b2.a<?> aVar, Executor executor) {
        b2.f fVar2;
        b2.f bVar;
        if (this.J != null) {
            bVar = new b2.b(obj, fVar);
            fVar2 = bVar;
        } else {
            fVar2 = null;
            bVar = fVar;
        }
        b2.e eVarX0 = x0(obj, jVar, hVar, bVar, mVar, hVar2, i, i2, aVar, executor);
        if (fVar2 == null) {
            return eVarX0;
        }
        int iV = this.J.v();
        int iU = this.J.u();
        if (f2.l.v(i, i2) && !this.J.U()) {
            iV = aVar.v();
            iU = aVar.u();
        }
        k<TranscodeType> kVar = this.J;
        b2.b bVar2 = fVar2;
        bVar2.p(eVarX0, kVar.w0(obj, jVar, hVar, bVar2, kVar.F, kVar.A(), iV, iU, this.J, executor));
        return bVar2;
    }

    private b2.e x0(Object obj, c2.j<TranscodeType> jVar, b2.h<TranscodeType> hVar, b2.f fVar, m<?, ? super TranscodeType> mVar, h hVar2, int i, int i2, b2.a<?> aVar, Executor executor) {
        k<TranscodeType> kVar = this.I;
        if (kVar == null) {
            if (this.K == null) {
                return K0(obj, jVar, hVar, aVar, fVar, mVar, hVar2, i, i2, executor);
            }
            b2.l lVar = new b2.l(obj, fVar);
            lVar.o(K0(obj, jVar, hVar, aVar, lVar, mVar, hVar2, i, i2, executor), K0(obj, jVar, hVar, aVar.c().l0(this.K.floatValue()), lVar, mVar, z0(hVar2), i, i2, executor));
            return lVar;
        }
        if (this.W) {
            throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
        }
        m<?, ? super TranscodeType> mVar2 = kVar.L ? mVar : kVar.F;
        h hVarA = kVar.M() ? this.I.A() : z0(hVar2);
        int iV = this.I.v();
        int iU = this.I.u();
        if (f2.l.v(i, i2) && !this.I.U()) {
            iV = aVar.v();
            iU = aVar.u();
        }
        b2.l lVar2 = new b2.l(obj, fVar);
        b2.e eVarK0 = K0(obj, jVar, hVar, aVar, lVar2, mVar, hVar2, i, i2, executor);
        this.W = true;
        k<TranscodeType> kVar2 = this.I;
        b2.e eVarW0 = kVar2.w0(obj, jVar, hVar, lVar2, mVar2, hVarA, iV, iU, kVar2, executor);
        this.W = false;
        lVar2.o(eVarK0, eVarW0);
        return lVar2;
    }

    private h z0(h hVar) {
        int i = a.b[hVar.ordinal()];
        if (i == 1) {
            return h.c;
        }
        if (i == 2) {
            return h.b;
        }
        if (i == 3 || i == 4) {
            return h.a;
        }
        throw new IllegalArgumentException("unknown priority: " + A());
    }

    public b2.d<TranscodeType> L0() {
        return M0(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public b2.d<TranscodeType> M0(int i, int i2) {
        b2.g gVar = new b2.g(i, i2);
        return (b2.d) D0(gVar, gVar, f2.e.a());
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return super.equals(kVar) && Objects.equals(this.C, kVar.C) && this.F.equals(kVar.F) && Objects.equals(this.G, kVar.G) && Objects.equals(this.H, kVar.H) && Objects.equals(this.I, kVar.I) && Objects.equals(this.J, kVar.J) && Objects.equals(this.K, kVar.K) && this.L == kVar.L && this.V == kVar.V;
    }

    @SuppressLint({"CheckResult"})
    protected k(c cVar, l lVar, Class<TranscodeType> cls, Context context) {
        this.D = cVar;
        this.B = lVar;
        this.C = cls;
        this.A = context;
        this.F = lVar.k(cls);
        this.E = cVar.j();
        A0(lVar.i());
        a(lVar.j());
    }

    @SuppressLint({"CheckResult"})
    private void A0(List<b2.h<Object>> list) {
        Iterator<b2.h<Object>> it = list.iterator();
        while (it.hasNext()) {
            t0((b2.h) it.next());
        }
    }

    private <Y extends c2.j<TranscodeType>> Y C0(Y y, b2.h<TranscodeType> hVar, b2.a<?> aVar, Executor executor) {
        f2.k.d(y);
        if (this.V) {
            b2.e eVarV0 = v0(y, hVar, aVar, executor);
            b2.e request = y.getRequest();
            if (eVarV0.e(request) && !F0(aVar, request)) {
                if (!((b2.e) f2.k.d(request)).isRunning()) {
                    request.i();
                }
                return y;
            }
            this.B.f(y);
            y.setRequest(eVarV0);
            this.B.s(y, eVarV0);
            return y;
        }
        throw new IllegalArgumentException("You must call #load() before calling #into()");
    }

    private boolean F0(b2.a<?> aVar, b2.e eVar) {
        if (!aVar.L() && eVar.j()) {
            return true;
        }
        return false;
    }

    private k<TranscodeType> J0(Object obj) {
        if (J()) {
            return clone().J0(obj);
        }
        this.G = obj;
        this.V = true;
        return (k) i0();
    }

    <Y extends c2.j<TranscodeType>> Y D0(Y y, b2.h<TranscodeType> hVar, Executor executor) {
        return (Y) C0(y, hVar, this, executor);
    }

    public c2.k<ImageView, TranscodeType> E0(ImageView imageView) {
        b2.a aVarW;
        f2.l.b();
        f2.k.d(imageView);
        if (!T() && R() && imageView.getScaleType() != null) {
            switch (a.a[imageView.getScaleType().ordinal()]) {
                case 1:
                    aVarW = c().W();
                    break;
                case 2:
                    aVarW = c().X();
                    break;
                case 3:
                case 4:
                case 5:
                    aVarW = c().Y();
                    break;
                case 6:
                    aVarW = c().X();
                    break;
                default:
                    aVarW = this;
                    break;
            }
        } else {
            aVarW = this;
        }
        return (c2.k) C0(this.E.a(imageView, this.C), null, aVarW, f2.e.b());
    }

    public k<TranscodeType> G0(File file) {
        return J0(file);
    }

    public k<TranscodeType> H0(Object obj) {
        return J0(obj);
    }

    public k<TranscodeType> I0(String str) {
        return J0(str);
    }

    public int hashCode() {
        return f2.l.r(this.V, f2.l.r(this.L, f2.l.q(this.K, f2.l.q(this.J, f2.l.q(this.I, f2.l.q(this.H, f2.l.q(this.G, f2.l.q(this.F, f2.l.q(this.C, super.hashCode())))))))));
    }

    public k<TranscodeType> t0(b2.h<TranscodeType> hVar) {
        if (J()) {
            return clone().t0(hVar);
        }
        if (hVar != null) {
            if (this.H == null) {
                this.H = new ArrayList();
            }
            this.H.add(hVar);
        }
        return (k) i0();
    }

    /* JADX INFO: renamed from: u0, reason: from bridge method before code generation */
    public k<TranscodeType> a(b2.a<?> aVar) {
        f2.k.d(aVar);
        return (k) super.a(aVar);
    }

    /* JADX INFO: renamed from: y0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public k<TranscodeType> clone() {
        k<TranscodeType> kVar = (k) super.c();
        kVar.F = kVar.F.a();
        if (kVar.H != null) {
            kVar.H = new ArrayList(kVar.H);
        }
        k<TranscodeType> kVar2 = kVar.I;
        if (kVar2 != null) {
            kVar.I = kVar2.clone();
        }
        k<TranscodeType> kVar3 = kVar.J;
        if (kVar3 != null) {
            kVar.J = kVar3.clone();
        }
        return kVar;
    }
}
