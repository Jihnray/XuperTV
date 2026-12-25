package gd;

import c3.k;
import core.request.converterFactory.bean.ResultException;
import core.request.result.BaseResult;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class a {
    private final td.f a = td.g.a(C0006a.e);

    /* JADX INFO: renamed from: gd.a$a, reason: collision with other inner class name */
    static final class C0006a extends l implements ee.a<String> {
        public static final C0006a e = new C0006a();

        C0006a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final String invoke() {
            return k.a.f();
        }
    }

    public final <T> T d(String str, boolean z, String str2, Class<T> cls) throws ResultException {
        kotlin.jvm.internal.k.f(str, "responseBody");
        kotlin.jvm.internal.k.f(str2, "decryptType");
        kotlin.jvm.internal.k.f(cls, "responseClass");
        Object objFromJson = cc.c.a().fromJson(str, BaseResult.class);
        kotlin.jvm.internal.k.e(objFromJson, "getJsoner().fromJson(res…, BaseResult::class.java)");
        BaseResult baseResult = (BaseResult) objFromJson;
        if (!z) {
            return (T) e(str, cls);
        }
        if (kotlin.jvm.internal.k.a("0", baseResult.getReturnCode())) {
            return (T) e(str, cls);
        }
        String returnCode = baseResult.getReturnCode();
        if (me.l.h("portal400002", returnCode, true)) {
            returnCode = "ed2";
        }
        throw new ResultException(returnCode, baseResult.getErrorMessage());
    }

    private final <T> T e(String str, Class<T> cls) {
        return (T) cc.c.a().fromJson(str, cls);
    }
}
