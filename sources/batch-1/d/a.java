package d;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class a<I, O> {

    /* JADX INFO: renamed from: d.a$a, reason: collision with other inner class name */
    public static final class C0031a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @SuppressLint({"UnknownNullness"})
        private final T f1769a;

        @SuppressLint({"UnknownNullness"})
        public T a() {
            return this.f1769a;
        }

        public C0031a(@SuppressLint({"UnknownNullness"}) T t2) {
            this.f1769a = t2;
        }
    }

    public abstract Intent a(Context context, @SuppressLint({"UnknownNullness"}) I i);

    public C0031a<O> b(Context context, @SuppressLint({"UnknownNullness"}) I i) {
        return null;
    }

    @SuppressLint({"UnknownNullness"})
    public abstract O c(int i, Intent intent);
}
