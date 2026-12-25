package eb;

import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class o {
    public static final o a = new o();

    static final class a extends kotlin.jvm.internal.l implements ee.l<String, String> {
        final /* synthetic */ Context e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context) {
            super(1);
            this.e = context;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final String invoke(String str) {
            kotlin.jvm.internal.k.f(str, "it");
            if (Build.VERSION.SDK_INT <= 29) {
                o oVar = o.a;
                oVar.n();
                oVar.o(this.e);
            } else {
                o oVar2 = o.a;
                oVar2.m(this.e);
                oVar2.o(this.e);
            }
            return str;
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.l<String, td.t> {
        public static final b e = new b();

        b() {
            super(1);
        }

        public final void invoke(String str) {
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return td.t.a;
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final c e = new c();

        c() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return td.t.a;
        }

        public final void invoke(Throwable th) {
            th.printStackTrace();
        }
    }

    private o() {
    }

    private final String g(Context context) {
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m(Context context) {
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0118 */
    /* JADX WARN: Code duplicated, block: B:51:0x011d */
    /* JADX WARN: Code duplicated, block: B:53:0x0122 */
    private final void h(Context context, String str, Uri uri, int i) throws Throwable {
        String str2;
        Throwable th;
        InputStream inputStreamOpen;
        ByteArrayOutputStream byteArrayOutputStream;
        Exception e;
        ContentValues contentValues = new ContentValues();
        contentValues.put("relative_path", Environment.DIRECTORY_ALARMS + File.separator + "system_c");
        if (i == 0) {
            str2 = "google.wav";
        } else {
            str2 = "google" + i + ".wav";
        }
        contentValues.put("_display_name", str2);
        contentValues.put("mime_type", "audio/wav");
        contentValues.put("title", "google");
        BufferedOutputStream bufferedOutputStream = null;
        try {
            Uri uriInsert = context.getContentResolver().insert(uri, contentValues);
            kotlin.jvm.internal.k.c(uriInsert);
            BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(context.getContentResolver().openOutputStream(uriInsert, "rw"));
            try {
                inputStreamOpen = context.getAssets().open("google.wav");
                try {
                    Charset charset = StandardCharsets.UTF_8;
                    kotlin.jvm.internal.k.e(charset, "UTF_8");
                    byte[] bytes = str.getBytes(charset);
                    kotlin.jvm.internal.k.e(bytes, "this as java.lang.String).getBytes(charset)");
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i2 = inputStreamOpen.read(bArr);
                            if (i2 == -1) {
                                break;
                            } else {
                                byteArrayOutputStream.write(bArr, 0, i2);
                            }
                        }
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        byte[] bArr2 = new byte[byteArray.length + bytes.length];
                        if (byteArray.length > 8) {
                            int length = (byteArray.length - 8) + bytes.length;
                            byteArray[7] = (byte) (length >> 24);
                            byteArray[6] = (byte) ((length << 8) >> 24);
                            byteArray[5] = (byte) ((length << 16) >> 24);
                            byteArray[4] = (byte) ((length << 24) >> 24);
                        }
                        System.arraycopy(byteArray, 0, bArr2, 0, byteArray.length);
                        System.arraycopy(bytes, 0, bArr2, byteArray.length, bytes.length);
                        bufferedOutputStream2.write(bArr2);
                        bufferedOutputStream2.close();
                        inputStreamOpen.close();
                    } catch (Exception e2) {
                        e = e2;
                        bufferedOutputStream = bufferedOutputStream2;
                        try {
                            e.printStackTrace();
                            if (bufferedOutputStream != null) {
                                bufferedOutputStream.close();
                            }
                            if (inputStreamOpen != null) {
                                inputStreamOpen.close();
                            }
                            if (byteArrayOutputStream == null) {
                                return;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            if (bufferedOutputStream != null) {
                                bufferedOutputStream.close();
                            }
                            if (inputStreamOpen != null) {
                                inputStreamOpen.close();
                            }
                            if (byteArrayOutputStream != null) {
                                byteArrayOutputStream.close();
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedOutputStream = bufferedOutputStream2;
                        if (bufferedOutputStream != null) {
                            bufferedOutputStream.close();
                        }
                        if (inputStreamOpen != null) {
                            inputStreamOpen.close();
                        }
                        if (byteArrayOutputStream != null) {
                            byteArrayOutputStream.close();
                        }
                        throw th;
                    }
                } catch (Exception e3) {
                    e = e3;
                    byteArrayOutputStream = null;
                } catch (Throwable th4) {
                    th = th4;
                    byteArrayOutputStream = null;
                }
            } catch (Exception e4) {
                e = e4;
                inputStreamOpen = null;
                byteArrayOutputStream = null;
            } catch (Throwable th5) {
                th = th5;
                inputStreamOpen = null;
                byteArrayOutputStream = null;
            }
        } catch (Exception e5) {
            e = e5;
            inputStreamOpen = null;
            byteArrayOutputStream = null;
        } catch (Throwable th6) {
            th = th6;
            inputStreamOpen = null;
            byteArrayOutputStream = null;
        }
        byteArrayOutputStream.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String j(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return (String) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n() {
        try {
            m2.h hVar = m2.h.a;
            hVar.x(hVar.k(), e0.a.i());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o(Context context) {
        l2.a.a.c(context, m2.h.a.k(), e0.a.i());
    }

    public final void i(Context context) {
        kotlin.jvm.internal.k.f(context, "context");
        Observable observableJust = Observable.just("(write pin)");
        final a aVar = new a(context);
        Observable observableCompose = observableJust.map(new Function() { // from class: eb.l
            public final Object apply(Object obj) {
                return o.j(aVar, obj);
            }
        }).compose(v2.f.c());
        final b bVar = b.e;
        Consumer consumer = new Consumer() { // from class: eb.m
            public final void accept(Object obj) {
                o.k(bVar, obj);
            }
        };
        final c cVar = c.e;
        observableCompose.subscribe(consumer, new Consumer() { // from class: eb.n
            public final void accept(Object obj) {
                o.l(cVar, obj);
            }
        });
    }
}
