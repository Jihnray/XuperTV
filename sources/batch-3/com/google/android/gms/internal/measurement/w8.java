package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class w8 {
    private static final w8 d = new w8(true);
    final kb a = new za(16);
    private boolean b;
    private boolean c;

    private w8() {
    }

    public static w8 a() {
        throw null;
    }

    private w8(boolean z) {
        b();
        b();
    }

    public final void b() {
        if (this.b) {
            return;
        }
        this.a.a();
        this.b = true;
    }

    public final /* bridge */ /* synthetic */ Object clone() {
        w8 w8Var = new w8();
        for (int i = 0; i < this.a.b(); i++) {
            Map.Entry entryG = this.a.g(i);
            w8Var.c((v8) entryG.getKey(), entryG.getValue());
        }
        for (Map.Entry entry : this.a.c()) {
            w8Var.c((v8) entry.getKey(), entry.getValue());
        }
        w8Var.c = this.c;
        return w8Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof w8) {
            return this.a.equals(((w8) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:26:? */
    private static final void d(v8 v8Var, Object obj) {
        boolean z;
        v8Var.c();
        m9.e(obj);
        fc fcVar = fc.b;
        gc gcVar = gc.INT;
        switch (r0.a()) {
            case INT:
                z = obj instanceof Integer;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(v8Var.b()), v8Var.c().a(), obj.getClass().getName()));
            case LONG:
                z = obj instanceof Long;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(v8Var.b()), v8Var.c().a(), obj.getClass().getName()));
            case FLOAT:
                z = obj instanceof Float;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(v8Var.b()), v8Var.c().a(), obj.getClass().getName()));
            case DOUBLE:
                z = obj instanceof Double;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(v8Var.b()), v8Var.c().a(), obj.getClass().getName()));
            case BOOLEAN:
                z = obj instanceof Boolean;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(v8Var.b()), v8Var.c().a(), obj.getClass().getName()));
            case STRING:
                z = obj instanceof String;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(v8Var.b()), v8Var.c().a(), obj.getClass().getName()));
            case BYTE_STRING:
                if ((obj instanceof e8) || (obj instanceof byte[])) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(v8Var.b()), v8Var.c().a(), obj.getClass().getName()));
            case ENUM:
                if (obj instanceof Integer) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(v8Var.b()), v8Var.c().a(), obj.getClass().getName()));
            case MESSAGE:
                if (obj instanceof la) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(v8Var.b()), v8Var.c().a(), obj.getClass().getName()));
            default:
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(v8Var.b()), v8Var.c().a(), obj.getClass().getName()));
        }
    }

    public final void c(v8 v8Var, Object obj) {
        if (v8Var.d()) {
            if (obj instanceof List) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll((List) obj);
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    d(v8Var, arrayList.get(i));
                }
                obj = arrayList;
            } else {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
        } else {
            d(v8Var, obj);
        }
        this.a.put(v8Var, obj);
    }
}
