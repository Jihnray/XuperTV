package ga;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.Html;
import android.text.TextUtils;
import android.widget.TextView;
import ca.p1;
import com.module.bean.SRT;
import core.request.bean.SubTitleFileList;
import core.request.bean.SubTitleItemData;
import db.o;
import io.appmetrica.analytics.coreutils.internal.io.Base64Utils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.k;
import me.l;
import td.q;
import td.t;
import ud.j;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class g {
    private HandlerThread b;
    private Handler c;
    private SRT g;
    private SRT h;
    private final String a = "SubtitleManger";
    private String d = "";
    private List<SRT> e = new ArrayList();
    private SimpleDateFormat f = new SimpleDateFormat("HH:mm:ss,SSS", Locale.getDefault());
    private int i = -1;

    private final boolean j(long j, SRT srt) {
        return srt != null && srt.getEndTime() != srt.getStartTime() && j >= srt.getStartTime() && j <= srt.getEndTime();
    }

    public final void k(int i, long j, SRT srt, SRT srt2) {
    }

    private final String h(String str) throws Throwable {
        Throwable th;
        Exception e;
        String str2 = "UTF-8";
        FileInputStream fileInputStream = null;
        try {
            try {
                byte[] bArr = new byte[Base64Utils.IO_BUFFER_SIZE];
                FileInputStream fileInputStream2 = new FileInputStream(str);
                try {
                    try {
                        we.c cVar = new we.c(null);
                        while (true) {
                            int i = fileInputStream2.read(bArr);
                            if (i <= 0 || cVar.d()) {
                                break;
                            }
                            cVar.c(bArr, 0, i);
                        }
                        cVar.a();
                        String strB = cVar.b();
                        k.e(strB, "detector.detectedCharset");
                        try {
                            str2 = TextUtils.isEmpty(strB) ? "UTF-8" : strB;
                            cVar.e();
                            fileInputStream2.close();
                        } catch (Exception e2) {
                            e = e2;
                            str2 = strB;
                            fileInputStream = fileInputStream2;
                            e.printStackTrace();
                            if (fileInputStream != null) {
                                fileInputStream.close();
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fileInputStream = fileInputStream2;
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        throw th;
                    }
                } catch (Exception e3) {
                    e = e3;
                }
            } catch (Exception e4) {
                e = e4;
            }
            return str2;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private final void l(String str, String str2) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            File file = new File(str);
            if (file.exists() && file.isFile()) {
                StringBuffer stringBuffer = new StringBuffer();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(str), h(str)));
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            t tVar = t.a;
                            ce.b.a(bufferedReader, null);
                            return;
                        }
                        k.e(line, "it.readLine() ?: break");
                        if (k.a(line, "")) {
                            List listT = l.T(stringBuffer, new String[]{"@"}, false, 0, 6, null);
                            if (listT.size() < 3) {
                                stringBuffer.delete(0, stringBuffer.length());
                            } else {
                                SRT srt = new SRT(null, 0L, 0L, null, 15, null);
                                srt.setNode((String) listT.get(0));
                                List listT2 = l.T(l.f0((String) listT.get(1)).toString(), new String[]{"-->"}, false, 0, 6, null);
                                if (listT2.size() == 2) {
                                    srt.setStartTime(this.f.parse((String) listT2.get(0)).getTime() - this.f.parse("00:00:00,000").getTime());
                                    srt.setEndTime(this.f.parse((String) listT2.get(1)).getTime() - this.f.parse("00:00:00,000").getTime());
                                }
                                StringBuffer stringBuffer2 = new StringBuffer();
                                Iterator it = listT.subList(2, listT.size() - 1).iterator();
                                while (it.hasNext()) {
                                    stringBuffer2.append((String) it.next());
                                    stringBuffer2.append("<br>");
                                }
                                if (l.t(stringBuffer2, "<br>", false, 2, null)) {
                                    String strSubstring = stringBuffer2.substring(0, stringBuffer2.length() - 4);
                                    k.e(strSubstring, "srtContent");
                                    srt.setContent(strSubstring);
                                } else {
                                    srt.setContent("");
                                }
                                stringBuffer.delete(0, stringBuffer.length());
                                this.e.add(srt);
                            }
                        } else {
                            stringBuffer.append(line);
                            stringBuffer.append("@");
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            ce.b.a(bufferedReader, th);
                            throw th2;
                        }
                    }
                    e.printStackTrace();
                    StringWriter stringWriter = new StringWriter();
                    e.printStackTrace(new PrintWriter((Writer) stringWriter, true));
                    String string = stringWriter.toString();
                    k.e(string, "sw.toString()");
                    String str3 = (String) l.T(string, new String[]{"\n"}, false, 0, 6, null).get(0);
                    i2.b.b(this.a, "parse error : " + str3, new Object[0]);
                    p1.a.H(str2, str3);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            StringWriter stringWriter2 = new StringWriter();
            e.printStackTrace(new PrintWriter((Writer) stringWriter2, true));
            String string2 = stringWriter2.toString();
            k.e(string2, "sw.toString()");
            String str4 = (String) l.T(string2, new String[]{"\n"}, false, 0, 6, null).get(0);
            i2.b.b(this.a, "parse error : " + str4, new Object[0]);
            p1.a.H(str2, str4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void n(g gVar, Context context, String str, SubTitleItemData subTitleItemData, td.l lVar, int i, Object obj) {
        if ((i & 8) != 0) {
            lVar = q.a(Boolean.FALSE, "");
        }
        gVar.m(context, str, subTitleItemData, lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(g gVar) {
        k.f(gVar, "this$0");
        gVar.e.clear();
        gVar.i = -1;
        gVar.g = null;
        gVar.h = null;
    }

    private final int s(long j) {
        int size = this.e.size() - 1;
        if (size <= 0 || j < 0) {
            return -1;
        }
        int i = (size + 0) / 2;
        int i2 = 0;
        while (i2 <= size) {
            i = (i2 + size) / 2;
            if (j < this.e.get(i).getStartTime()) {
                size = i - 1;
            } else {
                if (j <= this.e.get(i).getEndTime()) {
                    return i;
                }
                i2 = i + 1;
            }
        }
        if (this.e.get(i).getEndTime() < j) {
            i++;
        }
        return i > this.e.size() + (-1) ? this.e.size() - 1 : i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(g gVar, TextView textView) {
        k.f(gVar, "this$0");
        k.f(textView, "$textView");
        SRT srt = gVar.g;
        if (srt == null) {
            return;
        }
        k.c(srt);
        textView.setText(Html.fromHtml(srt.getContent()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(g gVar, TextView textView) {
        k.f(gVar, "this$0");
        k.f(textView, "$textView");
        SRT srt = gVar.h;
        if (srt == null) {
            return;
        }
        k.c(srt);
        textView.setText(Html.fromHtml(srt.getContent()));
        gVar.g = gVar.h;
        int i = gVar.i + 1;
        gVar.i = i;
        gVar.h = (SRT) j.C(gVar.e, i + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(TextView textView) {
        k.f(textView, "$textView");
        textView.setText("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x(TextView textView, SRT srt, g gVar) {
        k.f(textView, "$textView");
        k.f(gVar, "this$0");
        k.c(srt);
        textView.setText(Html.fromHtml(srt.getContent()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(TextView textView) {
        k.f(textView, "$textView");
        textView.setText("");
    }

    public final void g() {
        Handler handler = this.c;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0091 */
    /* JADX WARN: Code duplicated, block: B:36:0x00d0 */
    public final String i(Context context, String str, SubTitleItemData subTitleItemData, td.l<Boolean, String> lVar) {
        String lowerCase;
        String strSubstring;
        String strE0;
        String strSubstring2;
        k.f(context, "context");
        k.f(str, "contentId");
        k.f(subTitleItemData, "subTitleItemData");
        k.f(lVar, "download2Usb");
        String language = subTitleItemData.getLanguage();
        List<SubTitleFileList> file = subTitleItemData.getFile();
        if (file != null && file.size() > 0) {
            for (SubTitleFileList subTitleFileList : file) {
                String fileType = subTitleFileList.getFileType();
                String str2 = null;
                if (fileType != null) {
                    lowerCase = fileType.toLowerCase();
                    k.e(lowerCase, "this as java.lang.String).toLowerCase()");
                } else {
                    lowerCase = null;
                }
                String url = subTitleFileList.getUrl();
                if (url != null && l.t(url, "srt", false, 2, null)) {
                    String url2 = subTitleFileList.getUrl();
                    if (url2 != null) {
                        int iH = l.H(url2, "/", 0, false, 6, null) + 1;
                        String url3 = subTitleFileList.getUrl();
                        if (url3 != null) {
                            strSubstring2 = url3.substring(iH);
                            k.e(strSubstring2, "this as java.lang.String).substring(startIndex)");
                        } else {
                            strSubstring2 = null;
                        }
                    } else {
                        strSubstring2 = null;
                    }
                    if (strSubstring2 != null && strSubstring2.length() > 4) {
                        strE0 = strSubstring2.substring(0, strSubstring2.length() - 4);
                        k.e(strE0, "this as java.lang.String…ing(startIndex, endIndex)");
                        str2 = strE0;
                    }
                } else {
                    String url4 = subTitleFileList.getUrl();
                    if (url4 != null) {
                        int iH2 = l.H(url4, "preview/", 0, false, 6, null) + 8;
                        String url5 = subTitleFileList.getUrl();
                        if (url5 != null) {
                            strSubstring = url5.substring(iH2);
                            k.e(strSubstring, "this as java.lang.String).substring(startIndex)");
                        } else {
                            strSubstring = null;
                        }
                    } else {
                        strSubstring = null;
                    }
                    if (strSubstring != null && l.t(strSubstring, "?", false, 2, null)) {
                        strE0 = l.e0(strSubstring, "?", null, 2, null);
                        str2 = strE0;
                    }
                }
                i2.b.b("parseSubTitle", "fileType:" + lowerCase + ";fileLists:" + file + ";url:" + str2, new Object[0]);
                if (k.a(lowerCase, "srt")) {
                    return o.b.a(context, str, language, lowerCase, str2, lVar);
                }
            }
        }
        return "";
    }

    public final void m(Context context, String str, SubTitleItemData subTitleItemData, td.l<Boolean, String> lVar) {
        k.f(context, "context");
        k.f(str, "contentId");
        k.f(subTitleItemData, "subTitleItemData");
        k.f(lVar, "download2Usb");
        String strI = i(context, str, subTitleItemData, lVar);
        this.d = strI;
        l(strI, str);
    }

    public final void o(long j, Runnable runnable) {
        k.f(runnable, "r");
        if (this.c == null) {
            q();
        }
        Handler handler = this.c;
        if (handler != null) {
            handler.postDelayed(runnable, j);
        }
    }

    public final void p() {
        Handler handler = this.c;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        HandlerThread handlerThread = this.b;
        if (handlerThread != null) {
            handlerThread.quit();
        }
        this.b = null;
        this.c = null;
    }

    public final void q() {
        if (this.b == null) {
            HandlerThread handlerThread = new HandlerThread("subTitle");
            this.b = handlerThread;
            handlerThread.start();
            HandlerThread handlerThread2 = this.b;
            k.c(handlerThread2);
            this.c = new Handler(handlerThread2.getLooper());
        } else {
            Handler handler = this.c;
            k.c(handler);
            handler.removeCallbacksAndMessages(null);
        }
        this.d = "";
        Handler handler2 = this.c;
        k.c(handler2);
        handler2.post(new Runnable() { // from class: ga.a
            @Override // java.lang.Runnable
            public final void run() {
                g.r(this.a);
            }
        });
    }

    public final long t(final TextView textView, long j) {
        k.f(textView, "textView");
        if (this.e.size() == 0) {
            k(0, j, this.g, this.h);
            return -1L;
        }
        if (j(j, this.g)) {
            textView.post(new Runnable() { // from class: ga.b
                @Override // java.lang.Runnable
                public final void run() {
                    g.u(this.a, textView);
                }
            });
            k(1, j, this.g, this.h);
            SRT srt = this.g;
            k.c(srt);
            return srt.getEndTime() - j;
        }
        if (j(j, this.h)) {
            SRT srt2 = this.h;
            textView.post(new Runnable() { // from class: ga.c
                @Override // java.lang.Runnable
                public final void run() {
                    g.v(this.a, textView);
                }
            });
            k(2, j, this.g, this.h);
            k.c(srt2);
            return srt2.getEndTime() - j;
        }
        SRT srt3 = this.g;
        if (srt3 != null && this.h != null) {
            k.c(srt3);
            if (j > srt3.getEndTime()) {
                SRT srt4 = this.h;
                k.c(srt4);
                if (j < srt4.getStartTime()) {
                    textView.post(new Runnable() { // from class: ga.d
                        @Override // java.lang.Runnable
                        public final void run() {
                            g.w(textView);
                        }
                    });
                    k(3, j, this.g, this.h);
                    SRT srt5 = this.h;
                    k.c(srt5);
                    return srt5.getStartTime() - j;
                }
            }
        }
        int iS = s(j);
        final SRT srt6 = (SRT) j.C(this.e, iS);
        if (j(j, srt6)) {
            textView.post(new Runnable() { // from class: ga.e
                @Override // java.lang.Runnable
                public final void run() {
                    g.x(textView, srt6, this);
                }
            });
            this.g = srt6;
            this.i = iS;
            SRT srt7 = (SRT) j.C(this.e, iS + 1);
            this.h = srt7;
            k(4, j, this.g, srt7);
            k.c(srt6);
            return srt6.getEndTime() - j;
        }
        textView.post(new Runnable() { // from class: ga.f
            @Override // java.lang.Runnable
            public final void run() {
                g.y(textView);
            }
        });
        int i = iS - 1;
        this.i = i;
        SRT srt8 = (SRT) j.C(this.e, i);
        this.g = srt8;
        this.h = srt6;
        if (srt6 == null) {
            k(5, j, srt8, srt6);
            return -1L;
        }
        k.c(srt6);
        long startTime = srt6.getStartTime() - j;
        SRT srt9 = this.h;
        k.c(srt9);
        long startTime2 = srt9.getStartTime();
        SRT srt10 = this.h;
        k.c(srt10);
        if (startTime2 == srt10.getEndTime()) {
            startTime = 200;
        }
        if ((startTime < 0 && j < this.e.size() - 1) || (j == 0 && startTime > 500)) {
            startTime = 500;
        }
        k(6, j, this.g, this.h);
        return startTime;
    }
}
