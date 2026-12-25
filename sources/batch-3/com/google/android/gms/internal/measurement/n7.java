package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.m7;
import com.google.android.gms.internal.measurement.n7;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class n7<MessageType extends n7<MessageType, BuilderType>, BuilderType extends m7<MessageType, BuilderType>> implements la {
    protected int zzb = 0;

    int g() {
        throw null;
    }

    void i(int i) {
        throw null;
    }

    protected static void h(Iterable iterable, List list) {
        m9.e(iterable);
        if (iterable instanceof s9) {
            List listA = ((s9) iterable).a();
            s9 s9Var = (s9) list;
            int size = list.size();
            for (Object obj : listA) {
                if (obj == null) {
                    String str = "Element at index " + (s9Var.size() - size) + " is null.";
                    int size2 = s9Var.size();
                    while (true) {
                        size2--;
                        if (size2 >= size) {
                            s9Var.remove(size2);
                        } else {
                            throw new NullPointerException(str);
                        }
                    }
                } else if (obj instanceof e8) {
                    s9Var.C((e8) obj);
                } else {
                    s9Var.add((String) obj);
                }
            }
            return;
        }
        if (!(iterable instanceof sa)) {
            if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
                ((ArrayList) list).ensureCapacity(list.size() + ((Collection) iterable).size());
            }
            int size3 = list.size();
            for (Object obj2 : iterable) {
                if (obj2 == null) {
                    String str2 = "Element at index " + (list.size() - size3) + " is null.";
                    int size4 = list.size();
                    while (true) {
                        size4--;
                        if (size4 >= size3) {
                            list.remove(size4);
                        } else {
                            throw new NullPointerException(str2);
                        }
                    }
                } else {
                    list.add(obj2);
                }
            }
            return;
        }
        list.addAll((Collection) iterable);
    }

    @Override // com.google.android.gms.internal.measurement.la
    public final e8 a() {
        try {
            int iE = e();
            e8 e8Var = e8.b;
            byte[] bArr = new byte[iE];
            m8 m8VarC = m8.c(bArr);
            f(m8VarC);
            m8VarC.d();
            return new b8(bArr);
        } catch (IOException e) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a ByteString threw an IOException (should never happen).", e);
        }
    }

    public final byte[] j() {
        try {
            byte[] bArr = new byte[e()];
            m8 m8VarC = m8.c(bArr);
            f(m8VarC);
            m8VarC.d();
            return bArr;
        } catch (IOException e) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a byte array threw an IOException (should never happen).", e);
        }
    }
}
