package org.xutils.http.loader;

import java.io.File;
import java.io.InputStream;
import java.lang.reflect.Type;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class LoaderFactory {
    private static final HashMap<Type, Loader> converterHashMap;

    static {
        HashMap<Type, Loader> map = new HashMap<>();
        converterHashMap = map;
        map.put(JSONObject.class, new f());
        map.put(JSONArray.class, new e());
        map.put(String.class, new h());
        map.put(File.class, new FileLoader());
        map.put(byte[].class, new b());
        map.put(InputStream.class, new c());
        a aVar = new a();
        map.put(Boolean.TYPE, aVar);
        map.put(Boolean.class, aVar);
        d dVar = new d();
        map.put(Integer.TYPE, dVar);
        map.put(Integer.class, dVar);
    }

    public static Loader<?> getLoader(Type type) {
        Loader loader = converterHashMap.get(type);
        return loader == null ? new g(type) : loader.newInstance();
    }

    public static <T> void registerLoader(Type type, Loader<T> loader) {
        converterHashMap.put(type, loader);
    }

    private LoaderFactory() {
    }
}
