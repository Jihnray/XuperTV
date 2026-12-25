package com.zhy.autolayout;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import zc.b;
import zc.d;
import zc.e;
import zc.f;
import zc.g;
import zc.h;
import zc.i;
import zc.j;
import zc.k;
import zc.m;
import zc.n;
import zc.o;
import zc.p;
import zc.q;
import zc.r;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class a {
    private List<zc.a> a = new ArrayList();

    public void a(zc.a aVar) {
        this.a.add(aVar);
    }

    public void b(View view) {
        Iterator<zc.a> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a(view);
        }
    }

    public String toString() {
        return "AutoLayoutInfo{autoAttrs=" + this.a + '}';
    }

    public static a c(View view, int i, int i2) {
        int i3;
        int i4;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            return null;
        }
        a aVar = new a();
        if ((i & 1) != 0 && (i4 = layoutParams.width) > 0) {
            aVar.a(r.j(i4, i2));
        }
        if ((i & 2) != 0 && (i3 = layoutParams.height) > 0) {
            aVar.a(b.j(i3, i2));
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            if ((i & 16) != 0) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                aVar.a(e.j(marginLayoutParams.leftMargin, i2));
                aVar.a(g.j(marginLayoutParams.topMargin, i2));
                aVar.a(f.j(marginLayoutParams.rightMargin, i2));
                aVar.a(d.j(marginLayoutParams.bottomMargin, i2));
            }
            if ((i & 32) != 0) {
                aVar.a(e.j(((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, i2));
            }
            if ((i & 64) != 0) {
                aVar.a(g.j(((ViewGroup.MarginLayoutParams) layoutParams).topMargin, i2));
            }
            if ((i & 128) != 0) {
                aVar.a(f.j(((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, i2));
            }
            if ((i & 256) != 0) {
                aVar.a(d.j(((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, i2));
            }
        }
        if ((i & 8) != 0) {
            aVar.a(n.j(view.getPaddingLeft(), i2));
            aVar.a(p.j(view.getPaddingTop(), i2));
            aVar.a(o.j(view.getPaddingRight(), i2));
            aVar.a(m.j(view.getPaddingBottom(), i2));
        }
        if ((i & 512) != 0) {
            aVar.a(e.j(view.getPaddingLeft(), i2));
        }
        if ((i & 1024) != 0) {
            aVar.a(g.j(view.getPaddingTop(), i2));
        }
        if ((i & 2048) != 0) {
            aVar.a(f.j(view.getPaddingRight(), i2));
        }
        if ((i & 4096) != 0) {
            aVar.a(d.j(view.getPaddingBottom(), i2));
        }
        if ((i & 8192) != 0) {
            aVar.a(k.j(k.k(view), i2));
        }
        if ((i & 16384) != 0) {
            aVar.a(i.j(i.k(view), i2));
        }
        if ((32768 & i) != 0) {
            aVar.a(j.j(j.k(view), i2));
        }
        if ((65536 & i) != 0) {
            aVar.a(h.j(h.k(view), i2));
        }
        if ((view instanceof TextView) && (i & 4) != 0) {
            aVar.a(q.j((int) ((TextView) view).getTextSize(), i2));
        }
        return aVar;
    }
}
