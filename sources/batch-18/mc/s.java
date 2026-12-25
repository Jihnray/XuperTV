package mc;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.vod.R;
import com.vod.view.RadiusImageView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class s extends RecyclerView.f0 {
    private final RadiusImageView a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(View view) {
        super(view);
        kotlin.jvm.internal.k.f(view, "itemView");
        View viewFindViewById = view.findViewById(R.id.mPersonImg);
        kotlin.jvm.internal.k.e(viewFindViewById, "itemView.findViewById(R.id.mPersonImg)");
        this.a = (RadiusImageView) viewFindViewById;
    }

    public final RadiusImageView a() {
        return this.a;
    }
}
