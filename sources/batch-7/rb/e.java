package rb;

import android.util.LruCache;
import ee.q;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e<K, V> extends LruCache<K, V> {
    private q<? super K, ? super V, ? super V, t> a;

    static final class a extends l implements q<K, V, V, t> {
        public static final a e = new a();

        a() {
            super(3);
        }

        public final void b(K k, V v, V v2) {
        }

        public /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3) {
            b(obj, obj2, obj3);
            return t.a;
        }
    }

    public final void a(q<? super K, ? super V, ? super V, t> qVar) {
        k.f(qVar, "block");
        this.a = qVar;
    }

    public e(int i) {
        super(i);
        this.a = a.e;
    }

    @Override // android.util.LruCache
    protected void entryRemoved(boolean z, K k, V v, V v2) {
        super.entryRemoved(z, k, v, v2);
        this.a.a(k, v, v2);
    }
}
