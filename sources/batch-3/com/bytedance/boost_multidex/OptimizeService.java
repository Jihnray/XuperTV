package com.bytedance.boost_multidex;

import android.app.IntentService;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.os.Environment;
import java.io.File;
import java.io.IOException;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class OptimizeService extends IntentService {
    static volatile boolean sAlreadyOpt;
    File mDexDir;
    File mOptDexDir;
    File mRootDir;
    File mZipDir;

    public OptimizeService() {
        super("OptimizeService");
        if (Monitor.get() == null) {
            Monitor.init(null);
        }
        Monitor.get().logDebug("Starting OptimizeService");
    }

    private void handleOptimize() throws IOException {
        DexHolder zipOpt;
        if (sAlreadyOpt) {
            Monitor.get().logInfo("opt had already done, skip");
            return;
        }
        int i = 1;
        sAlreadyOpt = true;
        Monitor.get().doBeforeHandleOpt();
        Locker locker = new Locker(new File(this.mRootDir, Constants.LOCK_INSTALL_FILENAME));
        locker.lock();
        int i2 = 0;
        try {
            ApplicationInfo applicationInfo = getApplicationInfo();
            if (applicationInfo == null) {
                throw new RuntimeException("No ApplicationInfo available, i.e. running on a test Context: BoostMultiDex support library is disabled.");
            }
            File file = new File(applicationInfo.sourceDir);
            SharedPreferences sharedPreferences = getSharedPreferences(Constants.PREFS_FILE, 0);
            int i3 = sharedPreferences.getInt(Constants.KEY_DEX_NUMBER, 0);
            int i4 = 2;
            while (i4 <= i3) {
                int i5 = sharedPreferences.getInt(Constants.KEY_DEX_OBJ_TYPE + i4, i2);
                File file2 = new File(this.mDexDir, i4 + ".dex");
                File file3 = new File(this.mOptDexDir, i4 + Constants.ODEX_SUFFIX);
                if (i5 == 0) {
                    ZipFile zipFile = new ZipFile(file);
                    zipOpt = new DexHolder.ApkBuffer(i4, Utility.obtainEntryBytesInZip(zipFile, zipFile.getEntry(Constants.DEX_PREFIX + i4 + ".dex")), file2, file3);
                } else if (i5 == i) {
                    zipOpt = new DexHolder.DexBuffer(i4, file2, file3);
                } else if (i5 == 2) {
                    zipOpt = new DexHolder.DexOpt(i4, file2, file3, false);
                } else if (i5 == 3) {
                    zipOpt = new DexHolder.ZipOpt(i4, new File(this.mZipDir, i4 + Constants.ZIP_SUFFIX), new File(this.mZipDir, i4 + Constants.ODEX_SUFFIX));
                } else {
                    zipOpt = null;
                }
                Monitor.get().logInfo("Process beginning holder " + zipOpt.toString() + ", type: " + i5);
                while (zipOpt != null) {
                    long freeSpace = Environment.getDataDirectory().getFreeSpace();
                    if (freeSpace < Constants.SPACE_MIN_THRESHOLD) {
                        Monitor.get().logWarning("Free space is too small: " + freeSpace + ", compare to " + Constants.SPACE_THRESHOLD);
                        locker.close();
                        Monitor.get().logInfo("Exit quietly");
                        stopSelf();
                        System.exit(0);
                        return;
                    }
                    Monitor.get().logInfo("Free space is enough: " + freeSpace + ", continue...");
                    Monitor.get().logDebug("Process holder, " + zipOpt);
                    try {
                        long jNanoTime = System.nanoTime();
                        zipOpt = zipOpt.toFasterHolder(sharedPreferences);
                        if (zipOpt != null) {
                            long jNanoTime2 = System.nanoTime() - jNanoTime;
                            DexHolder.StoreInfo info = zipOpt.getInfo();
                            Monitor.get().logDebug("Put info, " + info.index + " file is " + info.file.getPath());
                            Monitor.get().reportAfterInstall(jNanoTime2, freeSpace, Environment.getDataDirectory().getFreeSpace() - freeSpace, zipOpt.toString());
                        }
                    } catch (Throwable th) {
                        Monitor.get().logErrorAfterInstall("Fail to be faster", th);
                        Result.get().unFatalThrowable.add(th);
                    }
                    Locker locker2 = new Locker(new File(this.mRootDir, Constants.LOCK_PREPARE_FILENAME));
                    if (!locker2.test()) {
                        Monitor.get().logInfo("Other process is waiting for installing");
                        locker.close();
                        Monitor.get().logInfo("Exit quietly");
                        stopSelf();
                        System.exit(0);
                        return;
                    }
                    locker2.close();
                }
                i4++;
                i = 1;
                i2 = 0;
            }
        } catch (Throwable th2) {
            try {
                Monitor.get().logWarning("Failed to install extracted secondary dex files", th2);
            } finally {
                locker.close();
                Monitor.get().logInfo("Exit quietly");
                stopSelf();
                System.exit(0);
            }
        }
    }

    public static void startOptimizeService(Context context) {
        context.startService(new Intent(context, (Class<?>) OptimizeService.class));
    }

    @Override // android.app.IntentService, android.app.Service
    public void onCreate() {
        super.onCreate();
        try {
            File filesDir = getFilesDir();
            if (!filesDir.exists()) {
                Utility.mkdirChecked(filesDir);
            }
            File fileEnsureDirCreated = Utility.ensureDirCreated(filesDir, Constants.BOOST_MULTIDEX_DIR_NAME);
            this.mRootDir = fileEnsureDirCreated;
            this.mDexDir = Utility.ensureDirCreated(fileEnsureDirCreated, Constants.DEX_DIR_NAME);
            this.mOptDexDir = Utility.ensureDirCreated(this.mRootDir, Constants.ODEX_DIR_NAME);
            this.mZipDir = Utility.ensureDirCreated(this.mRootDir, Constants.ZIP_DIR_NAME);
        } catch (IOException e) {
            Monitor.get().logError("fail to create files", e);
            sAlreadyOpt = true;
        }
    }

    @Override // android.app.IntentService
    protected void onHandleIntent(Intent intent) {
        if (intent != null) {
            try {
                handleOptimize();
            } catch (IOException e) {
                Monitor.get().logError("fail to handle opt", e);
            }
        }
    }
}
