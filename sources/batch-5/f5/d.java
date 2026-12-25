package f5;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class d {
    private static final Charset b = Charset.forName("UTF-8");
    private final j5.f a;

    class a extends JSONObject {
        final /* synthetic */ String a;

        a(String str) throws JSONException {
            this.a = str;
            put("userId", str);
        }
    }

    private static Map<String, String> d(String str) {
        JSONObject jSONObject = new JSONObject(str);
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, k(jSONObject, next));
        }
        return map;
    }

    private String e(String str) {
        return k(new JSONObject(str), "userId");
    }

    private static String f(Map<String, String> map) {
        return new JSONObject(map).toString();
    }

    private static String j(String str) {
        return new a(str).toString();
    }

    public File a(String str) {
        return this.a.o(str, "internal-keys");
    }

    public File b(String str) {
        return this.a.o(str, "keys");
    }

    public File c(String str) {
        return this.a.o(str, "user-data");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [long] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v6 */
    Map<String, String> g(String str, boolean z) throws Throwable {
        Throwable th;
        FileInputStream fileInputStream;
        Exception e;
        File fileA = z ? a(str) : b(str);
        if (fileA.exists()) {
            ?? length = fileA.length();
            if (length != 0) {
                ?? r8 = 0;
                try {
                    try {
                        fileInputStream = new FileInputStream(fileA);
                        try {
                            Map<String, String> mapD = d(e5.g.C(fileInputStream));
                            e5.g.e(fileInputStream, "Failed to close user metadata file.");
                            return mapD;
                        } catch (Exception e2) {
                            e = e2;
                            b5.f.f().l("Error deserializing user metadata.", e);
                            i(fileA);
                            e5.g.e(fileInputStream, "Failed to close user metadata file.");
                            return Collections.emptyMap();
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        r8 = length;
                        e5.g.e(r8, "Failed to close user metadata file.");
                        throw th;
                    }
                } catch (Exception e3) {
                    fileInputStream = null;
                    e = e3;
                } catch (Throwable th3) {
                    th = th3;
                    e5.g.e(r8, "Failed to close user metadata file.");
                    throw th;
                }
            }
        }
        i(fileA);
        return Collections.emptyMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.io.Closeable] */
    public String h(String str) throws Throwable {
        Throwable th;
        Exception e;
        FileInputStream fileInputStream;
        File fileC = c(str);
        ?? r3 = 0;
        if (fileC.exists()) {
            ?? r2 = (fileC.length() > 0L ? 1 : (fileC.length() == 0L ? 0 : -1));
            try {
                if (r2 != 0) {
                    try {
                        fileInputStream = new FileInputStream(fileC);
                        try {
                            String strE = e(e5.g.C(fileInputStream));
                            b5.f.f().b("Loaded userId " + strE + " for session " + str);
                            e5.g.e(fileInputStream, "Failed to close user metadata file.");
                            return strE;
                        } catch (Exception e2) {
                            e = e2;
                            b5.f.f().l("Error deserializing user metadata.", e);
                            i(fileC);
                            e5.g.e(fileInputStream, "Failed to close user metadata file.");
                            return null;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        fileInputStream = null;
                    } catch (Throwable th2) {
                        th = th2;
                        e5.g.e(r3, "Failed to close user metadata file.");
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                r3 = r2;
            }
        }
        b5.f.f().b("No userId set for session " + str);
        i(fileC);
        return null;
    }

    public void l(String str, Map<String, String> map, boolean z) throws Throwable {
        Exception e;
        Throwable th;
        File fileA = z ? a(str) : b(str);
        BufferedWriter bufferedWriter = null;
        try {
            try {
                String strF = f(map);
                BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileA), b));
                try {
                    bufferedWriter2.write(strF);
                    bufferedWriter2.flush();
                    e5.g.e(bufferedWriter2, "Failed to close key/value metadata file.");
                } catch (Exception e2) {
                    e = e2;
                    bufferedWriter = bufferedWriter2;
                    b5.f.f().l("Error serializing key/value metadata.", e);
                    i(fileA);
                    e5.g.e(bufferedWriter, "Failed to close key/value metadata file.");
                } catch (Throwable th2) {
                    th = th2;
                    bufferedWriter = bufferedWriter2;
                    e5.g.e(bufferedWriter, "Failed to close key/value metadata file.");
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    public void m(String str, String str2) throws Throwable {
        Throwable th;
        Exception e;
        File fileC = c(str);
        BufferedWriter bufferedWriter = null;
        try {
            try {
                String strJ = j(str2);
                BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileC), b));
                try {
                    bufferedWriter2.write(strJ);
                    bufferedWriter2.flush();
                    e5.g.e(bufferedWriter2, "Failed to close user metadata file.");
                } catch (Exception e2) {
                    e = e2;
                    bufferedWriter = bufferedWriter2;
                    b5.f.f().l("Error serializing user metadata.", e);
                    e5.g.e(bufferedWriter, "Failed to close user metadata file.");
                } catch (Throwable th2) {
                    th = th2;
                    bufferedWriter = bufferedWriter2;
                    e5.g.e(bufferedWriter, "Failed to close user metadata file.");
                    throw th;
                }
            } catch (Exception e3) {
                e = e3;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public d(j5.f fVar) {
        this.a = fVar;
    }

    private static void i(File file) {
        if (file.exists() && file.delete()) {
            b5.f.f().g("Deleted corrupt file: " + file.getAbsolutePath());
        }
    }

    private static String k(JSONObject jSONObject, String str) {
        if (jSONObject.isNull(str)) {
            return null;
        }
        return jSONObject.optString(str, null);
    }
}
