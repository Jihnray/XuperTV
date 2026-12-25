package s5;

import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import q5.f;
import q5.g;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d implements r5.b<d> {
    private static final q5.d<Object> e = new q5.d() { // from class: s5.a
        public final void a(Object obj, Object obj2) {
            d.l(obj, (q5.e) obj2);
        }
    };
    private static final f<String> f = new f() { // from class: s5.b
        @Override // q5.f
        public final void a(Object obj, Object obj2) {
            ((g) obj2).e((String) obj);
        }
    };
    private static final f<Boolean> g = new f() { // from class: s5.c
        @Override // q5.f
        public final void a(Object obj, Object obj2) {
            d.n((Boolean) obj, (g) obj2);
        }
    };
    private static final b h = new b(null);
    private final Map<Class<?>, q5.d<?>> a = new HashMap();
    private final Map<Class<?>, f<?>> b = new HashMap();
    private q5.d<Object> c = e;
    private boolean d = false;

    class a implements q5.a {
        a() {
        }

        @Override // q5.a
        public void a(Object obj, Writer writer) throws IOException {
            e eVar = new e(writer, d.this.a, d.this.b, d.this.c, d.this.d);
            eVar.i(obj, false);
            eVar.r();
        }

        @Override // q5.a
        public String b(Object obj) {
            StringWriter stringWriter = new StringWriter();
            try {
                a(obj, stringWriter);
            } catch (IOException unused) {
            }
            return stringWriter.toString();
        }
    }

    private static final class b implements f<Date> {
        private static final DateFormat a;

        private b() {
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        static {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
            a = simpleDateFormat;
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        }

        @Override // q5.f
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public void a(Date date, g gVar) {
            gVar.e(a.format(date));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void l(Object obj, q5.e eVar) {
        throw new q5.b("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
    }

    public q5.a i() {
        return new a();
    }

    public d k(boolean z) {
        this.d = z;
        return this;
    }

    @Override // r5.b
    /* JADX INFO: renamed from: o, reason: from bridge method before code generation */
    public <T> d a(Class<T> cls, q5.d<? super T> dVar) {
        this.a.put(cls, dVar);
        this.b.remove(cls);
        return this;
    }

    public <T> d p(Class<T> cls, f<? super T> fVar) {
        this.b.put(cls, fVar);
        this.a.remove(cls);
        return this;
    }

    public d() {
        p(String.class, f);
        p(Boolean.class, g);
        p(Date.class, h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void n(Boolean bool, g gVar) {
        gVar.f(bool.booleanValue());
    }

    public d j(r5.a aVar) {
        aVar.a(this);
        return this;
    }
}
