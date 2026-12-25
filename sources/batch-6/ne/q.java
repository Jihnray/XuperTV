package ne;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class q {
    public final Object a;
    public final h b;
    public final ee.l<Throwable, td.t> c;
    public final Object d;
    public final Throwable e;

    /* JADX WARN: Multi-variable type inference failed */
    public q(Object obj, h hVar, ee.l<? super Throwable, td.t> lVar, Object obj2, Throwable th) {
        this.a = obj;
        this.b = hVar;
        this.c = lVar;
        this.d = obj2;
        this.e = th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ q b(q qVar, Object obj, h hVar, ee.l lVar, Object obj2, Throwable th, int i, Object obj3) {
        if ((i & 1) != 0) {
            obj = qVar.a;
        }
        if ((i & 2) != 0) {
            hVar = qVar.b;
        }
        h hVar2 = hVar;
        if ((i & 4) != 0) {
            lVar = qVar.c;
        }
        ee.l lVar2 = lVar;
        if ((i & 8) != 0) {
            obj2 = qVar.d;
        }
        Object obj4 = obj2;
        if ((i & 16) != 0) {
            th = qVar.e;
        }
        return qVar.a(obj, hVar2, lVar2, obj4, th);
    }

    public final q a(Object obj, h hVar, ee.l<? super Throwable, td.t> lVar, Object obj2, Throwable th) {
        return new q(obj, hVar, lVar, obj2, th);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return kotlin.jvm.internal.k.a(this.a, qVar.a) && kotlin.jvm.internal.k.a(this.b, qVar.b) && kotlin.jvm.internal.k.a(this.c, qVar.c) && kotlin.jvm.internal.k.a(this.d, qVar.d) && kotlin.jvm.internal.k.a(this.e, qVar.e);
    }

    public int hashCode() {
        Object obj = this.a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        h hVar = this.b;
        int iHashCode2 = (iHashCode + (hVar == null ? 0 : hVar.hashCode())) * 31;
        ee.l<Throwable, td.t> lVar = this.c;
        int iHashCode3 = (iHashCode2 + (lVar == null ? 0 : lVar.hashCode())) * 31;
        Object obj2 = this.d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=" + this.b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.e + ')';
    }

    public final boolean c() {
        return this.e != null;
    }

    public final void d(k<?> kVar, Throwable th) {
        h hVar = this.b;
        if (hVar != null) {
            kVar.l(hVar, th);
        }
        ee.l<Throwable, td.t> lVar = this.c;
        if (lVar != null) {
            kVar.m(lVar, th);
        }
    }

    public /* synthetic */ q(Object obj, h hVar, ee.l lVar, Object obj2, Throwable th, int i, kotlin.jvm.internal.g gVar) {
        this(obj, (i & 2) != 0 ? null : hVar, (i & 4) != 0 ? null : lVar, (i & 8) != 0 ? null : obj2, (i & 16) != 0 ? null : th);
    }
}
