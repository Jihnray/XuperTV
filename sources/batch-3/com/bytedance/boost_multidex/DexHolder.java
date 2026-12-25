package com.bytedance.boost_multidex;

import android.content.SharedPreferences;
import dalvik.system.DexFile;
import java.io.File;
import java.io.IOException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
abstract class DexHolder {
    File mFile;

    static class ApkBuffer extends DexHolder {
        private byte[] mBytes;
        private int mIndex;
        private File mOptFile;

        ApkBuffer(int i, byte[] bArr, File file, File file2) {
            this.mIndex = i;
            this.mBytes = bArr;
            this.mFile = file;
            this.mOptFile = file2;
        }

        @Override // com.bytedance.boost_multidex.DexHolder
        public StoreInfo getInfo() {
            return null;
        }

        @Override // com.bytedance.boost_multidex.DexHolder
        public Object toDexFile() {
            try {
                return BoostNative.loadDirectDex(null, this.mBytes);
            } catch (Exception e) {
                Monitor.get().logError("Fail to create DexFile: " + toString(), e);
                Result.get().unFatalThrowable.add(e);
                return null;
            }
        }

        @Override // com.bytedance.boost_multidex.DexHolder
        public Object toDexListElement(DexLoader.ElementConstructor elementConstructor) {
            Object dexFile = toDexFile();
            if (dexFile == null) {
                return null;
            }
            return elementConstructor.newInstance(null, dexFile);
        }

        @Override // com.bytedance.boost_multidex.DexHolder
        public DexHolder toFasterHolder(SharedPreferences sharedPreferences) {
            if (Utility.storeBytesToFile(this.mBytes, this.mFile)) {
                try {
                    return DexHolder.obtainValidDexBuffer(sharedPreferences, this.mIndex, this.mFile, this.mOptFile);
                } catch (IOException e) {
                    Monitor.get().logError("fail to get dex buffer", e);
                }
            }
            return null;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(super.toString());
            sb.append(", index: ");
            sb.append(this.mIndex);
            sb.append(", [file: ");
            sb.append(this.mFile.getPath());
            sb.append(", size: ");
            sb.append(this.mFile.length());
            sb.append("], [opt file: ");
            sb.append(this.mOptFile);
            sb.append(", size: ");
            sb.append(this.mOptFile.length());
            sb.append("], bytes len: ");
            byte[] bArr = this.mBytes;
            sb.append(bArr == null ? null : Integer.valueOf(bArr.length));
            return sb.toString();
        }
    }

    static class DexBuffer extends DexHolder {
        private int mIndex;
        private File mOptFile;

        DexBuffer(int i, File file, File file2) {
            this.mIndex = i;
            this.mFile = file;
            this.mOptFile = file2;
        }

        @Override // com.bytedance.boost_multidex.DexHolder
        public StoreInfo getInfo() {
            return new StoreInfo(1, this.mIndex, this.mFile);
        }

        @Override // com.bytedance.boost_multidex.DexHolder
        public Object toDexFile() {
            try {
                return BoostNative.loadDirectDex(this.mFile.getPath(), null);
            } catch (Exception e) {
                Monitor.get().logError("Fail to create DexFile: " + toString(), e);
                Result.get().unFatalThrowable.add(e);
                return null;
            }
        }

        @Override // com.bytedance.boost_multidex.DexHolder
        public DexHolder toFasterHolder(SharedPreferences sharedPreferences) {
            try {
                if (!BoostNative.isSupportFastLoad() || !BoostNative.makeOptDexFile(this.mFile.getPath(), this.mOptFile.getPath())) {
                    Monitor.get().logWarning("Opt dex in origin way");
                    DexFile.loadDex(this.mFile.getPath(), this.mOptFile.getPath(), 0).close();
                }
                return DexHolder.obtainValidDexOpt(sharedPreferences, this.mIndex, this.mFile, this.mOptFile);
            } catch (IOException e) {
                Monitor.get().logError("Fail to opt dex finally", e);
                return null;
            }
        }

        public String toString() {
            return super.toString() + ", index: " + this.mIndex + ", [file: " + this.mFile.getPath() + ", size: " + this.mFile.length() + "], [opt file: " + this.mOptFile + ", size: " + this.mOptFile.length() + "]";
        }
    }

    static class DexOpt extends DexHolder {
        private boolean mForceOpt;
        private int mIndex;
        private File mOptFile;

        DexOpt(int i, File file, File file2, boolean z) {
            this.mIndex = i;
            this.mFile = file;
            this.mOptFile = file2;
            this.mForceOpt = z;
        }

        @Override // com.bytedance.boost_multidex.DexHolder
        public StoreInfo getInfo() {
            return new StoreInfo(2, this.mIndex, this.mOptFile);
        }

        @Override // com.bytedance.boost_multidex.DexHolder
        public Object toDexFile() {
            try {
                return DexFile.loadDex(this.mFile.getPath(), this.mOptFile.getPath(), 0);
            } catch (IOException e) {
                Monitor.get().logError("Fail to load dex file first time", e);
                try {
                    return this.mForceOpt ? DexFile.loadDex(this.mFile.getPath(), this.mOptFile.getPath(), 0) : BoostNative.loadDirectDex(this.mFile.getPath(), null);
                } catch (IOException e2) {
                    Monitor.get().logError("Fail to load dex file", e2);
                    throw new RuntimeException(e2);
                }
            }
        }

        @Override // com.bytedance.boost_multidex.DexHolder
        public DexHolder toFasterHolder(SharedPreferences sharedPreferences) {
            return null;
        }

        public String toString() {
            return super.toString() + ", index: " + this.mIndex + ", [file: " + this.mFile.getPath() + ", size: " + this.mFile.length() + "], [opt file: " + this.mOptFile + ", size: " + this.mOptFile.length() + "], force: " + this.mForceOpt;
        }
    }

    class StoreInfo {
        File file;
        int index;
        int type;

        StoreInfo(int i, int i2, File file) {
            this.type = i;
            this.index = i2;
            this.file = file;
        }
    }

    static class ZipOpt extends DexHolder {
        private int mIndex;
        private File mOptFile;

        ZipOpt(int i, File file, File file2) {
            this.mIndex = i;
            this.mFile = file;
            this.mOptFile = file2;
        }

        @Override // com.bytedance.boost_multidex.DexHolder
        public StoreInfo getInfo() {
            return null;
        }

        @Override // com.bytedance.boost_multidex.DexHolder
        public Object toDexFile() {
            try {
                return DexFile.loadDex(this.mFile.getPath(), this.mOptFile.getPath(), 0);
            } catch (IOException e) {
                Monitor.get().logError("Fail to load dex file");
                throw new RuntimeException(e);
            }
        }

        @Override // com.bytedance.boost_multidex.DexHolder
        public DexHolder toFasterHolder(SharedPreferences sharedPreferences) {
            return null;
        }

        public String toString() {
            return super.toString() + ", index: " + this.mIndex + ", [file: " + this.mFile.getPath() + ", size: " + this.mFile.length() + "], [opt file: " + this.mOptFile + ", size: " + this.mOptFile.length() + "]";
        }
    }

    DexHolder() {
    }

    static DexHolder obtainValidDexBuffer(SharedPreferences sharedPreferences, int i, File file, File file2) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        putTypeInfo(editorEdit, i, 1);
        putDexFileInfo(editorEdit, i, file);
        editorEdit.commit();
        return new DexBuffer(i, file, file2);
    }

    static DexHolder obtainValidDexOpt(SharedPreferences sharedPreferences, int i, File file, File file2) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        putTypeInfo(editorEdit, i, 2);
        putDexOptInfo(editorEdit, i, file2);
        editorEdit.commit();
        return new DexOpt(i, file, file2, false);
    }

    static DexHolder obtainValidForceDexOpt(SharedPreferences sharedPreferences, int i, File file, File file2, ZipFile zipFile, ZipEntry zipEntry) {
        File fileObtainEntryFileInZip = Utility.obtainEntryFileInZip(zipFile, zipEntry, file);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        putTypeInfo(editorEdit, i, 2);
        putDexFileInfo(editorEdit, i, fileObtainEntryFileInZip);
        editorEdit.commit();
        return new DexOpt(i, fileObtainEntryFileInZip, file2, true);
    }

    static ZipOpt obtainValidZipDex(SharedPreferences sharedPreferences, int i, File file, File file2, ZipFile zipFile, ZipEntry zipEntry) {
        Utility.obtainZipForEntryFileInZip(zipFile, zipEntry, file);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        putTypeInfo(editorEdit, i, 3);
        putZipOptInfo(editorEdit, i, file);
        editorEdit.commit();
        return new ZipOpt(i, file, file2);
    }

    private static void putDexFileInfo(SharedPreferences.Editor editor, int i, File file) throws Throwable {
        long jDoFileCheckSum = Utility.doFileCheckSum(file);
        editor.putLong(Constants.KEY_DEX_CHECKSUM + i, jDoFileCheckSum);
        long jLastModified = file.lastModified();
        editor.putLong(Constants.KEY_DEX_TIME + i, jLastModified);
        Monitor.get().logInfo("Put f key " + Constants.KEY_DEX_CHECKSUM + Constants.KEY_DEX_TIME + i + " checksum=" + jDoFileCheckSum + ", time=" + jLastModified);
    }

    private static void putDexOptInfo(SharedPreferences.Editor editor, int i, File file) {
        long length = file.length();
        editor.putLong(Constants.KEY_ODEX_CHECKSUM + i, length);
        long jLastModified = file.lastModified();
        editor.putLong(Constants.KEY_ODEX_TIME + i, jLastModified);
        Monitor.get().logInfo("Put o key " + Constants.KEY_ODEX_CHECKSUM + Constants.KEY_ODEX_TIME + i + " checksum=" + length + ", time=" + jLastModified);
    }

    private static void putTypeInfo(SharedPreferences.Editor editor, int i, int i2) {
        editor.putInt(Constants.KEY_DEX_OBJ_TYPE + i, i2);
    }

    private static void putZipOptInfo(SharedPreferences.Editor editor, int i, File file) throws Throwable {
        long jDoZipCheckSum = Utility.doZipCheckSum(file);
        editor.putLong(Constants.KEY_DEX_CHECKSUM + i, jDoZipCheckSum);
        long jLastModified = file.lastModified();
        editor.putLong(Constants.KEY_DEX_TIME + i, jLastModified);
        Monitor.get().logInfo("Put z key " + Constants.KEY_DEX_CHECKSUM + Constants.KEY_DEX_TIME + i + " checksum=" + jDoZipCheckSum + ", time=" + jLastModified);
    }

    abstract StoreInfo getInfo();

    abstract Object toDexFile();

    protected Object toDexListElement(DexLoader.ElementConstructor elementConstructor) {
        Object dexFile = toDexFile();
        if (dexFile == null) {
            return null;
        }
        return elementConstructor.newInstance(this.mFile, dexFile);
    }

    abstract DexHolder toFasterHolder(SharedPreferences sharedPreferences);
}
