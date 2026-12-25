package org.xutils.http.loader;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.List;
import org.xutils.cache.DiskCacheEntity;
import org.xutils.common.util.ParameterizedTypeUtil;
import org.xutils.http.RequestParams;
import org.xutils.http.annotation.HttpResponse;
import org.xutils.http.app.ResponseParser;
import org.xutils.http.request.UriRequest;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class g extends Loader<Object> {
    private final Type a;
    private final Class<?> b;
    private final ResponseParser c;
    private final Loader<?> d;

    @Override // org.xutils.http.loader.Loader
    public Object load(UriRequest uriRequest) {
        uriRequest.setResponseParser(this.c);
        return this.c.parse(this.a, this.b, this.d.load(uriRequest));
    }

    @Override // org.xutils.http.loader.Loader
    public Object loadFromCache(DiskCacheEntity diskCacheEntity) {
        return this.c.parse(this.a, this.b, this.d.loadFromCache(diskCacheEntity));
    }

    @Override // org.xutils.http.loader.Loader
    public Loader<Object> newInstance() {
        throw new IllegalAccessError("use constructor create ObjectLoader.");
    }

    @Override // org.xutils.http.loader.Loader
    public void save2Cache(UriRequest uriRequest) {
        this.d.save2Cache(uriRequest);
    }

    @Override // org.xutils.http.loader.Loader
    public void setParams(RequestParams requestParams) {
        this.d.setParams(requestParams);
    }

    public g(Type type) {
        HttpResponse httpResponse;
        Class cls;
        this.a = type;
        if (type instanceof ParameterizedType) {
            this.b = (Class) ((ParameterizedType) type).getRawType();
        } else if (!(type instanceof TypeVariable)) {
            this.b = (Class) type;
        } else {
            throw new IllegalArgumentException("not support callback type " + type.toString());
        }
        if (List.class.equals(this.b)) {
            type = ParameterizedTypeUtil.getParameterizedType(type, List.class, 0);
            if (type instanceof ParameterizedType) {
                cls = (Class) ((ParameterizedType) type).getRawType();
            } else if (!(type instanceof TypeVariable)) {
                cls = (Class) type;
            } else {
                throw new IllegalArgumentException("not support callback type " + type.toString());
            }
            httpResponse = (HttpResponse) cls.getAnnotation(HttpResponse.class);
        } else {
            httpResponse = (HttpResponse) this.b.getAnnotation(HttpResponse.class);
        }
        if (httpResponse != null) {
            try {
                Class<? extends ResponseParser> rVar = httpResponse.parser();
                this.c = rVar.newInstance();
                Loader<?> loader = LoaderFactory.getLoader(ParameterizedTypeUtil.getParameterizedType(rVar, ResponseParser.class, 0));
                this.d = loader;
                if (!(loader instanceof g)) {
                    return;
                }
                throw new IllegalArgumentException("not support callback type " + type);
            } catch (Throwable th) {
                throw new RuntimeException("create parser error", th);
            }
        }
        throw new IllegalArgumentException("not found @HttpResponse from " + type);
    }
}
