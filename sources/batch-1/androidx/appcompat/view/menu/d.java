package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class d extends BaseAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    e f619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f620b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f621c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f622d;
    private final LayoutInflater e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f623f;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.e.inflate(this.f623f, viewGroup, false);
        }
        int groupId = getItem(i).getGroupId();
        int i2 = i - 1;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        listMenuItemView.setGroupDividerEnabled(this.f619a.F() && groupId != (i2 >= 0 ? getItem(i2).getGroupId() : groupId));
        k.a aVar = (k.a) view;
        if (this.f621c) {
            listMenuItemView.setForceShowIcon(true);
        }
        aVar.c(getItem(i), 0);
        return view;
    }

    void a() {
        g gVarV = this.f619a.v();
        if (gVarV != null) {
            ArrayList<g> arrayListZ = this.f619a.z();
            int size = arrayListZ.size();
            for (int i = 0; i < size; i++) {
                if (arrayListZ.get(i) == gVarV) {
                    this.f620b = i;
                    return;
                }
            }
        }
        this.f620b = -1;
    }

    public e b() {
        return this.f619a;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public g getItem(int i) {
        ArrayList<g> arrayListZ = this.f622d ? this.f619a.z() : this.f619a.E();
        int i2 = this.f620b;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return arrayListZ.get(i);
    }

    public void d(boolean z2) {
        this.f621c = z2;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList<g> arrayListZ = this.f622d ? this.f619a.z() : this.f619a.E();
        return this.f620b < 0 ? arrayListZ.size() : arrayListZ.size() - 1;
    }

    public d(e eVar, LayoutInflater layoutInflater, boolean z2, int i) {
        this.f622d = z2;
        this.e = layoutInflater;
        this.f619a = eVar;
        this.f623f = i;
        a();
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
