package q0;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b extends SQLiteOpenHelper {
    public static final a a = new a(null);
    private static final int b = 2;
    private static final String c = "addb";

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context) {
        super(context, c, (SQLiteDatabase.CursorFactory) null, b);
        k.f(context, "context");
    }

    private final void a(SQLiteDatabase sQLiteDatabase, c cVar) {
        String str = "ALTER TABLE " + q0.a.c.l() + " ADD COLUMN " + cVar.a() + ' ' + cVar.b();
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL(str);
        }
    }

    private final String b(String str, String str2, List<c> list) {
        StringBuffer stringBuffer = new StringBuffer("create table ");
        stringBuffer.append(str);
        stringBuffer.append(" (");
        stringBuffer.append(str2);
        stringBuffer.append(" integer primary key autoincrement");
        for (c cVar : list) {
            stringBuffer.append(",");
            stringBuffer.append(cVar.a());
            stringBuffer.append(" ");
            stringBuffer.append(cVar.b());
        }
        stringBuffer.append(")");
        String string = stringBuffer.toString();
        k.e(string, "stringBuilder.toString()");
        return string;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        k.f(sQLiteDatabase, "db");
        ArrayList arrayList = new ArrayList();
        q0.a.C0000a c0000a = q0.a.c;
        arrayList.add(new c(c0000a.a(), "text(40)"));
        arrayList.add(new c(c0000a.b(), "text(40)"));
        arrayList.add(new c(c0000a.f(), "integer"));
        arrayList.add(new c(c0000a.e(), "integer"));
        arrayList.add(new c(c0000a.k(), "text(60)"));
        arrayList.add(new c(c0000a.d(), "integer"));
        arrayList.add(new c(c0000a.j(), "text(40)"));
        arrayList.add(new c(c0000a.c(), "text(40)"));
        arrayList.add(new c(c0000a.i(), "Long"));
        arrayList.add(new c(c0000a.g(), "Long"));
        sQLiteDatabase.execSQL(b(c0000a.l(), c0000a.h(), arrayList));
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (i > i2) {
            return;
        }
        while (true) {
            if (i == 1) {
                a(sQLiteDatabase, new c(q0.a.c.g(), "Long"));
            }
            if (i == i2) {
                return;
            } else {
                i++;
            }
        }
    }
}
