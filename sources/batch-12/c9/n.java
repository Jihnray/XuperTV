package c9;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import ca.p1;
import ca.q0;
import com.module.R$drawable;
import com.module.R$id;
import com.module.R$layout;
import com.module.event.FinishVodDetailEvent;
import com.module.event.PlayVoiceSearchLiveEvent;
import core.request.result.AssetList;
import core.request.result.Channel;
import core.request.result.PosterList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class n extends c<z> {
    private final String e;
    private ca.b f;
    private g g;
    private ee.p<? super Integer, ? super Boolean, td.t> h;
    private ee.a<td.t> i;

    public static final class a implements View.OnClickListener {
        final /* synthetic */ z a;
        final /* synthetic */ n b;

        a(z zVar, n nVar) {
            this.a = zVar;
            this.b = nVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.a.c()) {
                this.b.s(this.a);
            } else {
                n nVar = this.b;
                nVar.t(nVar.h(), this.a);
            }
        }
    }

    public n() {
        super(R$layout.layout_voice_search_result, null, 2, null);
        this.e = n.class.getSimpleName();
        this.f = new ca.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(n nVar, g gVar, int i, View view, boolean z) {
        kotlin.jvm.internal.k.f(nVar, "this$0");
        kotlin.jvm.internal.k.f(gVar, "$holder");
        view.setSelected(z);
        if (z) {
            nVar.g = gVar;
            ((RecyclerView.f0) gVar).itemView.setTag(Boolean.TRUE);
            ca.b bVar = nVar.f;
            kotlin.jvm.internal.k.e(view, "v");
            bVar.c(view, 1.1f);
        } else {
            ca.b bVar2 = nVar.f;
            kotlin.jvm.internal.k.e(view, "v");
            bVar2.f(view, 1.1f);
            ((RecyclerView.f0) gVar).itemView.setTag(Boolean.FALSE);
        }
        ee.p<? super Integer, ? super Boolean, td.t> pVar = nVar.h;
        if (pVar != null) {
            pVar.invoke(Integer.valueOf(i), Boolean.valueOf(z));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // c9.c
    /* JADX INFO: renamed from: q, reason: from bridge method before code generation */
    public void e(final g gVar, z zVar) {
        kotlin.jvm.internal.k.f(gVar, "holder");
        kotlin.jvm.internal.k.f(zVar, "bean");
        final int layoutPosition = gVar.getLayoutPosition();
        int i = R$id.mAflPostWrapper;
        FrameLayout frameLayout = (FrameLayout) gVar.a(i);
        ImageView imageView = (ImageView) gVar.a(R$id.mIvPost);
        TextView textView = (TextView) gVar.a(R$id.mTvFlag);
        if (zVar.c()) {
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            imageView.setPadding(bd.b.j(40), 0, bd.b.j(40), 0);
            frameLayout.setLayoutParams(new LinearLayout.LayoutParams(bd.b.j(242), bd.b.j(308)));
            Drawable drawableA = v2.c.a(h(), R$drawable.live_channel_default_icon);
            q0 q0Var = q0.a;
            Channel channelA = zVar.a();
            List<PosterList> posterList = channelA != null ? channelA.getPosterList() : null;
            q0.a aVar = q0.a.Icon;
            Context contextH = h();
            kotlin.jvm.internal.k.e(drawableA, "placeholder");
            q0Var.o(posterList, aVar, imageView, contextH, drawableA, 0);
            int i2 = R$id.mTvTitle;
            Channel channelA2 = zVar.a();
            gVar.c(i2, channelA2 != null ? channelA2.getName() : null);
            StringBuilder sb = new StringBuilder();
            CharSequence text = textView.getText();
            kotlin.jvm.internal.k.e(text, "mTvFlag.text");
            sb.append(text.subSequence(0, 1).toString());
            CharSequence text2 = textView.getText();
            kotlin.jvm.internal.k.e(text2, "mTvFlag.text");
            String string = text2.subSequence(1, text2.length()).toString();
            Locale locale = Locale.US;
            kotlin.jvm.internal.k.e(locale, "US");
            String lowerCase = string.toLowerCase(locale);
            kotlin.jvm.internal.k.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            sb.append(lowerCase);
            textView.setText(sb.toString());
            textView.setVisibility(0);
        } else {
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            imageView.setPadding(0, 0, 0, 0);
            frameLayout.setLayoutParams(new LinearLayout.LayoutParams(bd.b.j(210), bd.b.j(308)));
            Drawable drawableA2 = v2.c.a(h(), R$drawable.bg_placehoder);
            q0 q0Var2 = q0.a;
            AssetList assetListB = zVar.b();
            List<PosterList> posterList2 = assetListB != null ? assetListB.getPosterList() : null;
            q0.a aVar2 = q0.a.Icon;
            Context contextH2 = h();
            kotlin.jvm.internal.k.e(drawableA2, "placeholder");
            q0Var2.o(posterList2, aVar2, imageView, contextH2, drawableA2, 0);
            int i3 = R$id.mTvTitle;
            AssetList assetListB2 = zVar.b();
            gVar.c(i3, assetListB2 != null ? assetListB2.getName() : null);
            textView.setVisibility(8);
        }
        ((RecyclerView.f0) gVar).itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: c9.m
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                n.r(this.a, gVar, layoutPosition, view, z);
            }
        });
        gVar.b(R$id.mAllWrapper, new a(zVar, this));
    }

    public final void s(z zVar) {
        kotlin.jvm.internal.k.f(zVar, "bean");
        re.c cVarD = re.c.d();
        Channel channelA = zVar.a();
        cVarD.m(new PlayVoiceSearchLiveEvent(channelA != null ? channelA.getChannelCode() : null));
    }

    public final void t(Context context, z zVar) {
        String contentId;
        String type;
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(zVar, "bean");
        re.c.d().m(new FinishVodDetailEvent());
        sb.c cVarD = ob.i.d("http://module_vod/VodDetailsActivity");
        AssetList assetListB = zVar.b();
        String str = "";
        if (assetListB == null || (contentId = assetListB.getContentId()) == null) {
            contentId = "";
        }
        sb.c cVarW = cVarD.w("extra_content_id", contentId).w("extra_play_type", "1");
        AssetList assetListB2 = zVar.b();
        if (assetListB2 != null && (type = assetListB2.getType()) != null) {
            str = type;
        }
        sb.c.q(cVarW.w("extra_type", str).s("extra_restrict", false).w("extra_umeng_event_key", p1.c.a.f()).s("extra_from_router", true).t(262144), context, null, 2, null);
        ee.a<td.t> aVar = this.i;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    public final void u(ee.a<td.t> aVar) {
        kotlin.jvm.internal.k.f(aVar, "listener");
        this.i = aVar;
    }

    public final void v(ee.p<? super Integer, ? super Boolean, td.t> pVar) {
        kotlin.jvm.internal.k.f(pVar, "listener");
        this.h = pVar;
    }
}
