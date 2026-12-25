package ca;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class l1 {
    public static final f b = new f(null);
    private static final td.f<l1> c = td.g.a(a.e);
    private static final td.f<l1> d = td.g.a(d.e);
    private static final td.f<l1> e = td.g.a(b.e);
    private static final td.f<l1> f = td.g.a(c.e);
    private static final td.f<l1> g = td.g.a(e.e);
    private final SharedPreferences a;

    static final class a extends kotlin.jvm.internal.l implements ee.a<l1> {
        public static final a e = new a();

        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final l1 invoke() {
            return new l1("sortSharedPreferences", null);
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.a<l1> {
        public static final b e = new b();

        b() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final l1 invoke() {
            return new l1("cache.config", null);
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.a<l1> {
        public static final c e = new c();

        c() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final l1 invoke() {
            return new l1("config", null);
        }
    }

    static final class d extends kotlin.jvm.internal.l implements ee.a<l1> {
        public static final d e = new d();

        d() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final l1 invoke() {
            return new l1("tv_brasil", null);
        }
    }

    static final class e extends kotlin.jvm.internal.l implements ee.a<l1> {
        public static final e e = new e();

        e() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final l1 invoke() {
            return new l1("version", null);
        }
    }

    public /* synthetic */ l1(String str, kotlin.jvm.internal.g gVar) {
        this(str);
    }

    public static final class f {
        private f() {
        }

        public /* synthetic */ f(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final l1 a() {
            return (l1) l1.c.getValue();
        }

        public final l1 b() {
            return (l1) l1.e.getValue();
        }

        public final l1 c() {
            return (l1) l1.f.getValue();
        }

        public final l1 d() {
            return (l1) l1.d.getValue();
        }

        public final l1 e() {
            return (l1) l1.g.getValue();
        }
    }

    private l1(String str) {
        SharedPreferences sharedPreferences = ua.c.b.a().getSharedPreferences(str, 0);
        kotlin.jvm.internal.k.e(sharedPreferences, "BaseApp.context.getShare…me, Context.MODE_PRIVATE)");
        this.a = sharedPreferences;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> T f(String str, T t) {
        kotlin.jvm.internal.k.f(str, "key");
        if (t instanceof Integer) {
            return (T) Integer.valueOf(this.a.getInt(str, ((Number) t).intValue()));
        }
        if (t instanceof String) {
            return (T) this.a.getString(str, (String) t);
        }
        if (t instanceof Float) {
            return (T) Float.valueOf(this.a.getFloat(str, ((Number) t).floatValue()));
        }
        if (t instanceof Boolean) {
            return (T) Boolean.valueOf(this.a.getBoolean(str, ((Boolean) t).booleanValue()));
        }
        if (t instanceof Long) {
            return (T) Long.valueOf(this.a.getLong(str, ((Number) t).longValue()));
        }
        throw new IllegalArgumentException("不支持该类型的数据");
    }

    public final SharedPreferences g() {
        return this.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> void h(String str, T t) {
        kotlin.jvm.internal.k.f(str, "key");
        SharedPreferences.Editor editorEdit = this.a.edit();
        if (t instanceof Integer) {
            editorEdit.putInt(str, ((Number) t).intValue());
        } else if (t instanceof String) {
            editorEdit.putString(str, (String) t);
        } else if (t instanceof Float) {
            editorEdit.putFloat(str, ((Number) t).floatValue());
        } else if (t instanceof Boolean) {
            editorEdit.putBoolean(str, ((Boolean) t).booleanValue());
        } else {
            if (!(t instanceof Long)) {
                throw new IllegalArgumentException("不支持该类型的数据");
            }
            editorEdit.putLong(str, ((Number) t).longValue());
        }
        editorEdit.apply();
    }
}
