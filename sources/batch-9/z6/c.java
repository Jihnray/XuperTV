package z6;

import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class c implements a7.a.a, b7.a.a {
    private final ExecutorService a;
    private final z6.a b;
    private final d7.a c;
    private final y6.a d;
    private final a f;
    private long h;
    private long g = System.currentTimeMillis();
    private volatile AtomicBoolean i = new AtomicBoolean(false);
    private final List<b7.a> e = new ArrayList();

    public interface a {
        void a(d7.a aVar);
    }

    private void e() {
        this.h = 0L;
        Iterator it = this.c.e().iterator();
        while (it.hasNext()) {
            this.h += ((d7.b) it.next()).e();
        }
        this.c.B(this.h);
    }

    private void f() {
        this.a.submit(new a7.a(this.b, this.c, this));
    }

    public void b(long j, boolean z) {
        this.c.F(z);
        this.c.C(j);
        d(this.c.i());
        ArrayList arrayList = new ArrayList();
        if (z) {
            long jK = this.c.k();
            int iF = this.d.f();
            long j2 = jK / ((long) iF);
            int i = 0;
            while (i < iF) {
                long j3 = j2 * ((long) i);
                int i2 = i;
                d7.b bVar = new d7.b(i2, this.c.h(), this.c.n(), this.c.a(), j3, i == iF + (-1) ? jK - 1 : (j3 + j2) - 1);
                arrayList.add(bVar);
                b7.a aVar = new b7.a(bVar, this.b, this.d, this.c, this);
                this.a.submit(aVar);
                this.e.add(aVar);
                i = i2 + 1;
            }
        } else {
            d7.b bVar2 = new d7.b(0, this.c.h(), this.c.n(), this.c.a(), 0L, this.c.k() - 1);
            arrayList.add(bVar2);
            b7.a aVar2 = new b7.a(bVar2, this.b, this.d, this.c, this);
            this.a.submit(aVar2);
            this.e.add(aVar2);
        }
        this.c.w(arrayList);
        this.c.D(2);
        this.b.b(this.c);
    }

    public void c() {
        if (this.i.get()) {
            return;
        }
        synchronized (this) {
            if (!this.i.get()) {
                this.i.set(true);
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - this.g > 1000) {
                    e();
                    this.b.b(this.c);
                    this.g = jCurrentTimeMillis;
                }
                this.i.set(false);
            }
        }
    }

    public void g() {
        if (this.c.k() <= 0) {
            f();
            return;
        }
        List listE = this.c.e();
        if (listE.size() == 0) {
            this.c.B(0L);
            f();
            return;
        }
        Iterator it = listE.iterator();
        while (it.hasNext()) {
            b7.a aVar = new b7.a((d7.b) it.next(), this.b, this.d, this.c, this);
            this.a.submit(aVar);
            this.e.add(aVar);
        }
        this.c.D(2);
        this.b.b(this.c);
    }

    public c(ExecutorService executorService, z6.a aVar, d7.a aVar2, y6.a aVar3, a aVar4) {
        this.a = executorService;
        this.b = aVar;
        this.c = aVar2;
        this.d = aVar3;
        this.f = aVar4;
    }

    private void d(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            File file = new File(str);
            if (!file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }
            if (file.exists()) {
                file.delete();
            }
        } catch (SecurityException e) {
            e.printStackTrace();
        }
    }

    public void a() {
        e();
        if (this.c.j() == this.c.k()) {
            this.c.D(5);
            this.b.b(this.c);
            a aVar = this.f;
            if (aVar != null) {
                aVar.a(this.c);
            }
        }
    }
}
