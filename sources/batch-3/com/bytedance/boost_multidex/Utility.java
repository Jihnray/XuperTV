package com.bytedance.boost_multidex;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Environment;
import android.os.Process;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.zip.Adler32;
import java.util.zip.CRC32;
import java.util.zip.CheckedInputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class Utility {
    static void clearDirFiles(File file) {
        if (file.exists()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                Monitor.get().logWarning("Failed to list secondary dex dir content (" + file.getPath() + ").");
                return;
            }
            for (File file2 : fileArrListFiles) {
                Monitor.get().logInfo("Trying to delete old file " + file2.getPath() + " of size " + file2.length());
                if (file2.delete()) {
                    Monitor.get().logInfo("Deleted old file " + file2.getPath());
                } else {
                    Monitor.get().logWarning("Failed to delete old file " + file2.getPath());
                }
            }
        }
    }

    static void closeQuietly(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException e) {
            Monitor.get().logWarning("Failed to close resource", e);
        }
    }

    static long doFileCheckSum(File file) throws Throwable {
        long jObtainCheckSum;
        Throwable th;
        CheckedInputStream checkedInputStream;
        if (!file.exists()) {
            Monitor.get().logInfo("File is not exist: " + file.getPath());
            return 0L;
        }
        if (Monitor.get().isEnableNativeCheckSum()) {
            try {
                jObtainCheckSum = BoostNative.obtainCheckSum(file.getPath());
            } catch (Throwable th2) {
                Monitor.get().logWarning("Failed to native obtainCheckSum in " + file.getPath(), th2);
                jObtainCheckSum = 0;
            }
        } else {
            jObtainCheckSum = 0;
        }
        if (jObtainCheckSum == 0) {
            Monitor.get().logWarning("Fall back to java impl");
            byte[] bArr = new byte[Constants.BUFFER_SIZE];
            try {
                checkedInputStream = new CheckedInputStream(new FileInputStream(file), new Adler32());
                do {
                    try {
                    } catch (Throwable th3) {
                        th = th3;
                        closeQuietly(checkedInputStream);
                        throw th;
                    }
                } while (checkedInputStream.read(bArr) >= 0);
                jObtainCheckSum = checkedInputStream.getChecksum().getValue();
                closeQuietly(checkedInputStream);
            } catch (Throwable th4) {
                th = th4;
                checkedInputStream = null;
            }
        }
        return jObtainCheckSum;
    }

    static long doZipCheckSum(File file) throws Throwable {
        Throwable th;
        RandomAccessFile randomAccessFile;
        try {
            randomAccessFile = new RandomAccessFile(file, "r");
            try {
                long length = randomAccessFile.length() - 22;
                if (length < 0) {
                    throw new ZipException("File too short to be a zip file: " + randomAccessFile.length());
                }
                long j = length - 65536;
                if (j < 0) {
                    j = 0;
                }
                int iReverseBytes = Integer.reverseBytes(Constants.ENDSIG);
                do {
                    randomAccessFile.seek(length);
                    if (randomAccessFile.readInt() == iReverseBytes) {
                        randomAccessFile.skipBytes(2);
                        randomAccessFile.skipBytes(2);
                        randomAccessFile.skipBytes(2);
                        randomAccessFile.skipBytes(2);
                        long jReverseBytes = ((long) Integer.reverseBytes(randomAccessFile.readInt())) & 4294967295L;
                        long jReverseBytes2 = 4294967295L & ((long) Integer.reverseBytes(randomAccessFile.readInt()));
                        CRC32 crc32 = new CRC32();
                        randomAccessFile.seek(jReverseBytes2);
                        int iMin = (int) Math.min(8192L, jReverseBytes);
                        byte[] bArr = new byte[Constants.BUFFER_SIZE];
                        int i = randomAccessFile.read(bArr, 0, iMin);
                        while (i != -1) {
                            crc32.update(bArr, 0, i);
                            jReverseBytes -= (long) i;
                            if (jReverseBytes == 0) {
                                break;
                            }
                            i = randomAccessFile.read(bArr, 0, (int) Math.min(8192L, jReverseBytes));
                        }
                        long value = crc32.getValue();
                        closeQuietly(randomAccessFile);
                        return value;
                    }
                    length--;
                } while (length >= j);
                throw new ZipException("End Of Central Directory signature not found");
            } catch (Throwable th2) {
                th = th2;
                closeQuietly(randomAccessFile);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            randomAccessFile = null;
        }
    }

    static File ensureDirCreated(File file, String str) throws IOException {
        File file2 = new File(file, str);
        mkdirChecked(file2);
        return file2;
    }

    static void expandFieldArray(Object obj, String str, Object[] objArr) throws IllegalAccessException, NoSuchFieldException {
        Field fieldFindField = findField(obj.getClass(), str);
        Object[] objArr2 = (Object[]) fieldFindField.get(obj);
        Object[] objArr3 = (Object[]) Array.newInstance(objArr2.getClass().getComponentType(), objArr2.length + objArr.length);
        System.arraycopy(objArr2, 0, objArr3, 0, objArr2.length);
        System.arraycopy(objArr, 0, objArr3, objArr2.length, objArr.length);
        fieldFindField.set(obj, objArr3);
    }

    static Constructor findConstructor(Class<?> cls, Class<?>... clsArr) throws NoSuchMethodException {
        Constructor<?> declaredConstructor = cls.getDeclaredConstructor(clsArr);
        if (!declaredConstructor.isAccessible()) {
            declaredConstructor.setAccessible(true);
        }
        return declaredConstructor;
    }

    static Field findField(Class<?> cls, String str) throws NoSuchFieldException {
        Field declaredField = cls.getDeclaredField(str);
        if (!declaredField.isAccessible()) {
            declaredField.setAccessible(true);
        }
        return declaredField;
    }

    static Field findFieldRecursively(Class<?> cls, String str) throws NoSuchFieldException {
        for (Class<?> superclass = cls; superclass != null; superclass = superclass.getSuperclass()) {
            try {
                return findField(superclass, str);
            } catch (NoSuchFieldException unused) {
            }
        }
        throw new NoSuchFieldException("Field " + str + " not found in " + cls);
    }

    static Method findMethod(Class<?> cls, String str, Class<?>... clsArr) throws NoSuchMethodException {
        Method declaredMethod = cls.getDeclaredMethod(str, clsArr);
        if (!declaredMethod.isAccessible()) {
            declaredMethod.setAccessible(true);
        }
        return declaredMethod;
    }

    static Method findMethodRecursively(Class<?> cls, String str, Class<?>... clsArr) throws NoSuchMethodException {
        for (Class<?> superclass = cls; superclass != null; superclass = superclass.getSuperclass()) {
            try {
                return findMethod(superclass, str, clsArr);
            } catch (NoSuchMethodException unused) {
            }
        }
        throw new NoSuchMethodException("Method " + str + " with parameters " + Arrays.asList(clsArr) + " not found in " + cls);
    }

    static String getCurProcessName(Context context) {
        try {
            int iMyPid = Process.myPid();
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses()) {
                if (runningAppProcessInfo.pid == iMyPid) {
                    return runningAppProcessInfo.processName;
                }
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    static boolean isBetterUseApkBuf() {
        Runtime runtime = Runtime.getRuntime();
        long freeSpace = Environment.getDataDirectory().getFreeSpace();
        long jMaxMemory = runtime.maxMemory() - runtime.totalMemory();
        Monitor.get().logInfo("Memory remains " + jMaxMemory + ", free space " + freeSpace);
        return jMaxMemory > Constants.MEM_THRESHOLD || freeSpace < Constants.SPACE_MIN_THRESHOLD;
    }

    static boolean isOptimizeProcess(String str) {
        return str != null && str.endsWith(":boost_multidex");
    }

    static void mkdirChecked(File file) throws IOException {
        if (!file.exists()) {
            file.mkdirs();
        }
        if (file.isDirectory()) {
            return;
        }
        File parentFile = file.getParentFile();
        if (parentFile == null) {
            Monitor.get().logError("Failed to create dir " + file.getPath() + ". Parent file is null.");
        } else {
            Monitor.get().logError("Failed to create dir " + file.getPath() + ". parent file is a dir " + parentFile.isDirectory() + ", a file " + parentFile.isFile() + ", exists " + parentFile.exists() + ", readable " + parentFile.canRead() + ", writable " + parentFile.canWrite());
        }
        throw new IOException("Failed to create directory " + file.getPath());
    }

    static byte[] obtainBytesFromInputStream(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] bArr = new byte[Constants.BUFFER_SIZE];
            while (true) {
                int i = inputStream.read(bArr);
                if (i == -1) {
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
        } finally {
            closeQuietly(byteArrayOutputStream);
        }
    }

    static byte[] obtainBytesInFile(File file) throws Throwable {
        Throwable th;
        IOException e;
        RandomAccessFile randomAccessFile;
        RandomAccessFile randomAccessFile2 = null;
        try {
            try {
                randomAccessFile = new RandomAccessFile(file.getPath(), "r");
                try {
                    byte[] bArr = new byte[(int) randomAccessFile.length()];
                    randomAccessFile.readFully(bArr);
                    closeQuietly(randomAccessFile);
                    return bArr;
                } catch (IOException e2) {
                    e = e2;
                    Monitor.get().logWarning("Fail to get bytes of file", e);
                    closeQuietly(randomAccessFile);
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                randomAccessFile2 = randomAccessFile;
                closeQuietly(randomAccessFile2);
                throw th;
            }
        } catch (IOException e3) {
            e = e3;
            randomAccessFile = null;
        } catch (Throwable th3) {
            th = th3;
            closeQuietly(randomAccessFile2);
            throw th;
        }
    }

    static byte[] obtainEntryBytesInZip(ZipFile zipFile, ZipEntry zipEntry) throws Throwable {
        Throwable th;
        InputStream inputStream;
        InputStream inputStream2 = null;
        IOException e = null;
        for (int i = 3; i > 0; i--) {
            try {
                InputStream inputStream3 = zipFile.getInputStream(zipEntry);
                try {
                    byte[] bArrObtainBytesFromInputStream = obtainBytesFromInputStream(inputStream3);
                    closeQuietly(inputStream3);
                    return bArrObtainBytesFromInputStream;
                } catch (IOException e2) {
                    inputStream = inputStream3;
                    e = e2;
                    closeQuietly(inputStream);
                } catch (Throwable th2) {
                    th = th2;
                    inputStream2 = inputStream3;
                    closeQuietly(inputStream2);
                    throw th;
                }
            } catch (IOException e3) {
                e = e3;
                inputStream = null;
            } catch (Throwable th3) {
                th = th3;
            }
        }
        throw e;
    }

    static File obtainEntryFileFromInputStream(InputStream inputStream, File file) throws IOException {
        File fileCreateTempFile = File.createTempFile("tmp-", file.getName(), file.getParentFile());
        Monitor.get().logInfo("Extracting " + fileCreateTempFile.getPath());
        FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
        try {
            byte[] bArr = new byte[Constants.BUFFER_SIZE];
            while (true) {
                int i = inputStream.read(bArr);
                if (i == -1) {
                    break;
                }
                fileOutputStream.write(bArr, 0, i);
            }
            if (!fileCreateTempFile.setReadOnly()) {
                throw new IOException("Failed to mark readonly \"" + fileCreateTempFile.getAbsolutePath() + "\" (tmp of \"" + file.getAbsolutePath() + "\")");
            }
            Monitor.get().logInfo("Renaming to " + file.getPath());
            if (fileCreateTempFile.renameTo(file)) {
                closeQuietly(fileOutputStream);
                fileCreateTempFile.delete();
                return file;
            }
            throw new IOException("Failed to rename \"" + fileCreateTempFile.getAbsolutePath() + "\" to \"" + file.getAbsolutePath() + "\"");
        } catch (Throwable th) {
            closeQuietly(fileOutputStream);
            fileCreateTempFile.delete();
            throw th;
        }
    }

    static File obtainEntryFileInZip(ZipFile zipFile, ZipEntry zipEntry, File file) throws IOException {
        IOException iOException = null;
        int i = 3;
        while (i > 0) {
            InputStream inputStream = zipFile.getInputStream(zipEntry);
            try {
                File fileObtainEntryFileFromInputStream = obtainEntryFileFromInputStream(inputStream, file);
                closeQuietly(inputStream);
                return fileObtainEntryFileFromInputStream;
            } catch (IOException e) {
                closeQuietly(inputStream);
                i--;
                iOException = e;
            } catch (Throwable th) {
                closeQuietly(inputStream);
                throw th;
            }
        }
        throw iOException;
    }

    static void obtainZipForEntryFileInZip(ZipFile zipFile, ZipEntry zipEntry, File file) throws IOException {
        IOException iOException = null;
        int i = 3;
        while (i > 0) {
            InputStream inputStream = zipFile.getInputStream(zipEntry);
            File fileCreateTempFile = File.createTempFile("tmp-", Constants.ZIP_SUFFIX, file.getParentFile());
            try {
                ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(fileCreateTempFile)));
                try {
                    ZipEntry zipEntry2 = new ZipEntry("classes.dex");
                    zipEntry2.setTime(zipEntry.getTime());
                    zipOutputStream.putNextEntry(zipEntry2);
                    byte[] bArr = new byte[Constants.BUFFER_SIZE];
                    while (true) {
                        int i2 = inputStream.read(bArr);
                        if (i2 == -1) {
                            break;
                        } else {
                            zipOutputStream.write(bArr, 0, i2);
                        }
                    }
                    zipOutputStream.closeEntry();
                    zipOutputStream.close();
                    if (!fileCreateTempFile.setReadOnly()) {
                        throw new IOException("Failed to mark readonly \"" + fileCreateTempFile.getAbsolutePath() + "\" (tmp of \"" + file.getAbsolutePath() + "\")");
                    }
                    Monitor.get().logInfo("Renaming to " + file.getPath());
                    if (fileCreateTempFile.renameTo(file)) {
                        closeQuietly(inputStream);
                        fileCreateTempFile.delete();
                        return;
                    }
                    throw new IOException("Failed to rename \"" + fileCreateTempFile.getAbsolutePath() + "\" to \"" + file.getAbsolutePath() + "\"");
                } catch (Throwable th) {
                    zipOutputStream.close();
                    throw th;
                }
            } catch (IOException e) {
                closeQuietly(inputStream);
                fileCreateTempFile.delete();
                i--;
                iOException = e;
            } catch (Throwable th2) {
                closeQuietly(inputStream);
                fileCreateTempFile.delete();
                throw th2;
            }
        }
        if (iOException != null) {
            throw iOException;
        }
    }

    static boolean storeBytesToFile(byte[] bArr, File file) throws Throwable {
        IOException e;
        Throwable th;
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                try {
                    fileOutputStream2.write(bArr);
                    closeQuietly(fileOutputStream2);
                    return true;
                } catch (IOException e2) {
                    e = e2;
                    fileOutputStream = fileOutputStream2;
                    Monitor.get().logError("fail to store bytes to file", e);
                    closeQuietly(fileOutputStream);
                    return false;
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = fileOutputStream2;
                    closeQuietly(fileOutputStream);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException e3) {
            e = e3;
        }
    }
}
