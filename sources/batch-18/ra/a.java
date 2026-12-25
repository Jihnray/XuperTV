package ra;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import pa.b;
import pa.g;
import pa.i;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class a implements g {
    private static final String a = "a";

    @Override // pa.g
    public i[] a(b bVar, com.qiniu.android.dns.a aVar) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(String.format("https://dns.google.com/resolve?name=%1$s", bVar.a)).openConnection();
        httpURLConnection.setConnectTimeout(2000);
        httpURLConnection.setReadTimeout(3000);
        ta.b.a(a, "google dns response code is " + httpURLConnection.getResponseCode());
        if (httpURLConnection.getResponseCode() != 200) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                break;
            }
            sb2.append(line);
        }
        ta.b.a(a, "google dns resolve domain is " + bVar.a + " and result is " + sb2.toString());
        try {
            JSONObject jSONObject = new JSONObject(sb2.toString());
            if (jSONObject.optInt("Status", 0) != 0) {
                return null;
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("Answer");
            if (jSONArrayOptJSONArray.length() <= 0) {
                return null;
            }
            int length = jSONArrayOptJSONArray.length();
            i[] iVarArr = new i[length];
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject.optInt("type") == 1) {
                    iVarArr[i] = new i(jSONObjectOptJSONObject.optString("data"), 1, jSONObjectOptJSONObject.optInt("TTL"), System.currentTimeMillis() / 1000, i.a.Unknown);
                }
            }
            return iVarArr;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }
}
