package core.request.proxy.bean;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class CustomParamsSerializer implements JsonSerializer<Object> {
    public JsonElement serialize(Object obj, Type type, JsonSerializationContext jsonSerializationContext) {
        k.f(obj, "src");
        k.f(type, "typeOfSrc");
        k.f(jsonSerializationContext, "context");
        JsonObject jsonObject = new JsonObject();
        if (obj instanceof CombinedParams) {
            CombinedParams combinedParams = (CombinedParams) obj;
            Set<Map.Entry> setEntrySet = jsonSerializationContext.serialize(combinedParams.getCommonParams()).getAsJsonObject().entrySet();
            k.e(setEntrySet, "commonJson.entrySet()");
            for (Map.Entry entry : setEntrySet) {
                k.e(entry, "(key, value)");
                jsonObject.add((String) entry.getKey(), (JsonElement) entry.getValue());
            }
            Set<Map.Entry> setEntrySet2 = jsonSerializationContext.serialize(combinedParams.getSpecificParams()).getAsJsonObject().entrySet();
            k.e(setEntrySet2, "specificJson.entrySet()");
            for (Map.Entry entry2 : setEntrySet2) {
                k.e(entry2, "(key, value)");
                jsonObject.add((String) entry2.getKey(), (JsonElement) entry2.getValue());
            }
        }
        return jsonObject;
    }
}
