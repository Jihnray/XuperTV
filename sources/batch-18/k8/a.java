package k8;

import android.util.Log;
import com.module.bean.Album;
import com.module.bean.Link;
import i2.b;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Iterator;
import java.util.List;
import org.xutils.BuildConfig;
import org.xutils.DbManager;
import org.xutils.db.sqlite.WhereBuilder;
import org.xutils.ex.DbException;
import org.xutils.x;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class a {
    int b = 200;
    private DbManager a = x.getDb(new DbManager.DaoConfig().setDbName("user_vod.db").setDbVersion(3).setDbUpgradeListener(new C0002a()));

    /* JADX INFO: renamed from: k8.a$a, reason: collision with other inner class name */
    class C0002a implements DbManager.DbUpgradeListener {
        C0002a() {
        }

        public void onUpgrade(DbManager dbManager, int i, int i2) {
            if (BuildConfig.DEBUG) {
                b.a("VodDao", "dbUpgrade,old:" + i + ";" + i2);
            }
            if (i < 2) {
                try {
                    dbManager.addColumn(Album.class, "contentType");
                } catch (DbException e) {
                    e.printStackTrace();
                }
            }
            if (i < 3) {
                try {
                    dbManager.addColumn(Album.class, "subLanguageSwitch");
                    dbManager.addColumn(Album.class, "subLanguage");
                    dbManager.addColumn(Album.class, "subIndex");
                    dbManager.addColumn(Album.class, "subSize");
                    dbManager.addColumn(Album.class, "subStyle");
                    dbManager.addColumn(Album.class, "realAudio");
                } catch (DbException e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    public void a(Album album) {
        try {
            this.a.saveOrUpdate(album);
            long jCount = this.a.selector(Album.class).count();
            if (jCount > this.b) {
                Iterator it = this.a.selector(Album.class).orderBy("createTime", true).limit((int) (jCount - ((long) this.b))).findAll().iterator();
                while (it.hasNext()) {
                    this.a.delete((Album) it.next());
                }
            }
        } catch (DbException e) {
            e.printStackTrace();
        }
    }

    public void b(Link link) {
        try {
            this.a.saveOrUpdate(link);
            long jCount = this.a.selector(Link.class).count();
            if (jCount > this.b) {
                Iterator it = this.a.selector(Link.class).orderBy("createTime", true).limit((int) (jCount - ((long) this.b))).findAll().iterator();
                while (it.hasNext()) {
                    this.a.delete((Link) it.next());
                }
            }
        } catch (DbException e) {
            e.printStackTrace();
        }
    }

    public void c(String str, String str2) {
        try {
            if (!new File(str).exists()) {
                return;
            }
            FileInputStream fileInputStream = new FileInputStream(str);
            FileOutputStream fileOutputStream = new FileOutputStream(str2);
            byte[] bArr = new byte[1444];
            int i = 0;
            while (true) {
                int i2 = fileInputStream.read(bArr);
                if (i2 == -1) {
                    fileInputStream.close();
                    return;
                }
                i += i2;
                fileOutputStream.write(bArr, 0, i2);
                if (BuildConfig.DEBUG) {
                    Log.d("VodDao", str + i);
                }
                Log.d("VodDao", "copy file successful");
            }
        } catch (Exception e) {
            if (BuildConfig.DEBUG) {
                Log.d("VodDao", "copy file error");
            }
            e.printStackTrace();
        }
    }

    public void d(String str) {
        try {
            File file = new File(str);
            if (file.delete()) {
                if (BuildConfig.DEBUG) {
                    Log.d("VodDao", file.getName() + " 文件已被删除！");
                }
            } else if (BuildConfig.DEBUG) {
                Log.d("VodDao", "文件删除失败！");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void e() {
        try {
            try {
                this.a.delete(Album.class);
            } catch (DbException e) {
                e.printStackTrace();
            }
        } finally {
            g();
        }
    }

    public void f(int i) {
        try {
            this.a.delete(Album.class, WhereBuilder.b("typeId", "=", Integer.valueOf(i)));
            if (i == 2) {
                g();
            }
        } catch (DbException e) {
            e.printStackTrace();
        }
    }

    public void g() {
        try {
            this.a.delete(Link.class);
        } catch (DbException e) {
            e.printStackTrace();
        }
    }

    public void h(int i, String str) {
        try {
            this.a.delete(Album.class, WhereBuilder.b("typeId", "=", Integer.valueOf(i)).and("contentId", "=", str));
            if (i == 2) {
                j(str);
            }
        } catch (DbException e) {
            e.printStackTrace();
        }
    }

    public void i(int i, List<String> list) {
        try {
            WhereBuilder whereBuilderB = WhereBuilder.b("typeId", "=", Integer.valueOf(i));
            WhereBuilder whereBuilderB2 = WhereBuilder.b();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                whereBuilderB2.or("contentId", "=", it.next());
            }
            whereBuilderB.and(whereBuilderB2);
            this.a.delete(Album.class, whereBuilderB);
            if (i == 2) {
                k(list);
            }
        } catch (DbException e) {
            e.printStackTrace();
        }
    }

    public void j(String str) {
        try {
            this.a.delete(Link.class, WhereBuilder.b("albumId", "=", str));
        } catch (DbException e) {
            e.printStackTrace();
        }
    }

    public List<Album> l(int i) {
        try {
            return this.a.selector(Album.class).where("typeId", "in", new String[]{i + ""}).orderBy("time", true).findAll();
        } catch (DbException e) {
            e.printStackTrace();
            return null;
        }
    }

    public Album m(String str, int i) {
        try {
            return (Album) this.a.selector(Album.class).where("typeId", "in", new String[]{i + ""}).and("contentId", "in", new String[]{str}).findFirst();
        } catch (DbException e) {
            e.printStackTrace();
            return null;
        }
    }

    public Link n(String str) {
        try {
            return (Link) this.a.selector(Link.class).where("contentId", "in", new String[]{str}).findFirst();
        } catch (DbException e) {
            e.printStackTrace();
            return null;
        }
    }

    public void k(List<String> list) {
        try {
            WhereBuilder whereBuilderB = WhereBuilder.b();
            WhereBuilder whereBuilderB2 = WhereBuilder.b();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                whereBuilderB2.or("albumId", "=", it.next());
            }
            whereBuilderB.and(whereBuilderB2);
            this.a.delete(Link.class, whereBuilderB);
        } catch (DbException e) {
            e.printStackTrace();
        }
    }
}
