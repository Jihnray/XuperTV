package q7;

import android.content.Context;
import android.widget.ImageView;
import ca.c0;
import com.bumptech.glide.c;
import com.bumptech.glide.l;
import com.live.R;
import core.request.result.ShelveMatch;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b {
    public static final b a = new b();
    private static final ShelveMatch b = new ShelveMatch(null, "all", null, null, null);

    private b() {
    }

    public final void a(Context context, ImageView imageView, String str) {
        k.f(context, "context");
        k.f(imageView, "logoView");
        if (wa.b.c(str)) {
            imageView.setImageResource(R.drawable.ic_match_logo_default);
            return;
        }
        l lVarU = c.u(context.getApplicationContext());
        k.e(lVarU, "with(context.applicationContext)");
        com.bumptech.glide.k kVarL = c0.l(lVarU, str, false, 2, null);
        int i = R.drawable.ic_match_logo_default;
        ((com.bumptech.glide.k) ((com.bumptech.glide.k) kVarL.i(i)).c0(i)).B0(new n9.b(imageView));
    }

    public final void b(Context context, ImageView imageView, String str) {
        k.f(context, "context");
        k.f(imageView, "logoView");
        if (wa.b.c(str)) {
            imageView.setImageResource(R.drawable.ic_match_play_off_default);
            return;
        }
        l lVarU = c.u(context.getApplicationContext());
        k.e(lVarU, "with(context.applicationContext)");
        com.bumptech.glide.k kVarL = c0.l(lVarU, str, false, 2, null);
        int i = R.drawable.ic_match_logo_default;
        ((com.bumptech.glide.k) ((com.bumptech.glide.k) kVarL.i(i)).c0(i)).B0(new n9.b(imageView));
    }

    public final void c(Context context, ImageView imageView, String str) {
        k.f(context, "context");
        k.f(imageView, "logoView");
        if (wa.b.c(str)) {
            imageView.setImageResource(R.drawable.ic_match_logo_default);
            return;
        }
        l lVarU = c.u(context.getApplicationContext());
        k.e(lVarU, "with(context.applicationContext)");
        com.bumptech.glide.k kVarL = c0.l(lVarU, str, false, 2, null);
        int i = R.drawable.ic_match_logo_default;
        ((com.bumptech.glide.k) ((com.bumptech.glide.k) kVarL.i(i)).c0(i)).B0(new n9.b(imageView));
    }
}
