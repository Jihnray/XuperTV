package mc;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import com.vod.R;
import com.zhy.autolayout.AutoRelativeLayout;
import core.request.result.AssetList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class p1 extends c9.b<AssetList> {
    private ca.b d;
    private ee.l<? super AssetList, td.t> e;

    public p1() {
        super(R.layout.topic_item, null, 2, null);
        this.d = new ca.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(c9.h hVar, p1 p1Var, AssetList assetList, View view, boolean z) {
        kotlin.jvm.internal.k.f(hVar, "$holder");
        kotlin.jvm.internal.k.f(p1Var, "this$0");
        kotlin.jvm.internal.k.f(assetList, "$bean");
        ((AutoRelativeLayout) hVar.c(R.id.rlTopicLayout)).setSelected(z);
        if (!z) {
            ca.b bVar = p1Var.d;
            kotlin.jvm.internal.k.e(view, "v");
            bVar.f(view, 1.1f);
            return;
        }
        ca.b bVar2 = p1Var.d;
        kotlin.jvm.internal.k.e(view, "v");
        bVar2.c(view, 1.1f);
        ee.l<? super AssetList, td.t> lVar = p1Var.e;
        if (lVar != null) {
            lVar.invoke(assetList);
        }
    }

    /* JADX INFO: renamed from: h, reason: from bridge method before code generation */
    public void b(final c9.h hVar, final AssetList assetList) {
        kotlin.jvm.internal.k.f(hVar, "holder");
        kotlin.jvm.internal.k.f(assetList, "bean");
        if (hVar.b() == d().size() - 1) {
            ((ImageView) hVar.c(R.id.ivTopicImage)).setImageResource(R.mipmap.topic_new_more_poster);
        } else {
            Drawable drawableA = v2.c.a(e(), R.drawable.bg_placehoder);
            ca.q0 q0Var = ca.q0.a;
            List posterList = assetList.getPosterList();
            ca.q0.a aVar = ca.q0.a.d;
            ImageView imageView = (ImageView) hVar.c(R.id.ivTopicImage);
            Context contextE = e();
            kotlin.jvm.internal.k.c(contextE);
            kotlin.jvm.internal.k.e(drawableA, "placeholder");
            ca.q0.q(q0Var, posterList, aVar, imageView, contextE, drawableA, 0, 32, null);
        }
        if (assetList.getScore() == 0.0f) {
            hVar.f(R.id.tvTopicGrade, false);
        } else {
            int i = R.id.tvTopicGrade;
            hVar.f(i, true).e(i, String.valueOf(assetList.getScore()));
        }
        hVar.e(R.id.mTvTopicName, m2.i.c(assetList.getName(), assetList.getAlias()));
        hVar.a().setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: mc.o1
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                p1.i(hVar, this, assetList, view, z);
            }
        });
        hVar.a().setPadding(0, 0, 0, 0);
    }

    public final void j(ee.l<? super AssetList, td.t> lVar) {
        this.e = lVar;
    }
}
