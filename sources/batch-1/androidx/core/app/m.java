package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.core.R$dimen;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class m {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Bundle f1183a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private IconCompat f1184b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final k1[] f1185c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final k1[] f1186d;
        private boolean e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f1187f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f1188g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f1189h;

        @Deprecated
        public int i;
        public CharSequence j;
        public PendingIntent k;

        public a(int i, CharSequence charSequence, PendingIntent pendingIntent) {
            this(i != 0 ? IconCompat.c(null, "", i) : null, charSequence, pendingIntent);
        }

        public a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
            this(iconCompat, charSequence, pendingIntent, new Bundle(), null, null, true, 0, true, false);
        }

        public PendingIntent a() {
            return this.k;
        }

        public boolean b() {
            return this.e;
        }

        public k1[] c() {
            return this.f1186d;
        }

        public Bundle d() {
            return this.f1183a;
        }

        public IconCompat e() {
            int i;
            if (this.f1184b == null && (i = this.i) != 0) {
                this.f1184b = IconCompat.c(null, "", i);
            }
            return this.f1184b;
        }

        public k1[] f() {
            return this.f1185c;
        }

        public int g() {
            return this.f1188g;
        }

        public boolean h() {
            return this.f1187f;
        }

        public CharSequence i() {
            return this.j;
        }

        public boolean j() {
            return this.f1189h;
        }

        a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, k1[] k1VarArr, k1[] k1VarArr2, boolean z2, int i, boolean z3, boolean z5) {
            this.f1187f = true;
            this.f1184b = iconCompat;
            if (iconCompat != null && iconCompat.i() == 2) {
                this.i = iconCompat.e();
            }
            this.j = e.d(charSequence);
            this.k = pendingIntent;
            this.f1183a = bundle == null ? new Bundle() : bundle;
            this.f1185c = k1VarArr;
            this.f1186d = k1VarArr2;
            this.e = z2;
            this.f1188g = i;
            this.f1187f = z3;
            this.f1189h = z5;
        }
    }

    public static class b extends f {
        private Bitmap e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private IconCompat f1190f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f1191g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f1192h;

        @Override // androidx.core.app.m.f
        protected String c() {
            return "androidx.core.app.NotificationCompat$BigPictureStyle";
        }

        private static class a {
            static void a(Notification.BigPictureStyle bigPictureStyle, Bitmap bitmap) {
                bigPictureStyle.bigLargeIcon(bitmap);
            }

            static void b(Notification.BigPictureStyle bigPictureStyle, CharSequence charSequence) {
                bigPictureStyle.setSummaryText(charSequence);
            }
        }

        /* JADX INFO: renamed from: androidx.core.app.m$b$b, reason: collision with other inner class name */
        private static class C0017b {
            static void a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                bigPictureStyle.bigLargeIcon(icon);
            }
        }

        private static class c {
            static void a(Notification.BigPictureStyle bigPictureStyle, boolean z2) {
                bigPictureStyle.showBigPictureWhenCollapsed(z2);
            }
        }

        @Override // androidx.core.app.m.f
        public void b(l lVar) {
            int i = Build.VERSION.SDK_INT;
            Notification.BigPictureStyle bigPictureStyleBigPicture = new Notification.BigPictureStyle(lVar.a()).setBigContentTitle(this.f1207b).bigPicture(this.e);
            if (this.f1191g) {
                IconCompat iconCompat = this.f1190f;
                if (iconCompat == null) {
                    a.a(bigPictureStyleBigPicture, null);
                } else if (i >= 23) {
                    C0017b.a(bigPictureStyleBigPicture, this.f1190f.q(lVar instanceof a1 ? ((a1) lVar).f() : null));
                } else if (iconCompat.i() == 1) {
                    a.a(bigPictureStyleBigPicture, this.f1190f.d());
                } else {
                    a.a(bigPictureStyleBigPicture, null);
                }
            }
            if (this.f1209d) {
                a.b(bigPictureStyleBigPicture, this.f1208c);
            }
            if (i >= 31) {
                c.a(bigPictureStyleBigPicture, this.f1192h);
            }
        }

        public b h(Bitmap bitmap) {
            this.f1190f = bitmap == null ? null : IconCompat.b(bitmap);
            this.f1191g = true;
            return this;
        }

        public b i(Bitmap bitmap) {
            this.e = bitmap;
            return this;
        }
    }

    public static class c extends f {
        private CharSequence e;

        @Override // androidx.core.app.m.f
        protected String c() {
            return "androidx.core.app.NotificationCompat$BigTextStyle";
        }

        @Override // androidx.core.app.m.f
        public void b(l lVar) {
            Notification.BigTextStyle bigTextStyleBigText = new Notification.BigTextStyle(lVar.a()).setBigContentTitle(this.f1207b).bigText(this.e);
            if (this.f1209d) {
                bigTextStyleBigText.setSummaryText(this.f1208c);
            }
        }

        @Override // androidx.core.app.m.f
        public void a(Bundle bundle) {
            super.a(bundle);
            if (Build.VERSION.SDK_INT < 21) {
                bundle.putCharSequence("android.bigText", this.e);
            }
        }

        public c h(CharSequence charSequence) {
            this.e = e.d(charSequence);
            return this;
        }
    }

    public static final class d {
        public static Notification.BubbleMetadata a(d dVar) {
            return null;
        }
    }

    public static class e {
        boolean A;
        boolean B;
        String C;
        Bundle D;
        int E;
        int F;
        Notification G;
        RemoteViews H;
        RemoteViews I;
        RemoteViews J;
        String K;
        int L;
        String M;
        long N;
        int O;
        int P;
        boolean Q;
        Notification R;
        boolean S;
        Icon T;

        @Deprecated
        public ArrayList<String> U;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Context f1193a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ArrayList<a> f1194b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ArrayList<j1> f1195c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        ArrayList<a> f1196d;
        CharSequence e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        CharSequence f1197f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        PendingIntent f1198g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        PendingIntent f1199h;
        RemoteViews i;
        Bitmap j;
        CharSequence k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f1200l;
        int m;
        boolean n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        boolean f1201o;
        f p;
        CharSequence q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        CharSequence f1202r;
        CharSequence[] s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f1203t;
        int u;
        boolean v;
        String w;
        boolean x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        String f1204y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        boolean f1205z;

        public e(Context context, String str) {
            this.f1194b = new ArrayList<>();
            this.f1195c = new ArrayList<>();
            this.f1196d = new ArrayList<>();
            this.n = true;
            this.f1205z = false;
            this.E = 0;
            this.F = 0;
            this.L = 0;
            this.O = 0;
            this.P = 0;
            Notification notification = new Notification();
            this.R = notification;
            this.f1193a = context;
            this.K = str;
            notification.when = System.currentTimeMillis();
            this.R.audioStreamType = -1;
            this.m = 0;
            this.U = new ArrayList<>();
            this.Q = true;
        }

        protected static CharSequence d(CharSequence charSequence) {
            return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
        }

        private Bitmap e(Bitmap bitmap) {
            if (bitmap == null || Build.VERSION.SDK_INT >= 27) {
                return bitmap;
            }
            Resources resources = this.f1193a.getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(R$dimen.compat_notification_large_icon_max_width);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(R$dimen.compat_notification_large_icon_max_height);
            if (bitmap.getWidth() <= dimensionPixelSize && bitmap.getHeight() <= dimensionPixelSize2) {
                return bitmap;
            }
            double d2 = dimensionPixelSize;
            double dMax = Math.max(1, bitmap.getWidth());
            Double.isNaN(d2);
            Double.isNaN(dMax);
            double d3 = d2 / dMax;
            double d4 = dimensionPixelSize2;
            double dMax2 = Math.max(1, bitmap.getHeight());
            Double.isNaN(d4);
            Double.isNaN(dMax2);
            double dMin = Math.min(d3, d4 / dMax2);
            double width = bitmap.getWidth();
            Double.isNaN(width);
            int iCeil = (int) Math.ceil(width * dMin);
            double height = bitmap.getHeight();
            Double.isNaN(height);
            return Bitmap.createScaledBitmap(bitmap, iCeil, (int) Math.ceil(height * dMin), true);
        }

        private void n(int i, boolean z2) {
            if (z2) {
                Notification notification = this.R;
                notification.flags = i | notification.flags;
            } else {
                Notification notification2 = this.R;
                notification2.flags = (i ^ (-1)) & notification2.flags;
            }
        }

        public e A(long j) {
            this.R.when = j;
            return this;
        }

        public e a(int i, CharSequence charSequence, PendingIntent pendingIntent) {
            this.f1194b.add(new a(i, charSequence, pendingIntent));
            return this;
        }

        public Notification b() {
            return new a1(this).c();
        }

        public Bundle c() {
            if (this.D == null) {
                this.D = new Bundle();
            }
            return this.D;
        }

        public e f(boolean z2) {
            n(16, z2);
            return this;
        }

        public e g(String str) {
            this.K = str;
            return this;
        }

        public e h(int i) {
            this.E = i;
            return this;
        }

        public e i(PendingIntent pendingIntent) {
            this.f1198g = pendingIntent;
            return this;
        }

        public e l(int i) {
            Notification notification = this.R;
            notification.defaults = i;
            if ((i & 4) != 0) {
                notification.flags |= 1;
            }
            return this;
        }

        public e m(PendingIntent pendingIntent) {
            this.R.deleteIntent = pendingIntent;
            return this;
        }

        public e p(int i, int i2, int i3) {
            Notification notification = this.R;
            notification.ledARGB = i;
            notification.ledOnMS = i2;
            notification.ledOffMS = i3;
            notification.flags = ((i2 == 0 || i3 == 0) ? 0 : 1) | (notification.flags & (-2));
            return this;
        }

        public e q(boolean z2) {
            this.f1205z = z2;
            return this;
        }

        public e r(int i) {
            this.f1200l = i;
            return this;
        }

        public e s(int i) {
            this.m = i;
            return this;
        }

        public e t(boolean z2) {
            this.n = z2;
            return this;
        }

        public e u(int i) {
            this.R.icon = i;
            return this;
        }

        public e v(Uri uri) {
            Notification notification = this.R;
            notification.sound = uri;
            notification.audioStreamType = -1;
            if (Build.VERSION.SDK_INT >= 21) {
                notification.audioAttributes = new AudioAttributes.Builder().setContentType(4).setUsage(5).build();
            }
            return this;
        }

        public e w(f fVar) {
            if (this.p != fVar) {
                this.p = fVar;
                if (fVar != null) {
                    fVar.g(this);
                }
            }
            return this;
        }

        public e x(CharSequence charSequence) {
            this.R.tickerText = d(charSequence);
            return this;
        }

        public e y(long[] jArr) {
            this.R.vibrate = jArr;
            return this;
        }

        public e z(int i) {
            this.F = i;
            return this;
        }

        public e j(CharSequence charSequence) {
            this.f1197f = d(charSequence);
            return this;
        }

        public e k(CharSequence charSequence) {
            this.e = d(charSequence);
            return this;
        }

        public e o(Bitmap bitmap) {
            this.j = e(bitmap);
            return this;
        }

        @Deprecated
        public e(Context context) {
            this(context, null);
        }
    }

    public static abstract class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected e f1206a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        CharSequence f1207b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        CharSequence f1208c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f1209d = false;

        public abstract void b(l lVar);

        protected abstract String c();

        public RemoteViews d(l lVar) {
            return null;
        }

        public RemoteViews e(l lVar) {
            return null;
        }

        public RemoteViews f(l lVar) {
            return null;
        }

        public void a(Bundle bundle) {
            if (this.f1209d) {
                bundle.putCharSequence("android.summaryText", this.f1208c);
            }
            CharSequence charSequence = this.f1207b;
            if (charSequence != null) {
                bundle.putCharSequence("android.title.big", charSequence);
            }
            String strC = c();
            if (strC != null) {
                bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", strC);
            }
        }

        public void g(e eVar) {
            if (this.f1206a != eVar) {
                this.f1206a = eVar;
                if (eVar != null) {
                    eVar.w(this);
                }
            }
        }
    }

    public static Bundle a(Notification notification) {
        return notification.extras;
    }
}
