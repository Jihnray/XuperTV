package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class a1 implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Notification.Builder f1147b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m.e f1148c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RemoteViews f1149d;
    private RemoteViews e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<Bundle> f1150f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Bundle f1151g = new Bundle();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f1152h;
    private RemoteViews i;

    private void h(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults = notification.defaults & (-2) & (-3);
    }

    private void b(m.a aVar) {
        int i = Build.VERSION.SDK_INT;
        if (i < 20) {
            this.f1150f.add(b1.e(this.f1147b, aVar));
            return;
        }
        IconCompat iconCompatE = aVar.e();
        Notification.Action.Builder builder = i >= 23 ? new Notification.Action.Builder(iconCompatE != null ? iconCompatE.p() : null, aVar.i(), aVar.a()) : new Notification.Action.Builder(iconCompatE != null ? iconCompatE.e() : 0, aVar.i(), aVar.a());
        if (aVar.f() != null) {
            for (RemoteInput remoteInput : k1.b(aVar.f())) {
                builder.addRemoteInput(remoteInput);
            }
        }
        Bundle bundle = aVar.d() != null ? new Bundle(aVar.d()) : new Bundle();
        bundle.putBoolean("android.support.allowGeneratedReplies", aVar.b());
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 24) {
            builder.setAllowGeneratedReplies(aVar.b());
        }
        bundle.putInt("android.support.action.semanticAction", aVar.g());
        if (i2 >= 28) {
            builder.setSemanticAction(aVar.g());
        }
        if (i2 >= 29) {
            builder.setContextual(aVar.j());
        }
        bundle.putBoolean("android.support.action.showsUserInterface", aVar.h());
        builder.addExtras(bundle);
        this.f1147b.addAction(builder.build());
    }

    private static List<String> e(List<String> list, List<String> list2) {
        if (list == null) {
            return list2;
        }
        if (list2 == null) {
            return list;
        }
        l.b bVar = new l.b(list.size() + list2.size());
        bVar.addAll(list);
        bVar.addAll(list2);
        return new ArrayList(bVar);
    }

    private static List<String> g(List<j1> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<j1> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().g());
        }
        return arrayList;
    }

    @Override // androidx.core.app.l
    public Notification.Builder a() {
        return this.f1147b;
    }

    public Notification c() {
        Bundle bundleA;
        RemoteViews remoteViewsF;
        RemoteViews remoteViewsD;
        m.f fVar = this.f1148c.p;
        if (fVar != null) {
            fVar.b(this);
        }
        RemoteViews remoteViewsE = fVar != null ? fVar.e(this) : null;
        Notification notificationD = d();
        if (remoteViewsE != null) {
            notificationD.contentView = remoteViewsE;
        } else {
            RemoteViews remoteViews = this.f1148c.H;
            if (remoteViews != null) {
                notificationD.contentView = remoteViews;
            }
        }
        int i = Build.VERSION.SDK_INT;
        if (fVar != null && (remoteViewsD = fVar.d(this)) != null) {
            notificationD.bigContentView = remoteViewsD;
        }
        if (i >= 21 && fVar != null && (remoteViewsF = this.f1148c.p.f(this)) != null) {
            notificationD.headsUpContentView = remoteViewsF;
        }
        if (fVar != null && (bundleA = m.a(notificationD)) != null) {
            fVar.a(bundleA);
        }
        return notificationD;
    }

    protected Notification d() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            return this.f1147b.build();
        }
        if (i >= 24) {
            Notification notificationBuild = this.f1147b.build();
            if (this.f1152h != 0) {
                if (notificationBuild.getGroup() != null && (notificationBuild.flags & 512) != 0 && this.f1152h == 2) {
                    h(notificationBuild);
                }
                if (notificationBuild.getGroup() != null && (notificationBuild.flags & 512) == 0 && this.f1152h == 1) {
                    h(notificationBuild);
                }
            }
            return notificationBuild;
        }
        if (i >= 21) {
            this.f1147b.setExtras(this.f1151g);
            Notification notificationBuild2 = this.f1147b.build();
            RemoteViews remoteViews = this.f1149d;
            if (remoteViews != null) {
                notificationBuild2.contentView = remoteViews;
            }
            RemoteViews remoteViews2 = this.e;
            if (remoteViews2 != null) {
                notificationBuild2.bigContentView = remoteViews2;
            }
            RemoteViews remoteViews3 = this.i;
            if (remoteViews3 != null) {
                notificationBuild2.headsUpContentView = remoteViews3;
            }
            if (this.f1152h != 0) {
                if (notificationBuild2.getGroup() != null && (notificationBuild2.flags & 512) != 0 && this.f1152h == 2) {
                    h(notificationBuild2);
                }
                if (notificationBuild2.getGroup() != null && (notificationBuild2.flags & 512) == 0 && this.f1152h == 1) {
                    h(notificationBuild2);
                }
            }
            return notificationBuild2;
        }
        if (i < 20) {
            SparseArray<Bundle> sparseArrayA = b1.a(this.f1150f);
            if (sparseArrayA != null) {
                this.f1151g.putSparseParcelableArray("android.support.actionExtras", sparseArrayA);
            }
            this.f1147b.setExtras(this.f1151g);
            Notification notificationBuild3 = this.f1147b.build();
            RemoteViews remoteViews4 = this.f1149d;
            if (remoteViews4 != null) {
                notificationBuild3.contentView = remoteViews4;
            }
            RemoteViews remoteViews5 = this.e;
            if (remoteViews5 != null) {
                notificationBuild3.bigContentView = remoteViews5;
            }
            return notificationBuild3;
        }
        this.f1147b.setExtras(this.f1151g);
        Notification notificationBuild4 = this.f1147b.build();
        RemoteViews remoteViews6 = this.f1149d;
        if (remoteViews6 != null) {
            notificationBuild4.contentView = remoteViews6;
        }
        RemoteViews remoteViews7 = this.e;
        if (remoteViews7 != null) {
            notificationBuild4.bigContentView = remoteViews7;
        }
        if (this.f1152h != 0) {
            if (notificationBuild4.getGroup() != null && (notificationBuild4.flags & 512) != 0 && this.f1152h == 2) {
                h(notificationBuild4);
            }
            if (notificationBuild4.getGroup() != null && (notificationBuild4.flags & 512) == 0 && this.f1152h == 1) {
                h(notificationBuild4);
            }
        }
        return notificationBuild4;
    }

    Context f() {
        return this.f1146a;
    }

    a1(m.e eVar) {
        boolean z2;
        boolean z3;
        boolean z5;
        boolean z6;
        int i;
        Icon icon;
        List listE;
        List<String> listE2;
        this.f1148c = eVar;
        this.f1146a = eVar.f1193a;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 26) {
            this.f1147b = new Notification.Builder(eVar.f1193a, eVar.K);
        } else {
            this.f1147b = new Notification.Builder(eVar.f1193a);
        }
        Notification notification = eVar.R;
        Notification.Builder lights = this.f1147b.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, eVar.i).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS);
        if ((notification.flags & 2) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        Notification.Builder ongoing = lights.setOngoing(z2);
        if ((notification.flags & 8) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        Notification.Builder onlyAlertOnce = ongoing.setOnlyAlertOnce(z3);
        if ((notification.flags & 16) != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        Notification.Builder deleteIntent = onlyAlertOnce.setAutoCancel(z5).setDefaults(notification.defaults).setContentTitle(eVar.e).setContentText(eVar.f1197f).setContentInfo(eVar.k).setContentIntent(eVar.f1198g).setDeleteIntent(notification.deleteIntent);
        PendingIntent pendingIntent = eVar.f1199h;
        if ((notification.flags & 128) != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        deleteIntent.setFullScreenIntent(pendingIntent, z6).setLargeIcon(eVar.j).setNumber(eVar.f1200l).setProgress(eVar.f1203t, eVar.u, eVar.v);
        if (i2 < 21) {
            this.f1147b.setSound(notification.sound, notification.audioStreamType);
        }
        this.f1147b.setSubText(eVar.q).setUsesChronometer(eVar.f1201o).setPriority(eVar.m);
        Iterator<m.a> it = eVar.f1194b.iterator();
        while (it.hasNext()) {
            b(it.next());
        }
        Bundle bundle = eVar.D;
        if (bundle != null) {
            this.f1151g.putAll(bundle);
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 20) {
            if (eVar.f1205z) {
                this.f1151g.putBoolean("android.support.localOnly", true);
            }
            String str = eVar.w;
            if (str != null) {
                this.f1151g.putString("android.support.groupKey", str);
                if (eVar.x) {
                    this.f1151g.putBoolean("android.support.isGroupSummary", true);
                } else {
                    this.f1151g.putBoolean("android.support.useSideChannel", true);
                }
            }
            String str2 = eVar.f1204y;
            if (str2 != null) {
                this.f1151g.putString("android.support.sortKey", str2);
            }
        }
        this.f1149d = eVar.H;
        this.e = eVar.I;
        this.f1147b.setShowWhen(eVar.n);
        if (i3 < 21 && (listE2 = e(g(eVar.f1195c), eVar.U)) != null && !listE2.isEmpty()) {
            this.f1151g.putStringArray("android.people", (String[]) listE2.toArray(new String[listE2.size()]));
        }
        if (i3 >= 20) {
            this.f1147b.setLocalOnly(eVar.f1205z).setGroup(eVar.w).setGroupSummary(eVar.x).setSortKey(eVar.f1204y);
            this.f1152h = eVar.O;
        }
        if (i3 >= 21) {
            this.f1147b.setCategory(eVar.C).setColor(eVar.E).setVisibility(eVar.F).setPublicVersion(eVar.G).setSound(notification.sound, notification.audioAttributes);
            if (i3 < 28) {
                listE = e(g(eVar.f1195c), eVar.U);
            } else {
                listE = eVar.U;
            }
            if (listE != null && !listE.isEmpty()) {
                Iterator it2 = listE.iterator();
                while (it2.hasNext()) {
                    this.f1147b.addPerson((String) it2.next());
                }
            }
            this.i = eVar.J;
            if (eVar.f1196d.size() > 0) {
                Bundle bundle2 = eVar.c().getBundle("android.car.EXTENSIONS");
                bundle2 = bundle2 == null ? new Bundle() : bundle2;
                Bundle bundle3 = new Bundle(bundle2);
                Bundle bundle4 = new Bundle();
                for (int i4 = 0; i4 < eVar.f1196d.size(); i4++) {
                    bundle4.putBundle(Integer.toString(i4), b1.b(eVar.f1196d.get(i4)));
                }
                bundle2.putBundle("invisible_actions", bundle4);
                bundle3.putBundle("invisible_actions", bundle4);
                eVar.c().putBundle("android.car.EXTENSIONS", bundle2);
                this.f1151g.putBundle("android.car.EXTENSIONS", bundle3);
            }
        }
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 23 && (icon = eVar.T) != null) {
            this.f1147b.setSmallIcon(icon);
        }
        if (i5 >= 24) {
            this.f1147b.setExtras(eVar.D).setRemoteInputHistory(eVar.s);
            RemoteViews remoteViews = eVar.H;
            if (remoteViews != null) {
                this.f1147b.setCustomContentView(remoteViews);
            }
            RemoteViews remoteViews2 = eVar.I;
            if (remoteViews2 != null) {
                this.f1147b.setCustomBigContentView(remoteViews2);
            }
            RemoteViews remoteViews3 = eVar.J;
            if (remoteViews3 != null) {
                this.f1147b.setCustomHeadsUpContentView(remoteViews3);
            }
        }
        if (i5 >= 26) {
            this.f1147b.setBadgeIconType(eVar.L).setSettingsText(eVar.f1202r).setShortcutId(eVar.M).setTimeoutAfter(eVar.N).setGroupAlertBehavior(eVar.O);
            if (eVar.B) {
                this.f1147b.setColorized(eVar.A);
            }
            if (!TextUtils.isEmpty(eVar.K)) {
                this.f1147b.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (i5 >= 28) {
            Iterator<j1> it3 = eVar.f1195c.iterator();
            while (it3.hasNext()) {
                this.f1147b.addPerson(it3.next().h());
            }
        }
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 29) {
            this.f1147b.setAllowSystemGeneratedContextualActions(eVar.Q);
            this.f1147b.setBubbleMetadata(m.d.a(null));
        }
        if (t.a.c() && (i = eVar.P) != 0) {
            this.f1147b.setForegroundServiceBehavior(i);
        }
        if (eVar.S) {
            if (this.f1148c.x) {
                this.f1152h = 2;
            } else {
                this.f1152h = 1;
            }
            this.f1147b.setVibrate(null);
            this.f1147b.setSound(null);
            int i7 = notification.defaults & (-2) & (-3);
            notification.defaults = i7;
            this.f1147b.setDefaults(i7);
            if (i6 >= 26) {
                if (TextUtils.isEmpty(this.f1148c.w)) {
                    this.f1147b.setGroup("silent");
                }
                this.f1147b.setGroupAlertBehavior(this.f1152h);
            }
        }
    }
}
