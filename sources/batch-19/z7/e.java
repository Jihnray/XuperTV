package z7;

import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import ca.q0;
import ca.y;
import com.live.ui.activity.LiveFreeActivity;
import com.main.R;
import core.request.result.Channel;
import ee.l;
import java.util.List;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class e extends c9.c<Channel> {
    private ee.a<Boolean> e;
    private int f;
    private l<? super View, t> g;
    private final ca.b h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(ee.a<Boolean> aVar) {
        super(R.layout.item_free_area_channel_list, null, 2, null);
        kotlin.jvm.internal.k.f(aVar, "mPressUpListener");
        this.e = aVar;
        this.h = new ca.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean t(c9.g gVar, e eVar, View view, int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(gVar, "$holder");
        kotlin.jvm.internal.k.f(eVar, "this$0");
        if (keyEvent.getAction() != 0 || i != 21 || gVar.getAdapterPosition() != 0) {
            return false;
        }
        eVar.e.invoke();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(c9.g gVar, e eVar, View view, boolean z) {
        kotlin.jvm.internal.k.f(gVar, "$holder");
        kotlin.jvm.internal.k.f(eVar, "this$0");
        ((RecyclerView.f0) gVar).itemView.setSelected(z);
        if (!z) {
            ca.b bVar = eVar.h;
            kotlin.jvm.internal.k.e(view, "v");
            bVar.f(view, 1.1f);
            return;
        }
        l<? super View, t> lVar = eVar.g;
        if (lVar != null) {
            kotlin.jvm.internal.k.e(view, "v");
            lVar.invoke(view);
        }
        ca.b bVar2 = eVar.h;
        kotlin.jvm.internal.k.e(view, "v");
        bVar2.c(view, 1.1f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(c9.g gVar, e eVar, View view) {
        kotlin.jvm.internal.k.f(gVar, "$holder");
        kotlin.jvm.internal.k.f(eVar, "this$0");
        int adapterPosition = gVar.getAdapterPosition() == g8.c.N0.a() + (-1) ? 0 : gVar.getAdapterPosition();
        List listF = eVar.f();
        g7.f fVar = g7.f.a;
        fVar.d0(listF);
        fVar.c0(adapterPosition);
        y.a.b(eVar.h(), LiveFreeActivity.class);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: s, reason: from bridge method before code generation */
    public void e(final c9.g gVar, Channel channel) {
        kotlin.jvm.internal.k.f(gVar, "holder");
        kotlin.jvm.internal.k.f(channel, "bean");
        if (gVar.getAdapterPosition() == g8.c.N0.a() - 1) {
            gVar.e(R.id.mLayoutMore, true).e(R.id.mPosterImg, false).e(R.id.mVideoNameText, false);
        } else {
            c9.g gVarE = gVar.e(R.id.mLayoutMore, false);
            int i = R.id.mVideoNameText;
            gVarE.e(i, true).c(i, channel.getName());
            q0.p(q0.a, channel.getPosterList(), q0.a.g, (ImageView) gVar.a(R.id.mPosterImg), h(), R.mipmap.icon_live_free_placeholder, 0, 32, null);
        }
        ((RecyclerView.f0) gVar).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: z7.b
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
                return e.t(gVar, this, view, i2, keyEvent);
            }
        });
        ((RecyclerView.f0) gVar).itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: z7.c
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                e.u(gVar, this, view, z);
            }
        });
        ((RecyclerView.f0) gVar).itemView.setOnClickListener(new View.OnClickListener() { // from class: z7.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                e.v(gVar, this, view);
            }
        });
    }

    public final void w(int i) {
        this.f = i;
    }

    public final void x(l<? super View, t> lVar) {
        this.g = lVar;
    }

    public int getItemCount() {
        int itemCount = super.getItemCount();
        g8.c.a aVar = g8.c.N0;
        if (itemCount > aVar.a()) {
            return aVar.a();
        }
        return itemCount;
    }
}
