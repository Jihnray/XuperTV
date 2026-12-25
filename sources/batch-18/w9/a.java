package w9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.module.R;
import kotlin.jvm.internal.k;
import v9.b;
import v9.d;
import v9.e;
import v9.g;
import v9.h;
import v9.j;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a {
    public static final a a = new a();

    private a() {
    }

    public final b a(ViewGroup viewGroup, int i, int i2) {
        k.f(viewGroup, "parent");
        switch (i) {
            case 0:
                View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.layout_item_type_selection, viewGroup, false);
                k.e(viewInflate, "from(parent.context).inf…selection, parent, false)");
                return new j(viewInflate);
            case 1:
                View viewInflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.layout_item_type_subtitle, viewGroup, false);
                k.e(viewInflate2, "from(parent.context).inf…_subtitle, parent, false)");
                return new v9.k(viewInflate2);
            case 2:
                View viewInflate3 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.layout_item_type_subtitle, viewGroup, false);
                k.e(viewInflate3, "from(parent.context).inf…_subtitle, parent, false)");
                return new d(viewInflate3, (RecyclerView) viewGroup);
            case 3:
                View viewInflate4 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.layout_item_type_quality, viewGroup, false);
                k.e(viewInflate4, "from(parent.context).inf…e_quality, parent, false)");
                return new g(viewInflate4, (RecyclerView) viewGroup);
            case 4:
                View viewInflate5 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.layout_item_type_subtitle, viewGroup, false);
                k.e(viewInflate5, "from(parent.context).inf…_subtitle, parent, false)");
                return new h(viewInflate5);
            case 5:
                View viewInflate6 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.layout_item_type_player, viewGroup, false);
                k.e(viewInflate6, "from(parent.context).inf…pe_player, parent, false)");
                return new e(viewInflate6, i2);
            case 6:
                View viewInflate7 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.layout_item_type_subtitle, viewGroup, false);
                k.e(viewInflate7, "from(parent.context).inf…_subtitle, parent, false)");
                return new v9.a(viewInflate7);
            default:
                View viewInflate8 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.layout_item_type_subtitle, viewGroup, false);
                k.e(viewInflate8, "from(parent.context).inf…_subtitle, parent, false)");
                return new v9.a(viewInflate8);
        }
    }
}
