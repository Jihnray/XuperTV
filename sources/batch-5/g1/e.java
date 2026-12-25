package g1;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e {
    public static final b b = new b(null);
    private static final td.f<e> c = td.g.a(a.e);
    private final SharedPreferences a;

    static final class a extends l implements ee.a<e> {
        public static final a e = new a();

        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final e invoke() {
            return new e("bbconfig", null);
        }
    }

    public /* synthetic */ e(String str, kotlin.jvm.internal.g gVar) {
        this(str);
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final e a() {
            return (e) e.c.getValue();
        }
    }

    private e(String str) {
        Context contextJ = z0.h.q.a().j();
        k.c(contextJ);
        SharedPreferences sharedPreferences = contextJ.getSharedPreferences(str, 0);
        k.e(sharedPreferences, "BigBee.mInstance.mContex…me, Context.MODE_PRIVATE)");
        this.a = sharedPreferences;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> T b(String key, T t) {
        k.f(key, "key");
        if (t instanceof Integer) {
            return (T) Integer.valueOf(this.a.getInt(key, ((Number) t).intValue()));
        }
        if (t instanceof String) {
            return (T) this.a.getString(key, (String) t);
        }
        if (t instanceof Float) {
            return (T) Float.valueOf(this.a.getFloat(key, ((Number) t).floatValue()));
        }
        if (t instanceof Boolean) {
            return (T) Boolean.valueOf(this.a.getBoolean(key, ((Boolean) t).booleanValue()));
        }
        if (t instanceof Long) {
            return (T) Long.valueOf(this.a.getLong(key, ((Number) t).longValue()));
        }
        throw new IllegalArgumentException("不支持该类型的数据");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> void c(String key, T t) {
        k.f(key, "key");
        SharedPreferences.Editor editorEdit = this.a.edit();
        if (t instanceof Integer) {
            editorEdit.putInt(key, ((Number) t).intValue());
        } else if (t instanceof String) {
            editorEdit.putString(key, (String) t);
        } else if (t instanceof Float) {
            editorEdit.putFloat(key, ((Number) t).floatValue());
        } else if (t instanceof Boolean) {
            editorEdit.putBoolean(key, ((Boolean) t).booleanValue());
        } else {
            if (!(t instanceof Long)) {
                throw new IllegalArgumentException("不支持该类型的数据");
            }
            editorEdit.putLong(key, ((Number) t).longValue());
        }
        editorEdit.apply();
    }
}
