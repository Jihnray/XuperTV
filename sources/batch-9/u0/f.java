package u0;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f {
    public static final f a = new f();

    private f() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> T a(Context context, String str, T t) {
        k.f(context, "context");
        k.f(str, "key");
        SharedPreferences sharedPreferences = context.getSharedPreferences("advert", 0);
        if (t instanceof Integer) {
            return (T) Integer.valueOf(sharedPreferences.getInt(str, ((Number) t).intValue()));
        }
        if (t instanceof String) {
            return (T) sharedPreferences.getString(str, (String) t);
        }
        if (t instanceof Float) {
            return (T) Float.valueOf(sharedPreferences.getFloat(str, ((Number) t).floatValue()));
        }
        if (t instanceof Boolean) {
            return (T) Boolean.valueOf(sharedPreferences.getBoolean(str, ((Boolean) t).booleanValue()));
        }
        if (t instanceof Long) {
            return (T) Long.valueOf(sharedPreferences.getLong(str, ((Number) t).longValue()));
        }
        throw new IllegalArgumentException("不支持该类型的数据");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> T b(Context context, String str, String str2, T t) {
        k.f(context, "context");
        k.f(str, "fileName");
        k.f(str2, "key");
        SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
        if (t instanceof Integer) {
            return (T) Integer.valueOf(sharedPreferences.getInt(str2, ((Number) t).intValue()));
        }
        if (t instanceof String) {
            return (T) sharedPreferences.getString(str2, (String) t);
        }
        if (t instanceof Float) {
            return (T) Float.valueOf(sharedPreferences.getFloat(str2, ((Number) t).floatValue()));
        }
        if (t instanceof Boolean) {
            return (T) Boolean.valueOf(sharedPreferences.getBoolean(str2, ((Boolean) t).booleanValue()));
        }
        if (t instanceof Long) {
            return (T) Long.valueOf(sharedPreferences.getLong(str2, ((Number) t).longValue()));
        }
        throw new IllegalArgumentException("不支持该类型的数据");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> void c(Context context, String str, T t) {
        k.f(context, "context");
        k.f(str, "key");
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("advert", 0).edit();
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

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> void d(Context context, String str, String str2, T t) {
        k.f(context, "context");
        k.f(str, "fileName");
        k.f(str2, "key");
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(str, 0).edit();
        if (t instanceof Integer) {
            editorEdit.putInt(str2, ((Number) t).intValue());
        } else if (t instanceof String) {
            editorEdit.putString(str2, (String) t);
        } else if (t instanceof Float) {
            editorEdit.putFloat(str2, ((Number) t).floatValue());
        } else if (t instanceof Boolean) {
            editorEdit.putBoolean(str2, ((Boolean) t).booleanValue());
        } else {
            if (!(t instanceof Long)) {
                throw new IllegalArgumentException("不支持该类型的数据");
            }
            editorEdit.putLong(str2, ((Number) t).longValue());
        }
        editorEdit.apply();
    }
}
