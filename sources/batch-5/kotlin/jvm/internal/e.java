package kotlin.jvm.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e implements ke.c<Object>, d {
    public static final a b = new a(null);
    private static final Map<Class<? extends td.c<?>>, Integer> c;
    private static final HashMap<String, String> d;
    private static final HashMap<String, String> e;
    private static final HashMap<String, String> f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Map<String, String> f212g;
    private final Class<?> a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x003f, code lost:
        
            if (r2 == null) goto L13;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.String a(java.lang.Class<?> r8) {
            /*
                r7 = this;
                java.lang.String r0 = "jClass"
                kotlin.jvm.internal.k.f(r8, r0)
                boolean r0 = r8.isAnonymousClass()
                r1 = 0
                if (r0 == 0) goto Lf
                goto Lb9
            Lf:
                boolean r0 = r8.isLocalClass()
                if (r0 == 0) goto L6e
                java.lang.String r0 = r8.getSimpleName()
                java.lang.reflect.Method r2 = r8.getEnclosingMethod()
                r3 = 2
                r4 = 36
                java.lang.String r5 = "name"
                if (r2 == 0) goto L45
                kotlin.jvm.internal.k.e(r0, r5)
                java.lang.StringBuilder r6 = new java.lang.StringBuilder
                r6.<init>()
                java.lang.String r2 = r2.getName()
                r6.append(r2)
                r6.append(r4)
                java.lang.String r2 = r6.toString()
                java.lang.String r2 = me.l.Y(r0, r2, r1, r3, r1)
                if (r2 != 0) goto L42
                goto L45
            L42:
                r1 = r2
                goto Lb9
            L45:
                java.lang.reflect.Constructor r8 = r8.getEnclosingConstructor()
                if (r8 == 0) goto L66
                kotlin.jvm.internal.k.e(r0, r5)
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                java.lang.String r8 = r8.getName()
                r2.append(r8)
                r2.append(r4)
                java.lang.String r8 = r2.toString()
                java.lang.String r1 = me.l.Y(r0, r8, r1, r3, r1)
                goto Lb9
            L66:
                kotlin.jvm.internal.k.e(r0, r5)
                java.lang.String r1 = me.l.X(r0, r4, r1, r3, r1)
                goto Lb9
            L6e:
                boolean r0 = r8.isArray()
                if (r0 == 0) goto La4
                java.lang.Class r8 = r8.getComponentType()
                boolean r0 = r8.isPrimitive()
                java.lang.String r2 = "Array"
                if (r0 == 0) goto La1
                java.util.Map r0 = kotlin.jvm.internal.e.d()
                java.lang.String r8 = r8.getName()
                java.lang.Object r8 = r0.get(r8)
                java.lang.String r8 = (java.lang.String) r8
                if (r8 == 0) goto La1
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                r0.append(r8)
                r0.append(r2)
                java.lang.String r8 = r0.toString()
                r1 = r8
            La1:
                if (r1 != 0) goto Lb9
                goto L42
            La4:
                java.util.Map r0 = kotlin.jvm.internal.e.d()
                java.lang.String r1 = r8.getName()
                java.lang.Object r0 = r0.get(r1)
                r1 = r0
                java.lang.String r1 = (java.lang.String) r1
                if (r1 != 0) goto Lb9
                java.lang.String r1 = r8.getSimpleName()
            Lb9:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.e.a.a(java.lang.Class):java.lang.String");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        int i8 = 0;
        List listH = ud.j.h(new Class[]{ee.a.class, ee.l.class, ee.p.class, ee.q.class, ee.r.class, ee.s.class, ee.t.class, ee.u.class, ee.v.class, ee.w.class, ee.b.class, ee.c.class, ee.d.class, ee.e.class, ee.f.class, ee.g.class, ee.h.class, ee.i.class, ee.j.class, ee.k.class, ee.m.class, ee.n.class, ee.o.class});
        ArrayList arrayList = new ArrayList(ud.j.m(listH, 10));
        for (Object obj : listH) {
            int i9 = i8 + 1;
            if (i8 < 0) {
                ud.j.l();
            }
            arrayList.add(td.q.a((Class) obj, Integer.valueOf(i8)));
            i8 = i9;
        }
        c = ud.z.l(arrayList);
        HashMap<String, String> map = new HashMap<>();
        map.put("boolean", "kotlin.Boolean");
        map.put("char", "kotlin.Char");
        map.put("byte", "kotlin.Byte");
        map.put("short", "kotlin.Short");
        map.put("int", "kotlin.Int");
        map.put("float", "kotlin.Float");
        map.put("long", "kotlin.Long");
        map.put("double", "kotlin.Double");
        d = map;
        HashMap<String, String> map2 = new HashMap<>();
        map2.put("java.lang.Boolean", "kotlin.Boolean");
        map2.put("java.lang.Character", "kotlin.Char");
        map2.put("java.lang.Byte", "kotlin.Byte");
        map2.put("java.lang.Short", "kotlin.Short");
        map2.put("java.lang.Integer", "kotlin.Int");
        map2.put("java.lang.Float", "kotlin.Float");
        map2.put("java.lang.Long", "kotlin.Long");
        map2.put("java.lang.Double", "kotlin.Double");
        e = map2;
        HashMap<String, String> map3 = new HashMap<>();
        map3.put("java.lang.Object", "kotlin.Any");
        map3.put("java.lang.String", "kotlin.String");
        map3.put("java.lang.CharSequence", "kotlin.CharSequence");
        map3.put("java.lang.Throwable", "kotlin.Throwable");
        map3.put("java.lang.Cloneable", "kotlin.Cloneable");
        map3.put("java.lang.Number", "kotlin.Number");
        map3.put("java.lang.Comparable", "kotlin.Comparable");
        map3.put("java.lang.Enum", "kotlin.Enum");
        map3.put("java.lang.annotation.Annotation", "kotlin.Annotation");
        map3.put("java.lang.Iterable", "kotlin.collections.Iterable");
        map3.put("java.util.Iterator", "kotlin.collections.Iterator");
        map3.put("java.util.Collection", "kotlin.collections.Collection");
        map3.put("java.util.List", "kotlin.collections.List");
        map3.put("java.util.Set", "kotlin.collections.Set");
        map3.put("java.util.ListIterator", "kotlin.collections.ListIterator");
        map3.put("java.util.Map", "kotlin.collections.Map");
        map3.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
        map3.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
        map3.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
        map3.putAll(map);
        map3.putAll(map2);
        Collection<String> collectionValues = map.values();
        k.e(collectionValues, "primitiveFqNames.values");
        for (String kotlinName : collectionValues) {
            StringBuilder sb = new StringBuilder();
            sb.append("kotlin.jvm.internal.");
            k.e(kotlinName, "kotlinName");
            sb.append(me.l.a0(kotlinName, '.', null, 2, null));
            sb.append("CompanionObject");
            td.l lVarA = td.q.a(sb.toString(), kotlinName + ".Companion");
            map3.put(lVarA.c(), lVarA.d());
        }
        for (Map.Entry<Class<? extends td.c<?>>, Integer> entry : c.entrySet()) {
            map3.put(entry.getKey().getName(), "kotlin.Function" + entry.getValue().intValue());
        }
        f = map3;
        LinkedHashMap linkedHashMap = new LinkedHashMap(ud.z.a(map3.size()));
        for (Map.Entry entry2 : map3.entrySet()) {
            linkedHashMap.put(entry2.getKey(), me.l.a0((String) entry2.getValue(), '.', null, 2, null));
        }
        f212g = linkedHashMap;
    }

    public e(Class<?> jClass) {
        k.f(jClass, "jClass");
        this.a = jClass;
    }

    @Override // kotlin.jvm.internal.d
    public Class<?> a() {
        return this.a;
    }

    @Override // ke.c
    public String b() {
        return b.a(a());
    }

    public boolean equals(Object obj) {
        return (obj instanceof e) && k.a(de.a.a(this), de.a.a((ke.c) obj));
    }

    public String toString() {
        return a().toString() + " (Kotlin reflection is not available)";
    }

    public int hashCode() {
        return de.a.a(this).hashCode();
    }
}
