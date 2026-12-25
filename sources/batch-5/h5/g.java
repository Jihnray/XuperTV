package h5;

import android.util.Base64;
import android.util.JsonReader;
import g5.a0;
import g5.b0;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class g {
    private static final q5.a a = new s5.d().j(g5.a.a).k(true).i();

    /* JADX INFO: Access modifiers changed from: private */
    interface a<T> {
        T a(JsonReader jsonReader);
    }

    private static <T> b0<T> k(JsonReader jsonReader, a<T> aVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            arrayList.add(aVar.a(jsonReader));
        }
        jsonReader.endArray();
        return b0.e(arrayList);
    }

    public a0 D(String str) throws IOException {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            try {
                a0 a0VarA = A(jsonReader);
                jsonReader.close();
                return a0VarA;
            } catch (Throwable th) {
                try {
                    jsonReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IllegalStateException e) {
            throw new IOException(e);
        }
    }

    public String E(a0 a0Var) {
        return a.b(a0Var);
    }

    public a0.e.d g(String str) throws IOException {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            try {
                a0.e.d dVarN = n(jsonReader);
                jsonReader.close();
                return dVarN;
            } catch (Throwable th) {
                try {
                    jsonReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IllegalStateException e) {
            throw new IOException(e);
        }
    }

    public String h(a0.e.d dVar) {
        return a.b(dVar);
    }

    private static a0 A(JsonReader jsonReader) throws IOException {
        a0.b bVarB = a0.b();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "ndkPayload":
                    bVarB.f(y(jsonReader));
                    break;
                case "sdkVersion":
                    bVarB.h(jsonReader.nextString());
                    break;
                case "buildVersion":
                    bVarB.b(jsonReader.nextString());
                    break;
                case "gmpAppId":
                    bVarB.d(jsonReader.nextString());
                    break;
                case "installationUuid":
                    bVarB.e(jsonReader.nextString());
                    break;
                case "platform":
                    bVarB.g(jsonReader.nextInt());
                    break;
                case "displayVersion":
                    bVarB.c(jsonReader.nextString());
                    break;
                case "session":
                    bVarB.i(B(jsonReader));
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return bVarB.a();
    }

    private static a0.e B(JsonReader jsonReader) throws IOException {
        a0.e.b bVarA = a0.e.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "startedAt":
                    bVarA.l(jsonReader.nextLong());
                    break;
                case "identifier":
                    bVarA.j(Base64.decode(jsonReader.nextString(), 2));
                    break;
                case "endedAt":
                    bVarA.e(Long.valueOf(jsonReader.nextLong()));
                    break;
                case "device":
                    bVarA.d(m(jsonReader));
                    break;
                case "events":
                    bVarA.f(k(jsonReader, new a() { // from class: h5.a
                        @Override // h5.g.a
                        public final Object a(JsonReader jsonReader2) {
                            return g.n(jsonReader2);
                        }
                    }));
                    break;
                case "os":
                    bVarA.k(z(jsonReader));
                    break;
                case "app":
                    bVarA.b(i(jsonReader));
                    break;
                case "user":
                    bVarA.m(C(jsonReader));
                    break;
                case "generator":
                    bVarA.g(jsonReader.nextString());
                    break;
                case "crashed":
                    bVarA.c(jsonReader.nextBoolean());
                    break;
                case "generatorType":
                    bVarA.h(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return bVarA.a();
    }

    private static a0.e.f C(JsonReader jsonReader) throws IOException {
        a0.e.f.a aVarA = a0.e.f.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (!strNextName.equals("identifier")) {
                jsonReader.skipValue();
            } else {
                aVarA.b(jsonReader.nextString());
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    private static a0.e.a i(JsonReader jsonReader) throws IOException {
        a0.e.a.AbstractC0009a abstractC0009aA = a0.e.a.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "identifier":
                    abstractC0009aA.e(jsonReader.nextString());
                    break;
                case "developmentPlatform":
                    abstractC0009aA.b(jsonReader.nextString());
                    break;
                case "developmentPlatformVersion":
                    abstractC0009aA.c(jsonReader.nextString());
                    break;
                case "version":
                    abstractC0009aA.g(jsonReader.nextString());
                    break;
                case "installationUuid":
                    abstractC0009aA.f(jsonReader.nextString());
                    break;
                case "displayVersion":
                    abstractC0009aA.d(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0009aA.a();
    }

    private static a0.a j(JsonReader jsonReader) throws IOException {
        a0.a.AbstractC0008a abstractC0008aA = a0.a.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "pid":
                    abstractC0008aA.c(jsonReader.nextInt());
                    break;
                case "pss":
                    abstractC0008aA.e(jsonReader.nextLong());
                    break;
                case "rss":
                    abstractC0008aA.g(jsonReader.nextLong());
                    break;
                case "timestamp":
                    abstractC0008aA.h(jsonReader.nextLong());
                    break;
                case "processName":
                    abstractC0008aA.d(jsonReader.nextString());
                    break;
                case "reasonCode":
                    abstractC0008aA.f(jsonReader.nextInt());
                    break;
                case "traceFile":
                    abstractC0008aA.i(jsonReader.nextString());
                    break;
                case "importance":
                    abstractC0008aA.b(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0008aA.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static a0.c l(JsonReader jsonReader) throws IOException {
        a0.c.a aVarA = a0.c.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (!strNextName.equals("key")) {
                if (!strNextName.equals("value")) {
                    jsonReader.skipValue();
                } else {
                    aVarA.c(jsonReader.nextString());
                }
            } else {
                aVarA.b(jsonReader.nextString());
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    private static a0.e.c m(JsonReader jsonReader) throws IOException {
        a0.e.c.a aVarA = a0.e.c.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "simulator":
                    aVarA.i(jsonReader.nextBoolean());
                    break;
                case "manufacturer":
                    aVarA.e(jsonReader.nextString());
                    break;
                case "ram":
                    aVarA.h(jsonReader.nextLong());
                    break;
                case "arch":
                    aVarA.b(jsonReader.nextInt());
                    break;
                case "diskSpace":
                    aVarA.d(jsonReader.nextLong());
                    break;
                case "cores":
                    aVarA.c(jsonReader.nextInt());
                    break;
                case "model":
                    aVarA.f(jsonReader.nextString());
                    break;
                case "state":
                    aVarA.j(jsonReader.nextInt());
                    break;
                case "modelClass":
                    aVarA.g(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static a0.e.d n(JsonReader jsonReader) throws IOException {
        a0.e.d.b bVarA = a0.e.d.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "device":
                    bVarA.c(q(jsonReader));
                    break;
                case "app":
                    bVarA.b(o(jsonReader));
                    break;
                case "log":
                    bVarA.d(u(jsonReader));
                    break;
                case "type":
                    bVarA.f(jsonReader.nextString());
                    break;
                case "timestamp":
                    bVarA.e(jsonReader.nextLong());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return bVarA.a();
    }

    private static a0.e.d.a o(JsonReader jsonReader) throws IOException {
        a0.e.d.a.AbstractC0010a abstractC0010aA = a0.e.d.a.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "background":
                    abstractC0010aA.b(Boolean.valueOf(jsonReader.nextBoolean()));
                    break;
                case "execution":
                    abstractC0010aA.d(r(jsonReader));
                    break;
                case "internalKeys":
                    abstractC0010aA.e(k(jsonReader, new a() { // from class: h5.c
                        @Override // h5.g.a
                        public final Object a(JsonReader jsonReader2) {
                            return g.l(jsonReader2);
                        }
                    }));
                    break;
                case "customAttributes":
                    abstractC0010aA.c(k(jsonReader, new a() { // from class: h5.c
                        @Override // h5.g.a
                        public final Object a(JsonReader jsonReader2) {
                            return g.l(jsonReader2);
                        }
                    }));
                    break;
                case "uiOrientation":
                    abstractC0010aA.f(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0010aA.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static a0.e.d.a.b.AbstractC0011a p(JsonReader jsonReader) throws IOException {
        a0.e.d.a.b.AbstractC0011a.AbstractC0012a abstractC0012aA = a0.e.d.a.b.AbstractC0011a.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "name":
                    abstractC0012aA.c(jsonReader.nextString());
                    break;
                case "size":
                    abstractC0012aA.d(jsonReader.nextLong());
                    break;
                case "uuid":
                    abstractC0012aA.f(Base64.decode(jsonReader.nextString(), 2));
                    break;
                case "baseAddress":
                    abstractC0012aA.b(jsonReader.nextLong());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0012aA.a();
    }

    private static a0.e.d.c q(JsonReader jsonReader) throws IOException {
        a0.e.d.c.a aVarA = a0.e.d.c.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "batteryLevel":
                    aVarA.b(Double.valueOf(jsonReader.nextDouble()));
                    break;
                case "batteryVelocity":
                    aVarA.c(jsonReader.nextInt());
                    break;
                case "orientation":
                    aVarA.e(jsonReader.nextInt());
                    break;
                case "diskUsed":
                    aVarA.d(jsonReader.nextLong());
                    break;
                case "ramUsed":
                    aVarA.g(jsonReader.nextLong());
                    break;
                case "proximityOn":
                    aVarA.f(jsonReader.nextBoolean());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    private static a0.e.d.a.b r(JsonReader jsonReader) throws IOException {
        a0.e.d.a.b.AbstractC0013b abstractC0013bA = a0.e.d.a.b.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "appExitInfo":
                    abstractC0013bA.b(j(jsonReader));
                    break;
                case "threads":
                    abstractC0013bA.f(k(jsonReader, new a() { // from class: h5.d
                        @Override // h5.g.a
                        public final Object a(JsonReader jsonReader2) {
                            return g.w(jsonReader2);
                        }
                    }));
                    break;
                case "signal":
                    abstractC0013bA.e(v(jsonReader));
                    break;
                case "binaries":
                    abstractC0013bA.c(k(jsonReader, new a() { // from class: h5.e
                        @Override // h5.g.a
                        public final Object a(JsonReader jsonReader2) {
                            return g.p(jsonReader2);
                        }
                    }));
                    break;
                case "exception":
                    abstractC0013bA.d(s(jsonReader));
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0013bA.a();
    }

    private static a0.e.d.a.b.c s(JsonReader jsonReader) throws IOException {
        a0.e.d.a.b.c.AbstractC0014a abstractC0014aA = a0.e.d.a.b.c.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "frames":
                    abstractC0014aA.c(k(jsonReader, new f()));
                    break;
                case "reason":
                    abstractC0014aA.e(jsonReader.nextString());
                    break;
                case "type":
                    abstractC0014aA.f(jsonReader.nextString());
                    break;
                case "causedBy":
                    abstractC0014aA.b(s(jsonReader));
                    break;
                case "overflowCount":
                    abstractC0014aA.d(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0014aA.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static a0.e.d.a.b.AbstractC0017e.AbstractC0019b t(JsonReader jsonReader) throws IOException {
        a0.e.d.a.b.AbstractC0017e.AbstractC0019b.AbstractC0020a abstractC0020aA = a0.e.d.a.b.AbstractC0017e.AbstractC0019b.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "offset":
                    abstractC0020aA.d(jsonReader.nextLong());
                    break;
                case "symbol":
                    abstractC0020aA.f(jsonReader.nextString());
                    break;
                case "pc":
                    abstractC0020aA.e(jsonReader.nextLong());
                    break;
                case "file":
                    abstractC0020aA.b(jsonReader.nextString());
                    break;
                case "importance":
                    abstractC0020aA.c(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0020aA.a();
    }

    private static a0.e.d.AbstractC0021d u(JsonReader jsonReader) throws IOException {
        a0.e.d.AbstractC0021d.a aVarA = a0.e.d.AbstractC0021d.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (!strNextName.equals("content")) {
                jsonReader.skipValue();
            } else {
                aVarA.b(jsonReader.nextString());
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    private static a0.e.d.a.b.AbstractC0015d v(JsonReader jsonReader) throws IOException {
        a0.e.d.a.b.AbstractC0015d.AbstractC0016a abstractC0016aA = a0.e.d.a.b.AbstractC0015d.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "address":
                    abstractC0016aA.b(jsonReader.nextLong());
                    break;
                case "code":
                    abstractC0016aA.c(jsonReader.nextString());
                    break;
                case "name":
                    abstractC0016aA.d(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0016aA.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static a0.e.d.a.b.AbstractC0017e w(JsonReader jsonReader) throws IOException {
        a0.e.d.a.b.AbstractC0017e.AbstractC0018a abstractC0018aA = a0.e.d.a.b.AbstractC0017e.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "frames":
                    abstractC0018aA.b(k(jsonReader, new f()));
                    break;
                case "name":
                    abstractC0018aA.d(jsonReader.nextString());
                    break;
                case "importance":
                    abstractC0018aA.c(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0018aA.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static a0.d.b x(JsonReader jsonReader) throws IOException {
        a0.d.b.a aVarA = a0.d.b.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (!strNextName.equals("filename")) {
                if (!strNextName.equals("contents")) {
                    jsonReader.skipValue();
                } else {
                    aVarA.b(Base64.decode(jsonReader.nextString(), 2));
                }
            } else {
                aVarA.c(jsonReader.nextString());
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    private static a0.d y(JsonReader jsonReader) throws IOException {
        a0.d.a aVarA = a0.d.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (!strNextName.equals("files")) {
                if (!strNextName.equals("orgId")) {
                    jsonReader.skipValue();
                } else {
                    aVarA.c(jsonReader.nextString());
                }
            } else {
                aVarA.b(k(jsonReader, new a() { // from class: h5.b
                    @Override // h5.g.a
                    public final Object a(JsonReader jsonReader2) {
                        return g.x(jsonReader2);
                    }
                }));
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    private static a0.e.AbstractC0022e z(JsonReader jsonReader) throws IOException {
        a0.e.AbstractC0022e.a aVarA = a0.e.AbstractC0022e.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "buildVersion":
                    aVarA.b(jsonReader.nextString());
                    break;
                case "jailbroken":
                    aVarA.c(jsonReader.nextBoolean());
                    break;
                case "version":
                    aVarA.e(jsonReader.nextString());
                    break;
                case "platform":
                    aVarA.d(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }
}
