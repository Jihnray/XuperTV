package org.xutils.http;

import android.os.Parcelable;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.xutils.common.util.LogUtil;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class a {
    private static final ClassLoader a = String.class.getClassLoader();

    /* JADX INFO: renamed from: org.xutils.http.a$a, reason: collision with other inner class name */
    static class C0014a implements b {
        final /* synthetic */ JSONObject a;

        C0014a(JSONObject jSONObject) {
            this.a = jSONObject;
        }

        @Override // org.xutils.http.a.b
        public void onParseKV(String str, Object obj) {
            try {
                this.a.put(str, a.a(obj));
            } catch (JSONException e) {
                throw new IllegalArgumentException("parse RequestParams to json failed", e);
            }
        }
    }

    interface b {
        void onParseKV(String str, Object obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r0v2, types: [org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.Object] */
    static Object a(Object obj) throws JSONException {
        ?? jSONObject;
        if (obj == null) {
            return null;
        }
        Class<?> cls = obj.getClass();
        if (cls.isArray()) {
            jSONObject = new JSONArray();
            int length = Array.getLength(obj);
            for (int i = 0; i < length; i++) {
                jSONObject.put(a(Array.get(obj, i)));
            }
        } else if (obj instanceof Iterable) {
            jSONObject = new JSONArray();
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                jSONObject.put(a(it.next()));
            }
        } else {
            if (!(obj instanceof Map)) {
                ClassLoader classLoader = cls.getClassLoader();
                if (classLoader == null || classLoader == a) {
                    return obj;
                }
                JSONObject jSONObject2 = new JSONObject();
                b(obj, cls, new C0014a(jSONObject2));
                return jSONObject2;
            }
            jSONObject = new JSONObject();
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (key != null && value != null) {
                    jSONObject.put(String.valueOf(key), a(value));
                }
            }
        }
        return jSONObject;
    }

    static void b(Object obj, Class<?> cls, b bVar) {
        ClassLoader classLoader;
        if (obj == null || cls == null || cls == RequestParams.class || cls == Object.class || (classLoader = cls.getClassLoader()) == null || classLoader == a) {
            return;
        }
        Field[] declaredFields = cls.getDeclaredFields();
        if (declaredFields != null && declaredFields.length > 0) {
            for (Field field : declaredFields) {
                String name = field.getName();
                if (!Modifier.isTransient(field.getModifiers()) && !"serialVersionUID".equals(name) && field.getType() != Parcelable.Creator.class) {
                    try {
                        field.setAccessible(true);
                        Object obj2 = field.get(obj);
                        if (obj2 != null) {
                            bVar.onParseKV(name, obj2);
                        }
                    } catch (Throwable th) {
                        LogUtil.e(th.getMessage(), th);
                    }
                }
            }
        }
        b(obj, cls.getSuperclass(), bVar);
    }
}
