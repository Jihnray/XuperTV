package b2;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b implements f, e {
    private final Object a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile e f299c;
    private volatile e d;
    private f.a e;
    private f.a f;

    private boolean l(e eVar) {
        f.a aVar;
        f.a aVar2 = this.e;
        f.a aVar3 = f.a.FAILED;
        if (aVar2 != aVar3) {
            return eVar.equals(this.f299c);
        }
        return eVar.equals(this.d) && ((aVar = this.f) == f.a.SUCCESS || aVar == aVar3);
    }

    private boolean m() {
        f fVar = this.f298b;
        return fVar == null || fVar.b(this);
    }

    private boolean n() {
        f fVar = this.f298b;
        return fVar == null || fVar.k(this);
    }

    private boolean o() {
        f fVar = this.f298b;
        return fVar == null || fVar.h(this);
    }

    @Override // b2.f, b2.e
    public boolean a() {
        boolean z;
        synchronized (this.a) {
            z = this.f299c.a() || this.d.a();
        }
        return z;
    }

    @Override // b2.f
    public boolean b(e eVar) {
        boolean z;
        synchronized (this.a) {
            z = m() && eVar.equals(this.f299c);
        }
        return z;
    }

    @Override // b2.f
    public f c() {
        f fVarC;
        synchronized (this.a) {
            f fVar = this.f298b;
            fVarC = fVar != null ? fVar.c() : this;
        }
        return fVarC;
    }

    @Override // b2.e
    public void clear() {
        synchronized (this.a) {
            f.a aVar = f.a.CLEARED;
            this.e = aVar;
            this.f299c.clear();
            if (this.f != aVar) {
                this.f = aVar;
                this.d.clear();
            }
        }
    }

    @Override // b2.f
    public void d(e eVar) {
        synchronized (this.a) {
            if (eVar.equals(this.f299c)) {
                this.e = f.a.SUCCESS;
            } else if (eVar.equals(this.d)) {
                this.f = f.a.SUCCESS;
            }
            f fVar = this.f298b;
            if (fVar != null) {
                fVar.d(this);
            }
        }
    }

    @Override // b2.e
    public boolean e(e eVar) {
        if (!(eVar instanceof b)) {
            return false;
        }
        b bVar = (b) eVar;
        return this.f299c.e(bVar.f299c) && this.d.e(bVar.d);
    }

    @Override // b2.f
    public void f(e eVar) {
        synchronized (this.a) {
            if (eVar.equals(this.d)) {
                this.f = f.a.FAILED;
                f fVar = this.f298b;
                if (fVar != null) {
                    fVar.f(this);
                }
                return;
            }
            this.e = f.a.FAILED;
            f.a aVar = this.f;
            f.a aVar2 = f.a.RUNNING;
            if (aVar != aVar2) {
                this.f = aVar2;
                this.d.i();
            }
        }
    }

    @Override // b2.e
    public boolean g() {
        boolean z;
        synchronized (this.a) {
            f.a aVar = this.e;
            f.a aVar2 = f.a.CLEARED;
            z = aVar == aVar2 && this.f == aVar2;
        }
        return z;
    }

    @Override // b2.f
    public boolean h(e eVar) {
        boolean zO;
        synchronized (this.a) {
            zO = o();
        }
        return zO;
    }

    @Override // b2.e
    public void i() {
        synchronized (this.a) {
            f.a aVar = this.e;
            f.a aVar2 = f.a.RUNNING;
            if (aVar != aVar2) {
                this.e = aVar2;
                this.f299c.i();
            }
        }
    }

    @Override // b2.e
    public boolean isRunning() {
        boolean z;
        synchronized (this.a) {
            f.a aVar = this.e;
            f.a aVar2 = f.a.RUNNING;
            z = aVar == aVar2 || this.f == aVar2;
        }
        return z;
    }

    @Override // b2.e
    public boolean j() {
        boolean z;
        synchronized (this.a) {
            f.a aVar = this.e;
            f.a aVar2 = f.a.SUCCESS;
            z = aVar == aVar2 || this.f == aVar2;
        }
        return z;
    }

    @Override // b2.f
    public boolean k(e eVar) {
        boolean z;
        synchronized (this.a) {
            z = n() && l(eVar);
        }
        return z;
    }

    public void p(e eVar, e eVar2) {
        this.f299c = eVar;
        this.d = eVar2;
    }

    @Override // b2.e
    public void pause() {
        synchronized (this.a) {
            f.a aVar = this.e;
            f.a aVar2 = f.a.RUNNING;
            if (aVar == aVar2) {
                this.e = f.a.PAUSED;
                this.f299c.pause();
            }
            if (this.f == aVar2) {
                this.f = f.a.PAUSED;
                this.d.pause();
            }
        }
    }

    public b(Object obj, f fVar) {
        f.a aVar = f.a.CLEARED;
        this.e = aVar;
        this.f = aVar;
        this.a = obj;
        this.f298b = fVar;
    }
}
