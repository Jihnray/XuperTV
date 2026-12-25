package cb;

import core.request.result.TerminalAuthResult;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class n2 extends j<va.o1> {
    private final String b;

    public static final class a extends ya.a<TerminalAuthResult> {
        final /* synthetic */ String c;

        a(String str) {
            this.c = str;
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(TerminalAuthResult terminalAuthResult) {
            kotlin.jvm.internal.k.f(terminalAuthResult, "t");
            super.onNext(terminalAuthResult);
            String data = terminalAuthResult.getData();
            boolean z = false;
            if (data != null && !wa.b.c(data)) {
                z = true;
            }
            if (z) {
                String strB = gf.b.b(terminalAuthResult.getData());
                if (wa.b.c(strB)) {
                    strB = "unknown";
                }
                va.o1 o1VarA = n2.this.a();
                String str = this.c;
                kotlin.jvm.internal.k.e(strB, "code");
                o1VarA.T3(str, strB, terminalAuthResult.getData());
            }
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            String strA = wa.a.a(th, "EA7", "EA9", "500");
            kotlin.jvm.internal.k.a(strA, "portal200001");
            n2.this.a().A4(strA);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2(va.o1 o1Var) {
        super(o1Var);
        kotlin.jvm.internal.k.f(o1Var, "view");
        this.b = n2.class.getSimpleName();
    }

    public final void b(String str, String str2, int i, String str3) {
        kotlin.jvm.internal.k.f(str, "authVersion");
        kotlin.jvm.internal.k.f(str2, "authCode");
        kotlin.jvm.internal.k.f(str3, "schedulerType");
        wa.b.a(db.f.f.a().y0(str, str2, i, str3), a().N3()).subscribe(new a(str));
    }
}
