package ca;

import android.text.TextUtils;
import androidx.viewpager2.widget.ViewPager2;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class u1 {
    public static final void a(ViewPager2 viewPager2) throws IllegalAccessException, NoSuchFieldException {
        kotlin.jvm.internal.k.f(viewPager2, "<this>");
        Field declaredField = viewPager2.getClass().getDeclaredField("mPageChangeEventDispatcher");
        kotlin.jvm.internal.k.e(declaredField, "this::class.java.getDecl…geChangeEventDispatcher\")");
        declaredField.setAccessible(true);
        Object obj = declaredField.get(viewPager2);
        Field declaredField2 = obj.getClass().getDeclaredField("mCallbacks");
        kotlin.jvm.internal.k.e(declaredField2, "mPageChangeEventDispatch…claredField(\"mCallbacks\")");
        declaredField2.setAccessible(true);
        Object obj2 = declaredField2.get(obj);
        if (obj2 instanceof ArrayList) {
            ArrayList arrayList = (ArrayList) obj2;
            if (arrayList.size() < 1) {
                return;
            }
            Object obj3 = arrayList.get(1);
            if (TextUtils.equals(obj3.getClass().getName(), "androidx.viewpager2.widget.ViewPager2$3")) {
                kotlin.jvm.internal.a0.a((Collection) obj2).remove(obj3);
            }
        }
    }
}
