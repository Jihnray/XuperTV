package a4;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class m {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f165a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Object f166b;

        public a a(String str, Object obj) {
            List list = this.f165a;
            n.i(str);
            list.add(str + "=" + String.valueOf(obj));
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(100);
            sb.append(this.f166b.getClass().getSimpleName());
            sb.append('{');
            int size = this.f165a.size();
            for (int i = 0; i < size; i++) {
                sb.append((String) this.f165a.get(i));
                if (i < size - 1) {
                    sb.append(", ");
                }
            }
            sb.append('}');
            return sb.toString();
        }

        /* synthetic */ a(Object obj, s0 s0Var) {
            n.i(obj);
            this.f166b = obj;
            this.f165a = new ArrayList();
        }
    }

    public static boolean a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static a c(Object obj) {
        return new a(obj, null);
    }

    public static int b(Object... objArr) {
        return Arrays.hashCode(objArr);
    }
}
