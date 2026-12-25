package l2;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a {
    public static final a a = new a();

    /* JADX INFO: renamed from: l2.a$a, reason: collision with other inner class name */
    public static final class C0037a {
        private SharedPreferences a;
        private SharedPreferences.Editor b;

        public final void a() {
            SharedPreferences.Editor editor = this.b;
            if (editor != null) {
                editor.apply();
            }
        }

        public final C0037a b(Context context) {
            k.f(context, "context");
            this.a = context.getSharedPreferences("cache.config", 0);
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final <T> C0037a c(String key, T t) {
            SharedPreferences.Editor editor;
            k.f(key, "key");
            if (this.b == null) {
                SharedPreferences sharedPreferences = this.a;
                this.b = sharedPreferences != null ? sharedPreferences.edit() : null;
            }
            if (t instanceof Integer) {
                SharedPreferences.Editor editor2 = this.b;
                if (editor2 != null) {
                    editor2.putInt(key, ((Number) t).intValue());
                }
            } else if (t instanceof Boolean) {
                SharedPreferences.Editor editor3 = this.b;
                if (editor3 != null) {
                    editor3.putBoolean(key, ((Boolean) t).booleanValue());
                }
            } else if (t instanceof String) {
                SharedPreferences.Editor editor4 = this.b;
                if (editor4 != null) {
                    editor4.putString(key, (String) t);
                }
            } else if (t instanceof Float) {
                SharedPreferences.Editor editor5 = this.b;
                if (editor5 != null) {
                    editor5.putFloat(key, ((Number) t).floatValue());
                }
            } else if ((t instanceof Long) && (editor = this.b) != null) {
                editor.putLong(key, ((Number) t).longValue());
            }
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final <T> T d(String key, T t) {
            Object objValueOf;
            k.f(key, "key");
            if (t instanceof Integer) {
                SharedPreferences sharedPreferences = this.a;
                if (sharedPreferences != null) {
                    objValueOf = Integer.valueOf(sharedPreferences.getInt(key, ((Number) t).intValue()));
                    return (T) objValueOf;
                }
                return null;
            }
            if (t instanceof Boolean) {
                SharedPreferences sharedPreferences2 = this.a;
                if (sharedPreferences2 != null) {
                    objValueOf = Boolean.valueOf(sharedPreferences2.getBoolean(key, ((Boolean) t).booleanValue()));
                    return (T) objValueOf;
                }
                return null;
            }
            if (t instanceof String) {
                SharedPreferences sharedPreferences3 = this.a;
                if (sharedPreferences3 != null) {
                    objValueOf = sharedPreferences3.getString(key, (String) t);
                    return (T) objValueOf;
                }
                return null;
            }
            if (t instanceof Float) {
                SharedPreferences sharedPreferences4 = this.a;
                if (sharedPreferences4 != null) {
                    objValueOf = Float.valueOf(sharedPreferences4.getFloat(key, ((Number) t).floatValue()));
                    return (T) objValueOf;
                }
                return null;
            }
            if (!(t instanceof Long)) {
                return t;
            }
            SharedPreferences sharedPreferences5 = this.a;
            if (sharedPreferences5 != null) {
                objValueOf = Long.valueOf(sharedPreferences5.getLong(key, ((Number) t).longValue()));
                return (T) objValueOf;
            }
            return null;
        }

        public final C0037a e(String key) {
            k.f(key, "key");
            if (this.b == null) {
                SharedPreferences sharedPreferences = this.a;
                this.b = sharedPreferences != null ? sharedPreferences.edit() : null;
            }
            SharedPreferences.Editor editor = this.b;
            if (editor != null) {
                editor.remove(key);
            }
            return this;
        }
    }

    private a() {
    }

    public final <T> T a(Context context, String key, T t) {
        k.f(context, "context");
        k.f(key, "key");
        return (T) new C0037a().b(context).d(key, t);
    }

    public final C0037a b(Context context) {
        k.f(context, "context");
        return new C0037a().b(context);
    }

    public final <T> void c(Context context, String key, T t) {
        k.f(context, "context");
        k.f(key, "key");
        new C0037a().b(context).c(key, t).a();
    }
}
