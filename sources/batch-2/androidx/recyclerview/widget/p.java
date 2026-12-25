package androidx.recyclerview.widget;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class p {
    final l.i<RecyclerView.f0, a> a = new l.i<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final l.f<RecyclerView.f0> f156b = new l.f<>();

    static class a {
        static w.d<a> d = new w.e(20);
        int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        RecyclerView.m.c f157b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        RecyclerView.m.c f158c;

        static void c(a aVar) {
            aVar.a = 0;
            aVar.f157b = null;
            aVar.f158c = null;
            d.a(aVar);
        }

        static void a() {
            while (d.b() != null) {
            }
        }

        static a b() {
            a aVar = (a) d.b();
            return aVar == null ? new a() : aVar;
        }

        private a() {
        }
    }

    interface b {
        void a(RecyclerView.f0 f0Var);

        void b(RecyclerView.f0 f0Var, RecyclerView.m.c cVar, RecyclerView.m.c cVar2);

        void c(RecyclerView.f0 f0Var, RecyclerView.m.c cVar, RecyclerView.m.c cVar2);

        void d(RecyclerView.f0 f0Var, RecyclerView.m.c cVar, RecyclerView.m.c cVar2);
    }

    RecyclerView.m.c n(RecyclerView.f0 f0Var) {
        return l(f0Var, 4);
    }

    private RecyclerView.m.c l(RecyclerView.f0 f0Var, int i) {
        a aVar;
        RecyclerView.m.c cVar;
        int iF = this.a.f(f0Var);
        if (iF >= 0 && (aVar = (a) this.a.m(iF)) != null) {
            int i2 = aVar.a;
            if ((i2 & i) != 0) {
                int i3 = (i ^ (-1)) & i2;
                aVar.a = i3;
                if (i == 4) {
                    cVar = aVar.f157b;
                } else {
                    if (i != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    cVar = aVar.f158c;
                }
                if ((i3 & 12) == 0) {
                    this.a.k(iF);
                    a.c(aVar);
                }
                return cVar;
            }
        }
        return null;
    }

    void a(RecyclerView.f0 f0Var, RecyclerView.m.c cVar) {
        a aVarB = (a) this.a.get(f0Var);
        if (aVarB == null) {
            aVarB = a.b();
            this.a.put(f0Var, aVarB);
        }
        aVarB.a |= 2;
        aVarB.f157b = cVar;
    }

    void b(RecyclerView.f0 f0Var) {
        a aVarB = (a) this.a.get(f0Var);
        if (aVarB == null) {
            aVarB = a.b();
            this.a.put(f0Var, aVarB);
        }
        aVarB.a |= 1;
    }

    void c(long j, RecyclerView.f0 f0Var) {
        this.f156b.k(j, f0Var);
    }

    void d(RecyclerView.f0 f0Var, RecyclerView.m.c cVar) {
        a aVarB = (a) this.a.get(f0Var);
        if (aVarB == null) {
            aVarB = a.b();
            this.a.put(f0Var, aVarB);
        }
        aVarB.f158c = cVar;
        aVarB.a |= 8;
    }

    void e(RecyclerView.f0 f0Var, RecyclerView.m.c cVar) {
        a aVarB = (a) this.a.get(f0Var);
        if (aVarB == null) {
            aVarB = a.b();
            this.a.put(f0Var, aVarB);
        }
        aVarB.f157b = cVar;
        aVarB.a |= 4;
    }

    void f() {
        this.a.clear();
        this.f156b.b();
    }

    RecyclerView.f0 g(long j) {
        return (RecyclerView.f0) this.f156b.f(j);
    }

    boolean h(RecyclerView.f0 f0Var) {
        a aVar = (a) this.a.get(f0Var);
        return (aVar == null || (aVar.a & 1) == 0) ? false : true;
    }

    boolean i(RecyclerView.f0 f0Var) {
        a aVar = (a) this.a.get(f0Var);
        return (aVar == null || (aVar.a & 4) == 0) ? false : true;
    }

    RecyclerView.m.c m(RecyclerView.f0 f0Var) {
        return l(f0Var, 8);
    }

    void o(b bVar) {
        for (int size = this.a.size() - 1; size >= 0; size--) {
            RecyclerView.f0 f0Var = (RecyclerView.f0) this.a.i(size);
            a aVar = (a) this.a.k(size);
            int i = aVar.a;
            if ((i & 3) == 3) {
                bVar.a(f0Var);
            } else if ((i & 1) != 0) {
                RecyclerView.m.c cVar = aVar.f157b;
                if (cVar == null) {
                    bVar.a(f0Var);
                } else {
                    bVar.c(f0Var, cVar, aVar.f158c);
                }
            } else if ((i & 14) == 14) {
                bVar.b(f0Var, aVar.f157b, aVar.f158c);
            } else if ((i & 12) == 12) {
                bVar.d(f0Var, aVar.f157b, aVar.f158c);
            } else if ((i & 4) != 0) {
                bVar.c(f0Var, aVar.f157b, null);
            } else if ((i & 8) != 0) {
                bVar.b(f0Var, aVar.f157b, aVar.f158c);
            }
            a.c(aVar);
        }
    }

    void p(RecyclerView.f0 f0Var) {
        a aVar = (a) this.a.get(f0Var);
        if (aVar == null) {
            return;
        }
        aVar.a &= -2;
    }

    void q(RecyclerView.f0 f0Var) {
        for (int iN = this.f156b.n() - 1; iN >= 0; iN--) {
            if (f0Var == this.f156b.o(iN)) {
                this.f156b.m(iN);
                break;
            }
        }
        a aVar = (a) this.a.remove(f0Var);
        if (aVar != null) {
            a.c(aVar);
        }
    }

    p() {
    }

    void j() {
        a.a();
    }

    public void k(RecyclerView.f0 f0Var) {
        p(f0Var);
    }
}
