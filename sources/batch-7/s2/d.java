package s2;

import android.app.Application;
import android.text.TextUtils;
import java.io.File;
import java.io.FileFilter;
import java.util.Arrays;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;
import v2.g;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class d {
    private final Comparator<? super File> a = new Comparator() { // from class: s2.a
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return d.j((File) obj, (File) obj2);
        }
    };

    private void e(File file) {
        File[] fileArrA = v2.b.a(file, null, 5000);
        if (fileArrA != null) {
            if (fileArrA.length <= 10) {
                return;
            }
            Arrays.sort(fileArrA, this.a);
            for (int i = 10; i < fileArrA.length; i++) {
                try {
                    v2.b.b(fileArrA[i]);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    private void d(File file) {
        File[] fileArrA = v2.b.a(file, new FileFilter() { // from class: s2.c
            @Override // java.io.FileFilter
            public final boolean accept(File file2) {
                return d.h(file2);
            }
        }, 5000);
        if (fileArrA != null && fileArrA.length > 10) {
            Arrays.sort(fileArrA, this.a);
            for (int i = 10; i < fileArrA.length; i++) {
                try {
                    v2.b.b(fileArrA[i]);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        File[] fileArrA2 = v2.b.a(new File(file, "log-files"), null, 5000);
        if (fileArrA2 == null || fileArrA2.length <= 10) {
            return;
        }
        Arrays.sort(fileArrA2, this.a);
        for (int i2 = 10; i2 < fileArrA2.length; i2++) {
            try {
                v2.b.b(fileArrA2[i2]);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    private void g(final Application application) {
        g.d().schedule(new g.e("fix_firebase_log", new Runnable() { // from class: s2.b
            @Override // java.lang.Runnable
            public final void run() {
                this.a.i(application);
            }
        }, false), 30L, TimeUnit.SECONDS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean h(File file) {
        String name = file.getName();
        if (!TextUtils.isEmpty(name) && name.endsWith("user.meta")) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(Application application) {
        File filesDir = application.getFilesDir();
        e(new File(filesDir, ".com.google.firebase.crashlytics-ndk"));
        d(new File(filesDir, ".com.google.firebase.crashlytics"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int j(File file, File file2) {
        return file2.getName().compareTo(file.getName());
    }

    public void f(Application application) {
        g(application);
    }
}
