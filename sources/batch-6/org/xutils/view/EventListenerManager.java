package org.xutils.view;

import android.text.TextUtils;
import android.view.View;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import org.xutils.common.util.DoubleKeyValueMap;
import org.xutils.common.util.LogUtil;
import org.xutils.view.annotation.Event;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class EventListenerManager {
    private static final HashSet<String> a;
    private static final DoubleKeyValueMap<b, Class<?>, Object> b;

    public static class DynamicHandler implements InvocationHandler {
        private static long lastClickTime;
        private WeakReference<Object> handlerRef;
        private final HashMap<String, Method> methodMap = new HashMap<>(1);

        public void addMethod(String str, Method method) {
            this.methodMap.put(str, method);
        }

        public Object getHandler() {
            return this.handlerRef.get();
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            Object obj2 = this.handlerRef.get();
            if (obj2 != null) {
                String name = method.getName();
                if ("toString".equals(name)) {
                    return DynamicHandler.class.getSimpleName();
                }
                Method value = this.methodMap.get(name);
                if (value == null && this.methodMap.size() == 1) {
                    Iterator<Map.Entry<String, Method>> it = this.methodMap.entrySet().iterator();
                    if (it.hasNext()) {
                        Map.Entry<String, Method> next = it.next();
                        if (TextUtils.isEmpty(next.getKey())) {
                            value = next.getValue();
                        }
                    }
                }
                if (value != null) {
                    if (EventListenerManager.a.contains(name)) {
                        long jCurrentTimeMillis = System.currentTimeMillis() - lastClickTime;
                        if (jCurrentTimeMillis > 0 && jCurrentTimeMillis < 300) {
                            LogUtil.d("onClick cancelled: " + jCurrentTimeMillis);
                            return null;
                        }
                        lastClickTime = System.currentTimeMillis();
                    }
                    try {
                        return value.invoke(obj2, objArr);
                    } catch (Throwable th) {
                        throw new RuntimeException("invoke method error:" + obj2.getClass().getName() + "#" + value.getName(), th);
                    }
                }
                LogUtil.w("method not impl: " + name + "(" + obj2.getClass().getSimpleName() + ")");
            }
            return null;
        }

        public DynamicHandler(Object obj) {
            this.handlerRef = new WeakReference<>(obj);
        }
    }

    static {
        HashSet<String> hashSet = new HashSet<>(2);
        a = hashSet;
        hashSet.add("onClick");
        hashSet.add("onItemClick");
        b = new DoubleKeyValueMap<>();
    }

    public static void b(a aVar, b bVar, Event event, Object obj, Method method) {
        boolean zEquals;
        try {
            View viewC = aVar.c(bVar);
            if (viewC != null) {
                Class<?> clsType = event.type();
                String str = event.setter();
                if (TextUtils.isEmpty(str)) {
                    str = "set" + clsType.getSimpleName();
                }
                String strMethod = event.method();
                DoubleKeyValueMap<b, Class<?>, Object> doubleKeyValueMap = b;
                Object objNewProxyInstance = doubleKeyValueMap.get(bVar, clsType);
                if (objNewProxyInstance != null) {
                    DynamicHandler dynamicHandler = (DynamicHandler) Proxy.getInvocationHandler(objNewProxyInstance);
                    zEquals = obj.equals(dynamicHandler.getHandler());
                    if (zEquals) {
                        dynamicHandler.addMethod(strMethod, method);
                    }
                } else {
                    zEquals = false;
                }
                if (!zEquals) {
                    DynamicHandler dynamicHandler2 = new DynamicHandler(obj);
                    dynamicHandler2.addMethod(strMethod, method);
                    objNewProxyInstance = Proxy.newProxyInstance(clsType.getClassLoader(), new Class[]{clsType}, dynamicHandler2);
                    doubleKeyValueMap.put(bVar, clsType, objNewProxyInstance);
                }
                viewC.getClass().getMethod(str, clsType).invoke(viewC, objNewProxyInstance);
            }
        } catch (Throwable th) {
            LogUtil.e(th.getMessage(), th);
        }
    }
}
