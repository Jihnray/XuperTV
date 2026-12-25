package retrofit2;

import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class Invocation {
    private final Method a;
    private final List<?> b;

    public String toString() {
        return String.format("%s.%s() %s", this.a.getDeclaringClass().getName(), this.a.getName(), this.b);
    }

    public Method a() {
        return this.a;
    }

    Invocation(Method method, List<?> list) {
        this.a = method;
        this.b = Collections.unmodifiableList(list);
    }
}
