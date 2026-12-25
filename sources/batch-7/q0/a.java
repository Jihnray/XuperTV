package q0;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.advertlib.bean.AdReportBean;
import com.advertlib.bean.AdReportBeanWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a {
    public static final C0000a c = new C0000a(null);
    private static final String d = "adtable";
    private static final String e = "id";
    private static final String f = "ad_id";
    private static final String g = "ad_name";
    private static final String h = "display_times";
    private static final String i = "click_times";
    private static final String j = "user_name";
    private static final String k = "apk_version";
    private static final String l = "media_type";
    private static final String m = "ad_type";
    private static final String n = "last_update_timestamp";
    private static final String o = "game_stay_time";
    private b a;
    private SQLiteDatabase b;

    /* JADX INFO: renamed from: q0.a$a, reason: collision with other inner class name */
    public static final class C0000a {
        private C0000a() {
        }

        public /* synthetic */ C0000a(g gVar) {
            this();
        }

        public final String a() {
            return a.f;
        }

        public final String b() {
            return a.g;
        }

        public final String c() {
            return a.m;
        }

        public final String d() {
            return a.k;
        }

        public final String e() {
            return a.i;
        }

        public final String f() {
            return a.h;
        }

        public final String g() {
            return a.o;
        }

        public final String h() {
            return a.e;
        }

        public final String i() {
            return a.n;
        }

        public final String j() {
            return a.l;
        }

        public final String k() {
            return a.j;
        }

        public final String l() {
            return a.d;
        }
    }

    public a(Context context) {
        k.f(context, "context");
        b bVar = new b(context);
        this.a = bVar;
        SQLiteDatabase writableDatabase = bVar.getWritableDatabase();
        k.e(writableDatabase, "adHelper.writableDatabase");
        this.b = writableDatabase;
    }

    private final AdReportBeanWrapper o(Cursor cursor) {
        int i2 = cursor.getInt(cursor.getColumnIndex(e));
        String string = cursor.getString(cursor.getColumnIndex(f));
        k.e(string, "cursor.getString(cursor.…ColumnIndex(FIELD_AD_ID))");
        String string2 = cursor.getString(cursor.getColumnIndex(g));
        k.e(string2, "cursor.getString(cursor.…lumnIndex(FIELD_AD_NAME))");
        int i3 = cursor.getInt(cursor.getColumnIndex(h));
        int i4 = cursor.getInt(cursor.getColumnIndex(i));
        String string3 = cursor.getString(cursor.getColumnIndex(j));
        k.e(string3, "cursor.getString(cursor.…mnIndex(FIELD_USER_NAME))");
        int i5 = cursor.getInt(cursor.getColumnIndex(k));
        String string4 = cursor.getString(cursor.getColumnIndex(l));
        k.e(string4, "cursor.getString(cursor.…nIndex(FIELD_MEDIA_TYPE))");
        String string5 = cursor.getString(cursor.getColumnIndex(m));
        k.e(string5, "cursor.getString(cursor.…lumnIndex(FIELD_AD_TYPE))");
        return new AdReportBeanWrapper(i2, new AdReportBean(string, string2, i3, i4, "unknown", "unknown", string3, i5, "unknown", string4, string5, cursor.getLong(cursor.getColumnIndex(n)), cursor.getLong(cursor.getColumnIndex(o))));
    }

    private final void p(ContentValues contentValues, AdReportBean adReportBean) {
        contentValues.put(f, adReportBean.getAd_id());
        String str = g;
        String ad_name = adReportBean.getAd_name();
        if (ad_name == null) {
            ad_name = "";
        }
        contentValues.put(str, ad_name);
        contentValues.put(h, Integer.valueOf(adReportBean.getDisplay_times()));
        contentValues.put(i, Integer.valueOf(adReportBean.getClick_times()));
        contentValues.put(j, adReportBean.getUser_name());
        contentValues.put(k, Integer.valueOf(adReportBean.getApk_version()));
        contentValues.put(l, adReportBean.getMedia_type());
        contentValues.put(m, adReportBean.getAd_type());
        contentValues.put(n, Long.valueOf(adReportBean.getLast_update_timestamp()));
        contentValues.put(o, Long.valueOf(adReportBean.getGame_stay_time()));
    }

    public final void m(List<Integer> list) {
        k.f(list, "ids");
        synchronized (this) {
            String[] strArr = {""};
            this.b.beginTransaction();
            try {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    strArr[0] = String.valueOf(((Number) it.next()).intValue());
                    this.b.delete(d, e + "=?", strArr);
                }
                this.b.setTransactionSuccessful();
                this.b.endTransaction();
                t tVar = t.a;
            } catch (Throwable th) {
                this.b.endTransaction();
                throw th;
            }
        }
    }

    public final List<AdReportBeanWrapper> n() {
        ArrayList arrayList = new ArrayList();
        try {
            synchronized (this) {
                Cursor cursorRawQuery = this.b.rawQuery("SELECT * FROM " + d, null);
                while (cursorRawQuery.moveToNext()) {
                    k.e(cursorRawQuery, "cursor");
                    arrayList.add(o(cursorRawQuery));
                }
                cursorRawQuery.close();
                t tVar = t.a;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return arrayList;
    }

    public final void q(AdReportBean adReportBean) {
        k.f(adReportBean, "item");
        ContentValues contentValues = new ContentValues();
        p(contentValues, adReportBean);
        synchronized (this) {
            this.b.insert(d, null, contentValues);
        }
    }
}
