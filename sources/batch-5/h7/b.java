package h7;

import com.google.gson.stream.JsonReader;
import com.request.bean.ChannelEpg;
import core.request.result.EpgProgram;
import eb.g;
import java.io.Closeable;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class b {
    public void c(File file, d dVar) throws Throwable {
        Exception e;
        Throwable th;
        JsonReader jsonReader = null;
        try {
            try {
                JsonReader jsonReader2 = new JsonReader(new FileReader(file));
                try {
                    jsonReader2.beginArray();
                    while (jsonReader2.hasNext()) {
                        ChannelEpg channelEpgA = a(jsonReader2);
                        if (channelEpgA != null && dVar != null) {
                            dVar.a(channelEpgA);
                        }
                    }
                    jsonReader2.endArray();
                    g.a.a(new Closeable[]{jsonReader2});
                } catch (Exception e2) {
                    e = e2;
                    jsonReader = jsonReader2;
                    e.printStackTrace();
                    g.a.a(new Closeable[]{jsonReader});
                } catch (Throwable th2) {
                    th = th2;
                    jsonReader = jsonReader2;
                    g.a.a(new Closeable[]{jsonReader});
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    private void b(JsonReader jsonReader, ChannelEpg channelEpg) {
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            jsonReader.beginObject();
            EpgProgram epgProgramE = c.e();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                strNextName.hashCode();
                switch (strNextName) {
                    case "startTime":
                        epgProgramE.setStartTime(jsonReader.nextString());
                        break;
                    case "endTime":
                        epgProgramE.setEndTime(jsonReader.nextString());
                        break;
                    case "remark":
                        epgProgramE.setRemark(jsonReader.nextString());
                        break;
                    case "programName":
                        epgProgramE.setProgramName(jsonReader.nextString());
                        break;
                    default:
                        jsonReader.skipValue();
                        break;
                }
            }
            arrayList.add(epgProgramE);
            jsonReader.endObject();
        }
        jsonReader.endArray();
        channelEpg.setProgramList(arrayList);
    }

    private ChannelEpg a(JsonReader jsonReader) {
        ChannelEpg channelEpgE = a.e();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (!strNextName.equals("channelCode")) {
                if (!strNextName.equals("programList")) {
                    jsonReader.skipValue();
                } else {
                    b(jsonReader, channelEpgE);
                }
            } else {
                channelEpgE.setChannelCode(jsonReader.nextString());
            }
        }
        jsonReader.endObject();
        return channelEpgE;
    }
}
