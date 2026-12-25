package p3;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Singleton;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Singleton
public class m0 implements p3.d, q3.b, p3.c {
    private static final e3.b f = e3.b.b("proto");
    private final t0 a;
    private final r3.a b;
    private final r3.a c;
    private final e d;
    private final i3.a<String> e;

    interface b<T, U> {
        U apply(T t);
    }

    private static class c {
        final String a;
        final String b;

        private c(String str, String str2) {
            this.a = str;
            this.b = str2;
        }
    }

    interface d<T> {
        T a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ k3.f L0(final long j, SQLiteDatabase sQLiteDatabase) {
        return (k3.f) l1(sQLiteDatabase.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]), new b() { // from class: p3.d0
            @Override // p3.m0.b
            public final Object apply(Object obj) {
                return m0.K0(j, (Cursor) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List O0(SQLiteDatabase sQLiteDatabase) {
        return (List) l1(sQLiteDatabase.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]), new b() { // from class: p3.j0
            @Override // p3.m0.b
            public final Object apply(Object obj) {
                return m0.P0((Cursor) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ k3.a S0(String str, final Map map, final k3.a.a aVar, SQLiteDatabase sQLiteDatabase) {
        return (k3.a) l1(sQLiteDatabase.rawQuery(str, new String[0]), new b() { // from class: p3.z
            @Override // p3.m0.b
            public final Object apply(Object obj) {
                return this.a.R0(map, aVar, (Cursor) obj);
            }
        });
    }

    @Override // p3.d
    public k v(final g3.o oVar, final g3.i iVar) {
        l3.a.c("SQLiteEventStore", "Storing event with priority=%s, name=%s for destination %s", new Object[]{oVar.d(), iVar.j(), oVar.b()});
        long jLongValue = ((Long) B0(new b() { // from class: p3.a0
            @Override // p3.m0.b
            public final Object apply(Object obj) {
                return this.a.V0(iVar, oVar, (SQLiteDatabase) obj);
            }
        })).longValue();
        if (jLongValue < 1) {
            return null;
        }
        return k.a(jLongValue, oVar, iVar);
    }

    private Long A0(SQLiteDatabase sQLiteDatabase, g3.o oVar) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(oVar.b(), String.valueOf(s3.a.a(oVar.d()))));
        if (oVar.c() != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(oVar.c(), 0));
        } else {
            sb.append(" and extras is null");
        }
        return (Long) l1(sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null), new b() { // from class: p3.b0
            @Override // p3.m0.b
            public final Object apply(Object obj) {
                return m0.M0((Cursor) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object H0(Throwable th) {
        throw new q3.a("Timed out while trying to acquire the lock.", th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ SQLiteDatabase I0(Throwable th) {
        throw new q3.a("Timed out while trying to open db.", th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List P0(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            arrayList.add(g3.o.a().b(cursor.getString(1)).d(s3.a.b(cursor.getInt(2))).c(f1(cursor.getString(3))).a());
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ byte[] W0(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        int length = 0;
        while (cursor.moveToNext()) {
            byte[] blob = cursor.getBlob(0);
            arrayList.add(blob);
            length += blob.length;
        }
        byte[] bArr = new byte[length];
        int length2 = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            byte[] bArr2 = (byte[]) arrayList.get(i);
            System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
            length2 += bArr2.length;
        }
        return bArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object b1(long j, g3.o oVar, SQLiteDatabase sQLiteDatabase) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(j));
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{oVar.b(), String.valueOf(s3.a.a(oVar.d()))}) < 1) {
            contentValues.put("backend_name", oVar.b());
            contentValues.put("priority", Integer.valueOf(s3.a.a(oVar.d())));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object c1(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.compileStatement("DELETE FROM log_event_dropped").execute();
        sQLiteDatabase.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + this.b.a()).execute();
        return null;
    }

    private List<k> d1(SQLiteDatabase sQLiteDatabase, final g3.o oVar) {
        final ArrayList arrayList = new ArrayList();
        Long lA0 = A0(sQLiteDatabase, oVar);
        if (lA0 == null) {
            return arrayList;
        }
        l1(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline"}, "context_id = ?", new String[]{lA0.toString()}, null, null, null, String.valueOf(this.d.d())), new b() { // from class: p3.t
            @Override // p3.m0.b
            public final Object apply(Object obj) {
                return this.a.T0(arrayList, oVar, (Cursor) obj);
            }
        });
        return arrayList;
    }

    private Map<Long, Set<c>> e1(SQLiteDatabase sQLiteDatabase, List<k> list) {
        final HashMap map = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i = 0; i < list.size(); i++) {
            sb.append(list.get(i).c());
            if (i < list.size() - 1) {
                sb.append(',');
            }
        }
        sb.append(')');
        l1(sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null), new b() { // from class: p3.r
            @Override // p3.m0.b
            public final Object apply(Object obj) {
                return m0.U0(map, (Cursor) obj);
            }
        });
        return map;
    }

    private static byte[] f1(String str) {
        if (str == null) {
            return null;
        }
        return Base64.decode(str, 0);
    }

    private <T> T i1(d<T> dVar, b<Throwable, T> bVar) {
        long jA = this.c.a();
        while (true) {
            try {
                return dVar.a();
            } catch (SQLiteDatabaseLockedException e) {
                if (this.c.a() >= ((long) this.d.b()) + jA) {
                    return bVar.apply(e);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    private static e3.b j1(String str) {
        return str == null ? f : e3.b.b(str);
    }

    private static String k1(Iterable<k> iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator<k> it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(it.next().c());
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    private k3.c.b r0(int i) {
        k3.c.b bVar = k3.c.b.b;
        if (i == bVar.a()) {
            return bVar;
        }
        k3.c.b bVar2 = k3.c.b.c;
        if (i == bVar2.a()) {
            return bVar2;
        }
        k3.c.b bVar3 = k3.c.b.d;
        if (i == bVar3.a()) {
            return bVar3;
        }
        k3.c.b bVar4 = k3.c.b.e;
        if (i == bVar4.a()) {
            return bVar4;
        }
        k3.c.b bVar5 = k3.c.b.f;
        if (i == bVar5.a()) {
            return bVar5;
        }
        k3.c.b bVar6 = k3.c.b.g;
        if (i == bVar6.a()) {
            return bVar6;
        }
        k3.c.b bVar7 = k3.c.b.h;
        if (i == bVar7.a()) {
            return bVar7;
        }
        l3.a.b("SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i));
        return bVar;
    }

    private void s0(final SQLiteDatabase sQLiteDatabase) {
        i1(new d() { // from class: p3.g0
            @Override // p3.m0.d
            public final Object a() {
                return m0.G0(sQLiteDatabase);
            }
        }, new b() { // from class: p3.h0
            @Override // p3.m0.b
            public final Object apply(Object obj) {
                return m0.H0((Throwable) obj);
            }
        });
    }

    private k3.f z0() {
        final long jA = this.b.a();
        return (k3.f) B0(new b() { // from class: p3.c0
            @Override // p3.m0.b
            public final Object apply(Object obj) {
                return m0.L0(jA, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // p3.d
    public Iterable<k> F(final g3.o oVar) {
        return (Iterable) B0(new b() { // from class: p3.o
            @Override // p3.m0.b
            public final Object apply(Object obj) {
                return this.a.Q0(oVar, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // p3.d
    public void J(final g3.o oVar, final long j) {
        B0(new b() { // from class: p3.m
            @Override // p3.m0.b
            public final Object apply(Object obj) {
                return m0.b1(j, oVar, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // p3.c
    public void a() {
        B0(new b() { // from class: p3.n
            @Override // p3.m0.b
            public final Object apply(Object obj) {
                return this.a.c1((SQLiteDatabase) obj);
            }
        });
    }

    @Override // p3.c
    public void b(final long j, final k3.c.b bVar, final String str) {
        B0(new b() { // from class: p3.l0
            @Override // p3.m0.b
            public final Object apply(Object obj) {
                return m0.a1(str, bVar, j, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.a.close();
    }

    @Override // p3.d
    public int h() {
        final long jA = this.b.a() - this.d.c();
        return ((Integer) B0(new b() { // from class: p3.i0
            @Override // p3.m0.b
            public final Object apply(Object obj) {
                return this.a.F0(jA, (SQLiteDatabase) obj);
            }
        })).intValue();
    }

    @Override // p3.d
    public boolean p(final g3.o oVar) {
        return ((Boolean) B0(new b() { // from class: p3.k0
            @Override // p3.m0.b
            public final Object apply(Object obj) {
                return this.a.N0(oVar, (SQLiteDatabase) obj);
            }
        })).booleanValue();
    }

    SQLiteDatabase v0() {
        final t0 t0Var = this.a;
        Objects.requireNonNull(t0Var);
        return (SQLiteDatabase) i1(new d() { // from class: p3.w
            @Override // p3.m0.d
            public final Object a() {
                return t0Var.getWritableDatabase();
            }
        }, new b() { // from class: p3.e0
            @Override // p3.m0.b
            public final Object apply(Object obj) {
                return m0.I0((Throwable) obj);
            }
        });
    }

    @Override // p3.d
    public Iterable<g3.o> y() {
        return (Iterable) B0(new b() { // from class: p3.l
            @Override // p3.m0.b
            public final Object apply(Object obj) {
                return m0.O0((SQLiteDatabase) obj);
            }
        });
    }

    @Inject
    m0(r3.a aVar, r3.a aVar2, e eVar, t0 t0Var, @Named("PACKAGE_NAME") i3.a<String> aVar3) {
        this.a = t0Var;
        this.b = aVar;
        this.c = aVar2;
        this.d = eVar;
        this.e = aVar3;
    }

    private boolean C0() {
        if (x0() * y0() >= this.d.f()) {
            return true;
        }
        return false;
    }

    private List<k> D0(List<k> list, Map<Long, Set<c>> map) {
        ListIterator<k> listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            k next = listIterator.next();
            if (map.containsKey(Long.valueOf(next.c()))) {
                g3.i.a aVarL = next.b().l();
                for (c cVar : map.get(Long.valueOf(next.c()))) {
                    aVarL.c(cVar.a, cVar.b);
                }
                listIterator.set(k.a(next.c(), next.d(), aVarL.d()));
            }
        }
        return list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object E0(Cursor cursor) {
        while (cursor.moveToNext()) {
            b(cursor.getInt(0), k3.c.b.c, cursor.getString(1));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer F0(long j, SQLiteDatabase sQLiteDatabase) {
        String[] strArr = {String.valueOf(j)};
        l1(sQLiteDatabase.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr), new b() { // from class: p3.q
            @Override // p3.m0.b
            public final Object apply(Object obj) {
                return this.a.E0((Cursor) obj);
            }
        });
        return Integer.valueOf(sQLiteDatabase.delete("events", "timestamp_ms < ?", strArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object G0(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.beginTransaction();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Long J0(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ k3.f K0(long j, Cursor cursor) {
        cursor.moveToNext();
        return k3.f.c().c(cursor.getLong(0)).b(j).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Long M0(Cursor cursor) {
        if (!cursor.moveToNext()) {
            return null;
        }
        return Long.valueOf(cursor.getLong(0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean N0(g3.o oVar, SQLiteDatabase sQLiteDatabase) {
        Long lA0 = A0(sQLiteDatabase, oVar);
        if (lA0 == null) {
            return Boolean.FALSE;
        }
        return (Boolean) l1(v0().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lA0.toString()}), new b() { // from class: p3.x
            @Override // p3.m0.b
            public final Object apply(Object obj) {
                return Boolean.valueOf(((Cursor) obj).moveToNext());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List Q0(g3.o oVar, SQLiteDatabase sQLiteDatabase) {
        List<k> listD1 = d1(sQLiteDatabase, oVar);
        return D0(listD1, e1(sQLiteDatabase, listD1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ k3.a R0(Map map, k3.a.a aVar, Cursor cursor) {
        while (cursor.moveToNext()) {
            String string = cursor.getString(0);
            k3.c.b bVarR0 = r0(cursor.getInt(1));
            long j = cursor.getLong(2);
            if (!map.containsKey(string)) {
                map.put(string, new ArrayList());
            }
            ((List) map.get(string)).add(k3.c.c().c(bVarR0).b(j).a());
        }
        g1(aVar, map);
        aVar.e(z0());
        aVar.d(w0());
        aVar.c((String) this.e.get());
        return aVar.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object T0(List list, g3.o oVar, Cursor cursor) {
        while (cursor.moveToNext()) {
            boolean z = false;
            long j = cursor.getLong(0);
            if (cursor.getInt(7) != 0) {
                z = true;
            }
            g3.i.a aVarK = g3.i.a().j(cursor.getString(1)).i(cursor.getLong(2)).k(cursor.getLong(3));
            if (z) {
                aVarK.h(new g3.h(j1(cursor.getString(4)), cursor.getBlob(5)));
            } else {
                aVarK.h(new g3.h(j1(cursor.getString(4)), h1(j)));
            }
            if (!cursor.isNull(6)) {
                aVarK.g(Integer.valueOf(cursor.getInt(6)));
            }
            list.add(k.a(j, oVar, aVarK.d()));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object U0(Map map, Cursor cursor) {
        while (true) {
            if (!cursor.moveToNext()) {
                return null;
            }
            long j = cursor.getLong(0);
            Set hashSet = (Set) map.get(Long.valueOf(j));
            if (hashSet == null) {
                hashSet = new HashSet();
                map.put(Long.valueOf(j), hashSet);
            }
            hashSet.add(new c(cursor.getString(1), cursor.getString(2)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long V0(g3.i iVar, g3.o oVar, SQLiteDatabase sQLiteDatabase) {
        boolean z;
        byte[] bArr;
        if (C0()) {
            b(1L, k3.c.b.d, iVar.j());
            return -1L;
        }
        long jT0 = t0(sQLiteDatabase, oVar);
        int iE = this.d.e();
        byte[] bArrA = iVar.e().a();
        if (bArrA.length <= iE) {
            z = true;
        } else {
            z = false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("context_id", Long.valueOf(jT0));
        contentValues.put("transport_name", iVar.j());
        contentValues.put("timestamp_ms", Long.valueOf(iVar.f()));
        contentValues.put("uptime_ms", Long.valueOf(iVar.k()));
        contentValues.put("payload_encoding", iVar.e().b().a());
        contentValues.put("code", iVar.d());
        contentValues.put("num_attempts", (Integer) 0);
        contentValues.put("inline", Boolean.valueOf(z));
        if (z) {
            bArr = bArrA;
        } else {
            bArr = new byte[0];
        }
        contentValues.put("payload", bArr);
        long jInsert = sQLiteDatabase.insert("events", null, contentValues);
        if (!z) {
            double length = bArrA.length;
            double d2 = iE;
            Double.isNaN(length);
            Double.isNaN(d2);
            int iCeil = (int) Math.ceil(length / d2);
            for (int i = 1; i <= iCeil; i++) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrA, (i - 1) * iE, Math.min(i * iE, bArrA.length));
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("event_id", Long.valueOf(jInsert));
                contentValues2.put("sequence_num", Integer.valueOf(i));
                contentValues2.put("bytes", bArrCopyOfRange);
                sQLiteDatabase.insert("event_payloads", null, contentValues2);
            }
        }
        for (Map.Entry entry : iVar.i().entrySet()) {
            ContentValues contentValues3 = new ContentValues();
            contentValues3.put("event_id", Long.valueOf(jInsert));
            contentValues3.put("name", (String) entry.getKey());
            contentValues3.put("value", (String) entry.getValue());
            sQLiteDatabase.insert("event_metadata", null, contentValues3);
        }
        return Long.valueOf(jInsert);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object X0(Cursor cursor) {
        while (cursor.moveToNext()) {
            b(cursor.getInt(0), k3.c.b.f, cursor.getString(1));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object Y0(String str, String str2, SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.compileStatement(str).execute();
        l1(sQLiteDatabase.rawQuery(str2, null), new b() { // from class: p3.v
            @Override // p3.m0.b
            public final Object apply(Object obj) {
                return this.a.X0((Cursor) obj);
            }
        });
        sQLiteDatabase.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean Z0(Cursor cursor) {
        boolean z;
        if (cursor.getCount() > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object a1(String str, k3.c.b bVar, long j, SQLiteDatabase sQLiteDatabase) {
        if (!((Boolean) l1(sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(bVar.a())}), new b() { // from class: p3.u
            @Override // p3.m0.b
            public final Object apply(Object obj) {
                return m0.Z0((Cursor) obj);
            }
        })).booleanValue()) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("log_source", str);
            contentValues.put("reason", Integer.valueOf(bVar.a()));
            contentValues.put("events_dropped_count", Long.valueOf(j));
            sQLiteDatabase.insert("log_event_dropped", null, contentValues);
        } else {
            sQLiteDatabase.execSQL("UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + " + j + " WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(bVar.a())});
        }
        return null;
    }

    private void g1(k3.a.a aVar, Map<String, List<k3.c>> map) {
        for (Map.Entry<String, List<k3.c>> entry : map.entrySet()) {
            aVar.a(k3.d.c().c(entry.getKey()).b(entry.getValue()).a());
        }
    }

    private byte[] h1(long j) {
        return (byte[]) l1(v0().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j)}, null, null, "sequence_num"), new b() { // from class: p3.y
            @Override // p3.m0.b
            public final Object apply(Object obj) {
                return m0.W0((Cursor) obj);
            }
        });
    }

    static <T> T l1(Cursor cursor, b<Cursor, T> bVar) {
        try {
            return bVar.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    private long t0(SQLiteDatabase sQLiteDatabase, g3.o oVar) {
        Long lA0 = A0(sQLiteDatabase, oVar);
        if (lA0 != null) {
            return lA0.longValue();
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("backend_name", oVar.b());
        contentValues.put("priority", Integer.valueOf(s3.a.a(oVar.d())));
        contentValues.put("next_request_ms", (Integer) 0);
        if (oVar.c() != null) {
            contentValues.put("extras", Base64.encodeToString(oVar.c(), 0));
        }
        return sQLiteDatabase.insert("transport_contexts", null, contentValues);
    }

    private k3.b w0() {
        return k3.b.b().b(k3.e.c().b(u0()).c(e.a.f()).a()).a();
    }

    private long x0() {
        return v0().compileStatement("PRAGMA page_count").simpleQueryForLong();
    }

    private long y0() {
        return v0().compileStatement("PRAGMA page_size").simpleQueryForLong();
    }

    <T> T B0(b<SQLiteDatabase, T> bVar) {
        SQLiteDatabase sQLiteDatabaseV0 = v0();
        sQLiteDatabaseV0.beginTransaction();
        try {
            T tApply = bVar.apply(sQLiteDatabaseV0);
            sQLiteDatabaseV0.setTransactionSuccessful();
            return tApply;
        } finally {
            sQLiteDatabaseV0.endTransaction();
        }
    }

    @Override // p3.d
    public long L(g3.o oVar) {
        return ((Long) l1(v0().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{oVar.b(), String.valueOf(s3.a.a(oVar.d()))}), new b() { // from class: p3.f0
            @Override // p3.m0.b
            public final Object apply(Object obj) {
                return m0.J0((Cursor) obj);
            }
        })).longValue();
    }

    @Override // p3.d
    public void b0(Iterable<k> iterable) {
        if (!iterable.iterator().hasNext()) {
            return;
        }
        final String str = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + k1(iterable);
        final String str2 = "SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name";
        B0(new b() { // from class: p3.p
            @Override // p3.m0.b
            public final Object apply(Object obj) {
                return this.a.Y0(str, str2, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // p3.c
    public k3.a c() {
        final k3.a.a aVarE = k3.a.e();
        final HashMap map = new HashMap();
        final String str = "SELECT log_source, reason, events_dropped_count FROM log_event_dropped";
        return (k3.a) B0(new b() { // from class: p3.s
            @Override // p3.m0.b
            public final Object apply(Object obj) {
                return this.a.S0(str, map, aVarE, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // q3.b
    public <T> T d(q3.b.a<T> aVar) {
        SQLiteDatabase sQLiteDatabaseV0 = v0();
        s0(sQLiteDatabaseV0);
        try {
            T tExecute = aVar.execute();
            sQLiteDatabaseV0.setTransactionSuccessful();
            return tExecute;
        } finally {
            sQLiteDatabaseV0.endTransaction();
        }
    }

    @Override // p3.d
    public void i(Iterable<k> iterable) {
        if (!iterable.iterator().hasNext()) {
            return;
        }
        v0().compileStatement("DELETE FROM events WHERE _id in " + k1(iterable)).execute();
    }

    long u0() {
        return x0() * y0();
    }
}
