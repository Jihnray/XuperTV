package io.appmetrica.analytics.impl;

import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class l5 implements InterfaceC0092r9 {
    public final InterfaceC0201w9 a;
    public final List b;
    public final List c;
    public final AtomicBoolean d;

    /* JADX WARN: Code duplicated, block: B:21:0x0041 */
    /* JADX WARN: Code duplicated, block: B:30:0x004f */
    /* JADX WARN: Code duplicated, block: B:31:? */
    public final boolean a() {
        List list;
        Iterator it;
        List list2 = this.c;
        if (list2.isEmpty() || list2.isEmpty()) {
            list = this.b;
            if ((!list.isEmpty()) && !list.isEmpty()) {
                it = list.iterator();
                while (it.hasNext()) {
                    if (((G8) it.next()).b()) {
                        return true;
                    }
                }
            }
        } else {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                if (!((G8) it2.next()).b()) {
                }
            }
            list = this.b;
            if (!list.isEmpty()) {
                it = list.iterator();
                while (it.hasNext()) {
                    if (((G8) it.next()).b()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void b() {
        this.d.set(false);
    }

    public final void c() {
        this.d.set(true);
    }

    public final void d() {
        if (this.d.get()) {
            List list = this.c;
            if (!list.isEmpty() && !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (!((G8) it.next()).b()) {
                        return;
                    }
                }
            }
            ((mn) this.a).c();
        }
    }

    public final void e() {
        if (this.d.get() && a()) {
            ((mn) this.a).c();
        }
    }

    public final void f() {
        if (this.d.get() && a()) {
            ((mn) this.a).b();
        }
    }

    public l5(InterfaceC0201w9 interfaceC0201w9, List<? extends G8> list, List<? extends G8> list2, R4 r4) {
        this.a = interfaceC0201w9;
        this.b = list;
        this.c = list2;
        Objects.toString(r4);
        this.d = new AtomicBoolean(true);
    }
}
