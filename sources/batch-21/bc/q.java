package bc;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
import android.view.Surface;
import cc.f$a;
import com.titan.ranger.JniHandler;
import com.titan.ranger.JniHandler$a;
import com.titan.ranger.NativeJni;
import com.titan.ranger.Status;
import com.titan.ranger.bean.Env;
import com.titan.ranger.bean.Program;
import com.titan.ranger.bean.report.PlayError;
import com.titan.ranger.bean.report.PlayFile;
import com.titan.ranger.bean.report.PlayMedia;
import com.titan.ranger.bean.report.PlayProgram;
import com.titan.ranger.bean.report.SwitchPlayer;
import com.titan.thumbnail.PreviewUtil;
import com.titan.thumbnail.ThumbnailCallback;
import com.titan.thumbnail.ThumbnailRequest;
import com.titan.thumbnail.ThumbnailUtil;
import java.io.File;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import tv.danmaku.ijk.media.player.AndroidMediaPlayer;
import tv.danmaku.ijk.media.player.ExoMediaPlayer;
import tv.danmaku.ijk.media.player.IMediaPlayer;
import tv.danmaku.ijk.media.player.IjkMediaMeta;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;
import tv.danmaku.ijk.media.player.MediaInfo;
import tv.danmaku.ijk.media.player.misc.IMediaFormat;
import tv.danmaku.ijk.media.player.misc.ITrackInfo;
import tv.danmaku.ijk.media.player.misc.IjkMediaFormat;
import tv.danmaku.ijk.media.player.widget.media.FileMediaDataSource;
import tv.danmaku.ijk.media.player.widget.media.MediaPlayerCompat;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class q {
    private final td.f A;
    private final ReadWriteLock B;
    private final Lock C;
    private final Lock D;
    private HashMap<String, String> E;
    private AtomicInteger F;
    private long G;
    private String H;
    private c I;
    private final ThumbnailCallback J;

    @SuppressLint({"HandlerLeak"})
    private final d K;
    private final String a;
    private boolean b;
    private boolean c;
    private boolean d;
    private boolean e;
    private boolean f;
    private long g;
    private boolean h;
    private int i;
    private int j;
    private String k;
    private zb.b l;
    private zb.c m;
    private IMediaPlayer n;
    private int o;
    private Context p;
    private cc.f q;
    private t r;
    private boolean s;
    private yb.b t;
    private yb.b u;
    private boolean v;
    private boolean w;
    private int x;
    private xb.c y;
    private s z;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[yb.b.values().length];
            try {
                iArr[yb.b.e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[yb.b.d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    public static final class b implements com.titan.ranger.d {
        final /* synthetic */ com.titan.ranger.d a;

        b(com.titan.ranger.d dVar) {
            this.a = dVar;
        }

        @Override // com.titan.ranger.d
        public void a(Status status) {
            com.titan.ranger.d dVar;
            if (status == null || (dVar = this.a) == null) {
                return;
            }
            dVar.a(status);
        }
    }

    public static final class c implements JniHandler$a {
        @Override // com.titan.ranger.JniHandler$a
        public int l(int i, String str, String str2, String str3) {
            kotlin.jvm.internal.k.f(str, "event");
            kotlin.jvm.internal.k.f(str2, "data");
            kotlin.jvm.internal.k.f(str3, "app_ctx");
            try {
                switch (str) {
                    case "play_file":
                        PlayFile playFile = (PlayFile) cc.c.a().fromJson(str2, PlayFile.class);
                        playFile.setTitan_ver(m0.l.c() + "-[" + NativeJni.d + ']');
                        zb.c cVarL = q.this.L();
                        if (cVarL != null) {
                            kotlin.jvm.internal.k.e(playFile, "playFile");
                            cVarL.b(i, str, playFile, str3);
                        }
                        break;
                    case "play_program":
                        PlayProgram playProgram = (PlayProgram) cc.c.a().fromJson(str2, PlayProgram.class);
                        playProgram.setTitan_ver(m0.l.c() + "-[" + NativeJni.d + ']');
                        zb.c cVarL2 = q.this.L();
                        if (cVarL2 != null) {
                            kotlin.jvm.internal.k.e(playProgram, "playProgram");
                            cVarL2.b(i, str, playProgram, str3);
                        }
                        break;
                    case "switch_player":
                        SwitchPlayer switchPlayer = (SwitchPlayer) cc.c.a().fromJson(str2, SwitchPlayer.class);
                        switchPlayer.setTitan_ver(m0.l.c() + "-[" + NativeJni.d + ']');
                        zb.c cVarL3 = q.this.L();
                        if (cVarL3 != null) {
                            kotlin.jvm.internal.k.e(switchPlayer, "swPlayer");
                            cVarL3.b(i, str, switchPlayer, str3);
                        }
                        break;
                    case "play_error":
                        PlayError playError = (PlayError) cc.c.a().fromJson(str2, PlayError.class);
                        playError.setTitan_ver(m0.l.c() + "-[" + NativeJni.d + ']');
                        zb.c cVarL4 = q.this.L();
                        if (cVarL4 != null) {
                            kotlin.jvm.internal.k.e(playError, "playError");
                            cVarL4.b(i, str, playError, str3);
                        }
                        break;
                    case "play_media":
                        PlayMedia playMedia = (PlayMedia) cc.c.a().fromJson(str2, PlayMedia.class);
                        playMedia.setTitan_ver(m0.l.c() + "-[" + NativeJni.d + ']');
                        zb.c cVarL5 = q.this.L();
                        if (cVarL5 != null) {
                            kotlin.jvm.internal.k.e(playMedia, "playMedia");
                            cVarL5.b(i, str, playMedia, str3);
                        }
                        break;
                    default:
                        return 22;
                }
                return 0;
            } catch (Exception e) {
                e.printStackTrace();
                return 0;
            }
        }

        c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(q qVar, Object obj, long j) {
            s sVar;
            s sVar2;
            s sVar3;
            kotlin.jvm.internal.k.f(qVar, "this$0");
            s sVar4 = qVar.z;
            if (sVar4 != null && sVar4.s()) {
                s sVar5 = qVar.z;
                if (sVar5 != null) {
                    sVar5.G((Status) obj);
                }
                if (j != 1000 || (sVar3 = qVar.z) == null) {
                    return;
                }
                sVar3.H(true);
                return;
            }
            s sVar6 = qVar.z;
            if (sVar6 != null && sVar6.t()) {
                qVar.g0((Status) obj);
                if (j == 1000 && (sVar2 = qVar.z) != null) {
                    sVar2.H(true);
                }
                qVar.V();
                return;
            }
            qVar.g0((Status) obj);
            if (j == 1000 && (sVar = qVar.z) != null) {
                sVar.H(true);
            }
            q.N0(qVar, "", false, 2, null);
        }

        @Override // com.titan.ranger.JniHandler$a
        public int k(String str, String str2, long j) {
            kotlin.jvm.internal.k.f(str, "name");
            kotlin.jvm.internal.k.f(str2, "path");
            zb.c cVarL = q.this.L();
            if (cVarL != null) {
                cVarL.k(str, str2, j);
            }
            if (!cc.g.b(str2)) {
                return 0;
            }
            q.this.E.put(str, str2);
            return 0;
        }

        @Override // com.titan.ranger.JniHandler$a
        public int m() {
            return q.this.o;
        }

        @Override // com.titan.ranger.JniHandler$a
        public int n(String str, String str2, int i) {
            String strD;
            kotlin.jvm.internal.k.f(str, "obj");
            kotlin.jvm.internal.k.f(str2, "action");
            zb.b bVarK = q.this.K();
            if (bVarK == null) {
                return 0;
            }
            int i2 = q.this.o;
            s sVar = q.this.z;
            if (sVar == null || (strD = sVar.d()) == null) {
                strD = "";
            }
            bVarK.f(i2, str, str2, i, strD);
            return 0;
        }

        @Override // com.titan.ranger.JniHandler$a
        public int o(int i, String str, final Object obj, final long j) {
            if (!cc.g.a(str) && obj != null && (obj instanceof Status)) {
                if (kotlin.jvm.internal.k.a(str, "media_prepared")) {
                    d dVar = q.this.K;
                    final q qVar = q.this;
                    dVar.post(new Runnable() { // from class: bc.r
                        @Override // java.lang.Runnable
                        public final void run() {
                            q.c.b(qVar, obj, j);
                        }
                    });
                    return 0;
                }
                if (kotlin.jvm.internal.k.a(str, "cast_prepared")) {
                    Status status = (Status) obj;
                    q.this.g0(status);
                    zb.c cVarL = q.this.L();
                    if (cVarL != null) {
                        cVarL.a(i, "cast_prepared", status, j);
                        return 0;
                    }
                    return 0;
                }
                zb.c cVarL2 = q.this.L();
                if (cVarL2 != null) {
                    kotlin.jvm.internal.k.c(str);
                    cVarL2.a(i, str, (Status) obj, j);
                    return 0;
                }
                return 0;
            }
            return 22;
        }
    }

    public static final class d extends Handler {
        d() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            zb.b bVarK;
            String strD;
            kotlin.jvm.internal.k.f(message, "msg");
            int i = message.what;
            if (i != 61699) {
                if (i != 61703) {
                    return;
                }
                q.this.P0();
                q.this.r0(0);
                q.this.K0(0);
                q.this.V();
                NativeJni.g().o(q.this.o, "onReplay", 0, 0, 0L, "");
                return;
            }
            s sVar = q.this.z;
            if (!kotlin.jvm.internal.k.a(sVar != null ? sVar.d() : null, "") && (bVarK = q.this.K()) != null) {
                int i2 = q.this.o;
                s sVar2 = q.this.z;
                bVarK.f(i2, "buffering", "none", 0, (sVar2 == null || (strD = sVar2.d()) == null) ? "" : strD);
            }
            s sVar3 = q.this.z;
            if (sVar3 == null) {
                return;
            }
            sVar3.w(false);
        }
    }

    static final class e extends kotlin.jvm.internal.l implements ee.a<bc.b> {
        public static final e e = new e();

        e() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final bc.b invoke() {
            return new bc.b();
        }
    }

    public static final class f implements com.titan.ranger.d {
        final /* synthetic */ kotlin.jvm.internal.v a;

        f(kotlin.jvm.internal.v vVar) {
            this.a = vVar;
        }

        @Override // com.titan.ranger.d
        public void a(Status status) {
            kotlin.jvm.internal.v vVar = this.a;
            kotlin.jvm.internal.k.c(status);
            vVar.a = status.getBuffer();
        }
    }

    static final class g extends kotlin.jvm.internal.l implements ee.a<String> {
        g() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final String invoke() {
            q qVar = q.this;
            qVar.g = qVar.F();
            q qVar2 = q.this;
            qVar2.h = qVar2.Z();
            return q.this.H;
        }
    }

    public static final class h implements f$a {
        h() {
        }

        @Override // cc.f$a
        public void a(String str) {
            zb.b bVarK;
            String strD;
            kotlin.jvm.internal.k.f(str, "programData");
            s sVar = q.this.z;
            if (!cc.g.b(sVar != null ? sVar.f() : null) || q.this.J() == null) {
                return;
            }
            q.this.b0();
            s sVar2 = q.this.z;
            String strD2 = sVar2 != null ? sVar2.d() : null;
            String str2 = "";
            if (kotlin.jvm.internal.k.a(strD2, "") || (bVarK = q.this.K()) == null) {
                return;
            }
            int i = q.this.o;
            long j = q.this.g;
            s sVar3 = q.this.z;
            if (sVar3 != null && (strD = sVar3.d()) != null) {
                str2 = strD;
            }
            bVarK.e(i, j, str2);
        }
    }

    public static final class i implements ThumbnailCallback {
        i() {
        }

        @Override // com.titan.thumbnail.ThumbnailCallback
        public void onBitmapPrepared(boolean z, Bitmap bitmap) {
            zb.b bVarK;
            String strD;
            String str = "";
            q.this.C.lock();
            try {
                s sVar = q.this.z;
                if (!kotlin.jvm.internal.k.a(sVar != null ? sVar.d() : null, "") && (bVarK = q.this.K()) != null) {
                    s sVar2 = q.this.z;
                    if (sVar2 != null && (strD = sVar2.d()) != null) {
                        str = strD;
                    }
                    bVarK.i(z, bitmap, str);
                }
            } finally {
                q.this.C.unlock();
            }
        }

        @Override // com.titan.thumbnail.ThumbnailCallback
        public void onGetThumbnail(boolean z) {
            zb.b bVarK;
            String strD;
            String str = "";
            q.this.C.lock();
            try {
                s sVar = q.this.z;
                if (!kotlin.jvm.internal.k.a(sVar != null ? sVar.d() : null, "") && (bVarK = q.this.K()) != null) {
                    s sVar2 = q.this.z;
                    if (sVar2 != null && (strD = sVar2.d()) != null) {
                        str = strD;
                    }
                    bVarK.l(z, str);
                }
            } finally {
                q.this.C.unlock();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:103:0x015d */
    /* JADX WARN: Code duplicated, block: B:104:0x0161 */
    /* JADX WARN: Code duplicated, block: B:106:0x0165 */
    /* JADX WARN: Code duplicated, block: B:109:0x0170 */
    /* JADX WARN: Code duplicated, block: B:112:0x0175 */
    /* JADX WARN: Code duplicated, block: B:114:0x0179 */
    /* JADX WARN: Code duplicated, block: B:117:0x0188 */
    /* JADX WARN: Code duplicated, block: B:120:0x0194 */
    /* JADX WARN: Code duplicated, block: B:121:0x0199 */
    /* JADX WARN: Code duplicated, block: B:124:0x019d */
    /* JADX WARN: Code duplicated, block: B:125:0x01a1 */
    /* JADX WARN: Code duplicated, block: B:75:0x0110 */
    /* JADX WARN: Code duplicated, block: B:77:0x0114 */
    /* JADX WARN: Code duplicated, block: B:78:0x0119 */
    /* JADX WARN: Code duplicated, block: B:81:0x011f */
    /* JADX WARN: Code duplicated, block: B:86:0x012e */
    /* JADX WARN: Code duplicated, block: B:89:0x0135 */
    /* JADX WARN: Code duplicated, block: B:94:0x0140 */
    /* JADX WARN: Code duplicated, block: B:96:0x0143 */
    /* JADX WARN: Code duplicated, block: B:98:0x0147 */
    /* JADX WARN: Code duplicated, block: B:99:0x0150 */
    public static final boolean B0(q qVar, IMediaPlayer iMediaPlayer, int i2, int i3) {
        zb.b bVar;
        String strD;
        s sVar;
        long j;
        s sVar2;
        long start;
        long jLongValue;
        s sVar3;
        Long lValueOf;
        s sVar4;
        Program programG;
        Program programG2;
        Program programG3;
        s sVar5;
        String buss;
        s sVar6;
        s sVar7;
        Long lValueOf2;
        s sVar8;
        Program programG4;
        String strD2;
        Program programG5;
        zb.b bVar2;
        String strD3;
        kotlin.jvm.internal.k.f(qVar, "this$0");
        if (i2 == 701 && qVar.c) {
            NativeJni.g().o(qVar.o, "onInfo", i2, i3, 1L, "");
        } else {
            NativeJni.g().o(qVar.o, "onInfo", i2, i3, 0L, "");
        }
        if (i2 == 3) {
            qVar.a0("start");
            if (qVar.t == yb.b.d) {
                s sVar9 = qVar.z;
                if ((sVar9 != null ? sVar9.i() : 0L) <= 0) {
                    sVar = qVar.z;
                    if (sVar != null) {
                        j = sVar.j();
                    } else {
                        j = -1;
                    }
                    if (j < 0) {
                        sVar2 = qVar.z;
                        if (sVar2 != null || (programG3 = sVar2.g()) == null) {
                            start = 0;
                        } else {
                            start = programG3.getStart();
                        }
                        if (start > 0) {
                            sVar3 = qVar.z;
                            if (sVar3 != null || (programG2 = sVar3.g()) == null) {
                                lValueOf = null;
                            } else {
                                lValueOf = Long.valueOf(programG2.getStart());
                            }
                            kotlin.jvm.internal.k.c(lValueOf);
                            jLongValue = lValueOf.longValue();
                            sVar4 = qVar.z;
                            if (sVar4 != null) {
                                programG = sVar4.g();
                            } else {
                                programG = null;
                            }
                            if (programG != null) {
                                programG.setStart(0L);
                            }
                        } else {
                            jLongValue = 0;
                        }
                    } else {
                        sVar5 = qVar.z;
                        if (sVar5 != null || (programG4 = sVar5.g()) == null) {
                            buss = null;
                        } else {
                            buss = programG4.getBuss();
                        }
                        if (kotlin.jvm.internal.k.a(buss, "vod")) {
                            sVar6 = qVar.z;
                            if (sVar6 == null && sVar6.u()) {
                                sVar7 = qVar.z;
                                if (sVar7 != null) {
                                    lValueOf2 = Long.valueOf(sVar7.j());
                                } else {
                                    lValueOf2 = null;
                                }
                                kotlin.jvm.internal.k.c(lValueOf2);
                                jLongValue = lValueOf2.longValue();
                                sVar8 = qVar.z;
                                if (sVar8 != null) {
                                    sVar8.H(false);
                                }
                            } else {
                                sVar2 = qVar.z;
                                if (sVar2 != null) {
                                    start = 0;
                                } else {
                                    start = 0;
                                }
                                if (start > 0) {
                                    sVar3 = qVar.z;
                                    if (sVar3 != null) {
                                        lValueOf = null;
                                    } else {
                                        lValueOf = null;
                                    }
                                    kotlin.jvm.internal.k.c(lValueOf);
                                    jLongValue = lValueOf.longValue();
                                    sVar4 = qVar.z;
                                    if (sVar4 != null) {
                                        programG = sVar4.g();
                                    } else {
                                        programG = null;
                                    }
                                    if (programG != null) {
                                        programG.setStart(0L);
                                    }
                                } else {
                                    jLongValue = 0;
                                }
                            }
                        } else {
                            sVar2 = qVar.z;
                            if (sVar2 != null) {
                                start = 0;
                            } else {
                                start = 0;
                            }
                            if (start > 0) {
                                sVar3 = qVar.z;
                                if (sVar3 != null) {
                                    lValueOf = null;
                                } else {
                                    lValueOf = null;
                                }
                                kotlin.jvm.internal.k.c(lValueOf);
                                jLongValue = lValueOf.longValue();
                                sVar4 = qVar.z;
                                if (sVar4 != null) {
                                    programG = sVar4.g();
                                } else {
                                    programG = null;
                                }
                                if (programG != null) {
                                    programG.setStart(0L);
                                }
                            } else {
                                jLongValue = 0;
                            }
                        }
                    }
                } else {
                    s sVar10 = qVar.z;
                    if (!kotlin.jvm.internal.k.a((sVar10 == null || (programG5 = sVar10.g()) == null) ? null : programG5.getBuss(), "vod")) {
                        s sVar11 = qVar.z;
                        if (!(sVar11 != null && sVar11.t())) {
                            sVar = qVar.z;
                            if (sVar != null) {
                                j = sVar.j();
                            } else {
                                j = -1;
                            }
                            if (j < 0) {
                                sVar2 = qVar.z;
                                if (sVar2 != null) {
                                    start = 0;
                                } else {
                                    start = 0;
                                }
                                if (start > 0) {
                                    sVar3 = qVar.z;
                                    if (sVar3 != null) {
                                        lValueOf = null;
                                    } else {
                                        lValueOf = null;
                                    }
                                    kotlin.jvm.internal.k.c(lValueOf);
                                    jLongValue = lValueOf.longValue();
                                    sVar4 = qVar.z;
                                    if (sVar4 != null) {
                                        programG = sVar4.g();
                                    } else {
                                        programG = null;
                                    }
                                    if (programG != null) {
                                        programG.setStart(0L);
                                    }
                                } else {
                                    jLongValue = 0;
                                }
                            } else {
                                sVar5 = qVar.z;
                                if (sVar5 != null) {
                                    buss = null;
                                } else {
                                    buss = null;
                                }
                                if (kotlin.jvm.internal.k.a(buss, "vod")) {
                                    sVar2 = qVar.z;
                                    if (sVar2 != null) {
                                        start = 0;
                                    } else {
                                        start = 0;
                                    }
                                    if (start > 0) {
                                        sVar3 = qVar.z;
                                        if (sVar3 != null) {
                                            lValueOf = null;
                                        } else {
                                            lValueOf = null;
                                        }
                                        kotlin.jvm.internal.k.c(lValueOf);
                                        jLongValue = lValueOf.longValue();
                                        sVar4 = qVar.z;
                                        if (sVar4 != null) {
                                            programG = sVar4.g();
                                        } else {
                                            programG = null;
                                        }
                                        if (programG != null) {
                                            programG.setStart(0L);
                                        }
                                    } else {
                                        jLongValue = 0;
                                    }
                                } else {
                                    sVar6 = qVar.z;
                                    if (sVar6 == null && sVar6.u()) {
                                        sVar7 = qVar.z;
                                        if (sVar7 != null) {
                                            lValueOf2 = Long.valueOf(sVar7.j());
                                        } else {
                                            lValueOf2 = null;
                                        }
                                        kotlin.jvm.internal.k.c(lValueOf2);
                                        jLongValue = lValueOf2.longValue();
                                        sVar8 = qVar.z;
                                        if (sVar8 != null) {
                                            sVar8.H(false);
                                        }
                                    } else {
                                        sVar2 = qVar.z;
                                        if (sVar2 != null) {
                                            start = 0;
                                        } else {
                                            start = 0;
                                        }
                                        if (start > 0) {
                                            sVar3 = qVar.z;
                                            if (sVar3 != null) {
                                                lValueOf = null;
                                            } else {
                                                lValueOf = null;
                                            }
                                            kotlin.jvm.internal.k.c(lValueOf);
                                            jLongValue = lValueOf.longValue();
                                            sVar4 = qVar.z;
                                            if (sVar4 != null) {
                                                programG = sVar4.g();
                                            } else {
                                                programG = null;
                                            }
                                            if (programG != null) {
                                                programG.setStart(0L);
                                            }
                                        } else {
                                            jLongValue = 0;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    s sVar12 = qVar.z;
                    Long lValueOf3 = sVar12 != null ? Long.valueOf(sVar12.i()) : null;
                    kotlin.jvm.internal.k.c(lValueOf3);
                    jLongValue = lValueOf3.longValue();
                    s sVar13 = qVar.z;
                    if (sVar13 != null) {
                        sVar13.I(0L);
                    }
                }
                if (jLongValue > 0) {
                    xb.c cVar = qVar.y;
                    if ((cVar != null ? cVar.c() : 0L) > 0) {
                        s sVar14 = qVar.z;
                        if (sVar14 == null || (strD2 = sVar14.d()) == null) {
                            strD2 = "";
                        }
                        qVar.o0(strD2, jLongValue);
                    }
                }
            }
            s sVar15 = qVar.z;
            if (!kotlin.jvm.internal.k.a(sVar15 != null ? sVar15.d() : null, "") && (bVar = qVar.l) != null) {
                int i4 = qVar.o;
                s sVar16 = qVar.z;
                bVar.f(i4, "buffering", "none", 0, (sVar16 == null || (strD = sVar16.d()) == null) ? "" : strD);
            }
        } else if (i2 == 701) {
            qVar.K.removeMessages(61699);
            s sVar17 = qVar.z;
            if (!kotlin.jvm.internal.k.a(sVar17 != null ? sVar17.d() : null, "") && (bVar2 = qVar.l) != null) {
                int i5 = qVar.o;
                s sVar18 = qVar.z;
                bVar2.f(i5, "buffering", "show", 0, (sVar18 == null || (strD3 = sVar18.d()) == null) ? "" : strD3);
            }
            s sVar19 = qVar.z;
            if (sVar19 != null) {
                sVar19.w(true);
            }
        } else if (i2 == 702) {
            qVar.r0(3);
            qVar.K.removeMessages(61699);
            s sVar20 = qVar.z;
            if (sVar20 != null && sVar20.t()) {
                qVar.K.sendEmptyMessage(61699);
            } else {
                qVar.K.sendEmptyMessageDelayed(61699, 1000L);
            }
            qVar.c = false;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G0(String str) {
    }

    private final int H(int i2, int i3) {
        if (i2 == -10000) {
            return i3;
        }
        if (-1004 == i3) {
            return 3000;
        }
        if (-1007 == i3) {
            return 3001;
        }
        if (-1010 == i3) {
            return 3002;
        }
        return -110 == i3 ? 3003 : 3004;
    }

    private final void c0() {
        String strF;
        try {
            if (this.n == null) {
                if (this.r != null) {
                    V();
                    return;
                }
                return;
            }
            s sVar = this.z;
            String strU = U(sVar != null ? sVar.f() : null);
            Uri uri = Uri.parse(strU);
            String scheme = uri.getScheme();
            if (scheme == null) {
                scheme = "";
            }
            int i2 = Build.VERSION.SDK_INT;
            if (i2 < 23 || !((cc.g.a(scheme) || me.l.h(scheme, "file", true) || me.l.h(scheme, "efile", true)) && (this.n instanceof IjkMediaPlayer))) {
                IMediaPlayer iMediaPlayer = this.n;
                kotlin.jvm.internal.k.c(iMediaPlayer);
                iMediaPlayer.setDataSource(strU);
            } else {
                s sVar2 = this.z;
                if ((sVar2 != null ? sVar2.c() : null) != null) {
                    IMediaPlayer iMediaPlayer2 = this.n;
                    if (iMediaPlayer2 != null) {
                        s sVar3 = this.z;
                        iMediaPlayer2.setDataSource(sVar3 != null ? sVar3.c() : null);
                    }
                } else {
                    FileMediaDataSource fileMediaDataSource = new FileMediaDataSource(new File(uri.toString()));
                    IMediaPlayer iMediaPlayer3 = this.n;
                    kotlin.jvm.internal.k.c(iMediaPlayer3);
                    iMediaPlayer3.setDataSource(fileMediaDataSource);
                }
            }
            NativeJni nativeJniG = NativeJni.g();
            int i3 = this.o;
            s sVar4 = this.z;
            if (sVar4 == null || (strF = sVar4.f()) == null) {
                strF = "";
            }
            nativeJniG.p(i3, "setDataSource", strF, 0);
            if (i2 == 19 && (this.n instanceof AndroidMediaPlayer)) {
                f0();
            }
            IMediaPlayer iMediaPlayer4 = this.n;
            if (iMediaPlayer4 != null) {
                iMediaPlayer4.prepareAsync();
            }
            r0(1);
            NativeJni.g().p(this.o, "prepare(Async)", "", 0);
        } catch (AssertionError unused) {
            r0(-1);
            NativeJni.g().o(this.o, "onError", 0, 1202, 0L, "");
        } catch (Exception unused2) {
            r0(-1);
        }
    }

    private final void i0() {
        this.c = false;
        this.e = false;
        this.f = false;
        this.k = "";
        this.v = false;
        this.w = false;
        this.x = -1;
        this.H = "";
        this.d = false;
        this.u = yb.b.f;
        s sVar = this.z;
        if (sVar != null) {
            sVar.w(false);
        }
        s sVar2 = this.z;
        if (sVar2 != null) {
            sVar2.C(-1L);
        }
        s sVar3 = this.z;
        if (sVar3 != null) {
            sVar3.x(false);
        }
        s sVar4 = this.z;
        if (sVar4 == null) {
            return;
        }
        sVar4.M(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:144:0x01d8 */
    /* JADX WARN: Code duplicated, block: B:146:0x01dc */
    /* JADX WARN: Code duplicated, block: B:147:0x01e1 */
    /* JADX WARN: Code duplicated, block: B:150:0x01e7 */
    /* JADX WARN: Code duplicated, block: B:155:0x01f6 */
    /* JADX WARN: Code duplicated, block: B:158:0x01fd */
    /* JADX WARN: Code duplicated, block: B:163:0x0209 */
    /* JADX WARN: Code duplicated, block: B:165:0x020c */
    /* JADX WARN: Code duplicated, block: B:167:0x0210 */
    /* JADX WARN: Code duplicated, block: B:168:0x0219 */
    /* JADX WARN: Code duplicated, block: B:172:0x0226 */
    /* JADX WARN: Code duplicated, block: B:173:0x022a */
    /* JADX WARN: Code duplicated, block: B:175:0x022e */
    /* JADX WARN: Code duplicated, block: B:178:0x0239 */
    /* JADX WARN: Code duplicated, block: B:181:0x023e */
    /* JADX WARN: Code duplicated, block: B:183:0x0242 */
    /* JADX WARN: Code duplicated, block: B:186:0x0251 */
    /* JADX WARN: Code duplicated, block: B:189:0x025d */
    /* JADX WARN: Code duplicated, block: B:190:0x0262 */
    /* JADX WARN: Code duplicated, block: B:193:0x0266 */
    /* JADX WARN: Code duplicated, block: B:194:0x026a */
    public static final void y0(q qVar, IMediaPlayer iMediaPlayer) {
        IMediaPlayer iMediaPlayer2;
        String strD;
        xb.d dVarG;
        String strD2;
        MediaInfo mediaInfo;
        IjkMediaMeta ijkMediaMeta;
        s sVar;
        long j;
        s sVar2;
        long start;
        long jLongValue;
        s sVar3;
        Long lValueOf;
        s sVar4;
        Program programG;
        Program programG2;
        Program programG3;
        s sVar5;
        String buss;
        s sVar6;
        boolean z;
        s sVar7;
        Long lValueOf2;
        s sVar8;
        Program programG4;
        String strD3;
        Program programG5;
        String strL;
        Program programG6;
        zb.b bVar;
        String strD4;
        int videoWidth;
        int videoHeight;
        zb.b bVar2;
        String strD5;
        kotlin.jvm.internal.k.f(qVar, "this$0");
        if (qVar.r == null) {
            return;
        }
        IMediaPlayer iMediaPlayer3 = qVar.n;
        IjkMediaPlayer ijkMediaPlayer = iMediaPlayer3 instanceof IjkMediaPlayer ? (IjkMediaPlayer) iMediaPlayer3 : null;
        if (ijkMediaPlayer != null && ijkMediaPlayer.getVideoDecoder() == 1) {
            IMediaPlayer iMediaPlayer4 = qVar.n;
            if (iMediaPlayer4 != null) {
                videoWidth = iMediaPlayer4.getVideoWidth();
                videoHeight = iMediaPlayer4.getVideoHeight();
            } else {
                videoWidth = 0;
                videoHeight = 0;
            }
            if (av.s.h(videoWidth, videoHeight)) {
                NativeJni.g().o(qVar.o, "onError", 0, 1101, 0L, "");
                s sVar9 = qVar.z;
                if (!kotlin.jvm.internal.k.a(sVar9 != null ? sVar9.d() : null, "")) {
                    s sVar10 = qVar.z;
                    if (((sVar10 == null || sVar10.m()) ? false : true) && (bVar2 = qVar.l) != null) {
                        int i2 = qVar.o;
                        s sVar11 = qVar.z;
                        if (sVar11 == null || (strD5 = sVar11.d()) == null) {
                            strD5 = "";
                        }
                        bVar2.j(i2, 1101, "ijk", strD5);
                    }
                }
            }
        }
        IMediaPlayer iMediaPlayer5 = qVar.n;
        if ((iMediaPlayer5 != null ? iMediaPlayer5.getVideoWidth() : 0) == 0) {
            IMediaPlayer iMediaPlayer6 = qVar.n;
            if ((iMediaPlayer6 != null ? iMediaPlayer6.getVideoHeight() : 0) == 0) {
                NativeJni.g().o(qVar.o, "onError", 0, 1102, 0L, "");
                s sVar12 = qVar.z;
                if (!kotlin.jvm.internal.k.a(sVar12 != null ? sVar12.d() : null, "") && (bVar = qVar.l) != null) {
                    int i3 = qVar.o;
                    String strE = qVar.t.e();
                    s sVar13 = qVar.z;
                    if (sVar13 == null || (strD4 = sVar13.d()) == null) {
                        strD4 = "";
                    }
                    bVar.j(i3, 1102, strE, strD4);
                }
            }
        }
        s sVar14 = qVar.z;
        if (kotlin.jvm.internal.k.a((sVar14 == null || (programG6 = sVar14.g()) == null) ? null : programG6.getBuss(), "vod")) {
            s sVar15 = qVar.z;
            if (((sVar15 == null || sVar15.s()) ? false : true) && !ThumbnailUtil.INSTANCE.hasThumbnail() && qVar.I().c() == 1) {
                ThumbnailRequest thumbnailRequest = ThumbnailRequest.INSTANCE;
                s sVar16 = qVar.z;
                if (sVar16 == null || (strL = sVar16.l()) == null) {
                    strL = "";
                }
                thumbnailRequest.getThumbnail(strL);
            }
        }
        qVar.f = true;
        NativeJni.g().o(qVar.o, "onPrepared", 0, 0, 0L, "");
        s sVar17 = qVar.z;
        if (sVar17 != null) {
            sVar17.K(0L);
        }
        if (qVar.b) {
            IMediaPlayer iMediaPlayer7 = qVar.n;
            if ((iMediaPlayer7 != null && iMediaPlayer7.isPlaying()) && (iMediaPlayer2 = qVar.n) != null) {
                iMediaPlayer2.pause();
            }
        } else {
            IMediaPlayer iMediaPlayer8 = qVar.n;
            kotlin.jvm.internal.k.c(iMediaPlayer8);
            iMediaPlayer8.start();
            qVar.K0(3);
        }
        qVar.r0(2);
        int i4 = qVar.x;
        if (i4 >= 0) {
            qVar.p0(i4);
            qVar.x = -1;
        }
        if (qVar.t != yb.b.d) {
            s sVar18 = qVar.z;
            if ((sVar18 != null ? sVar18.i() : 0L) <= 0) {
                sVar = qVar.z;
                if (sVar != null) {
                    j = sVar.j();
                } else {
                    j = -1;
                }
                if (j < 0) {
                    sVar2 = qVar.z;
                    if (sVar2 != null || (programG3 = sVar2.g()) == null) {
                        start = 0;
                    } else {
                        start = programG3.getStart();
                    }
                    if (start > 0) {
                        sVar3 = qVar.z;
                        if (sVar3 != null || (programG2 = sVar3.g()) == null) {
                            lValueOf = null;
                        } else {
                            lValueOf = Long.valueOf(programG2.getStart());
                        }
                        kotlin.jvm.internal.k.c(lValueOf);
                        jLongValue = lValueOf.longValue();
                        sVar4 = qVar.z;
                        if (sVar4 != null) {
                            programG = sVar4.g();
                        } else {
                            programG = null;
                        }
                        if (programG != null) {
                            programG.setStart(0L);
                        }
                    } else {
                        jLongValue = 0;
                    }
                } else {
                    sVar5 = qVar.z;
                    if (sVar5 != null || (programG4 = sVar5.g()) == null) {
                        buss = null;
                    } else {
                        buss = programG4.getBuss();
                    }
                    if (kotlin.jvm.internal.k.a(buss, "vod")) {
                        sVar6 = qVar.z;
                        if (sVar6 == null && sVar6.u()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            sVar7 = qVar.z;
                            if (sVar7 != null) {
                                lValueOf2 = Long.valueOf(sVar7.j());
                            } else {
                                lValueOf2 = null;
                            }
                            kotlin.jvm.internal.k.c(lValueOf2);
                            jLongValue = lValueOf2.longValue();
                            sVar8 = qVar.z;
                            if (sVar8 != null) {
                                sVar8.H(false);
                            }
                        } else {
                            sVar2 = qVar.z;
                            if (sVar2 != null) {
                                start = 0;
                            } else {
                                start = 0;
                            }
                            if (start > 0) {
                                sVar3 = qVar.z;
                                if (sVar3 != null) {
                                    lValueOf = null;
                                } else {
                                    lValueOf = null;
                                }
                                kotlin.jvm.internal.k.c(lValueOf);
                                jLongValue = lValueOf.longValue();
                                sVar4 = qVar.z;
                                if (sVar4 != null) {
                                    programG = sVar4.g();
                                } else {
                                    programG = null;
                                }
                                if (programG != null) {
                                    programG.setStart(0L);
                                }
                            } else {
                                jLongValue = 0;
                            }
                        }
                    } else {
                        sVar2 = qVar.z;
                        if (sVar2 != null) {
                            start = 0;
                        } else {
                            start = 0;
                        }
                        if (start > 0) {
                            sVar3 = qVar.z;
                            if (sVar3 != null) {
                                lValueOf = null;
                            } else {
                                lValueOf = null;
                            }
                            kotlin.jvm.internal.k.c(lValueOf);
                            jLongValue = lValueOf.longValue();
                            sVar4 = qVar.z;
                            if (sVar4 != null) {
                                programG = sVar4.g();
                            } else {
                                programG = null;
                            }
                            if (programG != null) {
                                programG.setStart(0L);
                            }
                        } else {
                            jLongValue = 0;
                        }
                    }
                }
            } else {
                s sVar19 = qVar.z;
                if (!kotlin.jvm.internal.k.a((sVar19 == null || (programG5 = sVar19.g()) == null) ? null : programG5.getBuss(), "vod")) {
                    s sVar20 = qVar.z;
                    if (!(sVar20 != null && sVar20.t())) {
                        sVar = qVar.z;
                        if (sVar != null) {
                            j = sVar.j();
                        } else {
                            j = -1;
                        }
                        if (j < 0) {
                            sVar2 = qVar.z;
                            if (sVar2 != null) {
                                start = 0;
                            } else {
                                start = 0;
                            }
                            if (start > 0) {
                                sVar3 = qVar.z;
                                if (sVar3 != null) {
                                    lValueOf = null;
                                } else {
                                    lValueOf = null;
                                }
                                kotlin.jvm.internal.k.c(lValueOf);
                                jLongValue = lValueOf.longValue();
                                sVar4 = qVar.z;
                                if (sVar4 != null) {
                                    programG = sVar4.g();
                                } else {
                                    programG = null;
                                }
                                if (programG != null) {
                                    programG.setStart(0L);
                                }
                            } else {
                                jLongValue = 0;
                            }
                        } else {
                            sVar5 = qVar.z;
                            if (sVar5 != null) {
                                buss = null;
                            } else {
                                buss = null;
                            }
                            if (kotlin.jvm.internal.k.a(buss, "vod")) {
                                sVar2 = qVar.z;
                                if (sVar2 != null) {
                                    start = 0;
                                } else {
                                    start = 0;
                                }
                                if (start > 0) {
                                    sVar3 = qVar.z;
                                    if (sVar3 != null) {
                                        lValueOf = null;
                                    } else {
                                        lValueOf = null;
                                    }
                                    kotlin.jvm.internal.k.c(lValueOf);
                                    jLongValue = lValueOf.longValue();
                                    sVar4 = qVar.z;
                                    if (sVar4 != null) {
                                        programG = sVar4.g();
                                    } else {
                                        programG = null;
                                    }
                                    if (programG != null) {
                                        programG.setStart(0L);
                                    }
                                } else {
                                    jLongValue = 0;
                                }
                            } else {
                                sVar6 = qVar.z;
                                if (sVar6 == null) {
                                    z = false;
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    sVar7 = qVar.z;
                                    if (sVar7 != null) {
                                        lValueOf2 = Long.valueOf(sVar7.j());
                                    } else {
                                        lValueOf2 = null;
                                    }
                                    kotlin.jvm.internal.k.c(lValueOf2);
                                    jLongValue = lValueOf2.longValue();
                                    sVar8 = qVar.z;
                                    if (sVar8 != null) {
                                        sVar8.H(false);
                                    }
                                } else {
                                    sVar2 = qVar.z;
                                    if (sVar2 != null) {
                                        start = 0;
                                    } else {
                                        start = 0;
                                    }
                                    if (start > 0) {
                                        sVar3 = qVar.z;
                                        if (sVar3 != null) {
                                            lValueOf = null;
                                        } else {
                                            lValueOf = null;
                                        }
                                        kotlin.jvm.internal.k.c(lValueOf);
                                        jLongValue = lValueOf.longValue();
                                        sVar4 = qVar.z;
                                        if (sVar4 != null) {
                                            programG = sVar4.g();
                                        } else {
                                            programG = null;
                                        }
                                        if (programG != null) {
                                            programG.setStart(0L);
                                        }
                                    } else {
                                        jLongValue = 0;
                                    }
                                }
                            }
                        }
                    }
                }
                s sVar21 = qVar.z;
                Long lValueOf3 = sVar21 != null ? Long.valueOf(sVar21.i()) : null;
                kotlin.jvm.internal.k.c(lValueOf3);
                jLongValue = lValueOf3.longValue();
                s sVar22 = qVar.z;
                if (sVar22 != null) {
                    sVar22.I(0L);
                }
            }
            if (jLongValue > 0) {
                s sVar23 = qVar.z;
                if (sVar23 == null || (strD3 = sVar23.d()) == null) {
                    strD3 = "";
                }
                qVar.o0(strD3, jLongValue);
            }
        }
        qVar.S();
        IMediaPlayer iMediaPlayer9 = qVar.n;
        String str = (iMediaPlayer9 == null || (mediaInfo = iMediaPlayer9.getMediaInfo()) == null || (ijkMediaMeta = mediaInfo.mMeta) == null) ? null : ijkMediaMeta.mFormat;
        if (str == null) {
            str = "";
        }
        xb.c cVar = qVar.y;
        if (cVar != null) {
            cVar.k(str);
        }
        NativeJni.g().l(qVar.o, "format", str);
        xb.c cVar2 = qVar.y;
        if (cVar2 != null) {
            cVar2.j(qVar.G());
        }
        NativeJni.g().l(qVar.o, "media_duration", String.valueOf(qVar.G()));
        s sVar24 = qVar.z;
        if (!kotlin.jvm.internal.k.a(sVar24 != null ? sVar24.d() : null, "") && !(qVar.n instanceof IjkMediaPlayer)) {
            qVar.v = true;
            xb.c cVar3 = qVar.y;
            if (cVar3 != null) {
                zb.b bVar3 = qVar.l;
                if (bVar3 != null) {
                    s sVar25 = qVar.z;
                    if (sVar25 == null || (strD2 = sVar25.d()) == null) {
                        strD2 = "";
                    }
                    dVarG = bVar3.g(cVar3, strD2);
                } else {
                    dVarG = null;
                }
                if (dVarG != null) {
                    qVar.p0(dVarG.a());
                }
            }
        }
        qVar.w = true;
        qVar.O0();
        s sVar26 = qVar.z;
        if (kotlin.jvm.internal.k.a(sVar26 != null ? sVar26.d() : null, "")) {
            return;
        }
        s sVar27 = qVar.z;
        String str2 = sVar27 != null && sVar27.s() ? "ad" : "media";
        zb.b bVar4 = qVar.l;
        if (bVar4 != null) {
            int i5 = qVar.o;
            IMediaPlayer iMediaPlayer10 = qVar.n;
            int videoWidth2 = iMediaPlayer10 != null ? iMediaPlayer10.getVideoWidth() : 0;
            IMediaPlayer iMediaPlayer11 = qVar.n;
            int videoHeight2 = iMediaPlayer11 != null ? iMediaPlayer11.getVideoHeight() : 0;
            s sVar28 = qVar.z;
            bVar4.m(i5, videoWidth2, videoHeight2, str2, (sVar28 == null || (strD = sVar28.d()) == null) ? "" : strD);
        }
    }

    public final int L0(int i2) {
        float f2 = i2 / 100;
        if (!Y()) {
            I().j(f2);
            I().k(true);
            return 0;
        }
        I().j(f2);
        IMediaPlayer iMediaPlayer = this.n;
        if (iMediaPlayer == null) {
            return 0;
        }
        iMediaPlayer.setVolume(f2, f2);
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean A0(q qVar, IMediaPlayer iMediaPlayer, int i2, int i3) {
        s sVar;
        zb.b bVar;
        String strD;
        kotlin.jvm.internal.k.f(qVar, "this$0");
        if (i2 != -38 && qVar.i != 5) {
            if (qVar.n instanceof AndroidMediaPlayer) {
                qVar.c = false;
            }
            if (i2 != -10000 && i2 != -1004 && i2 != -110 && Build.VERSION.SDK_INT <= 22) {
                NativeJni.g().o(qVar.o, "onError", 0, 1103, 0L, "");
                s sVar2 = qVar.z;
                String str = "";
                if (!kotlin.jvm.internal.k.a(sVar2 != null ? sVar2.d() : null, "") && (bVar = qVar.l) != null) {
                    int i4 = qVar.o;
                    String strE = qVar.t.e();
                    s sVar3 = qVar.z;
                    if (sVar3 != null && (strD = sVar3.d()) != null) {
                        str = strD;
                    }
                    bVar.j(i4, 1103, strE, str);
                }
            }
            if (i3 == 1100 && (qVar.n instanceof IjkMediaPlayer)) {
                if (kotlin.jvm.internal.k.a(Build.MODEL, "AFTSS") && (sVar = qVar.z) != null) {
                    sVar.M(true);
                }
                NativeJni nativeJniG = NativeJni.g();
                int i5 = qVar.o;
                IMediaPlayer iMediaPlayer2 = qVar.n;
                kotlin.jvm.internal.k.d(iMediaPlayer2, "null cannot be cast to non-null type tv.danmaku.ijk.media.player.IjkMediaPlayer");
                nativeJniG.l(i5, "codec_list", ((IjkMediaPlayer) iMediaPlayer2).getCandidateCodecList());
                if (av.s.i()) {
                    return true;
                }
            }
            int iH = qVar.H(i2, i3);
            NativeJni.g().o(qVar.o, "onError", i2, iH, 0L, "");
            if (i3 != 1104 && i3 != 1100 && i3 != 1201 && i3 != 1105 && i3 != 1106) {
                qVar.r0(-1);
            }
            qVar.k = ";mediaPlayError:(" + i2 + ',' + iH + ')';
        }
        return true;
    }

    private final void B() {
        if (this.o != 1) {
            cc.f fVar = this.q;
            if (fVar != null) {
                fVar.d();
            }
            this.q = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C0(q qVar, IMediaPlayer iMediaPlayer) {
        yb.b bVar;
        yb.b bVar2;
        zb.b bVar3;
        String strD;
        String strD2;
        String strD3;
        kotlin.jvm.internal.k.f(qVar, "this$0");
        qVar.c = false;
        s sVar = qVar.z;
        long jE = sVar != null ? sVar.e() : -1L;
        String str = "";
        if (jE > 0 && qVar.t == yb.b.d && qVar.Y()) {
            s sVar2 = qVar.z;
            if (sVar2 != null && (strD3 = sVar2.d()) != null) {
                str = strD3;
            }
            s sVar3 = qVar.z;
            qVar.o0(str, sVar3 != null ? sVar3.e() : -1L);
            s sVar4 = qVar.z;
            if (sVar4 == null) {
                return;
            }
            sVar4.C(-1L);
            return;
        }
        NativeJni.g().o(qVar.o, "onSeekComplete", 0, 0, 0L, "");
        qVar.r0(2);
        if (qVar.o != 1 && qVar.q == null) {
            qVar.O0();
        }
        s sVar5 = qVar.z;
        if (!kotlin.jvm.internal.k.a(sVar5 != null ? sVar5.d() : null, "")) {
            zb.b bVar4 = qVar.l;
            if (bVar4 != null) {
                int i2 = qVar.o;
                s sVar6 = qVar.z;
                if (sVar6 == null || (strD2 = sVar6.d()) == null) {
                    strD2 = "";
                }
                bVar4.c(i2, strD2);
            }
            if (qVar.t == yb.b.d) {
                s sVar7 = qVar.z;
                if (((sVar7 == null || sVar7.n()) ? false : true) && (bVar3 = qVar.l) != null) {
                    int i3 = qVar.o;
                    s sVar8 = qVar.z;
                    bVar3.f(i3, "buffering", "none", 0, (sVar8 == null || (strD = sVar8.d()) == null) ? "" : strD);
                }
            }
        }
        if (!qVar.d || (bVar = qVar.u) == (bVar2 = yb.b.f)) {
            return;
        }
        qVar.R0(bVar.e(), 0);
        qVar.u = bVar2;
    }

    private final IMediaPlayer D() {
        s sVar;
        Program programG;
        s sVar2 = this.z;
        if (!cc.g.b(sVar2 != null ? sVar2.f() : null)) {
            return null;
        }
        int i2 = a.a[this.t.ordinal()];
        boolean z = false;
        if (i2 == 1) {
            Context context = this.p;
            if (context != null) {
                return new ExoMediaPlayer(context);
            }
            throw new IllegalStateException("ExoMediaPlayer need context!".toString());
        }
        if (i2 == 2) {
            return new AndroidMediaPlayer();
        }
        if (this.o != 1) {
            s sVar3 = this.z;
            if (!(sVar3 != null && sVar3.r() == 0)) {
                z = true;
            }
        }
        bc.a aVar = bc.a.a;
        String strB = I().b();
        s sVar4 = this.z;
        boolean zA = kotlin.jvm.internal.k.a((sVar4 == null || (programG = sVar4.g()) == null) ? null : programG.getBuss(), "live");
        int iF = I().f();
        s sVar5 = this.z;
        IMediaPlayer iMediaPlayerA = aVar.a(strB, zA, iF, z, sVar5 != null ? sVar5.b() : null);
        kotlin.jvm.internal.k.d(iMediaPlayerA, "null cannot be cast to non-null type tv.danmaku.ijk.media.player.IjkMediaPlayer");
        IjkMediaPlayer ijkMediaPlayer = (IjkMediaPlayer) iMediaPlayerA;
        if (z && (sVar = this.z) != null) {
            ijkMediaPlayer.setSharedBuffer(sVar.a());
        }
        ijkMediaPlayer.setOnSelectTrackListener(new IjkMediaPlayer.OnSelectTrackListener() { // from class: bc.j
            public final void onSelectTrack(ArrayList arrayList) {
                q.E(this.a, arrayList);
            }
        });
        return ijkMediaPlayer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D0(q qVar, IMediaPlayer iMediaPlayer, int i2, long j) {
        zb.b bVar;
        String strD;
        Program programG;
        kotlin.jvm.internal.k.f(qVar, "this$0");
        s sVar = qVar.z;
        boolean z = false;
        if (kotlin.jvm.internal.k.a((sVar == null || (programG = sVar.g()) == null) ? null : programG.getBuss(), "live")) {
            s sVar2 = qVar.z;
            if (sVar2 != null && sVar2.s()) {
                return;
            }
        }
        if (qVar.o != 1) {
            s sVar3 = qVar.z;
            if (!(sVar3 != null && sVar3.r() == 0) && qVar.t == yb.b.c) {
                z = true;
            }
        }
        kotlin.jvm.internal.v vVar = new kotlin.jvm.internal.v();
        if (z) {
            qVar.Q(new f(vVar));
        }
        if (j <= 0 && i2 > 0) {
            xb.c cVar = qVar.y;
            if ((cVar != null ? cVar.c() : 0L) > 0) {
                xb.c cVar2 = qVar.y;
                j = (cVar2 != null ? cVar2.c() / 100 : 0L) * ((long) i2);
            }
        }
        if (qVar.n instanceof AndroidMediaPlayer) {
            qVar.G = j;
        }
        long j2 = j + vVar.a;
        s sVar4 = qVar.z;
        String strD2 = sVar4 != null ? sVar4.d() : null;
        String str = "";
        if (kotlin.jvm.internal.k.a(strD2, "") || (bVar = qVar.l) == null) {
            return;
        }
        int i3 = qVar.o;
        s sVar5 = qVar.z;
        if (sVar5 != null && (strD = sVar5.d()) != null) {
            str = strD;
        }
        bVar.h(i3, j2, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E(q qVar, ArrayList arrayList) {
        String strD;
        ArrayList arrayListF;
        ArrayList arrayListF2;
        ArrayList arrayListF3;
        ArrayList arrayListF4;
        String str = "";
        kotlin.jvm.internal.k.f(qVar, "this$0");
        qVar.D.lock();
        try {
            s sVar = qVar.z;
            if (!kotlin.jvm.internal.k.a(sVar != null ? sVar.d() : null, "") && qVar.l != null) {
                xb.c cVar = qVar.y;
                if (cVar != null) {
                    cVar.t(new ArrayList());
                }
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    SparseArray sparseArray = (SparseArray) arrayList.get(i2);
                    int iKeyAt = sparseArray.keyAt(0);
                    String str2 = (String) sparseArray.valueAt(0);
                    if (iKeyAt == yb.a.c.e()) {
                        xb.b bVar = new xb.b(0, null, null, null, null, null, null, null, null, null, 1023, null);
                        bVar.h(i2);
                        kotlin.jvm.internal.k.e(str2, "stLang");
                        bVar.i(str2);
                        bVar.m("video");
                        xb.c cVar2 = qVar.y;
                        if (cVar2 != null && (arrayListF4 = cVar2.f()) != null) {
                            arrayListF4.add(bVar);
                        }
                    } else if (iKeyAt == yb.a.d.e()) {
                        xb.b bVar2 = new xb.b(0, null, null, null, null, null, null, null, null, null, 1023, null);
                        bVar2.h(i2);
                        kotlin.jvm.internal.k.e(str2, "stLang");
                        bVar2.i(str2);
                        bVar2.m("audio");
                        xb.c cVar3 = qVar.y;
                        if (cVar3 != null && (arrayListF3 = cVar3.f()) != null) {
                            arrayListF3.add(bVar2);
                        }
                    } else if (iKeyAt == yb.a.f.e()) {
                        xb.b bVar3 = new xb.b(0, null, null, null, null, null, null, null, null, null, 1023, null);
                        bVar3.h(i2);
                        kotlin.jvm.internal.k.e(str2, "stLang");
                        bVar3.i(str2);
                        bVar3.m("subtitle");
                        xb.c cVar4 = qVar.y;
                        if (cVar4 != null && (arrayListF2 = cVar4.f()) != null) {
                            arrayListF2.add(bVar3);
                        }
                    } else {
                        xb.b bVar4 = new xb.b(0, null, null, null, null, null, null, null, null, null, 1023, null);
                        bVar4.h(i2);
                        kotlin.jvm.internal.k.e(str2, "stLang");
                        bVar4.i(str2);
                        bVar4.m("unknown");
                        xb.c cVar5 = qVar.y;
                        if (cVar5 != null && (arrayListF = cVar5.f()) != null) {
                            arrayListF.add(bVar4);
                        }
                    }
                }
                qVar.v = true;
                xb.c cVar6 = qVar.y;
                if (cVar6 != null) {
                    zb.b bVar5 = qVar.l;
                    kotlin.jvm.internal.k.c(bVar5);
                    s sVar2 = qVar.z;
                    if (sVar2 != null && (strD = sVar2.d()) != null) {
                        str = strD;
                    }
                    xb.d dVarG = bVar5.g(cVar6, str);
                    if (dVarG != null) {
                        qVar.p0(dVarG.a());
                    }
                }
            }
            qVar.D.unlock();
            qVar.w = true;
        } catch (Throwable th) {
            qVar.D.unlock();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E0(q qVar, IMediaPlayer iMediaPlayer) {
        kotlin.jvm.internal.k.f(qVar, "this$0");
        qVar.K.removeMessages(61703);
        qVar.K.sendEmptyMessageDelayed(61703, 1500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F0(q qVar, IMediaPlayer iMediaPlayer, long j, int i2) {
        int i3;
        kotlin.jvm.internal.k.f(qVar, "this$0");
        if (qVar.n == null || (i3 = qVar.i) == 0 || i3 == -1) {
            return;
        }
        if (i2 == 0) {
            NativeJni.g().l(qVar.o, "seek0_count", "");
        }
        qVar.b0();
        NativeJni nativeJniG = NativeJni.g();
        int i4 = qVar.o;
        s sVar = qVar.z;
        nativeJniG.u(i4, sVar != null ? sVar.d() : null, -1L, j, new com.titan.ranger.e() { // from class: bc.g
            @Override // com.titan.ranger.e
            public final void a(String str) {
                q.G0(str);
            }
        });
    }

    private final bc.b I() {
        return (bc.b) this.A.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void K0(int i2) {
        this.j = i2;
    }

    private final int N(int i2) {
        return MediaPlayerCompat.getSelectedTrack(this.n, i2);
    }

    public static /* synthetic */ void N0(q qVar, String str, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        qVar.M0(str, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void P0() {
        try {
            IMediaPlayer iMediaPlayer = this.n;
            if (iMediaPlayer != null) {
                iMediaPlayer.stop();
            }
        } catch (Exception unused) {
        }
        NativeJni.g().p(this.o, "stop", "", 0);
        i0();
        B();
    }

    private final void Q(com.titan.ranger.d dVar) {
        s sVar = this.z;
        if (cc.g.b(sVar != null ? sVar.d() : null)) {
            NativeJni nativeJniG = NativeJni.g();
            int i2 = this.o;
            s sVar2 = this.z;
            nativeJniG.i(i2, sVar2 != null ? sVar2.d() : null, new b(dVar));
        }
    }

    private final void S() {
        MediaInfo mediaInfo;
        MediaInfo mediaInfo2;
        xb.c cVar;
        int iO = O(1);
        int iO2 = O(2);
        int iO3 = O(3);
        ArrayList<xb.b> arrayListT = T();
        xb.c cVar2 = this.y;
        if (cVar2 != null) {
            cVar2.t(arrayListT);
        }
        for (xb.b bVar : arrayListT) {
            int iB = bVar.b();
            String str = "";
            if (iB == iO) {
                xb.c cVar3 = this.y;
                if (cVar3 != null) {
                    xb.f fVar = new xb.f(0, null, null, 0.0f, 0L, 0L, 63, null);
                    fVar.g(bVar.b());
                    fVar.d(bVar.a());
                    IMediaPlayer iMediaPlayer = this.n;
                    String str2 = (iMediaPlayer == null || (mediaInfo = iMediaPlayer.getMediaInfo()) == null) ? null : mediaInfo.mVideoDecoderImpl;
                    if (str2 != null) {
                        kotlin.jvm.internal.k.e(str2, "mediaPlayer?.mediaInfo?.mVideoDecoderImpl ?: \"\"");
                        str = str2;
                    }
                    fVar.e(str);
                    NativeJni.g().l(this.o, "vdecoder", fVar.a());
                    cVar3.u(fVar);
                }
                NativeJni.g().l(this.o, "vcodec", bVar.a());
            } else if (iB == iO2) {
                xb.c cVar4 = this.y;
                if (cVar4 != null) {
                    xb.a aVar = new xb.a(0, null, null, null, 0.0f, 0L, 0L, 127, null);
                    aVar.g(bVar.b());
                    aVar.h(bVar.c());
                    aVar.d(bVar.a());
                    IMediaPlayer iMediaPlayer2 = this.n;
                    String str3 = (iMediaPlayer2 == null || (mediaInfo2 = iMediaPlayer2.getMediaInfo()) == null) ? null : mediaInfo2.mAudioDecoderImpl;
                    if (str3 != null) {
                        kotlin.jvm.internal.k.e(str3, "mediaPlayer?.mediaInfo?.mAudioDecoderImpl ?: \"\"");
                        str = str3;
                    }
                    aVar.e(str);
                    cVar4.h(aVar);
                }
                NativeJni.g().l(this.o, "acodec", bVar.a());
            } else if (iB == iO3 && (cVar = this.y) != null) {
                xb.e eVar = new xb.e(0, null, null, 0.0f, 15, null);
                eVar.b(bVar.b());
                eVar.a(bVar.a());
                eVar.c(bVar.c());
                cVar.r(eVar);
            }
        }
    }

    private final void S0(String str, Program program) {
        this.D.lock();
        try {
            s sVar = new s();
            this.z = sVar;
            sVar.B(str);
            this.D.unlock();
            s sVar2 = this.z;
            if (sVar2 == null) {
                return;
            }
            sVar2.F(program);
        } catch (Throwable th) {
            this.D.unlock();
            throw th;
        }
    }

    @TargetApi(16)
    private final ArrayList<xb.b> T() {
        ArrayList arrayListF;
        ArrayList<xb.b> arrayList = new ArrayList<>();
        try {
            IMediaPlayer iMediaPlayer = this.n;
            ITrackInfo[] trackInfo = iMediaPlayer != null ? iMediaPlayer.getTrackInfo() : null;
            if (trackInfo != null) {
                if (!(trackInfo.length == 0)) {
                    int length = trackInfo.length;
                    for (int i2 = 0; i2 < length; i2++) {
                        ITrackInfo iTrackInfo = trackInfo[i2];
                        if (iTrackInfo.getTrackType() == 2) {
                            xb.b bVar = new xb.b(0, null, null, null, null, null, null, null, null, null, 1023, null);
                            IMediaFormat format = iTrackInfo.getFormat();
                            IjkMediaFormat ijkMediaFormat = format instanceof IjkMediaFormat ? (IjkMediaFormat) format : null;
                            if (ijkMediaFormat != null) {
                                String string = ijkMediaFormat.getString("ijk-codec-name-ui");
                                kotlin.jvm.internal.k.e(string, "it.getString(IjkMediaFormat.KEY_IJK_CODEC_NAME_UI)");
                                bVar.f(string);
                                String string2 = ijkMediaFormat.getString("ijk-channels-ui");
                                kotlin.jvm.internal.k.e(string2, "it.getString(IjkMediaFormat.KEY_IJK_CHANNELS_UI)");
                                bVar.e(string2);
                                String string3 = ijkMediaFormat.getString("ijk-sample-rate-ui");
                                kotlin.jvm.internal.k.e(string3, "it.getString(IjkMediaFor…t.KEY_IJK_SAMPLE_RATE_UI)");
                                bVar.l(string3);
                            }
                            bVar.h(i2);
                            String language = iTrackInfo.getLanguage();
                            kotlin.jvm.internal.k.e(language, "info.language");
                            bVar.i(language);
                            bVar.m("audio");
                            arrayList.add(bVar);
                        } else if (iTrackInfo.getTrackType() == 1) {
                            xb.b bVar2 = new xb.b(0, null, null, null, null, null, null, null, null, null, 1023, null);
                            IMediaFormat format2 = iTrackInfo.getFormat();
                            IjkMediaFormat ijkMediaFormat2 = format2 instanceof IjkMediaFormat ? (IjkMediaFormat) format2 : null;
                            if (ijkMediaFormat2 != null) {
                                String string4 = ijkMediaFormat2.getString("ijk-pixel-format-ui");
                                kotlin.jvm.internal.k.e(string4, "it.getString(IjkMediaFor…JK_CODEC_PIXEL_FORMAT_UI)");
                                bVar2.j(string4);
                                String string5 = ijkMediaFormat2.getString("ijk-codec-name-ui");
                                kotlin.jvm.internal.k.e(string5, "it.getString(IjkMediaFormat.KEY_IJK_CODEC_NAME_UI)");
                                bVar2.f(string5);
                                String string6 = ijkMediaFormat2.getString("ijk-frame-rate-ui");
                                kotlin.jvm.internal.k.e(string6, "it.getString(IjkMediaFormat.KEY_IJK_FRAME_RATE_UI)");
                                bVar2.g(string6);
                            }
                            bVar2.h(i2);
                            bVar2.m("video");
                            StringBuilder sb = new StringBuilder();
                            IMediaPlayer iMediaPlayer2 = this.n;
                            sb.append(iMediaPlayer2 != null ? Integer.valueOf(iMediaPlayer2.getVideoWidth()) : "0");
                            sb.append(" x ");
                            IMediaPlayer iMediaPlayer3 = this.n;
                            sb.append(iMediaPlayer3 != null ? Integer.valueOf(iMediaPlayer3.getVideoHeight()) : "0");
                            bVar2.k(sb.toString());
                            arrayList.add(bVar2);
                        } else if (iTrackInfo.getTrackType() == 3) {
                            xb.b bVar3 = new xb.b(0, null, null, null, null, null, null, null, null, null, 1023, null);
                            IMediaFormat format3 = iTrackInfo.getFormat();
                            IjkMediaFormat ijkMediaFormat3 = format3 instanceof IjkMediaFormat ? (IjkMediaFormat) format3 : null;
                            if (ijkMediaFormat3 != null) {
                                String string7 = ijkMediaFormat3.getString("ijk-codec-name-ui");
                                kotlin.jvm.internal.k.e(string7, "it.getString(IjkMediaFormat.KEY_IJK_CODEC_NAME_UI)");
                                bVar3.f(string7);
                            }
                            bVar3.h(i2);
                            String language2 = iTrackInfo.getLanguage();
                            kotlin.jvm.internal.k.e(language2, "info.language");
                            bVar3.i(language2);
                            bVar3.m("subtitle");
                            arrayList.add(bVar3);
                        } else {
                            xb.b bVar4 = new xb.b(0, null, null, null, null, null, null, null, null, null, 1023, null);
                            IMediaFormat format4 = iTrackInfo.getFormat();
                            IjkMediaFormat ijkMediaFormat4 = format4 instanceof IjkMediaFormat ? (IjkMediaFormat) format4 : null;
                            if (ijkMediaFormat4 != null) {
                                String string8 = ijkMediaFormat4.getString("ijk-codec-name-ui");
                                kotlin.jvm.internal.k.e(string8, "it.getString(IjkMediaFormat.KEY_IJK_CODEC_NAME_UI)");
                                bVar4.f(string8);
                            }
                            bVar4.h(i2);
                            String language3 = iTrackInfo.getLanguage();
                            kotlin.jvm.internal.k.e(language3, "info.language");
                            bVar4.i(language3);
                            bVar4.m("unknown");
                            xb.c cVar = this.y;
                            if (cVar != null && (arrayListF = cVar.f()) != null) {
                                arrayListF.add(bVar4);
                            }
                        }
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0066, code lost:
    
        if (me.l.h(r0, "Obox", true) == false) goto L41;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.String U(java.lang.String r10) {
        /*
            Method dump skipped, instruction units count: 209
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: bc.q.U(java.lang.String):java.lang.String");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void V() {
        s sVar = this.z;
        if (cc.g.a(sVar != null ? sVar.f() : null) || this.r == null) {
            return;
        }
        C();
        i0();
        this.K.post(new Runnable() { // from class: bc.i
            @Override // java.lang.Runnable
            public final void run() {
                q.W(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W(q qVar) {
        kotlin.jvm.internal.k.f(qVar, "this$0");
        qVar.c0();
    }

    private final boolean X() {
        if (Build.VERSION.SDK_INT == 28) {
            Env envC = m0.l.a().C();
            if (cc.g.b(envC != null ? envC.getDev_id() : null)) {
                return true;
            }
        }
        return false;
    }

    private final boolean Y() {
        int i2;
        return (this.n == null || (i2 = this.i) == -1 || i2 == 0 || i2 == 1) ? false : true;
    }

    private final void a0(String str) {
        s sVar = this.z;
        boolean z = false;
        if (sVar != null && sVar.s()) {
            z = true;
        }
        NativeJni.g().m(this.o, str, z ? "ad" : "media");
    }

    private final void f0() {
        try {
            IMediaPlayer iMediaPlayer = this.n;
            if (iMediaPlayer != null) {
                Field declaredField = iMediaPlayer != null ? iMediaPlayer.getClass().getDeclaredField("subTitleService") : null;
                if (declaredField != null) {
                    declaredField.setAccessible(true);
                }
                if (declaredField != null) {
                    declaredField.set(this.n, null);
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0029 */
    /* JADX WARN: Code duplicated, block: B:12:0x002d */
    private final void h0() {
        IMediaPlayer iMediaPlayer;
        this.K.removeCallbacksAndMessages(null);
        r0(0);
        K0(0);
        i0();
        B();
        if (this.n != null) {
            if (X()) {
                IMediaPlayer iMediaPlayer2 = this.n;
                if (!(iMediaPlayer2 instanceof AndroidMediaPlayer)) {
                    iMediaPlayer = this.n;
                    if (iMediaPlayer != null) {
                        iMediaPlayer.stop();
                    }
                } else if (iMediaPlayer2 != null) {
                    iMediaPlayer2.reset();
                }
            } else {
                iMediaPlayer = this.n;
                if (iMediaPlayer != null) {
                    iMediaPlayer.stop();
                }
            }
            NativeJni.g().p(this.o, "stop", "stop", 0);
            IMediaPlayer iMediaPlayer3 = this.n;
            if (iMediaPlayer3 != null) {
                iMediaPlayer3.release();
            }
            NativeJni.g().p(this.o, "release", "release", 0);
            Log.d(this.a, "mediaPlayer has release;" + this);
        }
        this.s = false;
        this.n = null;
    }

    private final void j0() {
        this.K.removeCallbacksAndMessages(null);
        i0();
        r0(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m0(final q qVar, final long j, String str) {
        kotlin.jvm.internal.k.f(qVar, "this$0");
        qVar.K.post(new Runnable() { // from class: bc.k
            @Override // java.lang.Runnable
            public final void run() {
                q.n0(this.a, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n0(q qVar, long j) {
        kotlin.jvm.internal.k.f(qVar, "this$0");
        qVar.l0(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r0(int i2) {
        this.i = i2;
    }

    private final void x0() {
        IMediaPlayer iMediaPlayer = this.n;
        if (iMediaPlayer != null) {
            iMediaPlayer.setOnPreparedListener(new IMediaPlayer.OnPreparedListener() { // from class: bc.l
                public final void onPrepared(IMediaPlayer iMediaPlayer2) {
                    q.y0(this.a, iMediaPlayer2);
                }
            });
        }
        IMediaPlayer iMediaPlayer2 = this.n;
        if (iMediaPlayer2 != null) {
            iMediaPlayer2.setOnCompletionListener(new IMediaPlayer.OnCompletionListener() { // from class: bc.m
                public final void onCompletion(IMediaPlayer iMediaPlayer3) {
                    q.z0(this.a, iMediaPlayer3);
                }
            });
        }
        IMediaPlayer iMediaPlayer3 = this.n;
        if (iMediaPlayer3 != null) {
            iMediaPlayer3.setOnErrorListener(new IMediaPlayer.OnErrorListener() { // from class: bc.n
                public final boolean onError(IMediaPlayer iMediaPlayer4, int i2, int i3) {
                    return q.A0(this.a, iMediaPlayer4, i2, i3);
                }
            });
        }
        IMediaPlayer iMediaPlayer4 = this.n;
        if (iMediaPlayer4 != null) {
            iMediaPlayer4.setOnInfoListener(new IMediaPlayer.OnInfoListener() { // from class: bc.o
                public final boolean onInfo(IMediaPlayer iMediaPlayer5, int i2, int i3) {
                    return q.B0(this.a, iMediaPlayer5, i2, i3);
                }
            });
        }
        IMediaPlayer iMediaPlayer5 = this.n;
        if (iMediaPlayer5 != null) {
            iMediaPlayer5.setOnSeekCompleteListener(new IMediaPlayer.OnSeekCompleteListener() { // from class: bc.p
                public final void onSeekComplete(IMediaPlayer iMediaPlayer6) {
                    q.C0(this.a, iMediaPlayer6);
                }
            });
        }
        IMediaPlayer iMediaPlayer6 = this.n;
        if (iMediaPlayer6 != null) {
            iMediaPlayer6.setOnBufferingUpdateListener(new IMediaPlayer.OnBufferingUpdateListener() { // from class: bc.d
                public final void onBufferingUpdate(IMediaPlayer iMediaPlayer7, int i2, long j) {
                    q.D0(this.a, iMediaPlayer7, i2, j);
                }
            });
        }
        IMediaPlayer iMediaPlayer7 = this.n;
        if (iMediaPlayer7 != null) {
            iMediaPlayer7.setOnReplayListener(new IMediaPlayer.OnReplayListener() { // from class: bc.e
                public final void onReplay(IMediaPlayer iMediaPlayer8) {
                    q.E0(this.a, iMediaPlayer8);
                }
            });
        }
        IMediaPlayer iMediaPlayer8 = this.n;
        if (iMediaPlayer8 != null) {
            iMediaPlayer8.setOnSeekListener(new IMediaPlayer.OnSeekListener() { // from class: bc.f
                public final void onSeek(IMediaPlayer iMediaPlayer9, long j, int i2) {
                    q.F0(this.a, iMediaPlayer9, j, i2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:27:0x0050 */
    /* JADX WARN: Code duplicated, block: B:36:0x0067 */
    public static final void z0(q qVar, IMediaPlayer iMediaPlayer) {
        boolean z;
        boolean z2;
        String strD;
        kotlin.jvm.internal.k.f(qVar, "this$0");
        qVar.g = qVar.F();
        qVar.c = false;
        xb.c cVar = qVar.y;
        boolean z3 = (cVar != null ? cVar.c() : 0L) > 0;
        s sVar = qVar.z;
        if ((sVar != null ? sVar.k() : 0L) <= 0) {
            z = false;
        } else {
            s sVar2 = qVar.z;
            long jK = sVar2 != null ? sVar2.k() : 0L;
            xb.c cVar2 = qVar.y;
            if (jK >= (cVar2 != null ? cVar2.c() : 0L) - ((long) 120000)) {
                z = true;
            } else {
                z = false;
            }
        }
        long j = qVar.g;
        if (j <= 0) {
            z2 = false;
        } else {
            xb.c cVar3 = qVar.y;
            if (j >= (cVar3 != null ? cVar3.c() : 0L) - ((long) 120000)) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        if (qVar.n == null || !qVar.f) {
            return;
        }
        if (!z3 || (!z && !z2)) {
            s sVar3 = qVar.z;
            if (!(sVar3 != null && sVar3.s())) {
                return;
            }
        }
        NativeJni.g().o(qVar.o, "onCompletion", 0, 0, 0L, "");
        s sVar4 = qVar.z;
        if (sVar4 != null) {
            sVar4.x(true);
        }
        qVar.r0(5);
        qVar.K0(5);
        s sVar5 = qVar.z;
        if (!kotlin.jvm.internal.k.a(sVar5 != null ? sVar5.d() : null, "")) {
            qVar.a0("end");
            s sVar6 = qVar.z;
            String str = sVar6 != null && sVar6.s() ? "ad" : "media";
            zb.b bVar = qVar.l;
            if (bVar != null) {
                int i2 = qVar.o;
                s sVar7 = qVar.z;
                if (sVar7 == null || (strD = sVar7.d()) == null) {
                    strD = "";
                }
                bVar.d(i2, str, strD);
            }
        }
        qVar.B();
        s sVar8 = qVar.z;
        if (sVar8 != null && sVar8.s()) {
            s sVar9 = qVar.z;
            if (sVar9 != null) {
                sVar9.D(false);
            }
            qVar.P0();
            qVar.r0(0);
            s sVar10 = qVar.z;
            if ((sVar10 != null ? sVar10.h() : null) != null) {
                s sVar11 = qVar.z;
                Status statusH = sVar11 != null ? sVar11.h() : null;
                kotlin.jvm.internal.k.c(statusH);
                qVar.g0(statusH);
                s sVar12 = qVar.z;
                if (sVar12 != null) {
                    sVar12.G(null);
                }
                N0(qVar, "", false, 2, null);
            }
        }
    }

    public final IMediaPlayer J() {
        return this.n;
    }

    public final void J0(Surface surface, String str) {
        kotlin.jvm.internal.k.f(str, "surfaceId");
        if (surface == null) {
            t tVar = this.r;
            if (kotlin.jvm.internal.k.a(str, tVar != null ? tVar.a() : null)) {
                IMediaPlayer iMediaPlayer = this.n;
                if (iMediaPlayer != null) {
                    iMediaPlayer.setSurface(null);
                }
                this.r = null;
                this.s = false;
                return;
            }
            return;
        }
        t tVar2 = new t(str, surface);
        this.r = tVar2;
        if (!this.s) {
            IMediaPlayer iMediaPlayer2 = this.n;
            if (iMediaPlayer2 != null) {
                iMediaPlayer2.setSurface(tVar2.b());
            }
            this.s = true;
        }
        s sVar = this.z;
        if (cc.g.b(sVar != null ? sVar.f() : null) && this.n == null) {
            V();
        }
    }

    public final zb.b K() {
        return this.l;
    }

    public final zb.c L() {
        return this.m;
    }

    public final String M() {
        IMediaPlayer iMediaPlayer = this.n;
        if (!(iMediaPlayer instanceof IjkMediaPlayer)) {
            return "none";
        }
        kotlin.jvm.internal.k.d(iMediaPlayer, "null cannot be cast to non-null type tv.danmaku.ijk.media.player.IjkMediaPlayer");
        String strDumpPlayInfo = ((IjkMediaPlayer) iMediaPlayer).dumpPlayInfo();
        kotlin.jvm.internal.k.e(strDumpPlayInfo, "{\n            (mediaPlay….dumpPlayInfo()\n        }");
        return strDumpPlayInfo;
    }

    public final void M0(String str, boolean z) {
        String strL;
        Program programG;
        xb.c cVar;
        kotlin.jvm.internal.k.f(str, "realPlayUrl");
        s sVar = this.z;
        if (sVar != null) {
            sVar.D(z);
        }
        s sVar2 = this.z;
        if (sVar2 != null) {
            sVar2.K(0L);
        }
        s sVar3 = this.z;
        String str2 = "";
        if (sVar3 != null) {
            if (cc.g.a(str) && ((cVar = this.y) == null || (str = cVar.d()) == null)) {
                str = "";
            }
            sVar3.E(str);
        }
        s sVar4 = this.z;
        if (kotlin.jvm.internal.k.a((sVar4 == null || (programG = sVar4.g()) == null) ? null : programG.getBuss(), "vod") && !z) {
            ThumbnailUtil thumbnailUtil = ThumbnailUtil.INSTANCE;
            s sVar5 = this.z;
            if (sVar5 != null && (strL = sVar5.l()) != null) {
                str2 = strL;
            }
            thumbnailUtil.setSnapInfoUrl(str2);
        }
        V();
    }

    public final xb.c P() {
        IMediaPlayer iMediaPlayer = this.n;
        IjkMediaPlayer ijkMediaPlayer = iMediaPlayer instanceof IjkMediaPlayer ? (IjkMediaPlayer) iMediaPlayer : null;
        if (ijkMediaPlayer != null) {
            xb.c cVar = this.y;
            xb.f fVarG = cVar != null ? cVar.g() : null;
            if (fVarG != null) {
                fVarG.c(ijkMediaPlayer.getVideoCachedDuration());
            }
            xb.c cVar2 = this.y;
            xb.f fVarG2 = cVar2 != null ? cVar2.g() : null;
            if (fVarG2 != null) {
                fVarG2.b(ijkMediaPlayer.getVideoCachedBytes());
            }
            xb.c cVar3 = this.y;
            xb.f fVarG3 = cVar3 != null ? cVar3.g() : null;
            if (fVarG3 != null) {
                fVarG3.f(ijkMediaPlayer.getVideoDecodeFramesPerSecond());
            }
            xb.c cVar4 = this.y;
            xb.a aVarA = cVar4 != null ? cVar4.a() : null;
            if (aVarA != null) {
                aVarA.c(ijkMediaPlayer.getAudioCachedDuration());
            }
            xb.c cVar5 = this.y;
            xb.a aVarA2 = cVar5 != null ? cVar5.a() : null;
            if (aVarA2 != null) {
                aVarA2.b(ijkMediaPlayer.getAudioCachedBytes());
            }
            xb.c cVar6 = this.y;
            xb.a aVarA3 = cVar6 != null ? cVar6.a() : null;
            if (aVarA3 != null) {
                aVarA3.f(ijkMediaPlayer.getAVDiff());
            }
        }
        xb.c cVar7 = this.y;
        if (cVar7 != null) {
            cVar7.p(this.t.e());
        }
        return this.y;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x009d */
    public final int Q0(String str) {
        Program programG;
        Program programG2;
        kotlin.jvm.internal.k.f(str, "name");
        if (this.o == 0) {
            s sVar = this.z;
            if ((sVar != null ? sVar.g() : null) == null) {
                s sVar2 = this.z;
                if (sVar2 != null && sVar2.t()) {
                    return 0;
                }
            }
        }
        this.y = null;
        B();
        a0("end");
        try {
            h0();
        } catch (AssertionError unused) {
            NativeJni.g().o(this.o, "onError", 0, 1202, 0L, "");
        } catch (Exception unused2) {
        }
        r0(0);
        K0(0);
        s sVar3 = this.z;
        if ((sVar3 == null || sVar3.p()) ? false : true) {
            NativeJni.g().z(this.o, str);
        }
        s sVar4 = this.z;
        if (kotlin.jvm.internal.k.a((sVar4 == null || (programG2 = sVar4.g()) == null) ? null : programG2.getBuss(), "vod")) {
            ThumbnailUtil.INSTANCE.reset();
            PreviewUtil.INSTANCE.recycle();
            ThumbnailRequest.INSTANCE.cancel();
        } else {
            s sVar5 = this.z;
            if (kotlin.jvm.internal.k.a((sVar5 == null || (programG = sVar5.g()) == null) ? null : programG.getBuss(), "record")) {
                ThumbnailUtil.INSTANCE.reset();
                PreviewUtil.INSTANCE.recycle();
                ThumbnailRequest.INSTANCE.cancel();
            }
        }
        this.D.lock();
        try {
            s sVar6 = this.z;
            if (sVar6 != null) {
                sVar6.B("");
            }
            this.z = null;
            return 0;
        } finally {
            this.D.unlock();
        }
    }

    public final ThumbnailCallback R() {
        return this.J;
    }

    public final int R0(String str, int i2) {
        s sVar;
        Program programG;
        kotlin.jvm.internal.k.f(str, "playerType");
        s sVar2 = this.z;
        if (!cc.g.b(sVar2 != null ? sVar2.f() : null) || this.n == null) {
            if (!kotlin.jvm.internal.k.a(str, this.t.e())) {
                yb.b bVarA = yb.b.b.a(str);
                kotlin.jvm.internal.k.c(bVarA);
                this.t = bVarA;
                NativeJni.g().k(this.o, this.t.e(), -1);
            }
        } else if (!kotlin.jvm.internal.k.a(str, this.t.e())) {
            boolean z = this.t == yb.b.d;
            yb.b bVarA2 = yb.b.b.a(str);
            kotlin.jvm.internal.k.c(bVarA2);
            if (this.c && z) {
                this.d = true;
                this.u = bVarA2;
                return 0;
            }
            this.t = bVarA2;
            s sVar3 = this.z;
            if (!kotlin.jvm.internal.k.a((sVar3 == null || (programG = sVar3.g()) == null) ? null : programG.getBuss(), "live")) {
                long jF = F();
                if (jF > 1) {
                    s sVar4 = this.z;
                    if ((sVar4 != null && sVar4.i() == 0) && (sVar = this.z) != null) {
                        sVar.I(jF);
                    }
                }
            }
            j0();
            s sVar5 = this.z;
            if (sVar5 != null) {
                sVar5.J(-1L);
            }
            xb.c cVar = this.y;
            if (cVar != null) {
                cVar.p(this.t.e());
            }
            xb.c cVar2 = this.y;
            if (cVar2 != null) {
                cVar2.u(null);
            }
            xb.c cVar3 = this.y;
            if (cVar3 != null) {
                cVar3.h(null);
            }
            xb.c cVar4 = this.y;
            if (cVar4 != null) {
                cVar4.r(null);
            }
            xb.c cVar5 = this.y;
            if (cVar5 != null) {
                cVar5.t(null);
            }
            s sVar6 = this.z;
            if (sVar6 != null && sVar6.p()) {
                V();
            } else {
                NativeJni.g().k(this.o, this.t.e(), i2);
            }
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0019 */
    public final boolean Z() {
        boolean z;
        String strF;
        s sVar = this.z;
        if (sVar == null || (strF = sVar.f()) == null) {
            z = false;
        } else {
            if (strF.length() == 0) {
                z = false;
            } else {
                z = true;
            }
        }
        if (z && Y()) {
            IMediaPlayer iMediaPlayer = this.n;
            if (iMediaPlayer != null && iMediaPlayer.isPlaying()) {
                return true;
            }
        }
        return false;
    }

    public final int d0(String str) {
        int i2;
        kotlin.jvm.internal.k.f(str, "name");
        this.b = true;
        K0(4);
        if (Y()) {
            s sVar = this.z;
            i2 = 0;
            if ((sVar == null || sVar.p()) ? false : true) {
                NativeJni.g().r(this.o, str);
            }
            try {
                IMediaPlayer iMediaPlayer = this.n;
                if (iMediaPlayer != null) {
                    iMediaPlayer.pause();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            NativeJni.g().p(this.o, "pause", "", 0);
            r0(4);
        } else {
            i2 = -1;
        }
        this.e = true;
        return i2;
    }

    public final void e0(String str, Program program, String str2) {
        kotlin.jvm.internal.k.f(str, "name");
        kotlin.jvm.internal.k.f(program, "program");
        kotlin.jvm.internal.k.f(str2, "extra");
        S0(str, program);
        this.y = new xb.c(0L, null, null, null, null, null, null, 0L, null, null, null, null, null, null, 16383, null);
        this.b = false;
        NativeJni.g().s(this.o, str, cc.c.a().toJson(program), str2);
    }

    public final void g0(Status status) {
        kotlin.jvm.internal.k.f(status, "status");
        if (this.y == null) {
            this.y = new xb.c(0L, null, null, null, null, null, null, 0L, null, null, null, null, null, null, 16383, null);
        }
        xb.c cVar = this.y;
        if (cVar != null) {
            String program = status.getProgram();
            kotlin.jvm.internal.k.e(program, "status.program");
            cVar.q(program);
        }
        xb.c cVar2 = this.y;
        if (cVar2 != null) {
            String title = status.getTitle();
            kotlin.jvm.internal.k.e(title, "status.title");
            cVar2.s(title);
        }
        xb.c cVar3 = this.y;
        if (cVar3 != null) {
            String buss = status.getBuss();
            kotlin.jvm.internal.k.e(buss, "status.buss");
            cVar3.i(buss);
        }
        xb.c cVar4 = this.y;
        if (cVar4 != null) {
            String media = status.getMedia();
            kotlin.jvm.internal.k.e(media, "status.media");
            cVar4.n(media);
        }
        xb.c cVar5 = this.y;
        if (cVar5 != null) {
            String play_url = status.getPlay_url();
            kotlin.jvm.internal.k.e(play_url, "status.play_url");
            cVar5.o(play_url);
        }
        xb.c cVar6 = this.y;
        if (cVar6 != null) {
            cVar6.m(status.getLinks());
        }
        xb.c cVar7 = this.y;
        if (cVar7 != null) {
            cVar7.l(status.getLatency());
        }
        s sVar = this.z;
        if (sVar != null) {
            String snapinfo_url = status.getSnapinfo_url();
            kotlin.jvm.internal.k.e(snapinfo_url, "status.snapinfo_url");
            sVar.L(snapinfo_url);
        }
        s sVar2 = this.z;
        if (sVar2 != null) {
            String play_url2 = status.getPlay_url();
            kotlin.jvm.internal.k.e(play_url2, "status.play_url");
            sVar2.E(play_url2);
        }
        s sVar3 = this.z;
        if (sVar3 != null) {
            String format = status.getFormat();
            kotlin.jvm.internal.k.e(format, "status.format");
            sVar3.y(format);
        }
        s sVar4 = this.z;
        if (sVar4 != null) {
            sVar4.v(status.getMedia_buffer());
        }
        String play_url3 = status.getPlay_url();
        kotlin.jvm.internal.k.e(play_url3, "status.play_url");
        if (me.l.n(play_url3, "mem://", true)) {
            s sVar5 = this.z;
            if (sVar5 == null) {
                return;
            }
            sVar5.A(1);
            return;
        }
        s sVar6 = this.z;
        if (sVar6 == null) {
            return;
        }
        sVar6.A(0);
    }

    public final int k0(String str) {
        kotlin.jvm.internal.k.f(str, "name");
        s sVar = this.z;
        if (sVar != null && sVar.o()) {
            Log.d(this.a, "resume from beginning");
            o0(str, 0L);
        }
        this.b = false;
        this.e = false;
        K0(3);
        if (!Y()) {
            return -1;
        }
        s sVar2 = this.z;
        if ((sVar2 == null || sVar2.p()) ? false : true) {
            NativeJni.g().t(this.o, str);
        }
        IMediaPlayer iMediaPlayer = this.n;
        if ((iMediaPlayer == null || iMediaPlayer.isPlaying()) ? false : true) {
            try {
                IMediaPlayer iMediaPlayer2 = this.n;
                if (iMediaPlayer2 != null) {
                    iMediaPlayer2.start();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            NativeJni.g().p(this.o, "start", "", 0);
            this.c = false;
            s sVar3 = this.z;
            if (sVar3 != null) {
                sVar3.x(false);
            }
            r0(3);
            O0();
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0065 */
    /* JADX WARN: Code duplicated, block: B:47:0x008a */
    public final int o0(String str, final long j) {
        boolean z;
        kotlin.jvm.internal.k.f(str, "name");
        if (!Y()) {
            return -1;
        }
        if (this.i == 5) {
            r0(4);
        }
        s sVar = this.z;
        if (sVar != null) {
            sVar.x(false);
        }
        s sVar2 = this.z;
        if (sVar2 != null) {
            sVar2.J(j);
        }
        if (this.c && this.t == yb.b.d) {
            s sVar3 = this.z;
            if (sVar3 != null) {
                sVar3.C(j);
            }
            return -1;
        }
        NativeJni.g().l(this.o, "seek_count", "");
        if (this.o == 1) {
            z = false;
        } else {
            s sVar4 = this.z;
            if ((sVar4 != null && sVar4.r() == 0) || this.t != yb.b.c) {
                z = false;
            } else {
                z = true;
            }
        }
        if (z) {
            l0(j);
        } else {
            s sVar5 = this.z;
            if (sVar5 != null && sVar5.p()) {
                l0(j);
            } else {
                NativeJni.g().u(this.o, str, j, -1L, new com.titan.ranger.e() { // from class: bc.h
                    @Override // com.titan.ranger.e
                    public final void a(String str2) {
                        q.m0(this.a, j, str2);
                    }
                });
            }
        }
        return 0;
    }

    public final void q0(zb.b bVar, zb.c cVar) {
        kotlin.jvm.internal.k.f(bVar, "playerCallback");
        kotlin.jvm.internal.k.f(cVar, "rangerCallback");
        this.l = bVar;
        this.m = cVar;
        JniHandler.k(this.o, this.I);
    }

    public final void u0(int i2) {
        IMediaPlayer iMediaPlayer = this.n;
        if (iMediaPlayer != null) {
            kotlin.jvm.internal.k.c(iMediaPlayer);
            iMediaPlayer.setLooping(i2 != 0);
        } else {
            s sVar = this.z;
            if (sVar == null) {
                return;
            }
            sVar.z(true);
        }
    }

    public final void v0(Context context) {
        this.p = context;
    }

    public final int w0(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "name");
        kotlin.jvm.internal.k.f(str2, "media");
        s sVar = this.z;
        Program programG = sVar != null ? sVar.g() : null;
        if (programG != null) {
            programG.setMedia(str2);
        }
        s sVar2 = this.z;
        if (sVar2 != null) {
            sVar2.H(false);
        }
        s sVar3 = this.z;
        if (sVar3 != null) {
            sVar3.J(-1L);
        }
        s sVar4 = this.z;
        if (sVar4 != null) {
            sVar4.I(0L);
        }
        this.y = null;
        a0("end");
        NativeJni.g().w(this.o, str, str2);
        return 0;
    }

    public q(int i2) {
        String simpleName = q.class.getSimpleName();
        kotlin.jvm.internal.k.e(simpleName, "javaClass.simpleName");
        this.a = simpleName;
        this.k = "";
        this.o = i2;
        this.t = yb.b.d;
        this.u = yb.b.f;
        this.x = -1;
        this.A = td.g.a(e.e);
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.B = reentrantReadWriteLock;
        this.C = reentrantReadWriteLock.readLock();
        this.D = reentrantReadWriteLock.writeLock();
        this.E = new HashMap<>();
        this.F = new AtomicInteger(0);
        this.H = "";
        this.I = new c();
        this.J = new i();
        this.K = new d();
    }

    private final void C() {
        IMediaPlayer iMediaPlayer;
        IMediaPlayer iMediaPlayer2;
        boolean z;
        try {
            h0();
            this.n = D();
            boolean z2 = false;
            if (I().e()) {
                IMediaPlayer iMediaPlayer3 = this.n;
                if (iMediaPlayer3 != null) {
                    iMediaPlayer3.setVolume(I().d(), I().d());
                }
                if (I().d() == 1.0f) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    I().k(false);
                }
            }
            s sVar = this.z;
            if (sVar != null && sVar.q()) {
                z2 = true;
            }
            if (z2 && (iMediaPlayer2 = this.n) != null) {
                iMediaPlayer2.setLooping(true);
            }
            x0();
            t tVar = this.r;
            if (tVar != null && (iMediaPlayer = this.n) != null) {
                iMediaPlayer.setSurface(tVar.b());
            }
            IMediaPlayer iMediaPlayer4 = this.n;
            if (iMediaPlayer4 != null) {
                iMediaPlayer4.setScreenOnWhilePlaying(true);
            }
        } catch (AssertionError unused) {
            NativeJni.g().o(this.o, "onError", 0, 1202, 0L, "");
        } catch (Exception unused2) {
        }
    }

    private final int O(int i2) {
        MediaPlayer internalMediaPlayer;
        if (!Y()) {
            return -1;
        }
        IMediaPlayer iMediaPlayer = this.n;
        if (iMediaPlayer instanceof AndroidMediaPlayer) {
            if (Build.VERSION.SDK_INT < 21) {
                return -1;
            }
            try {
                AndroidMediaPlayer androidMediaPlayer = (AndroidMediaPlayer) iMediaPlayer;
                if (androidMediaPlayer != null && (internalMediaPlayer = androidMediaPlayer.getInternalMediaPlayer()) != null) {
                    return internalMediaPlayer.getSelectedTrack(i2);
                }
                return -1;
            } catch (Exception e2) {
                e2.printStackTrace();
                return -1;
            }
        }
        return N(i2);
    }

    private final void O0() {
        String strF;
        B();
        if (this.o != 1) {
            s sVar = this.z;
            if (sVar != null) {
                strF = sVar.f();
            } else {
                strF = null;
            }
            if (cc.g.b(strF) && this.n != null) {
                if (this.q == null) {
                    this.q = new cc.f();
                }
                cc.f fVar = this.q;
                kotlin.jvm.internal.k.c(fVar);
                fVar.e(I().a(), new g(), new h());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b0() {
        long audioCachedDuration;
        long jF = F();
        IMediaPlayer iMediaPlayer = this.n;
        if (iMediaPlayer instanceof IjkMediaPlayer) {
            kotlin.jvm.internal.k.d(iMediaPlayer, "null cannot be cast to non-null type tv.danmaku.ijk.media.player.IjkMediaPlayer");
            audioCachedDuration = ((IjkMediaPlayer) iMediaPlayer).getAudioCachedDuration();
        } else {
            audioCachedDuration = this.G - jF;
        }
        NativeJni.g().n(this.o, jF, audioCachedDuration);
    }

    private final void l0(long j) {
        String strD;
        zb.b bVar;
        String str;
        String strD2;
        if (Y()) {
            try {
                IMediaPlayer iMediaPlayer = this.n;
                if (iMediaPlayer != null) {
                    iMediaPlayer.seekTo(j);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            this.c = true;
            NativeJni.g().p(this.o, "seekTo", "", 0);
            s sVar = this.z;
            if (sVar != null) {
                strD = sVar.d();
            } else {
                strD = null;
            }
            if (!kotlin.jvm.internal.k.a(strD, "") && (bVar = this.l) != null) {
                int i2 = this.o;
                s sVar2 = this.z;
                if (sVar2 == null || (strD2 = sVar2.d()) == null) {
                    str = "";
                } else {
                    str = strD2;
                }
                bVar.f(i2, "buffering", "show", 0, str);
            }
            s sVar3 = this.z;
            if (sVar3 != null) {
                sVar3.K(j);
            }
        }
    }

    public final long F() {
        Long lValueOf;
        if (Y()) {
            IMediaPlayer iMediaPlayer = this.n;
            if (iMediaPlayer != null) {
                lValueOf = Long.valueOf(iMediaPlayer.getCurrentPosition());
            } else {
                lValueOf = null;
            }
            kotlin.jvm.internal.k.c(lValueOf);
            return lValueOf.longValue();
        }
        return -1L;
    }

    public final long G() {
        Long lValueOf;
        if (Y()) {
            IMediaPlayer iMediaPlayer = this.n;
            if (iMediaPlayer != null) {
                lValueOf = Long.valueOf(iMediaPlayer.getDuration());
            } else {
                lValueOf = null;
            }
            kotlin.jvm.internal.k.c(lValueOf);
            return lValueOf.longValue();
        }
        return -1L;
    }

    public final void H0(int i2) {
        I().g(i2);
    }

    public final int I0(int i2) {
        Y();
        return 0;
    }

    @TargetApi(16)
    public final int p0(int i2) {
        ExoMediaPlayer exoMediaPlayer;
        MediaPlayer internalMediaPlayer;
        ExoMediaPlayer exoMediaPlayer2;
        MediaPlayer internalMediaPlayer2;
        ArrayList<xb.b> arrayListF;
        xb.a aVarA;
        String str;
        MediaInfo mediaInfo;
        if (Y()) {
            IMediaPlayer iMediaPlayer = this.n;
            if (iMediaPlayer instanceof IjkMediaPlayer) {
                IjkMediaPlayer ijkMediaPlayer = (IjkMediaPlayer) iMediaPlayer;
                if (ijkMediaPlayer != null) {
                    ijkMediaPlayer.selectTrack(i2);
                }
            } else if (iMediaPlayer instanceof AndroidMediaPlayer) {
                AndroidMediaPlayer androidMediaPlayer = (AndroidMediaPlayer) iMediaPlayer;
                if (androidMediaPlayer != null && (internalMediaPlayer2 = androidMediaPlayer.getInternalMediaPlayer()) != null) {
                    internalMediaPlayer2.selectTrack(i2);
                }
            } else if ((iMediaPlayer instanceof ExoMediaPlayer) && (exoMediaPlayer2 = (ExoMediaPlayer) iMediaPlayer) != null) {
                exoMediaPlayer2.selectAudioTrack(i2);
            }
            NativeJni.g().l(this.o, "switch_count", "");
            int iO = O(2);
            xb.c cVar = this.y;
            if (cVar != null) {
                arrayListF = cVar.f();
            } else {
                arrayListF = null;
            }
            if (arrayListF != null) {
                for (xb.b bVar : arrayListF) {
                    if (iO == bVar.b()) {
                        xb.c cVar2 = this.y;
                        if (cVar2 != null && (aVarA = cVar2.a()) != null) {
                            aVarA.g(bVar.b());
                            aVarA.h(bVar.c());
                            aVarA.d(bVar.a());
                            IMediaPlayer iMediaPlayer2 = this.n;
                            if (iMediaPlayer2 != null && (mediaInfo = iMediaPlayer2.getMediaInfo()) != null) {
                                str = mediaInfo.mAudioDecoderImpl;
                            } else {
                                str = null;
                            }
                            if (str == null) {
                                str = "";
                            } else {
                                kotlin.jvm.internal.k.e(str, "mediaPlayer?.mediaInfo?.mAudioDecoderImpl ?: \"\"");
                            }
                            aVarA.e(str);
                        }
                        NativeJni.g().l(this.o, "acodec", bVar.a());
                    }
                }
            }
            return 0;
        }
        boolean z = this.v;
        if (z && !this.w) {
            IMediaPlayer iMediaPlayer3 = this.n;
            if (iMediaPlayer3 instanceof IjkMediaPlayer) {
                IjkMediaPlayer ijkMediaPlayer2 = (IjkMediaPlayer) iMediaPlayer3;
                if (ijkMediaPlayer2 != null) {
                    ijkMediaPlayer2.selectTrack(i2);
                }
            } else if (iMediaPlayer3 instanceof AndroidMediaPlayer) {
                AndroidMediaPlayer androidMediaPlayer2 = (AndroidMediaPlayer) iMediaPlayer3;
                if (androidMediaPlayer2 != null && (internalMediaPlayer = androidMediaPlayer2.getInternalMediaPlayer()) != null) {
                    internalMediaPlayer.selectTrack(i2);
                }
            } else if ((iMediaPlayer3 instanceof ExoMediaPlayer) && (exoMediaPlayer = (ExoMediaPlayer) iMediaPlayer3) != null) {
                exoMediaPlayer.selectAudioTrack(i2);
            }
            return 0;
        }
        if (z) {
            this.x = i2;
            return 0;
        }
        return -1;
    }

    public final void s0(int i2) {
        I().h(i2);
    }

    public final void t0(int i2) {
        I().i(i2);
    }
}
