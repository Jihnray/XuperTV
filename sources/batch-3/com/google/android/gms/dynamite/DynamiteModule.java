package com.google.android.gms.dynamite;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.common.util.DynamiteApi;
import dalvik.system.DelegateLastClassLoader;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class DynamiteModule {

    @GuardedBy("DynamiteModule.class")
    private static Boolean h = null;

    @GuardedBy("DynamiteModule.class")
    private static String i = null;

    @GuardedBy("DynamiteModule.class")
    private static boolean j = false;

    @GuardedBy("DynamiteModule.class")
    private static int k = -1;

    @GuardedBy("DynamiteModule.class")
    private static Boolean l;

    @GuardedBy("DynamiteModule.class")
    private static m q;

    @GuardedBy("DynamiteModule.class")
    private static n r;
    private final Context a;
    private static final ThreadLocal m = new ThreadLocal();
    private static final ThreadLocal n = new com.google.android.gms.dynamite.b();
    private static final b.a o = new c();
    public static final b b = new d();
    public static final b c = new e();
    public static final b d = new f();
    public static final b e = new g();
    public static final b f = new h();
    public static final b g = new i();
    public static final b p = new j();

    @DynamiteApi
    public static class DynamiteLoaderClassLoader {

        @GuardedBy("DynamiteLoaderClassLoader.class")
        public static ClassLoader sClassLoader;
    }

    public static class a extends Exception {
        /* synthetic */ a(String str, i4.d dVar) {
            super(str);
        }

        /* synthetic */ a(String str, Throwable th, i4.d dVar) {
            super(str, th);
        }
    }

    public interface b {

        public interface a {
            int a(Context context, String str, boolean z);

            int b(Context context, String str);
        }

        /* JADX INFO: renamed from: com.google.android.gms.dynamite.DynamiteModule$b$b, reason: collision with other inner class name */
        public static class C0005b {
            public int a = 0;
            public int b = 0;
            public int c = 0;
        }

        C0005b a(Context context, String str, a aVar);
    }

    public static int b(Context context, String str) {
        return e(context, str, false);
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00d5 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v2 */
    private static int f(Context context, String str, boolean z, boolean z2) throws Throwable {
        Throwable th;
        Exception e2;
        ?? r0 = 0;
        i4.d dVar = null;
        i4.d dVar2 = null;
        i4.d dVar3 = null;
        try {
            try {
                boolean z4 = true;
                Cursor cursorQuery = context.getContentResolver().query(new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").path(true != z ? "api" : "api_force_staging").appendPath(str).appendQueryParameter("requestStartTime", String.valueOf(((Long) n.get()).longValue())).build(), null, null, null, null);
                try {
                    if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                        Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                        throw new a("Failed to connect to dynamite module ContentResolver.", dVar2);
                    }
                    boolean z5 = false;
                    int i2 = cursorQuery.getInt(0);
                    if (i2 > 0) {
                        synchronized (DynamiteModule.class) {
                            i = cursorQuery.getString(2);
                            int columnIndex = cursorQuery.getColumnIndex("loaderVersion");
                            if (columnIndex >= 0) {
                                k = cursorQuery.getInt(columnIndex);
                            }
                            int columnIndex2 = cursorQuery.getColumnIndex("disableStandaloneDynamiteLoader2");
                            if (columnIndex2 >= 0) {
                                if (cursorQuery.getInt(columnIndex2) == 0) {
                                    z4 = false;
                                }
                                j = z4;
                                z5 = z4;
                            }
                        }
                        if (i(cursorQuery)) {
                            cursorQuery = null;
                        }
                    }
                    if (z2 && z5) {
                        throw new a("forcing fallback to container DynamiteLoader impl", dVar3);
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return i2;
                } catch (Exception e3) {
                    e2 = e3;
                    if (e2 instanceof a) {
                        throw e2;
                    }
                    throw new a("V2 version check failed", e2, dVar);
                }
            } catch (Throwable th2) {
                th = th2;
                r0 = context;
                if (r0 != 0) {
                    r0.close();
                }
                throw th;
            }
        } catch (Exception e4) {
            e2 = e4;
        } catch (Throwable th3) {
            th = th3;
            if (r0 != 0) {
                r0.close();
            }
            throw th;
        }
    }

    @GuardedBy("DynamiteModule.class")
    private static void h(ClassLoader classLoader) throws a {
        n nVar;
        i4.d dVar = null;
        try {
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(new Class[0]).newInstance(new Object[0]);
            if (iBinder == null) {
                nVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                nVar = iInterfaceQueryLocalInterface instanceof n ? (n) iInterfaceQueryLocalInterface : new n(iBinder);
            }
            r = nVar;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e2) {
            throw new a("Failed to instantiate dynamite loader", e2, dVar);
        }
    }

    public static int a(Context context, String str) {
        try {
            Class<?> clsLoadClass = context.getApplicationContext().getClassLoader().loadClass("com.google.android.gms.dynamite.descriptors." + str + ".ModuleDescriptor");
            Field declaredField = clsLoadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = clsLoadClass.getDeclaredField("MODULE_VERSION");
            if (a4.m.a(declaredField.get(null), str)) {
                return declaredField2.getInt(null);
            }
            Log.e("DynamiteModule", "Module descriptor id '" + String.valueOf(declaredField.get(null)) + "' didn't match expected id '" + str + "'");
            return 0;
        } catch (ClassNotFoundException unused) {
            Log.w("DynamiteModule", "Local module descriptor class for " + str + " not found.");
            return 0;
        } catch (Exception e2) {
            Log.e("DynamiteModule", "Failed to load module descriptor class: ".concat(String.valueOf(e2.getMessage())));
            return 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x021c */
    /* JADX WARN: Code duplicated, block: B:102:0x0226 */
    /* JADX WARN: Code duplicated, block: B:132:0x02b0 */
    /* JADX WARN: Code duplicated, block: B:149:0x00a7 */
    /* JADX WARN: Code duplicated, block: B:153:0x00dd */
    /* JADX WARN: Code duplicated, block: B:156:0x00a2 */
    /* JADX WARN: Code duplicated, block: B:15:0x0082 */
    /* JADX WARN: Code duplicated, block: B:18:0x008a */
    /* JADX WARN: Code duplicated, block: B:19:0x008e */
    /* JADX WARN: Code duplicated, block: B:22:0x0099 */
    /* JADX WARN: Code duplicated, block: B:25:0x00a0 */
    /* JADX WARN: Code duplicated, block: B:31:0x00ad */
    /* JADX WARN: Code duplicated, block: B:34:0x00b2 */
    /* JADX WARN: Code duplicated, block: B:36:0x00b9 */
    /* JADX WARN: Code duplicated, block: B:41:0x00e2 */
    /* JADX WARN: Code duplicated, block: B:67:0x015e */
    /* JADX WARN: Code duplicated, block: B:72:0x016b */
    /* JADX WARN: Code duplicated, block: B:74:0x0192 */
    /* JADX WARN: Code duplicated, block: B:76:0x0199 */
    /* JADX WARN: Code duplicated, block: B:78:0x01a1 */
    /* JADX WARN: Code duplicated, block: B:79:0x01b0 */
    /* JADX WARN: Code duplicated, block: B:81:0x01ba */
    /* JADX WARN: Code duplicated, block: B:82:0x01bc */
    /* JADX WARN: Code duplicated, block: B:83:0x01ce */
    /* JADX WARN: Code duplicated, block: B:86:0x01e5 */
    /* JADX WARN: Code duplicated, block: B:89:0x01f2 */
    /* JADX WARN: Code duplicated, block: B:90:0x01f6 */
    /* JADX WARN: Code duplicated, block: B:93:0x0201 */
    /* JADX WARN: Code duplicated, block: B:96:0x0208 */
    /* JADX WARN: Code duplicated, block: B:98:0x0212 */
    /* JADX WARN: Instruction removed from duplicated block: B:132:0x02b0, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:36:0x00b9, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:72:0x016b, please report this as an issue */
    public static DynamiteModule d(Context context, b bVar, String str) throws Throwable {
        Throwable th;
        long j3;
        int i2;
        Boolean bool;
        m mVarK;
        int i3;
        h4.a aVarI0;
        Object objI;
        DynamiteModule dynamiteModule;
        k kVar;
        Cursor cursor;
        n nVar;
        k kVar2;
        Boolean boolValueOf;
        h4.a aVarI;
        Cursor cursor2;
        ThreadLocal threadLocal = m;
        k kVar3 = (k) threadLocal.get();
        k kVar4 = new k(null);
        threadLocal.set(kVar4);
        ThreadLocal threadLocal2 = n;
        long jLongValue = ((Long) threadLocal2.get()).longValue();
        try {
            threadLocal2.set(Long.valueOf(SystemClock.elapsedRealtime()));
            b.C0005b c0005bA = bVar.a(context, str, o);
            Log.i("DynamiteModule", "Considering local module " + str + ":" + c0005bA.a + " and remote module " + str + ":" + c0005bA.b);
            int i4 = c0005bA.c;
            try {
                if (i4 != 0) {
                    if (i4 != -1) {
                        if (i4 == 1 || c0005bA.b != 0) {
                            if (i4 == -1) {
                                DynamiteModule dynamiteModuleG = g(context, str);
                                if (jLongValue == 0) {
                                    threadLocal2.remove();
                                } else {
                                    threadLocal2.set(Long.valueOf(jLongValue));
                                }
                                cursor2 = kVar4.a;
                                if (cursor2 != null) {
                                    cursor2.close();
                                }
                                threadLocal.set(kVar3);
                                return dynamiteModuleG;
                            }
                            if (i4 == 1) {
                                throw new a("VersionPolicy returned invalid code:" + i4, null);
                            }
                            try {
                                i2 = c0005bA.b;
                                try {
                                    synchronized (DynamiteModule.class) {
                                        if (j(context)) {
                                            throw new a("Remote loading disabled", null);
                                        }
                                        bool = h;
                                    }
                                    if (bool != null) {
                                        throw new a("Failed to determine which loading route to use.", null);
                                    }
                                    if (bool.booleanValue()) {
                                        Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i2);
                                        synchronized (DynamiteModule.class) {
                                            nVar = r;
                                        }
                                        if (nVar != null) {
                                            throw new a("DynamiteLoaderV2 was not cached.", null);
                                        }
                                        kVar2 = (k) threadLocal.get();
                                        if (kVar2 != null || kVar2.a == null) {
                                            throw new a("No result cursor", null);
                                        }
                                        Context applicationContext = context.getApplicationContext();
                                        Cursor cursor3 = kVar2.a;
                                        h4.b.g0(null);
                                        synchronized (DynamiteModule.class) {
                                            boolValueOf = Boolean.valueOf(k >= 2);
                                        }
                                        if (boolValueOf.booleanValue()) {
                                            Log.v("DynamiteModule", "Dynamite loader version >= 2, using loadModule2NoCrashUtils");
                                            aVarI = nVar.g0(h4.b.g0(applicationContext), str, i2, h4.b.g0(cursor3));
                                        } else {
                                            Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to loadModule2");
                                            aVarI = nVar.i(h4.b.g0(applicationContext), str, i2, h4.b.g0(cursor3));
                                        }
                                        Context context2 = (Context) h4.b.i(aVarI);
                                        if (context2 == null) {
                                            throw new a("Failed to get module context", null);
                                        }
                                        dynamiteModule = new DynamiteModule(context2);
                                    } else {
                                        Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i2);
                                        mVarK = k(context);
                                        if (mVarK != null) {
                                            throw new a("Failed to create IDynamiteLoader.", null);
                                        }
                                        i3 = mVarK.i();
                                        if (i3 >= 3) {
                                            kVar = (k) threadLocal.get();
                                            if (kVar != null) {
                                                throw new a("No cached result cursor holder", null);
                                            }
                                            aVarI0 = mVarK.j0(h4.b.g0(context), str, i2, h4.b.g0(kVar.a));
                                        } else if (i3 == 2) {
                                            Log.w("DynamiteModule", "IDynamite loader version = 2");
                                            aVarI0 = mVarK.k0(h4.b.g0(context), str, i2);
                                        } else {
                                            Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                            aVarI0 = mVarK.i0(h4.b.g0(context), str, i2);
                                        }
                                        objI = h4.b.i(aVarI0);
                                        if (objI != null) {
                                            throw new a("Failed to load remote module.", null);
                                        }
                                        dynamiteModule = new DynamiteModule((Context) objI);
                                    }
                                    if (jLongValue == 0) {
                                        threadLocal2.remove();
                                    } else {
                                        threadLocal2.set(Long.valueOf(jLongValue));
                                    }
                                    cursor = kVar4.a;
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    threadLocal.set(kVar3);
                                    return dynamiteModule;
                                } catch (RemoteException e2) {
                                    throw new a("Failed to load remote module.", e2, null);
                                } catch (a e3) {
                                    throw e3;
                                } catch (Throwable th2) {
                                    e4.f.a(context, th2);
                                    throw new a("Failed to load remote module.", th2, null);
                                }
                            } catch (a e4) {
                                Log.w("DynamiteModule", "Failed to load remote module: " + e4.getMessage());
                                int i5 = c0005bA.a;
                                if (i5 == 0 || bVar.a(context, str, new l(i5, 0)).c != -1) {
                                    throw new a("Remote load failed. No local fallback found.", e4, null);
                                }
                                DynamiteModule dynamiteModuleG2 = g(context, str);
                                if (jLongValue == 0) {
                                    n.remove();
                                } else {
                                    n.set(Long.valueOf(jLongValue));
                                }
                                Cursor cursor4 = kVar4.a;
                                if (cursor4 != null) {
                                    cursor4.close();
                                }
                                m.set(kVar3);
                                return dynamiteModuleG2;
                            }
                        }
                    } else if (c0005bA.a != 0) {
                        i4 = -1;
                        if (i4 == 1) {
                        }
                        if (i4 == -1) {
                            DynamiteModule dynamiteModuleG3 = g(context, str);
                            if (jLongValue == 0) {
                                threadLocal2.remove();
                            } else {
                                threadLocal2.set(Long.valueOf(jLongValue));
                            }
                            cursor2 = kVar4.a;
                            if (cursor2 != null) {
                                cursor2.close();
                            }
                            threadLocal.set(kVar3);
                            return dynamiteModuleG3;
                        }
                        if (i4 == 1) {
                            throw new a("VersionPolicy returned invalid code:" + i4, null);
                        }
                        try {
                            i2 = c0005bA.b;
                            try {
                                synchronized (DynamiteModule.class) {
                                    if (j(context)) {
                                        throw new a("Remote loading disabled", null);
                                    }
                                    bool = h;
                                    if (bool != null) {
                                        throw new a("Failed to determine which loading route to use.", null);
                                    }
                                    if (bool.booleanValue()) {
                                        Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i2);
                                        synchronized (DynamiteModule.class) {
                                            nVar = r;
                                            if (nVar != null) {
                                                throw new a("DynamiteLoaderV2 was not cached.", null);
                                            }
                                            kVar2 = (k) threadLocal.get();
                                            if (kVar2 != null) {
                                            }
                                            throw new a("No result cursor", null);
                                        }
                                    }
                                    Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i2);
                                    mVarK = k(context);
                                    if (mVarK != null) {
                                        throw new a("Failed to create IDynamiteLoader.", null);
                                    }
                                    i3 = mVarK.i();
                                    if (i3 >= 3) {
                                        kVar = (k) threadLocal.get();
                                        if (kVar != null) {
                                            throw new a("No cached result cursor holder", null);
                                        }
                                        aVarI0 = mVarK.j0(h4.b.g0(context), str, i2, h4.b.g0(kVar.a));
                                    } else if (i3 == 2) {
                                        Log.w("DynamiteModule", "IDynamite loader version = 2");
                                        aVarI0 = mVarK.k0(h4.b.g0(context), str, i2);
                                    } else {
                                        Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                        aVarI0 = mVarK.i0(h4.b.g0(context), str, i2);
                                    }
                                    objI = h4.b.i(aVarI0);
                                    if (objI != null) {
                                        throw new a("Failed to load remote module.", null);
                                    }
                                    dynamiteModule = new DynamiteModule((Context) objI);
                                    if (jLongValue == 0) {
                                        threadLocal2.remove();
                                    } else {
                                        threadLocal2.set(Long.valueOf(jLongValue));
                                    }
                                    cursor = kVar4.a;
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    threadLocal.set(kVar3);
                                    return dynamiteModule;
                                }
                            } catch (RemoteException e5) {
                                throw new a("Failed to load remote module.", e5, null);
                            } catch (a e6) {
                                throw e6;
                            } catch (Throwable th3) {
                                e4.f.a(context, th3);
                                throw new a("Failed to load remote module.", th3, null);
                            }
                        } catch (a e7) {
                            Log.w("DynamiteModule", "Failed to load remote module: " + e7.getMessage());
                            int i6 = c0005bA.a;
                            if (i6 == 0 || bVar.a(context, str, new l(i6, 0)).c != -1) {
                                throw new a("Remote load failed. No local fallback found.", e7, null);
                            }
                            DynamiteModule dynamiteModuleG4 = g(context, str);
                            if (jLongValue == 0) {
                                n.remove();
                            } else {
                                n.set(Long.valueOf(jLongValue));
                            }
                            Cursor cursor5 = kVar4.a;
                            if (cursor5 != null) {
                                cursor5.close();
                            }
                            m.set(kVar3);
                            return dynamiteModuleG4;
                        }
                    }
                }
                throw new a("No acceptable module " + str + " found. Local version is " + c0005bA.a + " and remote version is " + c0005bA.b + ".", null);
            } catch (Throwable th4) {
                th = th4;
                j3 = 0;
                if (jLongValue == j3) {
                    n.remove();
                } else {
                    n.set(Long.valueOf(jLongValue));
                }
                Cursor cursor6 = kVar4.a;
                if (cursor6 != null) {
                    cursor6.close();
                }
                m.set(kVar3);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            j3 = 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00a8 */
    public static int e(Context context, String str, boolean z) {
        Throwable th;
        RemoteException e2;
        Cursor cursor;
        try {
            synchronized (DynamiteModule.class) {
                Boolean bool = h;
                Cursor cursor2 = null;
                int iG0 = 0;
                if (bool == null) {
                    try {
                        Field declaredField = context.getApplicationContext().getClassLoader().loadClass(DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");
                        synchronized (declaredField.getDeclaringClass()) {
                            ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                            if (classLoader == ClassLoader.getSystemClassLoader()) {
                                bool = Boolean.FALSE;
                            } else if (classLoader != null) {
                                try {
                                    h(classLoader);
                                } catch (a unused) {
                                }
                                bool = Boolean.TRUE;
                            } else {
                                if (!j(context)) {
                                    return 0;
                                }
                                if (j) {
                                    declaredField.set(null, ClassLoader.getSystemClassLoader());
                                    bool = Boolean.FALSE;
                                } else {
                                    Boolean bool2 = Boolean.TRUE;
                                    if (bool2.equals(null)) {
                                        declaredField.set(null, ClassLoader.getSystemClassLoader());
                                        bool = Boolean.FALSE;
                                    } else {
                                        try {
                                            int iF = f(context, str, z, true);
                                            String str2 = i;
                                            if (str2 != null && !str2.isEmpty()) {
                                                ClassLoader classLoaderA = i4.b.a();
                                                if (classLoaderA == null) {
                                                    if (Build.VERSION.SDK_INT >= 29) {
                                                        String str3 = i;
                                                        a4.n.i(str3);
                                                        classLoaderA = new DelegateLastClassLoader(str3, ClassLoader.getSystemClassLoader());
                                                    } else {
                                                        String str4 = i;
                                                        a4.n.i(str4);
                                                        classLoaderA = new com.google.android.gms.dynamite.a(str4, ClassLoader.getSystemClassLoader());
                                                    }
                                                }
                                                h(classLoaderA);
                                                declaredField.set(null, classLoaderA);
                                                h = bool2;
                                                return iF;
                                            }
                                            return iF;
                                        } catch (a unused2) {
                                            declaredField.set(null, ClassLoader.getSystemClassLoader());
                                            bool = Boolean.FALSE;
                                        }
                                    }
                                }
                            }
                            h = bool;
                        }
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e3) {
                        Log.w("DynamiteModule", "Failed to load module via V2: " + e3.toString());
                        bool = Boolean.FALSE;
                    }
                }
                if (bool.booleanValue()) {
                    try {
                        return f(context, str, z, false);
                    } catch (a e4) {
                        Log.w("DynamiteModule", "Failed to retrieve remote module version: " + e4.getMessage());
                        return 0;
                    }
                }
                m mVarK = k(context);
                try {
                    if (mVarK != null) {
                        try {
                            int i2 = mVarK.i();
                            if (i2 >= 3) {
                                k kVar = (k) m.get();
                                if (kVar == null || (cursor = kVar.a) == null) {
                                    Cursor cursor3 = (Cursor) h4.b.i(mVarK.l0(h4.b.g0(context), str, z, ((Long) n.get()).longValue()));
                                    try {
                                        if (cursor3 == null || !cursor3.moveToFirst()) {
                                            Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                                            if (cursor3 != null) {
                                                cursor3.close();
                                            }
                                        } else {
                                            int i3 = cursor3.getInt(0);
                                            cursor2 = (i3 <= 0 || !i(cursor3)) ? cursor3 : null;
                                            if (cursor2 != null) {
                                                cursor2.close();
                                            }
                                            iG0 = i3;
                                        }
                                    } catch (RemoteException e5) {
                                        e2 = e5;
                                        cursor2 = cursor3;
                                        Log.w("DynamiteModule", "Failed to retrieve remote module version: " + e2.getMessage());
                                        if (cursor2 != null) {
                                            cursor2.close();
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        cursor2 = cursor3;
                                        if (cursor2 != null) {
                                            cursor2.close();
                                        }
                                        throw th;
                                    }
                                } else {
                                    iG0 = cursor.getInt(0);
                                }
                            } else if (i2 == 2) {
                                Log.w("DynamiteModule", "IDynamite loader version = 2, no high precision latency measurement.");
                                iG0 = mVarK.h0(h4.b.g0(context), str, z);
                            } else {
                                Log.w("DynamiteModule", "IDynamite loader version < 2, falling back to getModuleVersion2");
                                iG0 = mVarK.g0(h4.b.g0(context), str, z);
                            }
                        } catch (RemoteException e6) {
                            e2 = e6;
                        }
                    }
                    return iG0;
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        } catch (Throwable th4) {
            e4.f.a(context, th4);
            throw th4;
        }
    }

    private static boolean i(Cursor cursor) {
        k kVar = (k) m.get();
        if (kVar == null || kVar.a != null) {
            return false;
        }
        kVar.a = cursor;
        return true;
    }

    @GuardedBy("DynamiteModule.class")
    private static boolean j(Context context) {
        ApplicationInfo applicationInfo;
        Boolean bool = Boolean.TRUE;
        if (bool.equals(null) || bool.equals(l)) {
            return true;
        }
        boolean zBooleanValue = false;
        if (l == null) {
            ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", 0);
            if (x3.j.f().h(context, 10000000) == 0 && providerInfoResolveContentProvider != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName)) {
                zBooleanValue = true;
            }
            Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
            l = boolValueOf;
            zBooleanValue = boolValueOf.booleanValue();
            if (zBooleanValue && providerInfoResolveContentProvider != null && (applicationInfo = providerInfoResolveContentProvider.applicationInfo) != null && (applicationInfo.flags & 129) == 0) {
                Log.i("DynamiteModule", "Non-system-image GmsCore APK, forcing V1");
                j = true;
            }
        }
        if (!zBooleanValue) {
            Log.e("DynamiteModule", "Invalid GmsCore APK, remote loading disabled.");
        }
        return zBooleanValue;
    }

    private static m k(Context context) {
        m mVar;
        synchronized (DynamiteModule.class) {
            m mVar2 = q;
            if (mVar2 != null) {
                return mVar2;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    mVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    mVar = iInterfaceQueryLocalInterface instanceof m ? (m) iInterfaceQueryLocalInterface : new m(iBinder);
                }
                if (mVar != null) {
                    q = mVar;
                    return mVar;
                }
            } catch (Exception e2) {
                Log.e("DynamiteModule", "Failed to load IDynamiteLoader from GmsCore: " + e2.getMessage());
            }
            return null;
        }
    }

    public IBinder c(String str) throws a {
        try {
            return (IBinder) this.a.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e2) {
            throw new a("Failed to instantiate module class: ".concat(String.valueOf(str)), e2, null);
        }
    }

    private DynamiteModule(Context context) {
        a4.n.i(context);
        this.a = context;
    }

    private static DynamiteModule g(Context context, String str) {
        Log.i("DynamiteModule", "Selected local version of ".concat(String.valueOf(str)));
        return new DynamiteModule(context.getApplicationContext());
    }
}
