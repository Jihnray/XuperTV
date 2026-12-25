package t5;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class h {
    private final Map<Class<?>, q5.d<?>> a;
    private final Map<Class<?>, q5.f<?>> b;
    private final q5.d<Object> c;

    public static final class a implements r5.b<a> {
        private static final q5.d<Object> d = new q5.d() { // from class: t5.g
            public final void a(Object obj, Object obj2) {
                h.a.e(obj, (q5.e) obj2);
            }
        };
        private final Map<Class<?>, q5.d<?>> a = new HashMap();
        private final Map<Class<?>, q5.f<?>> b = new HashMap();
        private q5.d<Object> c = d;

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void e(Object obj, q5.e eVar) {
            throw new q5.b("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }

        public h c() {
            return new h(new HashMap(this.a), new HashMap(this.b), this.c);
        }

        /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
        public <U> a a(Class<U> cls, q5.d<? super U> dVar) {
            this.a.put(cls, dVar);
            this.b.remove(cls);
            return this;
        }

        public a d(r5.a aVar) {
            aVar.a(this);
            return this;
        }
    }

    public static a a() {
        return new a();
    }

    public void b(Object obj, OutputStream outputStream) {
        new f(outputStream, this.a, this.b, this.c).s(obj);
    }

    public byte[] c(Object obj) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            b(obj, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }

    h(Map<Class<?>, q5.d<?>> map, Map<Class<?>, q5.f<?>> map2, q5.d<Object> dVar) {
        this.a = map;
        this.b = map2;
        this.c = dVar;
    }
}
