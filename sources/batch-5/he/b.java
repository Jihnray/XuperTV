package he;

import java.util.Random;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b extends he.a {
    private final a c = new a();

    public static final class a extends ThreadLocal<Random> {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public Random initialValue() {
            return new Random();
        }

        a() {
        }
    }

    @Override // he.a
    public Random d() {
        Random random = this.c.get();
        k.e(random, "implStorage.get()");
        return random;
    }
}
