package la;

import android.text.Html;
import android.text.TextUtils;
import android.util.Log;
import android.widget.TextView;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class e {
    public static final a a = new a(null);
    private static final String b = "ExternalSubtitles";
    private static ArrayList<f> c = new ArrayList<>();
    private static SimpleDateFormat d = new SimpleDateFormat("HH:mm:ss,SSS", Locale.getDefault());
    private static long e;
    private static Disposable f;
    private static Disposable g;

    public static final class a {

        /* JADX INFO: renamed from: la.e$a$a, reason: collision with other inner class name */
        static final class C0007a extends l implements ee.l<String, t> {
            final /* synthetic */ TextView e;
            final /* synthetic */ long f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0007a(TextView textView, long j) {
                super(1);
                this.e = textView;
                this.f = j;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return t.a;
            }

            public final void invoke(String str) {
                e.a.j(this.e, this.f);
            }
        }

        static final class b extends l implements ee.l<String, t> {
            final /* synthetic */ String e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(String str) {
                super(1);
                this.e = str;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return t.a;
            }

            public final void invoke(String str) {
                e.a.h(this.e);
            }
        }

        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final synchronized void j(final TextView textView, long j) {
            k.f(textView, "textView");
            if (e.e == j) {
                return;
            }
            e.e = j;
            Log.i(e.b, "position: " + j + ", size: " + e.c.size());
            int i = i(j);
            Log.d(e.b, "searchPos: " + i);
            if (i == -1) {
                textView.post(new Runnable() { // from class: la.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        e.a.k(textView);
                    }
                });
            } else {
                Object obj = e.c.get(i);
                k.e(obj, "subtitleList[searchPos]");
                final f fVar = (f) obj;
                textView.post(new Runnable() { // from class: la.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        e.a.l(textView, fVar);
                    }
                });
            }
        }

        private final String g(String str) throws Throwable {
            Throwable th;
            Exception e;
            String str2 = "UTF-8";
            FileInputStream fileInputStream = null;
            try {
                try {
                    byte[] bArr = new byte[4096];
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

        /* JADX INFO: Access modifiers changed from: private */
        public final synchronized void h(String str) {
            try {
                e.c.clear();
                File file = new File(str);
                if (file.exists() && file.isFile()) {
                    StringBuffer stringBuffer = new StringBuffer();
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(str), g(str)));
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            k.e(line, "it.readLine() ?: break");
                            if (k.a(line, "")) {
                                List listT = me.l.T(stringBuffer, new String[]{"@"}, false, 0, 6, null);
                                if (listT.size() < 4) {
                                    stringBuffer.delete(0, stringBuffer.length());
                                } else {
                                    f fVar = new f();
                                    fVar.f((String) listT.get(0));
                                    List listT2 = me.l.T(me.l.f0((String) listT.get(1)).toString(), new String[]{"-->"}, false, 0, 6, null);
                                    if (listT2.size() == 2) {
                                        fVar.g(e.d.parse((String) listT2.get(0)).getTime() - e.d.parse("00:00:00,000").getTime());
                                        fVar.e(e.d.parse((String) listT2.get(1)).getTime() - e.d.parse("00:00:00,000").getTime());
                                    }
                                    StringBuffer stringBuffer2 = new StringBuffer();
                                    Iterator it = listT.subList(2, listT.size() - 1).iterator();
                                    while (it.hasNext()) {
                                        stringBuffer2.append((String) it.next());
                                        stringBuffer2.append("<br>");
                                    }
                                    String strSubstring = "";
                                    if (me.l.t(stringBuffer2, "<br>", false, 2, null)) {
                                        strSubstring = stringBuffer2.substring(0, stringBuffer2.length() - 4);
                                        k.e(strSubstring, "content.substring(0, con…t.length - \"<br>\".length)");
                                    }
                                    fVar.d(strSubstring);
                                    stringBuffer.delete(0, stringBuffer.length());
                                    e.c.add(fVar);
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
                    }
                    t tVar = t.a;
                    ce.b.a(bufferedReader, null);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void k(TextView textView) {
            k.f(textView, "$textView");
            textView.bringToFront();
            if (textView.getVisibility() == 0) {
                textView.setVisibility(4);
                textView.setText("");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void l(TextView textView, f fVar) {
            k.f(textView, "$textView");
            k.f(fVar, "$srt");
            textView.bringToFront();
            textView.setVisibility(0);
            textView.setText(Html.fromHtml(fVar.a()));
            Log.d(e.b, fVar.a());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void n(ee.l lVar, Object obj) {
            k.f(lVar, "$tmp0");
            lVar.invoke(obj);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void p(ee.l lVar, Object obj) {
            k.f(lVar, "$tmp0");
            lVar.invoke(obj);
        }

        public final void m(TextView textView, long j) {
            Disposable disposable;
            k.f(textView, "textView");
            Disposable disposable2 = e.g;
            boolean z = false;
            if (disposable2 != null && !disposable2.isDisposed()) {
                z = true;
            }
            if (z && (disposable = e.g) != null) {
                disposable.dispose();
            }
            Observable observableSubscribeOn = Observable.just("").subscribeOn(Schedulers.io());
            final C0007a c0007a = new C0007a(textView, j);
            e.g = observableSubscribeOn.subscribe(new Consumer() { // from class: la.a
                public final void accept(Object obj) {
                    e.a.n(c0007a, obj);
                }
            });
        }

        public final void o(String str) {
            k.f(str, "path");
            f();
            if (TextUtils.isEmpty(str)) {
                Log.e(e.b, "sub path is NULL...");
                return;
            }
            Observable observableSubscribeOn = Observable.just("").subscribeOn(Schedulers.io());
            final b bVar = new b(str);
            e.f = observableSubscribeOn.subscribe(new Consumer() { // from class: la.d
                public final void accept(Object obj) {
                    e.a.p(bVar, obj);
                }
            });
        }

        private final int i(long j) {
            int size = e.c.size() - 1;
            if (size == 0) {
                return -1;
            }
            int i = 0;
            while (i <= size) {
                int i2 = (i + size) / 2;
                if (j < ((f) e.c.get(i2)).c()) {
                    size = i2 - 1;
                } else if (j > ((f) e.c.get(i2)).b()) {
                    i = i2 + 1;
                } else {
                    return i2;
                }
            }
            return -1;
        }

        public final void f() {
            Disposable disposable = e.f;
            if (disposable != null) {
                disposable.dispose();
            }
            e.c.clear();
            Disposable disposable2 = e.g;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            e.f = null;
            e.g = null;
        }
    }

    public static final void j() {
        a.f();
    }

    public static final void k(TextView textView, long j) {
        a.m(textView, j);
    }

    public static final void l(String str) {
        a.o(str);
    }
}
