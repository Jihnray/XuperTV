package com.bumptech.glide;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class f {
    private final Map<Class<?>, Object> a;

    static final class a {
        private final Map<Class<?>, Object> a = new HashMap();

        f b() {
            return new f(this);
        }

        a() {
        }
    }

    public boolean a(Class<Object> cls) {
        return this.a.containsKey(cls);
    }

    f(a aVar) {
        this.a = Collections.unmodifiableMap(new HashMap(aVar.a));
    }
}
