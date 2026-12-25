package org.xutils.view;

import android.app.Activity;
import android.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.e;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.HashSet;
import org.xutils.ViewInjector;
import org.xutils.common.util.LogUtil;
import org.xutils.view.annotation.ContentView;
import org.xutils.view.annotation.Event;
import org.xutils.view.annotation.ViewInject;
import org.xutils.x;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ViewInjectorImpl implements ViewInjector {
    private static final HashSet<Class<?>> IGNORED;
    private static volatile ViewInjectorImpl instance;
    private static final Object lock;

    @Override // org.xutils.ViewInjector
    public void inject(View view) {
        injectObject(view, view.getClass(), new a(view));
    }

    static {
        HashSet<Class<?>> hashSet = new HashSet<>();
        IGNORED = hashSet;
        hashSet.add(Object.class);
        hashSet.add(Activity.class);
        hashSet.add(Fragment.class);
        try {
            int i = androidx.fragment.app.Fragment.n0;
            hashSet.add(androidx.fragment.app.Fragment.class);
            int i2 = e.p;
            hashSet.add(e.class);
        } catch (Throwable unused) {
        }
        lock = new Object();
    }

    private static ContentView findContentView(Class<?> cls) {
        if (cls == null || IGNORED.contains(cls) || cls.getName().startsWith("androidx.")) {
            return null;
        }
        ContentView contentView = (ContentView) cls.getAnnotation(ContentView.class);
        return contentView == null ? findContentView(cls.getSuperclass()) : contentView;
    }

    private static void injectObject(Object obj, Class<?> cls, a aVar) {
        Event event;
        ViewInject viewInject;
        if (cls == null || IGNORED.contains(cls) || cls.getName().startsWith("androidx.")) {
            return;
        }
        injectObject(obj, cls.getSuperclass(), aVar);
        Field[] declaredFields = cls.getDeclaredFields();
        if (declaredFields != null && declaredFields.length > 0) {
            for (Field field : declaredFields) {
                Class<?> type = field.getType();
                if (!Modifier.isStatic(field.getModifiers()) && !Modifier.isFinal(field.getModifiers()) && !type.isPrimitive() && !type.isArray() && (viewInject = (ViewInject) field.getAnnotation(ViewInject.class)) != null) {
                    try {
                        View viewB = aVar.b(viewInject.value(), viewInject.parentId());
                        if (viewB == null) {
                            throw new RuntimeException("Invalid @ViewInject for " + cls.getSimpleName() + "." + field.getName());
                        }
                        field.setAccessible(true);
                        field.set(obj, viewB);
                    } catch (Throwable th) {
                        LogUtil.e(th.getMessage(), th);
                    }
                }
            }
        }
        Method[] declaredMethods = cls.getDeclaredMethods();
        if (declaredMethods == null || declaredMethods.length <= 0) {
            return;
        }
        for (Method method : declaredMethods) {
            if (!Modifier.isStatic(method.getModifiers()) && Modifier.isPrivate(method.getModifiers()) && (event = (Event) method.getAnnotation(Event.class)) != null) {
                try {
                    int[] iArrValue = event.value();
                    int[] iArrParentId = event.parentId();
                    int length = iArrParentId == null ? 0 : iArrParentId.length;
                    int i = 0;
                    while (i < iArrValue.length) {
                        int i2 = iArrValue[i];
                        if (i2 > 0) {
                            b bVar = new b();
                            bVar.a = i2;
                            bVar.b = length > i ? iArrParentId[i] : 0;
                            method.setAccessible(true);
                            EventListenerManager.b(aVar, bVar, event, obj, method);
                        }
                        i++;
                    }
                } catch (Throwable th2) {
                    LogUtil.e(th2.getMessage(), th2);
                }
            }
        }
    }

    public static void registerInstance() {
        if (instance == null) {
            synchronized (lock) {
                if (instance == null) {
                    instance = new ViewInjectorImpl();
                }
            }
        }
        x.Ext.setViewInjector(instance);
    }

    @Override // org.xutils.ViewInjector
    public void inject(Activity activity) {
        int iValue;
        Class<?> cls = activity.getClass();
        try {
            ContentView contentViewFindContentView = findContentView(cls);
            if (contentViewFindContentView != null && (iValue = contentViewFindContentView.value()) > 0) {
                activity.setContentView(iValue);
            }
        } catch (Throwable th) {
            LogUtil.e(th.getMessage(), th);
        }
        injectObject(activity, cls, new a(activity));
    }

    private ViewInjectorImpl() {
    }

    @Override // org.xutils.ViewInjector
    public void inject(Object obj, View view) {
        injectObject(obj, obj.getClass(), new a(view));
    }

    @Override // org.xutils.ViewInjector
    public View inject(Object obj, LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int iValue;
        Class<?> cls = obj.getClass();
        View viewInflate = null;
        try {
            ContentView contentViewFindContentView = findContentView(cls);
            if (contentViewFindContentView != null && (iValue = contentViewFindContentView.value()) > 0) {
                viewInflate = layoutInflater.inflate(iValue, viewGroup, false);
            }
        } catch (Throwable th) {
            LogUtil.e(th.getMessage(), th);
        }
        injectObject(obj, cls, new a(viewInflate));
        return viewInflate;
    }
}
