package mc;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import core.request.result.AssetList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class h extends RecyclerView.f0 {
    public void a(i iVar, Context context, List<AssetList> list, int i) {
        kotlin.jvm.internal.k.f(iVar, "adapter");
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(list, "assetList");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(View view) {
        super(view);
        kotlin.jvm.internal.k.f(view, "itemView");
    }
}
