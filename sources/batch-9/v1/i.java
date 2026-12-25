package v1;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i {
    private static volatile boolean a = true;

    public static Drawable b(Context context, Context context2, int i) {
        return c(context, context2, i, null);
    }

    private static Drawable c(Context context, Context context2, int i, Resources.Theme theme) {
        try {
            if (a) {
                return e(context2, i, theme);
            }
        } catch (Resources.NotFoundException unused) {
        } catch (IllegalStateException e) {
            if (context.getPackageName().equals(context2.getPackageName())) {
                throw e;
            }
            return androidx.core.content.a.f(context2, i);
        } catch (NoClassDefFoundError unused2) {
            a = false;
        }
        if (theme == null) {
            theme = context2.getTheme();
        }
        return d(context2, i, theme);
    }

    private static Drawable e(Context context, int i, Resources.Theme theme) {
        if (theme != null && Build.VERSION.SDK_INT >= 21) {
            g.d dVar = new g.d(context, theme);
            dVar.a(q1.f.a(theme).getConfiguration());
            context = dVar;
        }
        return e.b.d(context, i);
    }

    public static Drawable a(Context context, int i, Resources.Theme theme) {
        return c(context, context, i, theme);
    }

    private static Drawable d(Context context, int i, Resources.Theme theme) {
        return o.i.d(context.getResources(), i, theme);
    }
}
