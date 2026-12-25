package re;

import android.os.Looper;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface h {

    public static class a implements h {
        private final Looper a;

        @Override // re.h
        public l a(c cVar) {
            return new f(cVar, this.a, 10);
        }

        @Override // re.h
        public boolean b() {
            return this.a == Looper.myLooper();
        }

        public a(Looper looper) {
            this.a = looper;
        }
    }

    l a(c cVar);

    boolean b();
}
