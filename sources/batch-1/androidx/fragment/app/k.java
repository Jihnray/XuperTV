package androidx.fragment.app;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final l.i<ClassLoader, l.i<String, Class<?>>> f1598a = new l.i<>();

    public Fragment a(ClassLoader classLoader, String str) {
        throw null;
    }

    private static Class<?> c(ClassLoader classLoader, String str) throws ClassNotFoundException {
        l.i<ClassLoader, l.i<String, Class<?>>> iVar = f1598a;
        l.i iVar2 = (l.i) iVar.get(classLoader);
        if (iVar2 == null) {
            iVar2 = new l.i();
            iVar.put(classLoader, iVar2);
        }
        Class<?> cls = (Class) iVar2.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        iVar2.put(str, cls2);
        return cls2;
    }

    public static Class<? extends Fragment> d(ClassLoader classLoader, String str) {
        try {
            return c(classLoader, str);
        } catch (ClassCastException e) {
            throw new Fragment.f("Unable to instantiate fragment " + str + ": make sure class is a valid subclass of Fragment", e);
        } catch (ClassNotFoundException e2) {
            throw new Fragment.f("Unable to instantiate fragment " + str + ": make sure class name exists", e2);
        }
    }

    static boolean b(ClassLoader classLoader, String str) {
        try {
            return Fragment.class.isAssignableFrom(c(classLoader, str));
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }
}
