package cb;

import android.text.TextUtils;
import core.request.result.BindEmailGiftDaysResult;
import core.request.result.FreeProduct;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class l extends j<va.j> {
    private final String b;

    public static final class a extends ya.a<BindEmailGiftDaysResult> {
        a() {
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(BindEmailGiftDaysResult bindEmailGiftDaysResult) {
            kotlin.jvm.internal.k.f(bindEmailGiftDaysResult, "t");
            super.onNext(bindEmailGiftDaysResult);
            String productCode = bindEmailGiftDaysResult.getData().getProductCode();
            if (!TextUtils.isEmpty(productCode) && bindEmailGiftDaysResult.getData().getFreeProductList().size() > 0) {
                for (FreeProduct freeProduct : bindEmailGiftDaysResult.getData().getFreeProductList()) {
                    if (kotlin.jvm.internal.k.a(productCode, freeProduct.getProductCode())) {
                        ab.a.a.m(freeProduct.getPreAuthDays());
                        break;
                    }
                }
            }
            l.this.a().d2(bindEmailGiftDaysResult.getData());
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            l.this.a().u1(wa.a.a(th, "EA7", "500", "500"));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(va.j jVar) {
        super(jVar);
        kotlin.jvm.internal.k.f(jVar, "view");
        this.b = l.class.getSimpleName();
    }

    public final void b() {
        wa.b.a(db.f.f.a().i(), a().N3()).subscribe(new a());
    }
}
