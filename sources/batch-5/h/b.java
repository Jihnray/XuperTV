package h;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import l.i;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
abstract class b {
    final Context a;
    private i<r.b, MenuItem> b;
    private i<r.c, SubMenu> c;

    final MenuItem c(MenuItem menuItem) {
        if (!(menuItem instanceof r.b)) {
            return menuItem;
        }
        r.b bVar = (r.b) menuItem;
        if (this.b == null) {
            this.b = new i<>();
        }
        MenuItem menuItem2 = (MenuItem) this.b.get(menuItem);
        if (menuItem2 != null) {
            return menuItem2;
        }
        c cVar = new c(this.a, bVar);
        this.b.put(bVar, cVar);
        return cVar;
    }

    final SubMenu d(SubMenu subMenu) {
        if (!(subMenu instanceof r.c)) {
            return subMenu;
        }
        r.c cVar = (r.c) subMenu;
        if (this.c == null) {
            this.c = new i<>();
        }
        SubMenu subMenu2 = (SubMenu) this.c.get(cVar);
        if (subMenu2 != null) {
            return subMenu2;
        }
        f fVar = new f(this.a, cVar);
        this.c.put(cVar, fVar);
        return fVar;
    }

    final void e() {
        i<r.b, MenuItem> iVar = this.b;
        if (iVar != null) {
            iVar.clear();
        }
        i<r.c, SubMenu> iVar2 = this.c;
        if (iVar2 != null) {
            iVar2.clear();
        }
    }

    final void f(int i8) {
        if (this.b == null) {
            return;
        }
        int i9 = 0;
        while (i9 < this.b.size()) {
            if (((r.b) this.b.i(i9)).getGroupId() == i8) {
                this.b.k(i9);
                i9--;
            }
            i9++;
        }
    }

    final void g(int i8) {
        if (this.b == null) {
            return;
        }
        for (int i9 = 0; i9 < this.b.size(); i9++) {
            if (((r.b) this.b.i(i9)).getItemId() == i8) {
                this.b.k(i9);
                return;
            }
        }
    }

    b(Context context) {
        this.a = context;
    }
}
