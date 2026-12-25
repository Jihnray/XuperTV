package com.bytedance.boost_multidex;

import android.content.SharedPreferences;
import dalvik.system.DexFile;
import java.io.File;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
abstract class DexLoader {
    ElementConstructor mElementConstructor;

    interface ElementConstructor {
        Object newInstance(File file, Object obj);
    }

    private static class ICSElementConstructor implements ElementConstructor {
        private final Constructor<?> mConstructor;

        ICSElementConstructor(Class<?> cls) throws NoSuchMethodException {
            Constructor<?> constructor = cls.getConstructor(File.class, ZipFile.class, DexFile.class);
            this.mConstructor = constructor;
            constructor.setAccessible(true);
        }

        @Override // com.bytedance.boost_multidex.DexLoader.ElementConstructor
        public Object newInstance(File file, Object obj) {
            return this.mConstructor.newInstance(file, null, obj);
        }
    }

    private static class JBMR11ElementConstructor implements ElementConstructor {
        private final Constructor<?> mConstructor;

        JBMR11ElementConstructor(Class<?> cls) throws NoSuchMethodException {
            Constructor<?> constructor = cls.getConstructor(File.class, File.class, DexFile.class);
            this.mConstructor = constructor;
            constructor.setAccessible(true);
        }

        @Override // com.bytedance.boost_multidex.DexLoader.ElementConstructor
        public Object newInstance(File file, Object obj) {
            return this.mConstructor.newInstance(file, null, obj);
        }
    }

    private static class JBMR2ElementConstructor implements ElementConstructor {
        private final Constructor<?> mConstructor;

        JBMR2ElementConstructor(Class<?> cls) throws NoSuchMethodException {
            Constructor<?> constructor = cls.getConstructor(File.class, Boolean.TYPE, File.class, DexFile.class);
            this.mConstructor = constructor;
            constructor.setAccessible(true);
        }

        @Override // com.bytedance.boost_multidex.DexLoader.ElementConstructor
        public Object newInstance(File file, Object obj) {
            return this.mConstructor.newInstance(file, Boolean.FALSE, null, obj);
        }
    }

    private static class KKElementConstructor implements ElementConstructor {
        private final Constructor<?> mConstructor;

        KKElementConstructor(Class<?> cls) throws NoSuchMethodException {
            Constructor<?> constructorFindConstructor = Utility.findConstructor(cls, File.class, Boolean.TYPE, File.class, DexFile.class);
            this.mConstructor = constructorFindConstructor;
            constructorFindConstructor.setAccessible(true);
        }

        @Override // com.bytedance.boost_multidex.DexLoader.ElementConstructor
        public Object newInstance(File file, Object obj) {
            return this.mConstructor.newInstance(file, Boolean.FALSE, null, obj);
        }
    }

    private static class V14 extends DexLoader {
        private V14() {
            ElementConstructor jBMR11ElementConstructor;
            try {
                Class<?> cls = Class.forName("dalvik.system.DexPathList$Element");
                try {
                    jBMR11ElementConstructor = new ICSElementConstructor(cls);
                } catch (Exception unused) {
                    jBMR11ElementConstructor = null;
                }
                if (jBMR11ElementConstructor == null) {
                    try {
                        jBMR11ElementConstructor = new JBMR11ElementConstructor(cls);
                    } catch (Exception unused2) {
                    }
                }
                if (jBMR11ElementConstructor == null) {
                    try {
                        jBMR11ElementConstructor = new JBMR2ElementConstructor(cls);
                    } catch (Exception unused3) {
                    }
                }
                this.mElementConstructor = jBMR11ElementConstructor;
            } catch (Exception e) {
                Monitor.get().logError("can not find DexPathList$Element", e);
            }
        }
    }

    private static class V19 extends DexLoader {
        private V19() {
            try {
                this.mElementConstructor = new KKElementConstructor(Class.forName("dalvik.system.DexPathList$Element"));
            } catch (Throwable th) {
                Monitor.get().logError("fail to get Element constructor", th);
            }
        }
    }

    DexLoader() {
    }

    static DexLoader create(int i) {
        if (i >= 19) {
            return new V19();
        }
        if (i >= 14) {
            return new V14();
        }
        throw new UnsupportedOperationException("only support SDK_INT >= 14, give up when < 14");
    }

    private Object[] makeDexElements(List<DexHolder> list, SharedPreferences sharedPreferences) {
        Object dexListElement;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            DexHolder fasterHolder = list.get(i);
            while (true) {
                dexListElement = fasterHolder.toDexListElement(this.mElementConstructor);
                while (true) {
                    if (dexListElement != null || fasterHolder == null) {
                        break;
                    }
                    Monitor.get().logWarning("Load faster dex in holder " + fasterHolder.toString());
                    fasterHolder = fasterHolder.toFasterHolder(sharedPreferences);
                    if (fasterHolder != null) {
                    }
                }
            }
            if (dexListElement == null) {
                throw new RuntimeException("Fail to load dex, index is " + i);
            }
            Monitor.get().logInfo("Load dex in holder " + fasterHolder.toString());
            list.set(i, fasterHolder);
            arrayList.add(dexListElement);
            String string = fasterHolder.toString();
            Result.get().addDexInfo(string);
            Monitor.get().logInfo("Add info: " + string);
        }
        return arrayList.toArray();
    }

    void install(ClassLoader classLoader, List<DexHolder> list) {
        Object obj = Utility.findFieldRecursively(classLoader.getClass(), "pathList").get(classLoader);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            DexHolder dexHolder = list.get(i);
            arrayList.add(dexHolder.toDexListElement(this.mElementConstructor));
            Monitor.get().logInfo("Install holder: " + dexHolder.getClass().getName() + ", index " + i);
        }
        Utility.expandFieldArray(obj, "dexElements", arrayList.toArray());
    }

    void install(ClassLoader classLoader, List<DexHolder> list, SharedPreferences sharedPreferences) {
        Utility.expandFieldArray(Utility.findFieldRecursively(classLoader.getClass(), "pathList").get(classLoader), "dexElements", makeDexElements(list, sharedPreferences));
    }
}
