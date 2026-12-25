package z8;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.util.Pair;
import com.mobile.autoupdate.R;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class c {
    private static InterfaceC0014c a;

    class a implements Observer<Pair<String, String>> {
        final /* synthetic */ String a;
        final /* synthetic */ File b;

        public void onComplete() {
        }

        public void onError(Throwable th) {
        }

        public void onSubscribe(Disposable disposable) {
        }

        a(String str, File file) {
            this.a = str;
            this.b = file;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onNext(Pair<String, String> pair) {
            y8.a.d((c.e(this.a) ? "externalStorage_" : "internalStorage_") + ((String) pair.second), this.b.length(), (String) pair.first);
        }
    }

    class b implements Callable<Pair<String, String>> {
        final /* synthetic */ File a;
        final /* synthetic */ String b;

        b(File file, String str) {
            this.a = file;
            this.b = str;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public Pair<String, String> call() {
            String strB = e.b(this.a);
            if (strB == null || strB.isEmpty()) {
                strB = "apkMd5 is empty";
            }
            String str = this.b;
            if (str == null || str.trim().isEmpty()) {
                str = "pathMd5 is empty";
            }
            return new Pair<>(strB, str);
        }
    }

    /* JADX INFO: renamed from: z8.c$c, reason: collision with other inner class name */
    public interface InterfaceC0014c {
        void a();
    }

    private static void f(File file, String str) {
        Observable.fromCallable(new b(file, str)).compose(v2.f.b()).subscribe(new a(str, file));
    }

    public static void h(InterfaceC0014c interfaceC0014c) {
        a = interfaceC0014c;
    }

    public static void b(Context context, String str, boolean z) {
        Uri uriFromFile;
        Long lC = c();
        File file = new File(str);
        if (lC.longValue() < file.length()) {
            a9.a.a(context, context.getString(R.string.insufficient_disk_space), 0);
        }
        f(file, str);
        if (context != null) {
            Intent intent = new Intent("android.intent.action.VIEW");
            if (z) {
                intent.setFlags(262144);
            }
            if (Build.VERSION.SDK_INT >= 24) {
                uriFromFile = androidx.core.content.c.e(context, context.getPackageName() + ".downloadFileProvider", file);
                intent.addFlags(3);
            } else {
                uriFromFile = Uri.fromFile(file);
            }
            if (!g(context)) {
                try {
                    Runtime.getRuntime().exec("chmod 777 " + file);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            intent.setDataAndType(uriFromFile, "application/vnd.android.package-archive");
            InterfaceC0014c interfaceC0014c = a;
            if (interfaceC0014c != null) {
                interfaceC0014c.a();
            }
            context.startActivity(intent);
        }
    }

    private static Long c() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return Long.valueOf(Long.valueOf(statFs.getAvailableBlocksLong()).longValue() * Long.valueOf(statFs.getBlockSizeLong()).longValue());
    }

    public static String d(Context context, String str) {
        String absolutePath;
        if (g(context)) {
            if (context.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS) == null) {
                return "";
            }
            absolutePath = context.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS).getAbsolutePath();
        } else {
            absolutePath = context.getFilesDir().getAbsolutePath();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(absolutePath);
        String str2 = File.separator;
        sb.append(str2);
        sb.append(str);
        sb.append(str2);
        sb.append("release.apk");
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean e(String str) {
        return str.startsWith(Environment.getExternalStorageDirectory().getAbsolutePath());
    }

    public static boolean g(Context context) {
        boolean z;
        boolean zEquals = Environment.getExternalStorageState().equals("mounted");
        if (Build.VERSION.SDK_INT >= 23 && androidx.core.content.a.a(context, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!zEquals || !z) {
            return false;
        }
        return true;
    }
}
