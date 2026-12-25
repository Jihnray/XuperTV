package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.coreapi.internal.data.JsonParser;
import io.appmetrica.analytics.modulesapi.internal.service.RemoteConfigExtensionConfiguration;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Zc implements JsonParser, Converter {
    public final RemoteConfigExtensionConfiguration a;
    public final /* synthetic */ JsonParser b;
    public final /* synthetic */ Converter c;

    public final byte[] a(Object obj) {
        return (byte[]) this.c.fromModel(obj);
    }

    public final Object b(JSONObject jSONObject) {
        return this.b.parseOrNull(jSONObject);
    }

    public final Object a(JSONObject jSONObject) {
        return this.b.parse(jSONObject);
    }

    public final Object fromModel(Object obj) {
        return (byte[]) this.c.fromModel(obj);
    }

    public final Object parse(Object obj) {
        return this.b.parse((JSONObject) obj);
    }

    public final Object parseOrNull(Object obj) {
        return this.b.parseOrNull((JSONObject) obj);
    }

    public final Object toModel(Object obj) {
        return this.c.toModel((byte[]) obj);
    }

    public Zc(RemoteConfigExtensionConfiguration<Object> remoteConfigExtensionConfiguration) {
        this.a = remoteConfigExtensionConfiguration;
        this.b = remoteConfigExtensionConfiguration.getJsonParser();
        this.c = remoteConfigExtensionConfiguration.getProtobufConverter();
    }

    public final Object a(byte[] bArr) {
        return this.c.toModel(bArr);
    }

    public final RemoteConfigExtensionConfiguration<Object> a() {
        return this.a;
    }
}
