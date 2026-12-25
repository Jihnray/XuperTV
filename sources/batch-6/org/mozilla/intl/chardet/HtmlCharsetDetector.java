package org.mozilla.intl.chardet;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.net.URL;
import me.jessyan.autosize.BuildConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class HtmlCharsetDetector {
    public static boolean found;

    public static void main(String[] strArr) throws IOException {
        if (strArr.length != 1 && strArr.length != 2) {
            System.out.println("Usage: HtmlCharsetDetector <url> [<languageHint>]");
            System.out.println(BuildConfig.FLAVOR);
            System.out.println("Where <url> is http://...");
            System.out.println("For optional <languageHint>. Use following...");
            System.out.println("\t\t1 => Japanese");
            System.out.println("\t\t2 => Chinese");
            System.out.println("\t\t3 => Simplified Chinese");
            System.out.println("\t\t4 => Traditional Chinese");
            System.out.println("\t\t5 => Korean");
            System.out.println("\t\t6 => Dont know (default)");
            return;
        }
        nsDetector nsdetector = new nsDetector(strArr.length == 2 ? Integer.parseInt(strArr[1]) : 0);
        nsdetector.Init(new nsICharsetDetectionObserver() { // from class: org.mozilla.intl.chardet.HtmlCharsetDetector.1
            @Override // org.mozilla.intl.chardet.nsICharsetDetectionObserver
            public void Notify(String str) {
                HtmlCharsetDetector.found = true;
                PrintStream printStream = System.out;
                StringBuffer stringBuffer = new StringBuffer("CHARSET = ");
                stringBuffer.append(str);
                printStream.println(stringBuffer.toString());
            }
        });
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new URL(strArr[0]).openStream());
        byte[] bArr = new byte[1024];
        boolean zIsAscii = true;
        boolean zDoIt = false;
        while (true) {
            int i = bufferedInputStream.read(bArr, 0, 1024);
            if (i == -1) {
                break;
            }
            if (zIsAscii) {
                zIsAscii = nsdetector.isAscii(bArr, i);
            }
            if (!zIsAscii && !zDoIt) {
                zDoIt = nsdetector.DoIt(bArr, i, false);
            }
        }
        nsdetector.DataEnd();
        if (zIsAscii) {
            System.out.println("CHARSET = ASCII");
            found = true;
        }
        if (found) {
            return;
        }
        for (String str : nsdetector.getProbableCharsets()) {
            PrintStream printStream = System.out;
            StringBuffer stringBuffer = new StringBuffer("Probable Charset = ");
            stringBuffer.append(str);
            printStream.println(stringBuffer.toString());
        }
    }
}
