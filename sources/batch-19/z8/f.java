package z8;

import android.util.Xml;
import com.mobile.bean.UpdateBean;
import java.io.IOException;
import java.io.InputStream;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class f {
    public static UpdateBean a(InputStream inputStream) {
        XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
        UpdateBean updateBean = null;
        try {
            try {
                try {
                    try {
                        xmlPullParserNewPullParser.setInput(inputStream, "utf-8");
                        for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.next()) {
                            if (eventType == 2) {
                                if (xmlPullParserNewPullParser.getName().equals("App")) {
                                    updateBean = new UpdateBean();
                                } else if (xmlPullParserNewPullParser.getName().equals("id")) {
                                    xmlPullParserNewPullParser.next();
                                    updateBean.setId(Integer.parseInt(xmlPullParserNewPullParser.getText()));
                                } else if (xmlPullParserNewPullParser.getName().equals("name")) {
                                    xmlPullParserNewPullParser.next();
                                    updateBean.setName(xmlPullParserNewPullParser.getText());
                                } else if (xmlPullParserNewPullParser.getName().equals("appDownloadCount")) {
                                    xmlPullParserNewPullParser.next();
                                    updateBean.setAppDownloadCount(Integer.parseInt(xmlPullParserNewPullParser.getText()));
                                } else if (xmlPullParserNewPullParser.getName().equals("packageName")) {
                                    xmlPullParserNewPullParser.next();
                                    updateBean.setPackageName(xmlPullParserNewPullParser.getText());
                                } else if (xmlPullParserNewPullParser.getName().equals("icon")) {
                                    xmlPullParserNewPullParser.next();
                                    updateBean.setIcon(xmlPullParserNewPullParser.getText());
                                } else if (xmlPullParserNewPullParser.getName().equals("versionName")) {
                                    xmlPullParserNewPullParser.next();
                                    updateBean.setVersionName(xmlPullParserNewPullParser.getText());
                                } else if (xmlPullParserNewPullParser.getName().equals("versionCode")) {
                                    xmlPullParserNewPullParser.next();
                                    updateBean.setVersionCode(Integer.parseInt(xmlPullParserNewPullParser.getText()));
                                } else if (xmlPullParserNewPullParser.getName().equals("minSdk")) {
                                    xmlPullParserNewPullParser.next();
                                    updateBean.setMinSdk(Integer.parseInt(xmlPullParserNewPullParser.getText()));
                                } else if (xmlPullParserNewPullParser.getName().equals("img")) {
                                    xmlPullParserNewPullParser.next();
                                    updateBean.setImg(xmlPullParserNewPullParser.getText());
                                } else if (xmlPullParserNewPullParser.getName().equals("url")) {
                                    xmlPullParserNewPullParser.next();
                                    updateBean.setUrl(xmlPullParserNewPullParser.getText());
                                } else if (xmlPullParserNewPullParser.getName().equals("appStar")) {
                                    xmlPullParserNewPullParser.next();
                                    updateBean.setAppStar(Integer.parseInt(xmlPullParserNewPullParser.getText()));
                                } else if (xmlPullParserNewPullParser.getName().equals("note")) {
                                    xmlPullParserNewPullParser.next();
                                    updateBean.setNote(xmlPullParserNewPullParser.getText());
                                } else if (xmlPullParserNewPullParser.getName().equals("forceUpdate")) {
                                    xmlPullParserNewPullParser.next();
                                    updateBean.setForceUpdate(Integer.parseInt(xmlPullParserNewPullParser.getText()));
                                } else if (xmlPullParserNewPullParser.getName().equals("md5Value")) {
                                    xmlPullParserNewPullParser.next();
                                    updateBean.setMd5(xmlPullParserNewPullParser.getText());
                                } else if (xmlPullParserNewPullParser.getName().equals("defaultDownloadURL")) {
                                    xmlPullParserNewPullParser.next();
                                    updateBean.setDefaultDownloadUrl(xmlPullParserNewPullParser.getText());
                                } else if (xmlPullParserNewPullParser.getName().equals("spareUrl")) {
                                    xmlPullParserNewPullParser.next();
                                    updateBean.setSpareUrl(xmlPullParserNewPullParser.getText());
                                }
                            }
                        }
                        inputStream.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                } catch (IOException e2) {
                    e2.printStackTrace();
                    inputStream.close();
                }
            } catch (XmlPullParserException e3) {
                e3.printStackTrace();
                inputStream.close();
            }
            if (updateBean != null) {
                return updateBean;
            }
            throw new v8.b("second no update info");
        } catch (Throwable th) {
            try {
                inputStream.close();
            } catch (IOException e4) {
                e4.printStackTrace();
            }
            throw th;
        }
    }
}
