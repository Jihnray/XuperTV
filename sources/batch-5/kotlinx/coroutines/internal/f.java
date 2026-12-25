package kotlinx.coroutines.internal;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ServiceLoader;
import java.util.Set;
import java.util.jar.JarFile;
import java.util.zip.ZipEntry;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f {
    public static final f a = new f();

    private f() {
    }

    private final <S> S a(String str, ClassLoader classLoader, Class<S> cls) throws ClassNotFoundException {
        Class<?> cls2 = Class.forName(str, false, classLoader);
        if (cls.isAssignableFrom(cls2)) {
            return cls.cast(cls2.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
        }
        throw new IllegalArgumentException(("Expected service of class " + cls + ", but found " + cls2).toString());
    }

    private final List<String> f(BufferedReader bufferedReader) throws IOException {
        boolean z;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                return ud.j.S(linkedHashSet);
            }
            String string = me.l.f0(me.l.e0(line, "#", null, 2, null)).toString();
            int i8 = 0;
            while (true) {
                if (i8 >= string.length()) {
                    z = true;
                    break;
                }
                char cCharAt = string.charAt(i8);
                if (!(cCharAt == '.' || Character.isJavaIdentifierPart(cCharAt))) {
                    z = false;
                    break;
                }
                i8++;
            }
            if (!z) {
                throw new IllegalArgumentException(("Illegal service provider class name: " + string).toString());
            }
            if (string.length() > 0) {
                linkedHashSet.add(string);
            }
        }
    }

    public final <S> List<S> d(Class<S> cls, ClassLoader classLoader) {
        ArrayList list = Collections.list(classLoader.getResources("META-INF/services/" + cls.getName()));
        kotlin.jvm.internal.k.e(list, "list(this)");
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ud.j.o(arrayList, a.e((URL) it.next()));
        }
        Set setW = ud.j.W(arrayList);
        if (!(!setW.isEmpty())) {
            throw new IllegalArgumentException("No providers were loaded with FastServiceLoader".toString());
        }
        ArrayList arrayList2 = new ArrayList(ud.j.m(setW, 10));
        Iterator it2 = setW.iterator();
        while (it2.hasNext()) {
            arrayList2.add(a.a((String) it2.next(), classLoader, cls));
        }
        return arrayList2;
    }

    private final <S> List<S> b(Class<S> cls, ClassLoader classLoader) {
        try {
            return d(cls, classLoader);
        } catch (Throwable unused) {
            return ud.j.S(ServiceLoader.load(cls, classLoader));
        }
    }

    private final List<String> e(URL url) throws IOException {
        String string = url.toString();
        if (me.l.o(string, "jar", false, 2, null)) {
            String strD0 = me.l.d0(me.l.Y(string, "jar:file:", null, 2, null), '!', null, 2, null);
            String strY = me.l.Y(string, "!/", null, 2, null);
            JarFile jarFile = new JarFile(strD0, false);
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(jarFile.getInputStream(new ZipEntry(strY)), "UTF-8"));
                try {
                    List<String> listF = a.f(bufferedReader);
                    ce.b.a(bufferedReader, null);
                    jarFile.close();
                    return listF;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        ce.b.a(bufferedReader, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    try {
                        jarFile.close();
                        throw th4;
                    } catch (Throwable th5) {
                        td.a.a(th3, th5);
                        throw th3;
                    }
                }
            }
        }
        BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(url.openStream()));
        try {
            List<String> listF2 = a.f(bufferedReader2);
            ce.b.a(bufferedReader2, null);
            return listF2;
        } catch (Throwable th6) {
            try {
                throw th6;
            } catch (Throwable th7) {
                ce.b.a(bufferedReader2, th6);
                throw th7;
            }
        }
    }

    public final List<o> c() {
        o oVar;
        if (!g.a()) {
            return b(o.class, o.class.getClassLoader());
        }
        try {
            ArrayList arrayList = new ArrayList(2);
            o oVar2 = null;
            try {
                oVar = (o) o.class.cast(Class.forName("oe.a", true, o.class.getClassLoader()).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
            } catch (ClassNotFoundException unused) {
                oVar = null;
            }
            if (oVar != null) {
                arrayList.add(oVar);
            }
            try {
                oVar2 = (o) o.class.cast(Class.forName("kotlinx.coroutines.test.internal.TestMainDispatcherFactory", true, o.class.getClassLoader()).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
            } catch (ClassNotFoundException unused2) {
            }
            if (oVar2 != null) {
                arrayList.add(oVar2);
                return arrayList;
            }
            return arrayList;
        } catch (Throwable unused3) {
            return b(o.class, o.class.getClassLoader());
        }
    }
}
