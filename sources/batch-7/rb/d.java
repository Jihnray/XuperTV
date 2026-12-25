package rb;

import ee.q;
import java.util.Arrays;
import java.util.HashMap;
import java.util.WeakHashMap;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d {
    private final HashMap<rb.a<?>, Object> a = new HashMap<>();
    private final e<rb.a<?>, Object> b;
    private final WeakHashMap<rb.a<?>, Object> c;

    static final class a extends l implements q<rb.a<?>, Object, Object, t> {
        a() {
            super(3);
        }

        public /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3) {
            b((rb.a) obj, obj2, obj3);
            return t.a;
        }

        public final void b(rb.a<?> aVar, Object obj, Object obj2) {
            d.this.c.put(aVar, obj);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class tmw3g7.w888ba$agw53h
    	at tmw3g7.w888ba.v3uzmn(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:17)
    	at k46qp3.vk34n7.mye8t4(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:3)
    	at jp2pm4.mye8t4.ur5k65(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:14)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.xp45qt(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:102)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.k9tktj(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:74)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.sy8xg2(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:21)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.agw53h(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:1)
    	at bnppd2.aq9rv5.apply(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:44)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.aq9rv5(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:32)
     */
    public final <T> T b(Class<T> cls, Object... objArr) {
        k.f(cls, "clazz");
        k.f(objArr, "params");
        rb.a<?> aVar = new rb.a<>(cls, Arrays.copyOf(objArr, objArr.length));
        T t = (T) this.a.get(aVar);
        if (t == null && (t = (T) this.b.get(aVar)) == null && (t = (T) this.c.remove(aVar)) != null) {
            this.b.put(aVar, t);
        }
        return t;
    }

    public final <T> T c(Class<T> cls, T t, Object... objArr) {
        k.f(cls, "clazz");
        k.f(objArr, "params");
        rb.a<?> aVar = new rb.a<>(cls, Arrays.copyOf(objArr, objArr.length));
        if (!cls.isAnnotationPresent(h.class)) {
            if (!cls.isAnnotationPresent(c.class)) {
                this.b.put(aVar, t);
            }
            return t;
        }
        synchronized (this.a) {
            if (this.a.containsKey(aVar)) {
                t = (T) this.a.get(aVar);
            } else if (t != null) {
                this.a.put(aVar, t);
            }
        }
        return t;
    }

    public d() {
        e<rb.a<?>, Object> eVar = new e<>(10);
        eVar.a(new a());
        this.b = eVar;
        this.c = new WeakHashMap<>();
    }
}
