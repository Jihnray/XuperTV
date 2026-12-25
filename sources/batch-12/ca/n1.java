package ca;

import com.module.event.TimeChangedEvent;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class n1 implements Runnable {
    private final SimpleDateFormat a = new SimpleDateFormat("dd/MM/yyyy HH:mm E", Locale.getDefault());
    private final Object b = new Object();
    private Future<?> c;

    public static final class a {
        private final long a;
        private final long b;
        private final String c;
        private final String d;
        private final String e;

        public a(long j, long j2, String str, String str2, String str3) {
            kotlin.jvm.internal.k.f(str, "date");
            kotlin.jvm.internal.k.f(str2, "time");
            kotlin.jvm.internal.k.f(str3, "weekDay");
            this.a = j;
            this.b = j2;
            this.c = str;
            this.d = str2;
            this.e = str3;
        }

        public final long a() {
            return this.b;
        }

        public String toString() {
            return "TimeInfo(delaySecond=" + this.a + ", currentTimeMills=" + this.b + ", date='" + this.c + "', time='" + this.d + "', weekDay='" + this.e + "')";
        }
    }

    public final void a() {
        synchronized (this.b) {
            Future<?> future = this.c;
            if (future != null && !future.isDone() && !future.isCancelled()) {
                future.cancel(true);
            }
            this.c = null;
            this.c = v2.g.d().schedule(this, 0L, TimeUnit.MILLISECONDS);
            td.t tVar = td.t.a;
        }
    }

    public final void b() {
        synchronized (this.b) {
            Future<?> future = this.c;
            if (future != null && !future.isDone() && !future.isCancelled()) {
                future.cancel(true);
            }
            this.c = null;
            td.t tVar = td.t.a;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = 60000;
        long j2 = j - (jCurrentTimeMillis % j);
        String str = this.a.format(new Date(jCurrentTimeMillis));
        kotlin.jvm.internal.k.e(str, "formatDate");
        String strSubstring = str.substring(0, 10);
        kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        String strSubstring2 = str.substring(11, 16);
        kotlin.jvm.internal.k.e(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
        String strSubstring3 = str.substring(17);
        kotlin.jvm.internal.k.e(strSubstring3, "this as java.lang.String).substring(startIndex)");
        a aVar = new a(j2, jCurrentTimeMillis, strSubstring, strSubstring2, strSubstring3);
        synchronized (this.b) {
            this.c = v2.g.d().schedule(this, j2, TimeUnit.MILLISECONDS);
            td.t tVar = td.t.a;
        }
        re.c.d().m(new TimeChangedEvent(aVar));
    }
}
