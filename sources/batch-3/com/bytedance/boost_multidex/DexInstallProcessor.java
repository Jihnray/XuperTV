package com.bytedance.boost_multidex;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Environment;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class DexInstallProcessor {
    private boolean mDoCheckSum;
    private SharedPreferences mPreferences;

    DexInstallProcessor() {
        this.mDoCheckSum = new Random().nextInt(3) == 0;
        Monitor.get().logInfo("Do checksum " + this.mDoCheckSum);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00a5 */
    /* JADX WARN: Code duplicated, block: B:27:0x00be */
    /* JADX WARN: Instruction removed from duplicated block: B:25:0x00a5, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:27:0x00be, please report this as an issue */
    private boolean checkFileValid(int i, String str, String str2, File file, boolean z) throws Throwable {
        long jDoFileCheckSum;
        boolean z2;
        long j;
        if (!file.exists()) {
            Monitor.get().logWarning("File does not exist! " + file.getPath());
            return false;
        }
        long j3 = this.mPreferences.getLong(str2 + i, -1L);
        long jLastModified = file.lastModified();
        if (j3 != jLastModified) {
            Monitor.get().logWarning("Invalid file:  (key \"" + str + str2 + i + "\"), expected modification time: " + j3 + ", modification time: " + jLastModified);
            return false;
        }
        if (Constants.KEY_DEX_CHECKSUM.equals(str)) {
            try {
                if (z) {
                    jDoFileCheckSum = Utility.doZipCheckSum(file);
                } else if (this.mDoCheckSum) {
                    jDoFileCheckSum = Utility.doFileCheckSum(file);
                } else {
                    jDoFileCheckSum = 0;
                    z2 = false;
                }
                if (z2) {
                    j = this.mPreferences.getLong(str + i, -1L);
                    if (j != jDoFileCheckSum) {
                        Monitor.get().logWarning("Invalid file:  (key \"" + str + str2 + i + "\"), expected checksum: " + j + ", file checksum: " + jDoFileCheckSum);
                        return false;
                    }
                }
                return true;
            } catch (IOException unused) {
                return false;
            }
        }
        if (!Constants.KEY_ODEX_CHECKSUM.equals(str)) {
            Monitor.get().logWarning("unsupported checksum key: " + str);
            return false;
        }
        jDoFileCheckSum = file.length();
        z2 = true;
        if (z2) {
            j = this.mPreferences.getLong(str + i, -1L);
            if (j != jDoFileCheckSum) {
                Monitor.get().logWarning("Invalid file:  (key \"" + str + str2 + i + "\"), expected checksum: " + j + ", file checksum: " + jDoFileCheckSum);
                return false;
            }
        }
        return true;
    }

    private File getValidDexFile(File file, int i) {
        if (checkFileValid(i, Constants.KEY_DEX_CHECKSUM, Constants.KEY_DEX_TIME, file, false)) {
            return file;
        }
        return null;
    }

    private File getValidOptDexFile(File file, int i) {
        if (file.exists()) {
            if (checkFileValid(i, Constants.KEY_ODEX_CHECKSUM, Constants.KEY_ODEX_TIME, file, false)) {
                return file;
            }
            return null;
        }
        Monitor.get().logInfo("opt file does not exist: " + file.getPath());
        return null;
    }

    private void installSecondaryDexes(ClassLoader classLoader, List<DexHolder> list) {
        DexLoader.create(Build.VERSION.SDK_INT).install(classLoader, list, this.mPreferences);
        try {
            BoostNative.recoverAction();
        } catch (UnsatisfiedLinkError unused) {
        }
        Monitor.get().logDebug("After install all, sp value is " + this.mPreferences.getAll());
    }

    private boolean isZipFileValid(File file, int i) {
        return checkFileValid(i, Constants.KEY_DEX_CHECKSUM, Constants.KEY_DEX_TIME, file, true);
    }

    private DexHolder obtainDexHolder(int i, File file, File file2, File file3, File file4) throws IOException {
        int i2 = this.mPreferences.getInt(Constants.KEY_DEX_OBJ_TYPE + i, 9);
        if (i2 == 9) {
            i2 = BoostNative.isSupportFastLoad() ? !Utility.isBetterUseApkBuf() ? 1 : 0 : 3;
        }
        if (i2 == 3) {
            File file5 = new File(file4, i + Constants.ZIP_SUFFIX);
            File file6 = new File(file4, i + Constants.ODEX_SUFFIX);
            if (isZipFileValid(file5, i)) {
                return new DexHolder.ZipOpt(i, file5, file6);
            }
            ZipFile zipFile = new ZipFile(file);
            DexHolder.ZipOpt zipOptObtainValidZipDex = DexHolder.obtainValidZipDex(this.mPreferences, i, file5, file6, zipFile, zipFile.getEntry(Constants.DEX_PREFIX + i + ".dex"));
            zipFile.close();
            return zipOptObtainValidZipDex;
        }
        File file7 = new File(file2, i + ".dex");
        File file8 = new File(file3, i + Constants.ODEX_SUFFIX);
        int i3 = 0;
        if (i2 == 2) {
            File validDexFile = getValidDexFile(file7, i);
            if (validDexFile != null) {
                File validOptDexFile = getValidOptDexFile(file8, i);
                if (validOptDexFile != null) {
                    return new DexHolder.DexOpt(i, validDexFile, validOptDexFile, false);
                }
                if (!BoostNative.isSupportFastLoad()) {
                    return new DexHolder.DexOpt(i, validDexFile, file8, true);
                }
                i2 = 1;
            } else {
                if (!BoostNative.isSupportFastLoad()) {
                    ZipFile zipFile2 = new ZipFile(file);
                    return DexHolder.obtainValidForceDexOpt(this.mPreferences, i, file7, file8, zipFile2, zipFile2.getEntry(Constants.DEX_PREFIX + i + ".dex"));
                }
                i2 = 0;
            }
        }
        if (i2 == 1) {
            File validDexFile2 = getValidDexFile(file7, i);
            if (!BoostNative.isSupportFastLoad()) {
                if (validDexFile2 != null) {
                    return new DexHolder.DexOpt(i, validDexFile2, file8, true);
                }
                ZipFile zipFile3 = new ZipFile(file);
                return DexHolder.obtainValidForceDexOpt(this.mPreferences, i, file7, file8, zipFile3, zipFile3.getEntry(Constants.DEX_PREFIX + i + ".dex"));
            }
            if (validDexFile2 != null) {
                return new DexHolder.DexBuffer(i, validDexFile2, file8);
            }
        } else {
            i3 = i2;
        }
        if (i3 != 0) {
            return null;
        }
        if (!BoostNative.isSupportFastLoad()) {
            Monitor.get().logError("Do not support apk buf!");
        }
        ZipFile zipFile4 = new ZipFile(file);
        DexHolder.ApkBuffer apkBuffer = new DexHolder.ApkBuffer(i, obtainEntryBytesInApk(zipFile4, zipFile4.getEntry(Constants.DEX_PREFIX + i + ".dex")), file7, file8);
        zipFile4.close();
        return apkBuffer;
    }

    @SuppressLint({"ApplySharedPref"})
    private List<DexHolder> obtainDexObjectList(File file, File file2, File file3, File file4, File file5, Result result) throws Throwable {
        DexHolder dexHolderObtainValidZipDex;
        long jDoZipCheckSum = Utility.doZipCheckSum(file);
        long jLastModified = file.lastModified();
        long j = this.mPreferences.getLong(Constants.KEY_TIME_STAMP, -1L);
        String str = Constants.KEY_CRC;
        boolean z = (j == jLastModified && this.mPreferences.getLong(Constants.KEY_CRC, -1L) == jDoZipCheckSum) ? false : true;
        result.modified = z;
        ArrayList arrayList = new ArrayList();
        int i = 2;
        if (z) {
            Utility.clearDirFiles(file3);
            Utility.clearDirFiles(file4);
            Utility.clearDirFiles(file5);
            SharedPreferences.Editor editorEdit = this.mPreferences.edit();
            editorEdit.clear();
            editorEdit.commit();
            ZipFile zipFile = new ZipFile(file);
            while (true) {
                ZipEntry entry = zipFile.getEntry(Constants.DEX_PREFIX + i + ".dex");
                if (entry == null) {
                    break;
                }
                long j3 = jDoZipCheckSum;
                File file6 = new File(file3, i + ".dex");
                String str2 = str;
                File file7 = new File(file4, i + Constants.ODEX_SUFFIX);
                if (BoostNative.isSupportFastLoad()) {
                    if (Utility.isBetterUseApkBuf()) {
                        arrayList.add(new DexHolder.ApkBuffer(i, obtainEntryBytesInApk(zipFile, entry), file6, file7));
                    } else {
                        dexHolderObtainValidZipDex = DexHolder.obtainValidDexBuffer(this.mPreferences, i, obtainEntryFileInApk(zipFile, entry, file6), file7);
                    }
                    i++;
                    jDoZipCheckSum = j3;
                    str = str2;
                } else if (Environment.getDataDirectory().getFreeSpace() > Constants.SPACE_THRESHOLD) {
                    dexHolderObtainValidZipDex = DexHolder.obtainValidForceDexOpt(this.mPreferences, i, file6, file7, zipFile, entry);
                } else {
                    dexHolderObtainValidZipDex = DexHolder.obtainValidZipDex(this.mPreferences, i, new File(file5, i + Constants.ZIP_SUFFIX), new File(file5, i + Constants.ODEX_SUFFIX), zipFile, entry);
                }
                arrayList.add(dexHolderObtainValidZipDex);
                i++;
                jDoZipCheckSum = j3;
                str = str2;
            }
            zipFile.close();
            editorEdit.putInt(Constants.KEY_DEX_NUMBER, i - 1);
            editorEdit.putLong(Constants.KEY_TIME_STAMP, jLastModified);
            editorEdit.putLong(str, jDoZipCheckSum);
            editorEdit.commit();
        } else {
            int i2 = this.mPreferences.getInt(Constants.KEY_DEX_NUMBER, 0);
            while (i <= i2) {
                arrayList.add(obtainDexHolder(i, file, file3, file4, file5));
                i++;
            }
        }
        return arrayList;
    }

    private byte[] obtainEntryBytesInApk(ZipFile zipFile, ZipEntry zipEntry) {
        return Utility.obtainEntryBytesInZip(zipFile, zipEntry);
    }

    private File obtainEntryFileInApk(ZipFile zipFile, ZipEntry zipEntry, File file) {
        return Utility.obtainEntryFileInZip(zipFile, zipEntry, file);
    }

    void doInstallation(final Context context, File file, Result result) throws IOException {
        File filesDir = context.getFilesDir();
        if (!filesDir.exists()) {
            Utility.mkdirChecked(filesDir);
        }
        Utility.clearDirFiles(new File(filesDir.getParent(), Constants.CODE_CACHE_SECONDARY_FOLDER_NAME));
        File fileEnsureDirCreated = Utility.ensureDirCreated(filesDir, Constants.BOOST_MULTIDEX_DIR_NAME);
        File fileEnsureDirCreated2 = Utility.ensureDirCreated(fileEnsureDirCreated, Constants.DEX_DIR_NAME);
        File fileEnsureDirCreated3 = Utility.ensureDirCreated(fileEnsureDirCreated, Constants.ODEX_DIR_NAME);
        File fileEnsureDirCreated4 = Utility.ensureDirCreated(fileEnsureDirCreated, Constants.ZIP_DIR_NAME);
        result.setDirs(filesDir, fileEnsureDirCreated, fileEnsureDirCreated2, fileEnsureDirCreated3, fileEnsureDirCreated4);
        Locker locker = new Locker(new File(fileEnsureDirCreated, Constants.LOCK_PREPARE_FILENAME));
        locker.lock();
        Locker locker2 = new Locker(new File(fileEnsureDirCreated, Constants.LOCK_INSTALL_FILENAME));
        locker2.lock();
        locker.close();
        try {
            this.mPreferences = context.getSharedPreferences(Constants.PREFS_FILE, 0);
            result.freeSpaceBefore = Environment.getDataDirectory().getFreeSpace();
            List<DexHolder> listObtainDexObjectList = obtainDexObjectList(file, fileEnsureDirCreated, fileEnsureDirCreated2, fileEnsureDirCreated3, fileEnsureDirCreated4, result);
            installSecondaryDexes(context.getClassLoader(), listObtainDexObjectList);
            locker2.close();
            long freeSpace = Environment.getDataDirectory().getFreeSpace();
            result.freeSpaceAfter = freeSpace;
            if (freeSpace < Constants.SPACE_MIN_THRESHOLD) {
                Monitor.get().logWarning("Free space is too small: " + freeSpace + ", compare to " + Constants.SPACE_MIN_THRESHOLD);
                return;
            }
            for (DexHolder dexHolder : listObtainDexObjectList) {
                if (!(dexHolder instanceof DexHolder.ZipOpt) && !(dexHolder instanceof DexHolder.DexOpt)) {
                    Monitor.get().doAfterInstall(new Runnable() { // from class: com.bytedance.boost_multidex.DexInstallProcessor.1
                        @Override // java.lang.Runnable
                        public void run() {
                            OptimizeService.startOptimizeService(context);
                        }
                    });
                    return;
                }
            }
        } catch (Throwable th) {
            try {
                Monitor.get().logWarning("Failed to install extracted secondary dex files", th);
                throw th;
            } catch (Throwable th2) {
                locker2.close();
                throw th2;
            }
        }
    }

    void doInstallationInOptProcess(Context context, File file) throws IOException {
        if (!BoostNative.isSupportFastLoad()) {
            Monitor.get().logError("Fast load is not supported!");
            return;
        }
        ZipFile zipFile = new ZipFile(file);
        ArrayList arrayList = new ArrayList();
        int i = 2;
        while (true) {
            ZipEntry entry = zipFile.getEntry(Constants.DEX_PREFIX + i + ".dex");
            if (entry == null) {
                DexLoader.create(Build.VERSION.SDK_INT).install(context.getClassLoader(), arrayList);
                zipFile.close();
                try {
                    BoostNative.recoverAction();
                    return;
                } catch (UnsatisfiedLinkError unused) {
                    return;
                }
            }
            arrayList.add(new DexHolder.ApkBuffer(i, obtainEntryBytesInApk(zipFile, entry), null, null));
            i++;
        }
    }
}
