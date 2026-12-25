package wc;

import com.module.bean.Link;
import com.titan.ranger.bean.Program;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class n1$a extends kotlin.jvm.internal.l implements ee.l<Link, td.t> {
    final /* synthetic */ n1 e;
    final /* synthetic */ Program f;

    static final class a extends kotlin.jvm.internal.l implements ee.l<Boolean, td.t> {
        final /* synthetic */ n1 e;
        final /* synthetic */ Link f;
        final /* synthetic */ Program g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(n1 n1Var, Link link, Program program) {
            super(1);
            this.e = n1Var;
            this.f = link;
            this.g = program;
        }

        public final void b(boolean z) {
            n1.sb(this.e, false);
            n1.ob(this.e, z ? this.f.getRecordTime() : 0);
            this.g.setStart(n1.La(this.e));
            n1.ab(this.e, this.g);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b(((Boolean) obj).booleanValue());
            return td.t.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    n1$a(n1 n1Var, Program program) {
        super(1);
        this.e = n1Var;
        this.f = program;
    }

    public final void b(Link link) {
        if (this.e.G6() == null || this.e.r7()) {
            return;
        }
        if (link == null || link.getRecordTime() <= 0) {
            n1.ob(this.e, 0);
            this.f.setStart(n1.La(this.e));
            n1.ab(this.e, this.f);
        } else {
            ca.d1 d1Var = ca.d1.a;
            androidx.fragment.app.o oVarL8 = this.e.L8();
            kotlin.jvm.internal.k.e(oVarL8, "requireFragmentManager()");
            d1Var.f(oVarL8, link.getRecordTime(), new a(this.e, link, this.f));
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        b((Link) obj);
        return td.t.a;
    }
}
