package mc;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.vod.R;
import core.request.bean.SubTitleItemData;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class n1 extends c9.c<SubTitleItemData> {
    private String e;
    private String f;
    private ee.p<? super Integer, ? super String, td.t> g;
    private int h;

    public n1() {
        super(R.layout.item_select_subtitle_audio_sub_content, null, 2, null);
        this.e = "";
        this.f = "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(c9.g gVar, SubTitleItemData subTitleItemData, n1 n1Var, View view) {
        kotlin.jvm.internal.k.f(gVar, "$holder");
        kotlin.jvm.internal.k.f(subTitleItemData, "$bean");
        kotlin.jvm.internal.k.f(n1Var, "this$0");
        if (((RecyclerView.f0) gVar).itemView.isSelected()) {
            return;
        }
        int adapterPosition = gVar.getAdapterPosition();
        n1Var.h = adapterPosition;
        ee.p<? super Integer, ? super String, td.t> pVar = n1Var.g;
        if (pVar != null) {
            pVar.invoke(Integer.valueOf(adapterPosition), String.valueOf(subTitleItemData.getLanguage()));
        }
        n1Var.notifyDataSetChanged();
    }

    private final String s(String str) {
        Context contextA = ua.c.b.a();
        if (kotlin.jvm.internal.k.a(str, "zh")) {
            String string = contextA.getString(com.module.R.string.language_zh);
            kotlin.jvm.internal.k.e(string, "mContext.getString(com.m…ule.R.string.language_zh)");
            return string;
        }
        if (kotlin.jvm.internal.k.a(str, "zh_HK")) {
            String string2 = contextA.getString(com.module.R.string.language_zh_HK);
            kotlin.jvm.internal.k.e(string2, "mContext.getString(com.m….R.string.language_zh_HK)");
            return string2;
        }
        if (kotlin.jvm.internal.k.a(str, "en")) {
            String string3 = contextA.getString(com.module.R.string.language_en);
            kotlin.jvm.internal.k.e(string3, "mContext.getString(com.m…ule.R.string.language_en)");
            return string3;
        }
        if (kotlin.jvm.internal.k.a(str, "es")) {
            String string4 = contextA.getString(com.module.R.string.language_es);
            kotlin.jvm.internal.k.e(string4, "mContext.getString(com.m…ule.R.string.language_es)");
            return string4;
        }
        if (kotlin.jvm.internal.k.a(str, "hi")) {
            String string5 = contextA.getString(com.module.R.string.language_hi);
            kotlin.jvm.internal.k.e(string5, "mContext.getString(com.m…ule.R.string.language_hi)");
            return string5;
        }
        if (kotlin.jvm.internal.k.a(str, "pt")) {
            String string6 = contextA.getString(com.module.R.string.language_pt);
            kotlin.jvm.internal.k.e(string6, "mContext.getString(com.m…ule.R.string.language_pt)");
            return string6;
        }
        if (kotlin.jvm.internal.k.a(str, "ms")) {
            String string7 = contextA.getString(com.module.R.string.language_ms);
            kotlin.jvm.internal.k.e(string7, "mContext.getString(com.m…ule.R.string.language_ms)");
            return string7;
        }
        if (kotlin.jvm.internal.k.a(str, "fr")) {
            String string8 = contextA.getString(com.module.R.string.language_fr);
            kotlin.jvm.internal.k.e(string8, "mContext.getString(com.m…ule.R.string.language_fr)");
            return string8;
        }
        if (kotlin.jvm.internal.k.a(str, "chi")) {
            String string9 = contextA.getString(com.module.R.string.audio_zh);
            kotlin.jvm.internal.k.e(string9, "mContext.getString(com.module.R.string.audio_zh)");
            return string9;
        }
        if (kotlin.jvm.internal.k.a(str, "por")) {
            String string10 = contextA.getString(com.module.R.string.language_pt);
            kotlin.jvm.internal.k.e(string10, "mContext.getString(com.m…ule.R.string.language_pt)");
            return string10;
        }
        if (kotlin.jvm.internal.k.a(str, "eng")) {
            String string11 = contextA.getString(com.module.R.string.language_en);
            kotlin.jvm.internal.k.e(string11, "mContext.getString(com.m…ule.R.string.language_en)");
            return string11;
        }
        if (kotlin.jvm.internal.k.a(str, "spa")) {
            String string12 = contextA.getString(com.module.R.string.language_es);
            kotlin.jvm.internal.k.e(string12, "mContext.getString(com.m…ule.R.string.language_es)");
            return string12;
        }
        if (kotlin.jvm.internal.k.a(str, "fre")) {
            String string13 = contextA.getString(com.module.R.string.language_fr);
            kotlin.jvm.internal.k.e(string13, "mContext.getString(com.m…ule.R.string.language_fr)");
            return string13;
        }
        if (kotlin.jvm.internal.k.a(str, "ara")) {
            String string14 = contextA.getString(com.module.R.string.audio_ara);
            kotlin.jvm.internal.k.e(string14, "mContext.getString(com.module.R.string.audio_ara)");
            return string14;
        }
        if (kotlin.jvm.internal.k.a(str, "ita")) {
            String string15 = contextA.getString(com.module.R.string.audio_ita);
            kotlin.jvm.internal.k.e(string15, "mContext.getString(com.module.R.string.audio_ita)");
            return string15;
        }
        if (kotlin.jvm.internal.k.a(str, "dut")) {
            String string16 = contextA.getString(com.module.R.string.audio_dut);
            kotlin.jvm.internal.k.e(string16, "mContext.getString(com.module.R.string.audio_dut)");
            return string16;
        }
        if (kotlin.jvm.internal.k.a(str, "ger")) {
            String string17 = contextA.getString(com.module.R.string.audio_ger);
            kotlin.jvm.internal.k.e(string17, "mContext.getString(com.module.R.string.audio_ger)");
            return string17;
        }
        if (kotlin.jvm.internal.k.a(str, "heb")) {
            String string18 = contextA.getString(com.module.R.string.audio_heb);
            kotlin.jvm.internal.k.e(string18, "mContext.getString(com.module.R.string.audio_heb)");
            return string18;
        }
        if (kotlin.jvm.internal.k.a(str, "jpn")) {
            String string19 = contextA.getString(com.module.R.string.audio_jpn);
            kotlin.jvm.internal.k.e(string19, "mContext.getString(com.module.R.string.audio_jpn)");
            return string19;
        }
        int i = com.module.R.string.language_null;
        if (kotlin.jvm.internal.k.a(str, contextA.getString(i))) {
            String string20 = contextA.getString(i);
            kotlin.jvm.internal.k.e(string20, "mContext.getString(com.m…e.R.string.language_null)");
            return string20;
        }
        String string21 = contextA.getString(com.module.R.string.audio_default);
        kotlin.jvm.internal.k.e(string21, "{\n                mConte…io_default)\n            }");
        return string21;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: q, reason: from bridge method before code generation */
    public void e(final c9.g gVar, final SubTitleItemData subTitleItemData) {
        kotlin.jvm.internal.k.f(gVar, "holder");
        kotlin.jvm.internal.k.f(subTitleItemData, "bean");
        ((RecyclerView.f0) gVar).itemView.setSelected(this.h == gVar.getAdapterPosition());
        TextView textView = (TextView) gVar.a(R.id.tvName);
        if (((RecyclerView.f0) gVar).itemView.isSelected()) {
            ((ImageView) gVar.a(R.id.ivIcon)).setVisibility(0);
        } else {
            ((ImageView) gVar.a(R.id.ivIcon)).setVisibility(8);
        }
        String language = subTitleItemData.getLanguage();
        if (language == null) {
            language = "";
        }
        textView.setText(s(language));
        ((RecyclerView.f0) gVar).itemView.setOnClickListener(new View.OnClickListener() { // from class: mc.m1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                n1.r(gVar, subTitleItemData, this, view);
            }
        });
    }

    public final void t(String str) {
        kotlin.jvm.internal.k.f(str, "<set-?>");
        this.e = str;
    }

    public final void u(String str) {
        kotlin.jvm.internal.k.f(str, "<set-?>");
        this.f = str;
    }

    public final void v(ee.p<? super Integer, ? super String, td.t> pVar) {
        this.g = pVar;
    }

    public final void w(int i) {
        this.h = i;
    }
}
