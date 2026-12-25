package org.xutils.cache;

import android.text.TextUtils;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import org.xutils.DbManager;
import org.xutils.common.task.PriorityExecutor;
import org.xutils.common.util.FileUtil;
import org.xutils.common.util.IOUtil;
import org.xutils.common.util.LogUtil;
import org.xutils.common.util.MD5;
import org.xutils.common.util.ProcessLock;
import org.xutils.config.DbConfigs;
import org.xutils.db.sqlite.WhereBuilder;
import org.xutils.ex.FileLockedException;
import org.xutils.x;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class LruDiskCache {
    private static final String CACHE_DIR_NAME = "xUtils_cache";
    private static final HashMap<String, LruDiskCache> DISK_CACHE_MAP = new HashMap<>(5);
    private static final int LIMIT_COUNT = 5000;
    private static final long LIMIT_SIZE = 104857600;
    private static final int LOCK_WAIT = 3000;
    private static final String TEMP_FILE_SUFFIX = ".tmp";
    private static final long TRIM_TIME_SPAN = 1000;
    private boolean available;
    private DbManager cacheDb;
    private File cacheDir;
    private long diskCacheSize = LIMIT_SIZE;
    private final Executor trimExecutor = new PriorityExecutor(1, true);
    private long lastTrimTime = 0L;

    class a implements Runnable {
        final /* synthetic */ DiskCacheEntity a;

        a(DiskCacheEntity diskCacheEntity) {
            this.a = diskCacheEntity;
        }

        @Override // java.lang.Runnable
        public void run() {
            DiskCacheEntity diskCacheEntity = this.a;
            diskCacheEntity.setHits(diskCacheEntity.getHits() + 1);
            this.a.setLastAccess(System.currentTimeMillis());
            try {
                LruDiskCache.this.cacheDb.update(this.a, new String[]{"hits", "lastAccess"});
            } catch (Throwable th) {
                LogUtil.e(th.getMessage(), th);
            }
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            List<DiskCacheEntity> listFindAll;
            if (LruDiskCache.this.available) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - LruDiskCache.this.lastTrimTime < LruDiskCache.TRIM_TIME_SPAN) {
                    return;
                }
                LruDiskCache.this.lastTrimTime = jCurrentTimeMillis;
                LruDiskCache.this.deleteExpiry();
                try {
                    int iCount = (int) LruDiskCache.this.cacheDb.selector(DiskCacheEntity.class).count();
                    if (iCount > 5010 && (listFindAll = LruDiskCache.this.cacheDb.selector(DiskCacheEntity.class).orderBy("lastAccess").orderBy("hits").limit(iCount - 5000).offset(0).findAll()) != null && listFindAll.size() > 0) {
                        for (DiskCacheEntity diskCacheEntity : listFindAll) {
                            try {
                                LruDiskCache.this.cacheDb.delete(diskCacheEntity);
                                String path = diskCacheEntity.getPath();
                                if (!TextUtils.isEmpty(path)) {
                                    LruDiskCache.this.deleteFileWithLock(path);
                                    LruDiskCache.this.deleteFileWithLock(path + LruDiskCache.TEMP_FILE_SUFFIX);
                                }
                            } catch (Throwable th) {
                                LogUtil.e(th.getMessage(), th);
                            }
                        }
                    }
                } catch (Throwable th2) {
                    LogUtil.e(th2.getMessage(), th2);
                }
                while (FileUtil.getFileOrDirSize(LruDiskCache.this.cacheDir) > LruDiskCache.this.diskCacheSize) {
                    try {
                        List<DiskCacheEntity> listFindAll2 = LruDiskCache.this.cacheDb.selector(DiskCacheEntity.class).orderBy("lastAccess").orderBy("hits").limit(10).offset(0).findAll();
                        if (listFindAll2 != null && listFindAll2.size() > 0) {
                            for (DiskCacheEntity diskCacheEntity2 : listFindAll2) {
                                try {
                                    LruDiskCache.this.cacheDb.delete(diskCacheEntity2);
                                    String path2 = diskCacheEntity2.getPath();
                                    if (!TextUtils.isEmpty(path2)) {
                                        LruDiskCache.this.deleteFileWithLock(path2);
                                        LruDiskCache.this.deleteFileWithLock(path2 + LruDiskCache.TEMP_FILE_SUFFIX);
                                    }
                                } catch (Throwable th3) {
                                    LogUtil.e(th3.getMessage(), th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        LogUtil.e(th4.getMessage(), th4);
                        return;
                    }
                }
            }
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (LruDiskCache.this.available) {
                try {
                    File[] fileArrListFiles = LruDiskCache.this.cacheDir.listFiles();
                    if (fileArrListFiles != null) {
                        for (File file : fileArrListFiles) {
                            try {
                                if (LruDiskCache.this.cacheDb.selector(DiskCacheEntity.class).where("path", "=", file.getAbsolutePath()).count() < 1) {
                                    IOUtil.deleteFileOrDir(file);
                                }
                            } catch (Throwable th) {
                                LogUtil.e(th.getMessage(), th);
                            }
                        }
                    }
                } catch (Throwable th2) {
                    LogUtil.e(th2.getMessage(), th2);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean deleteFileWithLock(String str) throws Throwable {
        Throwable th;
        ProcessLock processLockTryLock;
        try {
            processLockTryLock = ProcessLock.tryLock(str, true);
            if (processLockTryLock != null) {
                try {
                    if (processLockTryLock.isValid()) {
                        boolean zDeleteFileOrDir = IOUtil.deleteFileOrDir(new File(str));
                        IOUtil.closeQuietly(processLockTryLock);
                        return zDeleteFileOrDir;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    IOUtil.closeQuietly(processLockTryLock);
                    throw th;
                }
            }
            IOUtil.closeQuietly(processLockTryLock);
            return false;
        } catch (Throwable th3) {
            th = th3;
            processLockTryLock = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void deleteExpiry() {
        if (this.available) {
            try {
                WhereBuilder whereBuilderB = WhereBuilder.b("expires", "<", Long.valueOf(System.currentTimeMillis()));
                List listFindAll = this.cacheDb.selector(DiskCacheEntity.class).where(whereBuilderB).findAll();
                this.cacheDb.delete(DiskCacheEntity.class, whereBuilderB);
                if (listFindAll == null || listFindAll.size() <= 0) {
                    return;
                }
                Iterator it = listFindAll.iterator();
                while (it.hasNext()) {
                    String path = ((DiskCacheEntity) it.next()).getPath();
                    if (!TextUtils.isEmpty(path)) {
                        deleteFileWithLock(path);
                    }
                }
            } catch (Throwable th) {
                LogUtil.e(th.getMessage(), th);
            }
        }
    }

    private void deleteNoIndexFiles() {
        this.trimExecutor.execute(new c());
    }

    public static synchronized LruDiskCache getDiskCache(String str) {
        LruDiskCache lruDiskCache;
        if (TextUtils.isEmpty(str)) {
            str = CACHE_DIR_NAME;
        }
        HashMap<String, LruDiskCache> map = DISK_CACHE_MAP;
        lruDiskCache = map.get(str);
        if (lruDiskCache == null) {
            lruDiskCache = new LruDiskCache(str);
            map.put(str, lruDiskCache);
        }
        return lruDiskCache;
    }

    private void trimSize() {
        this.trimExecutor.execute(new b());
    }

    public void clearCacheFiles() {
        IOUtil.deleteFileOrDir(this.cacheDir);
    }

    DiskCacheFile commitDiskCacheFile(DiskCacheFile diskCacheFile) throws Throwable {
        Throwable th;
        ProcessLock processLockTryLock;
        DiskCacheFile diskCacheFile2;
        InterruptedException e;
        if (!this.available || diskCacheFile == null) {
            return diskCacheFile;
        }
        DiskCacheEntity cacheEntity = diskCacheFile.getCacheEntity();
        if (!diskCacheFile.getName().endsWith(TEMP_FILE_SUFFIX)) {
            return diskCacheFile;
        }
        DiskCacheFile diskCacheFile3 = null;
        try {
            String path = cacheEntity.getPath();
            processLockTryLock = ProcessLock.tryLock(path, true, 3000L);
            try {
                if (processLockTryLock == null || !processLockTryLock.isValid()) {
                    throw new FileLockedException(path);
                }
                diskCacheFile2 = new DiskCacheFile(path, cacheEntity, processLockTryLock);
                try {
                    try {
                        try {
                            if (!diskCacheFile.renameTo(diskCacheFile2)) {
                                throw new IOException("rename:" + diskCacheFile.getAbsolutePath());
                            }
                            try {
                                this.cacheDb.replace(cacheEntity);
                            } catch (Throwable th2) {
                                LogUtil.e(th2.getMessage(), th2);
                            }
                            trimSize();
                            IOUtil.closeQuietly(diskCacheFile);
                            IOUtil.deleteFileOrDir(diskCacheFile);
                            return diskCacheFile2;
                        } catch (Throwable th3) {
                            th = th3;
                            diskCacheFile3 = diskCacheFile2;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                } catch (InterruptedException e2) {
                    e = e2;
                    diskCacheFile3 = diskCacheFile2;
                    try {
                        LogUtil.e(e.getMessage(), e);
                        IOUtil.closeQuietly(diskCacheFile);
                        IOUtil.deleteFileOrDir(diskCacheFile);
                        return diskCacheFile;
                    } catch (Throwable th5) {
                        th = th5;
                        diskCacheFile2 = diskCacheFile3;
                        diskCacheFile3 = diskCacheFile;
                    }
                }
                if (diskCacheFile3 == null) {
                    IOUtil.closeQuietly(diskCacheFile2);
                    IOUtil.closeQuietly(processLockTryLock);
                    IOUtil.deleteFileOrDir(diskCacheFile2);
                } else {
                    IOUtil.closeQuietly(diskCacheFile);
                    IOUtil.deleteFileOrDir(diskCacheFile);
                }
                throw th;
            } catch (InterruptedException e3) {
                e = e3;
            } catch (Throwable th6) {
                th = th6;
                diskCacheFile2 = null;
            }
        } catch (InterruptedException e4) {
            e = e4;
            processLockTryLock = null;
        } catch (Throwable th7) {
            th = th7;
            processLockTryLock = null;
            diskCacheFile2 = null;
        }
    }

    public DiskCacheFile createDiskCacheFile(DiskCacheEntity diskCacheEntity) throws FileLockedException {
        if (!this.available || diskCacheEntity == null) {
            return null;
        }
        diskCacheEntity.setPath(new File(this.cacheDir, MD5.md5(diskCacheEntity.getKey())).getAbsolutePath());
        String str = diskCacheEntity.getPath() + TEMP_FILE_SUFFIX;
        ProcessLock processLockTryLock = ProcessLock.tryLock(str, true);
        if (processLockTryLock == null || !processLockTryLock.isValid()) {
            throw new FileLockedException(diskCacheEntity.getPath());
        }
        DiskCacheFile diskCacheFile = new DiskCacheFile(str, diskCacheEntity, processLockTryLock);
        if (!diskCacheFile.getParentFile().exists()) {
            diskCacheFile.mkdirs();
        }
        return diskCacheFile;
    }

    public DiskCacheEntity get(String str) {
        DiskCacheEntity diskCacheEntity;
        if (!this.available || TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            diskCacheEntity = (DiskCacheEntity) this.cacheDb.selector(DiskCacheEntity.class).where("key", "=", str).findFirst();
        } catch (Throwable th) {
            LogUtil.e(th.getMessage(), th);
            diskCacheEntity = null;
        }
        if (diskCacheEntity != null) {
            if (diskCacheEntity.getExpires() < System.currentTimeMillis()) {
                return null;
            }
            this.trimExecutor.execute(new a(diskCacheEntity));
        }
        return diskCacheEntity;
    }

    public DiskCacheFile getDiskCacheFile(String str) {
        DiskCacheEntity diskCacheEntity;
        ProcessLock processLockTryLock;
        if (!this.available || TextUtils.isEmpty(str) || (diskCacheEntity = get(str)) == null || !new File(diskCacheEntity.getPath()).exists() || (processLockTryLock = ProcessLock.tryLock(diskCacheEntity.getPath(), false, 3000L)) == null || !processLockTryLock.isValid()) {
            return null;
        }
        DiskCacheFile diskCacheFile = new DiskCacheFile(diskCacheEntity.getPath(), diskCacheEntity, processLockTryLock);
        if (diskCacheFile.exists()) {
            return diskCacheFile;
        }
        try {
            this.cacheDb.delete(diskCacheEntity);
            return null;
        } catch (Throwable th) {
            LogUtil.e(th.getMessage(), th);
            return null;
        }
    }

    public void put(DiskCacheEntity diskCacheEntity) {
        if (!this.available || diskCacheEntity == null || TextUtils.isEmpty(diskCacheEntity.getTextContent()) || diskCacheEntity.getExpires() < System.currentTimeMillis()) {
            return;
        }
        try {
            this.cacheDb.replace(diskCacheEntity);
        } catch (Throwable th) {
            LogUtil.e(th.getMessage(), th);
        }
        trimSize();
    }

    public LruDiskCache setMaxSize(long j) {
        if (j > 0) {
            long diskAvailableSize = FileUtil.getDiskAvailableSize();
            if (diskAvailableSize > j) {
                this.diskCacheSize = j;
            } else {
                this.diskCacheSize = diskAvailableSize;
            }
        }
        return this;
    }

    private LruDiskCache(String str) {
        this.available = false;
        try {
            File cacheDir = FileUtil.getCacheDir(str);
            this.cacheDir = cacheDir;
            if (cacheDir != null && (cacheDir.exists() || this.cacheDir.mkdirs())) {
                this.available = true;
            }
            this.cacheDb = x.getDb(DbConfigs.HTTP.getConfig());
        } catch (Throwable th) {
            this.available = false;
            LogUtil.e(th.getMessage(), th);
        }
        deleteNoIndexFiles();
    }
}
