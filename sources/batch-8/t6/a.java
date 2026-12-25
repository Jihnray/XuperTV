package t6;

import android.view.View;
import com.interactive.brasiliptv.ui.activity.GuidePageActivity;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class a implements View.OnClickListener {
    public final /* synthetic */ GuidePageActivity.b a;
    public final /* synthetic */ int b;

    public /* synthetic */ a(GuidePageActivity.b bVar, int i) {
        this.a = bVar;
        this.b = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        GuidePageActivity.b.a(this.a, this.b, view);
    }
}
