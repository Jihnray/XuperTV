package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.R$layout;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class c implements j, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Context f610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    LayoutInflater f611b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    e f612c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ExpandedMenuView f613d;
    int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f614f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f615g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private j.a f616h;
    a i;

    private class a extends BaseAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f617a = -1;

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                c cVar = c.this;
                view = cVar.f611b.inflate(cVar.f615g, viewGroup, false);
            }
            ((k.a) view).c(getItem(i), 0);
            return view;
        }

        public a() {
            a();
        }

        void a() {
            g gVarV = c.this.f612c.v();
            if (gVarV != null) {
                ArrayList<g> arrayListZ = c.this.f612c.z();
                int size = arrayListZ.size();
                for (int i = 0; i < size; i++) {
                    if (arrayListZ.get(i) == gVarV) {
                        this.f617a = i;
                        return;
                    }
                }
            }
            this.f617a = -1;
        }

        @Override // android.widget.Adapter
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public g getItem(int i) {
            ArrayList<g> arrayListZ = c.this.f612c.z();
            int i2 = i + c.this.e;
            int i3 = this.f617a;
            if (i3 >= 0 && i2 >= i3) {
                i2++;
            }
            return arrayListZ.get(i2);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int size = c.this.f612c.z().size() - c.this.e;
            return this.f617a < 0 ? size : size - 1;
        }

        @Override // android.widget.BaseAdapter
        public void notifyDataSetChanged() {
            a();
            super.notifyDataSetChanged();
        }
    }

    public c(Context context, int i) {
        this(i, 0);
        this.f610a = context;
        this.f611b = LayoutInflater.from(context);
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean c() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean d(e eVar, g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean e(e eVar, g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public void a(e eVar, boolean z2) {
        j.a aVar = this.f616h;
        if (aVar != null) {
            aVar.a(eVar, z2);
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public void b(boolean z2) {
        a aVar = this.i;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public void f(j.a aVar) {
        this.f616h = aVar;
    }

    @Override // androidx.appcompat.view.menu.j
    public void g(Context context, e eVar) {
        if (this.f614f != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, this.f614f);
            this.f610a = contextThemeWrapper;
            this.f611b = LayoutInflater.from(contextThemeWrapper);
        } else if (this.f610a != null) {
            this.f610a = context;
            if (this.f611b == null) {
                this.f611b = LayoutInflater.from(context);
            }
        }
        this.f612c = eVar;
        a aVar = this.i;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    public ListAdapter h() {
        if (this.i == null) {
            this.i = new a();
        }
        return this.i;
    }

    public k j(ViewGroup viewGroup) {
        if (this.f613d == null) {
            this.f613d = (ExpandedMenuView) this.f611b.inflate(R$layout.abc_expanded_menu_layout, viewGroup, false);
            if (this.i == null) {
                this.i = new a();
            }
            this.f613d.setAdapter((ListAdapter) this.i);
            this.f613d.setOnItemClickListener(this);
        }
        return this.f613d;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        this.f612c.M(this.i.getItem(i), this, 0);
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean i(m mVar) {
        if (!mVar.hasVisibleItems()) {
            return false;
        }
        new f(mVar).d(null);
        j.a aVar = this.f616h;
        if (aVar != null) {
            aVar.b(mVar);
            return true;
        }
        return true;
    }

    public c(int i, int i2) {
        this.f615g = i;
        this.f614f = i2;
    }
}
