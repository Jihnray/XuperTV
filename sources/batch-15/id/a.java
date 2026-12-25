package id;

import android.text.TextUtils;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import java.io.StringReader;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class a {
    private final td.f a = td.g.a(C0013a.e);

    /* JADX INFO: renamed from: id.a$a, reason: collision with other inner class name */
    static final class C0013a extends kotlin.jvm.internal.l implements ee.a<String> {
        public static final C0013a e = new C0013a();

        C0013a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final String invoke() {
            return c3.k.a.f();
        }
    }

    private final String a(String str) {
        StringReader stringReader = new StringReader(str);
        try {
            JsonReader jsonReader = new JsonReader(stringReader);
            jsonReader.setLenient(true);
            try {
                String strC = c(jsonReader);
                ce.b.a(jsonReader, null);
                ce.b.a(stringReader, null);
                return strC;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    ce.b.a(jsonReader, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                ce.b.a(stringReader, th3);
                throw th4;
            }
        }
    }

    protected final void b(String str, String str2, String str3, String str4) {
        String strA;
        kotlin.jvm.internal.k.f(str, "path");
        kotlin.jvm.internal.k.f(str2, "body");
        kotlin.jvm.internal.k.f(str3, "domain");
        kotlin.jvm.internal.k.f(str4, "method");
        if (!c3.k.a.h(w2.a.a.a())) {
            throw new IllegalArgumentException("No internet connection");
        }
        if (kotlin.jvm.internal.k.a(hb.b.a, "2b494e53756c664c2f44465245733572")) {
            throw new IllegalArgumentException("is error");
        }
        if (me.l.t(str, "/sendEmailVerifyCode", false, 2, null) || me.l.t(str, "/getAreaCode", false, 2, null) || me.l.t(str, "/validateVerifyCode", false, 2, null) || me.l.t(str, "/resetPwd", false, 2, null) || me.l.t(str, "/qr/token", false, 2, null) || me.l.t(str, "v3/getProgram", false, 2, null) || me.l.t(str, "/feedback/userFeedBack", false, 2, null) || me.l.t(str, "/getVerifiCode", false, 2, null) || me.l.t(str, "/checkVerifiCode", false, 2, null)) {
            return;
        }
        try {
            strA = a(str2);
        } catch (Exception unused) {
            strA = "unkown";
        }
        if (TextUtils.isEmpty(strA)) {
            throw new IllegalArgumentException("uid is null");
        }
    }

    private final String c(JsonReader jsonReader) {
        if (jsonReader.peek() != JsonToken.BEGIN_OBJECT) {
            return "The type is incorrect";
        }
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            if (kotlin.jvm.internal.k.a(jsonReader.nextName(), "userId")) {
                String strNextString = jsonReader.nextString();
                kotlin.jvm.internal.k.e(strNextString, "reader.nextString()");
                return strNextString;
            }
            jsonReader.skipValue();
        }
        jsonReader.endObject();
        return "There is no uId field.";
    }
}
