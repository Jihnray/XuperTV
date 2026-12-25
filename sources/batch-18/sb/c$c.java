package sb;

import android.app.Activity;
import android.content.ClipData;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.therouter.router.RouteItem;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class c$c extends l implements ee.l<RouteItem, t> {
    final /* synthetic */ c e;
    final /* synthetic */ Context f;
    final /* synthetic */ Fragment g;
    final /* synthetic */ int h;
    final /* synthetic */ wb.b i;

    static final class a extends l implements ee.l<Activity, t> {
        final /* synthetic */ RouteItem e;
        final /* synthetic */ wb.b f;
        final /* synthetic */ c g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(RouteItem routeItem, wb.b bVar, c cVar) {
            super(1);
            this.e = routeItem;
            this.f = bVar;
            this.g = cVar;
        }

        public final void b(Activity activity) {
            k.f(activity, "it");
            if (k.a(activity.getClass().getName(), this.e.getClassName())) {
                this.f.a(this.g, activity);
                if (TextUtils.isEmpty(this.e.getAction())) {
                    return;
                }
                ob.i.d(this.e.getAction()).v("therouter_object_navigator", this.g).v("therouter_object_current_activity", activity).f(activity);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Activity) obj);
            return t.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    c$c(c cVar, Context context, Fragment fragment, int i, wb.b bVar) {
        super(1);
        this.e = cVar;
        this.f = context;
        this.g = fragment;
        this.h = i;
        this.i = bVar;
    }

    public final void b(RouteItem routeItem) {
        k.f(routeItem, "routeItem");
        Intent intentG = this.e.g();
        if (intentG == null) {
            intentG = new Intent();
        }
        Uri uriB = c.b(this.e);
        if (uriB != null) {
            intentG.setData(uriB);
        }
        ClipData clipDataA = c.a(this.e);
        if (clipDataA != null) {
            intentG.setClipData(clipDataA);
        }
        if (Build.VERSION.SDK_INT >= 29 && c.c(this.e) != null) {
            intentG.setIdentifier(c.c(this.e));
        }
        Context context = this.f;
        k.c(context);
        intentG.setComponent(new ComponentName(context.getPackageName(), routeItem.getClassName()));
        if (!(this.f instanceof Activity) && this.g == null) {
            intentG.addFlags(268435456);
        }
        ob.k.a.a(routeItem.getClassName(), new a(routeItem, this.i, this.e));
        intentG.putExtra("therouter_action", routeItem.getAction());
        intentG.putExtra("therouter_path", this.e.i());
        intentG.putExtra("therouter_description", routeItem.getDescription());
        Bundle extras = routeItem.getExtras();
        Bundle bundle = extras.getBundle("therouter_bundle");
        if (bundle != null) {
            extras.remove("therouter_bundle");
            intentG.putExtra("therouter_bundle", bundle);
        }
        intentG.putExtras(extras);
        intentG.addFlags(routeItem.getExtras().getInt("therouter_intent_flags"));
        if (this.h == -1008600) {
            if (this.g != null) {
                ob.j.d("Navigator::navigation", "fragment.startActivity " + routeItem.getClassName(), null, 4, null);
                this.g.g9(intentG, c.d(this.e));
            } else {
                ob.j.d("Navigator::navigation", "startActivity " + routeItem.getClassName(), null, 4, null);
                this.f.startActivity(intentG, c.d(this.e));
            }
            int i = routeItem.getExtras().getInt("therouter_intent_animation_in");
            int i2 = routeItem.getExtras().getInt("therouter_intent_animation_out");
            if (i != 0 || i2 != 0) {
                if (this.f instanceof Activity) {
                    ob.j.d("Navigator::navigation", "overridePendingTransition " + routeItem.getClassName(), null, 4, null);
                    ((Activity) this.f).overridePendingTransition(routeItem.getExtras().getInt("therouter_intent_animation_in"), routeItem.getExtras().getInt("therouter_intent_animation_out"));
                } else if (ob.i.o()) {
                    throw new RuntimeException("TheRouter::Navigator context is not Activity, ignore animation");
                }
            }
        } else if (this.g != null) {
            ob.j.d("Navigator::navigation", "fragment.startActivityForResult " + routeItem.getClassName(), null, 4, null);
            this.g.h9(intentG, this.h, c.d(this.e));
        } else if (this.f instanceof Activity) {
            ob.j.d("Navigator::navigation", "startActivityForResult " + routeItem.getClassName(), null, 4, null);
            ((Activity) this.f).startActivityForResult(intentG, this.h, c.d(this.e));
        } else {
            if (ob.i.o()) {
                throw new RuntimeException("TheRouter::Navigator context is not Activity or Fragment");
            }
            this.f.startActivity(intentG, c.d(this.e));
        }
        qb.e.b(new qb.b(this.e.i()));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        b((RouteItem) obj);
        return t.a;
    }
}
