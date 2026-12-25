package v2;

import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class b {
    public static File[] a(File file, FileFilter fileFilter, int i) {
        String[] list;
        if (!file.exists() || (list = file.list()) == null) {
            return null;
        }
        int iMin = Math.min(list.length, i);
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < iMin; i2++) {
            File file2 = new File(file, list[i2]);
            if (fileFilter == null || fileFilter.accept(file2)) {
                arrayList.add(file2);
            }
        }
        return (File[]) arrayList.toArray(new File[arrayList.size()]);
    }

    public static void b(File file) {
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                for (File file2 : fileArrListFiles) {
                    b(file2);
                }
            } else {
                return;
            }
        }
        file.delete();
    }
}
