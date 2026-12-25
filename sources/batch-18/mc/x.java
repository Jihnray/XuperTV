package mc;

import android.content.Context;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.vod.R;
import com.vod.ui.activity.KidsCategoryActivity;
import core.request.result.PosterList;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class x extends RecyclerView.h<s> {
    private Context a;
    private ee.l<? super KeyEvent, Boolean> b;
    private String c;
    private ArrayList<nc.c> d;
    private final ca.b e;

    public x(Context context, ee.l<? super KeyEvent, Boolean> lVar) {
        kotlin.jvm.internal.k.f(context, "mContext");
        kotlin.jvm.internal.k.f(lVar, "mPressUpListener");
        this.a = context;
        this.b = lVar;
        this.c = "";
        this.d = new ArrayList<>();
        this.e = new ca.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(x xVar, nc.c cVar, View view) {
        kotlin.jvm.internal.k.f(xVar, "this$0");
        kotlin.jvm.internal.k.f(cVar, "$data");
        KidsCategoryActivity.a aVar = KidsCategoryActivity.t0;
        Context context = xVar.a;
        Integer numC = cVar.c();
        int iIntValue = numC != null ? numC.intValue() : 0;
        String strD = cVar.d();
        if (strD == null) {
            strD = "";
        }
        String str = xVar.c;
        String str2 = "home_vod" + cVar.a();
        List<PosterList> listF = cVar.f();
        String strA = cVar.a();
        aVar.a(context, iIntValue, strD, str, str2, listF, strA == null ? "" : strA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean g(x xVar, View view, int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(xVar, "this$0");
        if (keyEvent.getAction() != 0 || i != 19) {
            return false;
        }
        ee.l<? super KeyEvent, Boolean> lVar = xVar.b;
        kotlin.jvm.internal.k.e(keyEvent, "event");
        return ((Boolean) lVar.invoke(keyEvent)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(x xVar, View view, boolean z) {
        kotlin.jvm.internal.k.f(xVar, "this$0");
        if (z) {
            ca.b bVar = xVar.e;
            kotlin.jvm.internal.k.e(view, "v");
            ca.b.e(bVar, view, 0.0f, 2, null);
        } else {
            ca.b bVar2 = xVar.e;
            kotlin.jvm.internal.k.e(view, "v");
            ca.b.h(bVar2, view, 0.0f, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(s sVar, View view, MotionEvent motionEvent) {
        kotlin.jvm.internal.k.f(sVar, "$holder");
        if (motionEvent.getAction() == 1) {
            sVar.a().callOnClick();
        }
        return true;
    }

    /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
    public void onBindViewHolder(final s sVar, int i) {
        kotlin.jvm.internal.k.f(sVar, "holder");
        nc.c cVar = this.d.get(i);
        kotlin.jvm.internal.k.e(cVar, "mDatas[position]");
        final nc.c cVar2 = cVar;
        ca.q0.p(ca.q0.a, cVar2.f(), ca.q0.a.g, sVar.a(), this.a, R.drawable.bg_placehoder, 0, 32, null);
        sVar.a().setOnClickListener(new View.OnClickListener() { // from class: mc.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                x.f(this.a, cVar2, view);
            }
        });
        sVar.a().setOnKeyListener(new View.OnKeyListener() { // from class: mc.u
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
                return x.g(this.a, view, i2, keyEvent);
            }
        });
        sVar.a().setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: mc.v
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                x.h(this.a, view, z);
            }
        });
        sVar.a().setOnTouchListener(new View.OnTouchListener() { // from class: mc.w
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return x.i(sVar, view, motionEvent);
            }
        });
    }

    public int getItemCount() {
        return this.d.size();
    }

    /* JADX INFO: renamed from: j, reason: from bridge method before code generation */
    public s onCreateViewHolder(ViewGroup viewGroup, int i) {
        kotlin.jvm.internal.k.f(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(this.a).inflate(R.layout.item_column_person, viewGroup, false);
        kotlin.jvm.internal.k.e(viewInflate, "inflater.inflate(R.layou…mn_person, parent, false)");
        return new s(viewInflate);
    }

    public final void k(String str) {
        kotlin.jvm.internal.k.f(str, "<set-?>");
        this.c = str;
    }

    public final void l(List<nc.c> list) {
        kotlin.jvm.internal.k.f(list, "beans");
        if (kotlin.jvm.internal.k.a(this.d, list)) {
            return;
        }
        this.d.clear();
        this.d.addAll(list);
        notifyDataSetChanged();
    }
}
