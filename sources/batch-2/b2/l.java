package b2;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class l implements f, e {
    private final f a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f310b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile e f311c;
    private volatile e d;
    private f.a e;
    private f.a f;
    private boolean g;

    private boolean l() {
        f fVar = this.a;
        return fVar == null || fVar.b(this);
    }

    private boolean m() {
        f fVar = this.a;
        return fVar == null || fVar.k(this);
    }

    private boolean n() {
        f fVar = this.a;
        return fVar == null || fVar.h(this);
    }

    @Override // b2.f, b2.e
    public boolean a() {
        boolean z;
        synchronized (this.f310b) {
            z = this.d.a() || this.f311c.a();
        }
        return z;
    }

    @Override // b2.f
    public boolean b(e eVar) {
        boolean z;
        synchronized (this.f310b) {
            z = l() && eVar.equals(this.f311c) && this.e != f.a.PAUSED;
        }
        return z;
    }

    @Override // b2.f
    public f c() {
        f fVarC;
        synchronized (this.f310b) {
            f fVar = this.a;
            fVarC = fVar != null ? fVar.c() : this;
        }
        return fVarC;
    }

    @Override // b2.e
    public void clear() {
        synchronized (this.f310b) {
            this.g = false;
            f.a aVar = f.a.CLEARED;
            this.e = aVar;
            this.f = aVar;
            this.d.clear();
            this.f311c.clear();
        }
    }

    @Override // b2.f
    public void d(e eVar) {
        synchronized (this.f310b) {
            if (eVar.equals(this.d)) {
                this.f = f.a.SUCCESS;
                return;
            }
            this.e = f.a.SUCCESS;
            f fVar = this.a;
            if (fVar != null) {
                fVar.d(this);
            }
            if (!this.f.e()) {
                this.d.clear();
            }
        }
    }

    @Override // b2.e
    public boolean e(e eVar) {
        if (!(eVar instanceof l)) {
            return false;
        }
        l lVar = (l) eVar;
        if (this.f311c == null) {
            if (lVar.f311c != null) {
                return false;
            }
        } else if (!this.f311c.e(lVar.f311c)) {
            return false;
        }
        if (this.d == null) {
            if (lVar.d != null) {
                return false;
            }
        } else if (!this.d.e(lVar.d)) {
            return false;
        }
        return true;
    }

    @Override // b2.f
    public void f(e eVar) {
        synchronized (this.f310b) {
            if (!eVar.equals(this.f311c)) {
                this.f = f.a.FAILED;
                return;
            }
            this.e = f.a.FAILED;
            f fVar = this.a;
            if (fVar != null) {
                fVar.f(this);
            }
        }
    }

    @Override // b2.e
    public boolean g() {
        boolean z;
        synchronized (this.f310b) {
            z = this.e == f.a.CLEARED;
        }
        return z;
    }

    @Override // b2.f
    public boolean h(e eVar) {
        boolean z;
        synchronized (this.f310b) {
            z = n() && (eVar.equals(this.f311c) || this.e != f.a.SUCCESS);
        }
        return z;
    }

    @Override // b2.e
    public void i() {
        synchronized (this.f310b) {
            this.g = true;
            try {
                if (this.e != f.a.SUCCESS) {
                    f.a aVar = this.f;
                    f.a aVar2 = f.a.RUNNING;
                    if (aVar != aVar2) {
                        this.f = aVar2;
                        this.d.i();
                    }
                }
                if (this.g) {
                    f.a aVar3 = this.e;
                    f.a aVar4 = f.a.RUNNING;
                    if (aVar3 != aVar4) {
                        this.e = aVar4;
                        this.f311c.i();
                    }
                }
                this.g = false;
            } catch (Throwable th) {
                this.g = false;
                throw th;
            }
        }
    }

    @Override // b2.e
    public boolean isRunning() {
        boolean z;
        synchronized (this.f310b) {
            z = this.e == f.a.RUNNING;
        }
        return z;
    }

    @Override // b2.e
    public boolean j() {
        boolean z;
        synchronized (this.f310b) {
            z = this.e == f.a.SUCCESS;
        }
        return z;
    }

    @Override // b2.f
    public boolean k(e eVar) {
        boolean z;
        synchronized (this.f310b) {
            z = m() && eVar.equals(this.f311c) && !a();
        }
        return z;
    }

    public void o(e eVar, e eVar2) {
        this.f311c = eVar;
        this.d = eVar2;
    }

    @Override // b2.e
    public void pause() {
        synchronized (this.f310b) {
            if (!this.f.e()) {
                this.f = f.a.PAUSED;
                this.d.pause();
            }
            if (!this.e.e()) {
                this.e = f.a.PAUSED;
                this.f311c.pause();
            }
        }
    }

    public l(Object obj, f fVar) {
        f.a aVar = f.a.CLEARED;
        this.e = aVar;
        this.f = aVar;
        this.f310b = obj;
        this.a = fVar;
    }
}
