package z;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class a extends BaseAdapter implements Filterable, z.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected boolean f1807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected boolean f1808b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected Cursor f1809c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected Context f1810d;
    protected int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected C0036a f1811f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected DataSetObserver f1812g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected z.b f1813h;

    /* JADX INFO: renamed from: z.a$a, reason: collision with other inner class name */
    private class C0036a extends ContentObserver {
        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        C0036a() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z2) {
            a.this.i();
        }
    }

    private class b extends DataSetObserver {
        b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            a aVar = a.this;
            aVar.f1807a = true;
            aVar.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            a aVar = a.this;
            aVar.f1807a = false;
            aVar.notifyDataSetInvalidated();
        }
    }

    public abstract CharSequence c(Cursor cursor);

    public abstract void e(View view, Context context, Cursor cursor);

    public abstract View g(Context context, Cursor cursor, ViewGroup viewGroup);

    public abstract View h(Context context, Cursor cursor, ViewGroup viewGroup);

    @Override // z.b.a
    public Cursor b() {
        return this.f1809c;
    }

    void f(Context context, Cursor cursor, int i) {
        if ((i & 1) == 1) {
            i |= 2;
            this.f1808b = true;
        } else {
            this.f1808b = false;
        }
        boolean z2 = cursor != null;
        this.f1809c = cursor;
        this.f1807a = z2;
        this.f1810d = context;
        this.e = z2 ? cursor.getColumnIndexOrThrow("_id") : -1;
        if ((i & 2) == 2) {
            this.f1811f = new C0036a();
            this.f1812g = new b();
        } else {
            this.f1811f = null;
            this.f1812g = null;
        }
        if (z2) {
            C0036a c0036a = this.f1811f;
            if (c0036a != null) {
                cursor.registerContentObserver(c0036a);
            }
            DataSetObserver dataSetObserver = this.f1812g;
            if (dataSetObserver != null) {
                cursor.registerDataSetObserver(dataSetObserver);
            }
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        Cursor cursor;
        if (!this.f1807a || (cursor = this.f1809c) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        if (!this.f1807a) {
            return null;
        }
        this.f1809c.moveToPosition(i);
        if (view == null) {
            view = g(this.f1810d, this.f1809c, viewGroup);
        }
        e(view, this.f1810d, this.f1809c);
        return view;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.f1813h == null) {
            this.f1813h = new z.b(this);
        }
        return this.f1813h;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        Cursor cursor;
        if (!this.f1807a || (cursor = this.f1809c) == null) {
            return null;
        }
        cursor.moveToPosition(i);
        return this.f1809c;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        Cursor cursor;
        if (this.f1807a && (cursor = this.f1809c) != null && cursor.moveToPosition(i)) {
            return this.f1809c.getLong(this.e);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (!this.f1807a) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (this.f1809c.moveToPosition(i)) {
            if (view == null) {
                view = h(this.f1810d, this.f1809c, viewGroup);
            }
            e(view, this.f1810d, this.f1809c);
            return view;
        }
        throw new IllegalStateException("couldn't move cursor to position " + i);
    }

    protected void i() {
        Cursor cursor;
        if (!this.f1808b || (cursor = this.f1809c) == null || cursor.isClosed()) {
            return;
        }
        this.f1807a = this.f1809c.requery();
    }

    public Cursor j(Cursor cursor) {
        Cursor cursor2 = this.f1809c;
        if (cursor == cursor2) {
            return null;
        }
        if (cursor2 != null) {
            C0036a c0036a = this.f1811f;
            if (c0036a != null) {
                cursor2.unregisterContentObserver(c0036a);
            }
            DataSetObserver dataSetObserver = this.f1812g;
            if (dataSetObserver != null) {
                cursor2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f1809c = cursor;
        if (cursor != null) {
            C0036a c0036a2 = this.f1811f;
            if (c0036a2 != null) {
                cursor.registerContentObserver(c0036a2);
            }
            DataSetObserver dataSetObserver2 = this.f1812g;
            if (dataSetObserver2 != null) {
                cursor.registerDataSetObserver(dataSetObserver2);
            }
            this.e = cursor.getColumnIndexOrThrow("_id");
            this.f1807a = true;
            notifyDataSetChanged();
        } else {
            this.e = -1;
            this.f1807a = false;
            notifyDataSetInvalidated();
        }
        return cursor2;
    }

    public a(Context context, Cursor cursor, boolean z2) {
        int i;
        if (z2) {
            i = 1;
        } else {
            i = 2;
        }
        f(context, cursor, i);
    }

    public void a(Cursor cursor) {
        Cursor cursorJ = j(cursor);
        if (cursorJ != null) {
            cursorJ.close();
        }
    }
}
