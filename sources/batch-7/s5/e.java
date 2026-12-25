package s5;

import android.util.Base64;
import android.util.JsonWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import q5.f;
import q5.g;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class e implements q5.e, g {
    private e a = null;
    private boolean b = true;
    private final JsonWriter c;
    private final Map<Class<?>, q5.d<?>> d;
    private final Map<Class<?>, f<?>> e;
    private final q5.d<Object> f;
    private final boolean g;

    e i(Object obj, boolean z) throws IOException {
        int i = 0;
        if (z && q(obj)) {
            Object[] objArr = new Object[1];
            objArr[0] = obj == null ? null : obj.getClass();
            throw new q5.b(String.format("%s cannot be encoded inline", objArr));
        }
        if (obj == null) {
            this.c.nullValue();
            return this;
        }
        if (obj instanceof Number) {
            this.c.value((Number) obj);
            return this;
        }
        if (!obj.getClass().isArray()) {
            if (obj instanceof Collection) {
                this.c.beginArray();
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    i(it.next(), false);
                }
                this.c.endArray();
                return this;
            }
            if (obj instanceof Map) {
                this.c.beginObject();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object key = entry.getKey();
                    try {
                        m((String) key, entry.getValue());
                    } catch (ClassCastException e) {
                        throw new q5.b(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", key, key.getClass()), e);
                    }
                }
                this.c.endObject();
                return this;
            }
            q5.d<?> dVar = this.d.get(obj.getClass());
            if (dVar != null) {
                return s(dVar, obj, z);
            }
            f<?> fVar = this.e.get(obj.getClass());
            if (fVar != null) {
                fVar.a(obj, this);
                return this;
            }
            if (!(obj instanceof Enum)) {
                return s(this.f, obj, z);
            }
            e(((Enum) obj).name());
            return this;
        }
        if (obj instanceof byte[]) {
            return p((byte[]) obj);
        }
        this.c.beginArray();
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            int length = iArr.length;
            while (i < length) {
                this.c.value(iArr[i]);
                i++;
            }
        } else if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            int length2 = jArr.length;
            while (i < length2) {
                h(jArr[i]);
                i++;
            }
        } else if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length3 = dArr.length;
            while (i < length3) {
                this.c.value(dArr[i]);
                i++;
            }
        } else if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            int length4 = zArr.length;
            while (i < length4) {
                this.c.value(zArr[i]);
                i++;
            }
        } else if (obj instanceof Number[]) {
            for (Number number : (Number[]) obj) {
                i(number, false);
            }
        } else {
            for (Object obj2 : (Object[]) obj) {
                i(obj2, false);
            }
        }
        this.c.endArray();
        return this;
    }

    private boolean q(Object obj) {
        return obj == null || obj.getClass().isArray() || (obj instanceof Collection) || (obj instanceof Date) || (obj instanceof Enum) || (obj instanceof Number);
    }

    private e u(String str, Object obj) throws IOException {
        if (obj == null) {
            return this;
        }
        v();
        this.c.name(str);
        return i(obj, false);
    }

    private void v() throws IOException {
        if (!this.b) {
            throw new IllegalStateException("Parent context used since this context was created. Cannot use this context anymore.");
        }
        e eVar = this.a;
        if (eVar != null) {
            eVar.v();
            this.a.b = false;
            this.a = null;
            this.c.endObject();
        }
    }

    public e m(String str, Object obj) {
        return this.g ? u(str, obj) : t(str, obj);
    }

    e s(q5.d<Object> dVar, Object obj, boolean z) throws IOException {
        if (!z) {
            this.c.beginObject();
        }
        dVar.a(obj, this);
        if (!z) {
            this.c.endObject();
        }
        return this;
    }

    e(Writer writer, Map<Class<?>, q5.d<?>> map, Map<Class<?>, f<?>> map2, q5.d<Object> dVar, boolean z) {
        this.c = new JsonWriter(writer);
        this.d = map;
        this.e = map2;
        this.f = dVar;
        this.g = z;
    }

    private e t(String str, Object obj) throws IOException {
        v();
        this.c.name(str);
        if (obj == null) {
            this.c.nullValue();
            return this;
        }
        return i(obj, false);
    }

    @Override // q5.e
    public q5.e a(q5.c cVar, Object obj) {
        return m(cVar.b(), obj);
    }

    @Override // q5.e
    public q5.e b(q5.c cVar, int i) {
        return k(cVar.b(), i);
    }

    @Override // q5.e
    public q5.e c(q5.c cVar, long j) {
        return l(cVar.b(), j);
    }

    @Override // q5.e
    public q5.e d(q5.c cVar, boolean z) {
        return n(cVar.b(), z);
    }

    public e g(int i) throws IOException {
        v();
        this.c.value(i);
        return this;
    }

    public e h(long j) throws IOException {
        v();
        this.c.value(j);
        return this;
    }

    @Override // q5.g
    /* JADX INFO: renamed from: j, reason: from bridge method before code generation */
    public e e(String str) throws IOException {
        v();
        this.c.value(str);
        return this;
    }

    public e k(String str, int i) throws IOException {
        v();
        this.c.name(str);
        return g(i);
    }

    public e l(String str, long j) throws IOException {
        v();
        this.c.name(str);
        return h(j);
    }

    public e n(String str, boolean z) throws IOException {
        v();
        this.c.name(str);
        return f(z);
    }

    @Override // q5.g
    /* JADX INFO: renamed from: o, reason: from bridge method before code generation */
    public e f(boolean z) throws IOException {
        v();
        this.c.value(z);
        return this;
    }

    public e p(byte[] bArr) throws IOException {
        v();
        if (bArr == null) {
            this.c.nullValue();
        } else {
            this.c.value(Base64.encodeToString(bArr, 2));
        }
        return this;
    }

    void r() throws IOException {
        v();
        this.c.flush();
    }
}
