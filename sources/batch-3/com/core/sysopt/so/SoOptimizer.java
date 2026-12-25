package com.core.sysopt.so;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.pm.ApplicationInfo;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class SoOptimizer {
    private static final String TAG = "SoOptimizer";
    private static Application sApplication;

    public static void bindApplication(Application application) {
        sApplication = application;
    }

    @SuppressLint({"UnsafeDynamicallyLoadedCode"})
    public static void reloadLibrary(String str) {
        Application application = sApplication;
        if (application == null) {
            Log.w(TAG, "please invoke bindApplication method first.");
            return;
        }
        ApplicationInfo applicationInfo = application.getApplicationInfo();
        if (applicationInfo == null) {
            Log.i(TAG, "applicationInfo object is null");
            return;
        }
        String str2 = applicationInfo.nativeLibraryDir;
        if (TextUtils.isEmpty(str2)) {
            Log.i(TAG, "nativeLibraryDir is empty string.");
            return;
        }
        File file = new File(str2);
        if (!file.exists()) {
            Log.i(TAG, "native library dir is not found.");
            return;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles.length <= 0) {
            Log.i(TAG, "native library is empth dir.");
            return;
        }
        String str3 = String.format("lib%s.so", str);
        for (File file2 : fileArrListFiles) {
            if (file2.getName().endsWith(str3)) {
                Runtime.getRuntime().load(file2.getAbsolutePath());
                Log.d(TAG, "reload library(" + str3 + ") success.");
                return;
            }
        }
    }
}
