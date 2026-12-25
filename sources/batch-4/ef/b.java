package ef;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import retrofit2.Converter;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class b<T> implements Converter<T, RequestBody> {
    private static final MediaType c = MediaType.get("application/json; charset=UTF-8");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Charset f550d = Charset.forName("UTF-8");
    private final Gson a;
    private final TypeAdapter<T> b;

    @Override // retrofit2.Converter
    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public RequestBody a(T t) throws IOException {
        okio.c cVar = new okio.c();
        JsonWriter jsonWriterNewJsonWriter = this.a.newJsonWriter(new OutputStreamWriter(cVar.O(), f550d));
        this.b.write(jsonWriterNewJsonWriter, t);
        jsonWriterNewJsonWriter.close();
        return RequestBody.create(c, cVar.a0());
    }

    b(Gson gson, TypeAdapter<T> typeAdapter) {
        this.a = gson;
        this.b = typeAdapter;
    }
}
