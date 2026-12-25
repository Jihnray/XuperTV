package com.ixuea.android.downloader.db;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import c7.a;
import c7.b;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class DefaultDownloadDBController implements b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String[] f342d = {"_id", "supportRanges", "createAt", "uri", "path", "size", "progress", "status", "breakPointCount"};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String[] f343e = {"_id", "threadId", "downloadInfoId", "uri", "start", "end", "progress"};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f344f = String.format("REPLACE INTO %s (_id,threadId,downloadInfoId,uri,start,end,progress) VALUES(?,?,?,?,?,?,?);", "download_thread_info");
    public static final String g = String.format("REPLACE INTO %s (_id,supportRanges,createAt,uri,path,size,progress,status,breakPointCount) VALUES(?,?,?,?,?,?,?,?,?);", "download_info");
    public static final String h = String.format("UPDATE %s SET status=? WHERE status!=?;", "download_info");
    private final a a;
    private final SQLiteDatabase b;
    private final SQLiteDatabase c;

    private void h(Cursor cursor, d7.a aVar) {
        aVar.z(cursor.getString(0));
        aVar.E(cursor.getInt(1));
        aVar.u(cursor.getLong(2));
        aVar.G(cursor.getString(3));
        aVar.A(cursor.getString(4));
        aVar.C(cursor.getLong(5));
        aVar.B(cursor.getLong(6));
        aVar.D(cursor.getInt(7));
        aVar.t(cursor.getInt(8));
    }

    private void i(Cursor cursor, d7.b bVar) {
        bVar.k(cursor.getInt(0));
        bVar.n(cursor.getInt(1));
        bVar.i(cursor.getString(2));
        bVar.o(cursor.getString(3));
        bVar.m(cursor.getLong(4));
        bVar.j(cursor.getLong(5));
        bVar.l(cursor.getLong(6));
    }

    public d7.a e(String str) {
        try {
            Cursor cursorQuery = this.c.query("download_info", f342d, "_id=?", new String[]{str}, null, null, "createAt desc");
            if (!cursorQuery.moveToNext()) {
                return null;
            }
            d7.a aVar = new d7.a();
            h(cursorQuery, aVar);
            return aVar;
        } catch (Exception e8) {
            e8.printStackTrace();
            return null;
        }
    }

    public void a(d7.a aVar) {
        this.b.delete("download_info", "_id=?", new String[]{String.valueOf(aVar.h())});
        this.b.delete("download_thread_info", "downloadInfoId=?", new String[]{String.valueOf(aVar.h())});
    }

    public List<d7.a> b() {
        ArrayList arrayList = new ArrayList();
        try {
            Cursor cursorQuery = this.c.query("download_info", f342d, "status!=?", new String[]{String.valueOf(5)}, null, null, "createAt desc");
            while (cursorQuery.moveToNext()) {
                d7.a aVar = new d7.a();
                arrayList.add(aVar);
                h(cursorQuery, aVar);
                Cursor cursorQuery2 = this.c.query("download_thread_info", f343e, "downloadInfoId=?", new String[]{String.valueOf(aVar.h())}, null, null, null);
                ArrayList arrayList2 = new ArrayList();
                while (cursorQuery2.moveToNext()) {
                    d7.b bVar = new d7.b();
                    arrayList2.add(bVar);
                    i(cursorQuery2, bVar);
                }
                aVar.w(arrayList2);
            }
            return arrayList;
        } catch (Exception e8) {
            e8.printStackTrace();
            return arrayList;
        }
    }

    public void c(d7.b bVar) {
        this.b.execSQL(f344f, new Object[]{Integer.valueOf(bVar.d()), Integer.valueOf(bVar.g()), bVar.b(), bVar.h(), Long.valueOf(bVar.f()), Long.valueOf(bVar.c()), Long.valueOf(bVar.e())});
    }

    public void d() {
        this.b.execSQL(h, new Object[]{4, 5});
    }

    public void f(d7.a aVar) {
        this.b.execSQL(g, new Object[]{aVar.h(), Integer.valueOf(aVar.m()), Long.valueOf(aVar.c()), aVar.n(), aVar.i(), Long.valueOf(aVar.k()), Long.valueOf(aVar.j()), Integer.valueOf(aVar.l()), Integer.valueOf(aVar.b())});
    }

    public void g(d7.b bVar) {
        this.b.delete("download_thread_info", "_id=?", new String[]{String.valueOf(bVar.d())});
    }

    public DefaultDownloadDBController(Context context, y6.a aVar) {
        a aVar2 = new a(context, aVar);
        this.a = aVar2;
        this.b = aVar2.getWritableDatabase();
        this.c = aVar2.getReadableDatabase();
    }
}
