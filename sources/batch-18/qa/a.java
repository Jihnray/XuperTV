package qa;

import android.text.TextUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import pa.f;
import pa.i;
import ta.c;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class a implements f {
    private static final String a = "a";
    private static String b;

    private String b(c<String, i[]> cVar) {
        JSONArray jSONArray = new JSONArray();
        try {
            for (Map.Entry<String, i[]> entry : cVar.entrySet()) {
                Object obj = (String) entry.getKey();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("domain", obj);
                JSONArray jSONArray2 = new JSONArray();
                i[] value = entry.getValue();
                if (value != null && value.length != 0) {
                    for (i iVar : value) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("data", iVar.a);
                        jSONObject2.put("type", iVar.b);
                        jSONObject2.put("ttl", iVar.c);
                        jSONObject2.put("timestamp", iVar.d);
                        jSONObject2.put("source", iVar.e.ordinal());
                        jSONArray2.put(jSONObject2);
                    }
                }
                jSONObject.put("records", jSONArray2);
                jSONArray.put(jSONObject);
            }
            return jSONArray.toString();
        } catch (JSONException e) {
            e.printStackTrace();
            return "";
        }
    }

    private c<String, i[]> c(String str) {
        ta.b.b(a, "local dns cache is " + str);
        try {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            if (length == 0) {
                return null;
            }
            c<String, i[]> cVar = new c<>();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                String strOptString = jSONObjectOptJSONObject.optString("domain");
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("records");
                int length2 = jSONArrayOptJSONArray.length();
                i[] iVarArr = new i[length2];
                for (int i2 = 0; i2 < length2; i2++) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i2);
                    iVarArr[i2] = new i(jSONObjectOptJSONObject2.optString("data"), jSONObjectOptJSONObject2.optInt("type"), jSONObjectOptJSONObject2.optInt("ttl"), jSONObjectOptJSONObject2.optLong("timestamp"), i.a.Unknown);
                }
                cVar.put(strOptString, iVarArr);
            }
            return cVar;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // pa.f
    public c<String, i[]> load() throws IOException {
        File file = new File(b + File.separator + "dns.cache");
        if (!file.exists()) {
            return null;
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        byte[] bArr = new byte[4096];
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            int i = fileInputStream.read(bArr);
            if (i == -1) {
                break;
            }
            sb2.append(new String(bArr, 0, i));
        }
        String string = sb2.toString();
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        return c(string);
    }

    public a(String str) {
        b = str;
    }

    @Override // pa.f
    public boolean a(c<String, i[]> cVar) throws IOException {
        String strB = b(cVar);
        if (TextUtils.isEmpty(strB)) {
            return false;
        }
        File file = new File(b + File.separator + "dns.cache");
        if (!file.exists()) {
            file.getParentFile().mkdirs();
        }
        FileWriter fileWriter = new FileWriter(file);
        fileWriter.write(strB);
        fileWriter.flush();
        fileWriter.close();
        return false;
    }
}
