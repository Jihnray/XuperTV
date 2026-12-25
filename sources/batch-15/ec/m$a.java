package ec;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class m$a implements zb.a {
    m$a() {
    }

    public void a(String str, Object obj, String str2) {
        kotlin.jvm.internal.k.f(str, "event");
        kotlin.jvm.internal.k.f(obj, "data");
        kotlin.jvm.internal.k.f(str2, "app_ctx");
        b bVarE = l.a.e();
        if (bVarE != null) {
            bVarE.b(str, obj, str2);
        }
    }

    public void b(String str, int i, int i2, String str2, ByteBuffer byteBuffer, String str3) {
        kotlin.jvm.internal.k.f(str, "session");
        kotlin.jvm.internal.k.f(str2, "headers");
        kotlin.jvm.internal.k.f(str3, "data");
        zb.a aVar = (zb.a) m.a.c().get(str);
        if (aVar != null) {
            aVar.b(str, i, i2, str2, byteBuffer, str2);
        }
    }

    public void c(String str, int i, int i2, String str2, ByteBuffer byteBuffer, String str3) {
        kotlin.jvm.internal.k.f(str, "session");
        kotlin.jvm.internal.k.f(str2, "headers");
        kotlin.jvm.internal.k.f(str3, "data");
        zb.a aVar = (zb.a) m.a.c().get(str);
        if (aVar != null) {
            aVar.c(str, i, i2, str2, byteBuffer, str2);
        }
    }
}
