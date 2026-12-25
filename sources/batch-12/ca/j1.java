package ca;

import java.lang.reflect.Field;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class j1 {
    public static final j1 a = new j1();

    private j1() {
    }

    public final void a(Class<?> cls, Object obj, String str, Object obj2) {
        kotlin.jvm.internal.k.f(cls, "clazz");
        kotlin.jvm.internal.k.f(obj, "obj");
        kotlin.jvm.internal.k.f(str, "fieldName");
        kotlin.jvm.internal.k.f(obj2, "fieldValue");
        try {
            Field declaredField = cls.getDeclaredField(str);
            declaredField.setAccessible(true);
            declaredField.set(obj, obj2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
