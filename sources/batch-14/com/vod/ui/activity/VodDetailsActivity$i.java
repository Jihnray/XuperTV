package com.vod.ui.activity;

import android.content.Intent;
import ca.y;
import com.vod.R$string;
import core.request.result.ChildColumn;
import k9.d;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.w;
import mc.b2;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class VodDetailsActivity$i implements b2.a {
    final /* synthetic */ VodDetailsActivity a;

    static final class a extends l implements ee.l<Intent, Intent> {
        final /* synthetic */ w<Integer> e;
        final /* synthetic */ w<String> f;
        final /* synthetic */ w<String> g;
        final /* synthetic */ String h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(w<Integer> wVar, w<String> wVar2, w<String> wVar3, String str) {
            super(1);
            this.e = wVar;
            this.f = wVar2;
            this.g = wVar3;
            this.h = str;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Intent invoke(Intent intent) {
            k.f(intent, "intent");
            intent.putExtra("extra_parent_column_id", ((Number) this.e.a).intValue());
            intent.putExtra("extra_column_code", (String) this.f.a);
            intent.putExtra("extra_category_type", (String) this.g.a);
            intent.putExtra("extra_play_entrance", "detail");
            Intent intentPutExtra = intent.putExtra("extra_category_selected_alias", this.h);
            k.e(intentPutExtra, "intent.putExtra(VodCateg…RY_SELECTED_ALIAS, genre)");
            return intentPutExtra;
        }
    }

    VodDetailsActivity$i(VodDetailsActivity vodDetailsActivity) {
        this.a = vodDetailsActivity;
    }

    @Override // mc.b2.a
    public void a(String str, int i) {
        String code;
        String code2;
        k.f(str, "genre");
        w wVar = new w();
        w wVar2 = new w();
        w wVar3 = new w();
        String str2 = "";
        if (k.a(this.a.H, "0")) {
            o9.a aVar = o9.a.a;
            d dVar = d.a;
            Object objA = aVar.a(dVar.k());
            ChildColumn childColumn = objA instanceof ChildColumn ? (ChildColumn) objA : null;
            if (childColumn != null && (code2 = childColumn.getCode()) != null) {
                str2 = code2;
            }
            wVar.a = str2;
            wVar2.a = childColumn != null ? Integer.valueOf(childColumn.getId()) : null;
            wVar3.a = dVar.t();
        } else {
            o9.a aVar2 = o9.a.a;
            d dVar2 = d.a;
            Object objA2 = aVar2.a(dVar2.j());
            ChildColumn childColumn2 = objA2 instanceof ChildColumn ? (ChildColumn) objA2 : null;
            if (childColumn2 != null && (code = childColumn2.getCode()) != null) {
                str2 = code;
            }
            wVar.a = str2;
            wVar2.a = childColumn2 != null ? Integer.valueOf(childColumn2.getId()) : null;
            wVar3.a = dVar2.s();
        }
        if (wVar2.a == null || k.a(str, this.a.getString(R$string.unknown))) {
            return;
        }
        y.d(y.a, this.a.H4(), VodCategoryActivity.class, null, new a(wVar2, wVar, wVar3, str), 2, null);
    }
}
