package t5;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class f implements q5.e {
    private static final Charset f = Charset.forName("UTF-8");
    private static final q5.c g = q5.c.a("key").b(t5.a.b().c(1).a()).a();
    private static final q5.c h = q5.c.a("value").b(t5.a.b().c(2).a()).a();
    private static final q5.d<Map.Entry<Object, Object>> i = new q5.d() { // from class: t5.e
        public final void a(Object obj, Object obj2) {
            f.v((Map.Entry) obj, (q5.e) obj2);
        }
    };
    private OutputStream a;
    private final Map<Class<?>, q5.d<?>> b;
    private final Map<Class<?>, q5.f<?>> c;
    private final q5.d<Object> d;
    private final i e = new i(this);

    public q5.e a(q5.c cVar, Object obj) {
        return h(cVar, obj, true);
    }

    /* JADX INFO: renamed from: i, reason: from bridge method before code generation */
    public f b(q5.c cVar, int i2) {
        return j(cVar, i2, true);
    }

    /* JADX INFO: renamed from: k, reason: from bridge method before code generation */
    public f c(q5.c cVar, long j) {
        return l(cVar, j, true);
    }

    /* JADX INFO: renamed from: m, reason: from bridge method before code generation */
    public f d(q5.c cVar, boolean z) {
        return n(cVar, z, true);
    }

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[d.a.values().length];
            a = iArr;
            try {
                iArr[d.a.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[d.a.SIGNED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[d.a.FIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private <T> long p(q5.d<T> dVar, T t8) throws IOException {
        b bVar = new b();
        try {
            OutputStream outputStream = this.a;
            this.a = bVar;
            try {
                dVar.a(t8, this);
                this.a = outputStream;
                long jA = bVar.a();
                bVar.close();
                return jA;
            } catch (Throwable th) {
                this.a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                bVar.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    private <T> f r(q5.f<T> fVar, q5.c cVar, T t8, boolean z) {
        this.e.b(cVar, z);
        fVar.a(t8, this.e);
        return this;
    }

    private static d t(q5.c cVar) {
        d dVar = (d) cVar.c(d.class);
        if (dVar != null) {
            return dVar;
        }
        throw new q5.b("Field has no @Protobuf config");
    }

    private static int u(q5.c cVar) {
        d dVar = (d) cVar.c(d.class);
        if (dVar != null) {
            return dVar.tag();
        }
        throw new q5.b("Field has no @Protobuf config");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void v(Map.Entry entry, q5.e eVar) {
        eVar.a(g, entry.getKey());
        eVar.a(h, entry.getValue());
    }

    private void w(int i2) throws IOException {
        while ((i2 & (-128)) != 0) {
            this.a.write((i2 & 127) | 128);
            i2 >>>= 7;
        }
        this.a.write(i2 & 127);
    }

    private void x(long j) throws IOException {
        while (((-128) & j) != 0) {
            this.a.write((((int) j) & 127) | 128);
            j >>>= 7;
        }
        this.a.write(((int) j) & 127);
    }

    q5.e f(q5.c cVar, double d, boolean z) throws IOException {
        if (z && d == 0.0d) {
            return this;
        }
        w((u(cVar) << 3) | 1);
        this.a.write(o(8).putDouble(d).array());
        return this;
    }

    q5.e g(q5.c cVar, float f2, boolean z) throws IOException {
        if (z && f2 == 0.0f) {
            return this;
        }
        w((u(cVar) << 3) | 5);
        this.a.write(o(4).putFloat(f2).array());
        return this;
    }

    q5.e h(q5.c cVar, Object obj, boolean z) throws IOException {
        if (obj == null) {
            return this;
        }
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (z && charSequence.length() == 0) {
                return this;
            }
            w((u(cVar) << 3) | 2);
            byte[] bytes = charSequence.toString().getBytes(f);
            w(bytes.length);
            this.a.write(bytes);
            return this;
        }
        if (obj instanceof Collection) {
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                h(cVar, it.next(), false);
            }
            return this;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                q(i, cVar, (Map.Entry) it2.next(), false);
            }
            return this;
        }
        if (obj instanceof Double) {
            return f(cVar, ((Double) obj).doubleValue(), z);
        }
        if (obj instanceof Float) {
            return g(cVar, ((Float) obj).floatValue(), z);
        }
        if (obj instanceof Number) {
            return l(cVar, ((Number) obj).longValue(), z);
        }
        if (obj instanceof Boolean) {
            return n(cVar, ((Boolean) obj).booleanValue(), z);
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            if (z && bArr.length == 0) {
                return this;
            }
            w((u(cVar) << 3) | 2);
            w(bArr.length);
            this.a.write(bArr);
            return this;
        }
        q5.d<?> dVar = this.b.get(obj.getClass());
        if (dVar != null) {
            return q(dVar, cVar, obj, z);
        }
        q5.f<?> fVar = this.c.get(obj.getClass());
        if (fVar != null) {
            return r(fVar, cVar, obj, z);
        }
        if (obj instanceof c) {
            return b(cVar, ((c) obj).a());
        }
        return obj instanceof Enum ? b(cVar, ((Enum) obj).ordinal()) : q(this.d, cVar, obj, z);
    }

    f j(q5.c cVar, int i2, boolean z) throws IOException {
        if (z && i2 == 0) {
            return this;
        }
        d dVarT = t(cVar);
        int i3 = a.a[dVarT.intEncoding().ordinal()];
        if (i3 == 1) {
            w(dVarT.tag() << 3);
            w(i2);
        } else if (i3 == 2) {
            w(dVarT.tag() << 3);
            w((i2 << 1) ^ (i2 >> 31));
        } else if (i3 == 3) {
            w((dVarT.tag() << 3) | 5);
            this.a.write(o(4).putInt(i2).array());
        }
        return this;
    }

    f l(q5.c cVar, long j, boolean z) throws IOException {
        if (z && j == 0) {
            return this;
        }
        d dVarT = t(cVar);
        int i2 = a.a[dVarT.intEncoding().ordinal()];
        if (i2 == 1) {
            w(dVarT.tag() << 3);
            x(j);
        } else if (i2 == 2) {
            w(dVarT.tag() << 3);
            x((j >> 63) ^ (j << 1));
        } else if (i2 == 3) {
            w((dVarT.tag() << 3) | 1);
            this.a.write(o(8).putLong(j).array());
        }
        return this;
    }

    f s(Object obj) {
        if (obj == null) {
            return this;
        }
        q5.d<?> dVar = this.b.get(obj.getClass());
        if (dVar != null) {
            dVar.a(obj, this);
            return this;
        }
        throw new q5.b("No encoder for " + obj.getClass());
    }

    f(OutputStream outputStream, Map<Class<?>, q5.d<?>> map, Map<Class<?>, q5.f<?>> map2, q5.d<Object> dVar) {
        this.a = outputStream;
        this.b = map;
        this.c = map2;
        this.d = dVar;
    }

    private static ByteBuffer o(int i2) {
        return ByteBuffer.allocate(i2).order(ByteOrder.LITTLE_ENDIAN);
    }

    private <T> f q(q5.d<T> dVar, q5.c cVar, T t8, boolean z) throws IOException {
        long jP = p(dVar, t8);
        if (z && jP == 0) {
            return this;
        }
        w((u(cVar) << 3) | 2);
        x(jP);
        dVar.a(t8, this);
        return this;
    }

    f n(q5.c cVar, boolean z, boolean z2) {
        return j(cVar, z ? 1 : 0, z2);
    }
}
