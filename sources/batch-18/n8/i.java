package n8;

import android.app.Dialog;
import android.content.DialogInterface;
import cb.o0;
import core.request.result.UserInfo;
import eb.e0;
import kotlin.jvm.internal.l;
import r8.k;
import va.h0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class i implements l8.e, h0 {
    private e9.a a;
    private l8.f b;
    private final td.f c;
    private final td.f d;

    static final class a extends l implements ee.a<o0> {
        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final o0 invoke() {
            return new o0(i.this);
        }
    }

    static final class b extends l implements ee.a<k> {
        public static final b e = new b();

        b() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final k invoke() {
            return new k();
        }
    }

    public void h2() {
    }

    public i(e9.a aVar, l8.f fVar) {
        kotlin.jvm.internal.k.f(aVar, "activity");
        kotlin.jvm.internal.k.f(fVar, "view");
        this.a = aVar;
        this.b = fVar;
        this.c = td.h.a(new a());
        this.d = td.h.a(b.e);
    }

    private final k A3() {
        return (k) this.d.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B3(i iVar, DialogInterface dialogInterface) {
        kotlin.jvm.internal.k.f(iVar, "this$0");
        iVar.a.finish();
    }

    private final o0 z3() {
        return (o0) this.c.getValue();
    }

    public <T> ic.b<T> N3() {
        return this.a.G4(jc.a.DESTROY);
    }

    public void q0() {
        e0 e0Var = e0.a;
        UserInfo userInfoX = e0Var.x();
        if (!kotlin.jvm.internal.k.a(userInfoX != null ? userInfoX.getBindMobile() : null, "1")) {
            UserInfo userInfoX2 = e0Var.x();
            if (!kotlin.jvm.internal.k.a(userInfoX2 != null ? userInfoX2.getBindMail() : null, "1")) {
                Dialog dialogP9 = A3().p9();
                boolean z = false;
                if (dialogP9 != null && dialogP9.isShowing()) {
                    z = true;
                }
                if (z || A3().B7()) {
                    return;
                }
                A3().H9(new DialogInterface.OnDismissListener() { // from class: n8.h
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        i.B3(this.a, dialogInterface);
                    }
                });
                A3().B9(this.a.a4(), "PromptBindDialog");
                return;
            }
        }
        this.b.a();
        z3().b();
    }

    @Override // va.h0
    public void v2(String str) {
        kotlin.jvm.internal.k.f(str, "inviteCode");
        this.b.b();
        this.b.H0(str);
    }

    @Override // va.h0
    public void w3(String str) {
        kotlin.jvm.internal.k.f(str, "errCode");
        this.b.b();
        this.b.E1(str);
    }
}
