package com.live.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.zhy.autolayout.AutoFrameLayout;
import core.request.result.LineupPlayer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class LineUpView extends AutoFrameLayout {
    private int a;
    private int b;
    private f c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ArrayList<List<f>> f380d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private f f381e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ArrayList<List<f>> f382f;
    public Map<Integer, View> g = new LinkedHashMap();

    public LineUpView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = bd.b.j(50);
        this.b = bd.b.j(180);
    }

    private final f a(LineupPlayer lineupPlayer, int i) {
        f fVar = new f(getContext());
        fVar.setTeamType(i);
        fVar.h(lineupPlayer.getNumber(), lineupPlayer.getName(), lineupPlayer.getIcon());
        return fVar;
    }

    private final void c(int i, int i2, int i3, int i4) {
        f fVar = this.f381e;
        if (fVar != null) {
            int i5 = (i - this.b) + this.a;
            int measuredHeight = i4 - (fVar.getMeasuredHeight() / 2);
            fVar.layout(i5, measuredHeight, fVar.getMeasuredWidth() + i5, fVar.getMeasuredHeight() + measuredHeight);
        }
    }

    private final void g(int i, int i2, int i3, int i4) {
        ArrayList<List<f>> arrayList = this.f382f;
        if (arrayList != null) {
            int size = ((i2 - this.b) - this.a) / arrayList.size();
            int i5 = i3 / 5;
            int i6 = 0;
            for (Object obj : arrayList) {
                int i8 = i6 + 1;
                if (i6 < 0) {
                    ud.j.l();
                }
                List list = (List) obj;
                int size2 = 5 - list.size() <= 0 ? 0 : ((5 - list.size()) * i5) / 2;
                int i9 = ((i - this.b) - this.a) - (i6 * size);
                int i10 = 0;
                for (Object obj2 : list) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        ud.j.l();
                    }
                    f fVar = (f) obj2;
                    int measuredHeight = (i10 * i5) + size2 + ((i5 - fVar.getMeasuredHeight()) / 2);
                    fVar.layout((i9 - size) + fVar.getMeasuredWidth(), measuredHeight, fVar.getMeasuredWidth() + i9, fVar.getMeasuredHeight() + measuredHeight);
                    i10 = i11;
                }
                i6 = i8;
            }
        }
    }

    private final void h(int i, int i2, int i3, int i4) {
        f fVar = this.c;
        if (fVar != null) {
            int i5 = this.a;
            int measuredHeight = i4 - (fVar.getMeasuredHeight() / 2);
            fVar.layout(i5, measuredHeight, fVar.getMeasuredWidth() + i5, fVar.getMeasuredHeight() + measuredHeight);
        }
    }

    private final void i(int i, int i2, int i3, int i4) {
        ArrayList<List<f>> arrayList = this.f380d;
        if (arrayList != null) {
            int size = ((i2 - this.b) - this.a) / arrayList.size();
            int i5 = i3 / 5;
            int i6 = 0;
            for (Object obj : arrayList) {
                int i8 = i6 + 1;
                if (i6 < 0) {
                    ud.j.l();
                }
                List list = (List) obj;
                int size2 = 5 - list.size() <= 0 ? 0 : ((5 - list.size()) * i5) / 2;
                int i9 = this.b + this.a + (i6 * size);
                int i10 = 0;
                for (Object obj2 : list) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        ud.j.l();
                    }
                    f fVar = (f) obj2;
                    int measuredHeight = (i10 * i5) + size2 + ((i5 - fVar.getMeasuredHeight()) / 2);
                    fVar.layout(i9, measuredHeight, fVar.getMeasuredWidth() + i9, fVar.getMeasuredHeight() + measuredHeight);
                    i10 = i11;
                }
                i6 = i8;
            }
        }
    }

    public final void j(LineupPlayer lineupPlayer, List<? extends List<LineupPlayer>> list, LineupPlayer lineupPlayer2, List<? extends List<LineupPlayer>> list2) {
        kotlin.jvm.internal.k.f(lineupPlayer, "visitKeeper");
        kotlin.jvm.internal.k.f(list, "visitPlayerList");
        kotlin.jvm.internal.k.f(lineupPlayer2, "homeKeeper");
        kotlin.jvm.internal.k.f(list2, "homePlayerList");
        removeAllViews();
        this.c = null;
        this.f380d = null;
        this.f381e = null;
        this.f382f = null;
        f fVarA = a(lineupPlayer, f.c.b());
        this.c = fVarA;
        addView(fVarA, -2, -2);
        this.f380d = new ArrayList<>();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            List list3 = (List) it.next();
            ArrayList arrayList = new ArrayList();
            Iterator it2 = list3.iterator();
            while (it2.hasNext()) {
                f fVarA2 = a((LineupPlayer) it2.next(), f.c.b());
                addView(fVarA2, -2, -2);
                arrayList.add(fVarA2);
            }
            ArrayList<List<f>> arrayList2 = this.f380d;
            kotlin.jvm.internal.k.c(arrayList2);
            arrayList2.add(arrayList);
        }
        f fVarA3 = a(lineupPlayer2, f.c.a());
        this.f381e = fVarA3;
        addView(fVarA3, -2, -2);
        this.f382f = new ArrayList<>();
        Iterator<T> it3 = list2.iterator();
        while (it3.hasNext()) {
            List list4 = (List) it3.next();
            ArrayList arrayList3 = new ArrayList();
            Iterator it4 = list4.iterator();
            while (it4.hasNext()) {
                f fVarA4 = a((LineupPlayer) it4.next(), f.c.a());
                addView(fVarA4, -2, -2);
                arrayList3.add(fVarA4);
            }
            ArrayList<List<f>> arrayList4 = this.f382f;
            kotlin.jvm.internal.k.c(arrayList4);
            arrayList4.add(arrayList3);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (getChildCount() == 0) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredWidth2 = getMeasuredWidth() / 2;
        int measuredHeight = getMeasuredHeight();
        int measuredHeight2 = getMeasuredHeight() / 2;
        h(measuredWidth, measuredWidth2, measuredHeight, measuredHeight2);
        i(measuredWidth, measuredWidth2, measuredHeight, measuredHeight2);
        c(measuredWidth, measuredWidth2, measuredHeight, measuredHeight2);
        g(measuredWidth, measuredWidth2, measuredHeight, measuredHeight2);
    }
}
