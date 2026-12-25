package cb;

import core.request.result.GetAuthInfoResult;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class i extends j<va.a> {
    private final String b;

    public static final class a extends ya.a<GetAuthInfoResult> {
        a() {
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(GetAuthInfoResult getAuthInfoResult) {
            kotlin.jvm.internal.k.f(getAuthInfoResult, "t");
            super.onNext(getAuthInfoResult);
            i.this.b(getAuthInfoResult);
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            i.this.a().r("");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(va.a aVar) {
        super(aVar);
        kotlin.jvm.internal.k.f(aVar, "view");
        this.b = i.class.getSimpleName();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00b2, code lost:
    
        if (r0.equals("aaa100048") == false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00bc, code lost:
    
        if (r0.equals("aaa100028") == false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00c6, code lost:
    
        if (r0.equals("aaa100027") == false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00d0, code lost:
    
        if (r0.equals("portal100043") == false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00da, code lost:
    
        if (r0.equals("portal100042") == false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00e4, code lost:
    
        if (r0.equals("portal100041") != false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00e6, code lost:
    
        a().r(r5.getReturnCode());
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(core.request.result.GetAuthInfoResult r5) {
        /*
            Method dump skipped, instruction units count: 290
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cb.i.b(core.request.result.GetAuthInfoResult):void");
    }

    public final void c(String str) {
        kotlin.jvm.internal.k.f(str, "type");
        db.f.f.a().z(str).compose(a().N3()).subscribe(new a());
    }
}
