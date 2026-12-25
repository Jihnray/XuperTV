package c8;

import android.os.SystemClock;
import com.titan.ranger.bean.report.AppApi;
import com.titan.ranger.bean.report.PlayError;
import com.titan.ranger.bean.report.PlayFile;
import com.titan.ranger.bean.report.PlayMedia;
import com.titan.ranger.bean.report.PlayProgram;
import com.titan.ranger.bean.report.SwitchPlayer;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class r$u implements ec.b {
    final /* synthetic */ r a;

    r$u(r rVar) {
        this.a = rVar;
    }

    @Override // ec.b
    public void a(String str, int i, int i2) {
        kotlin.jvm.internal.k.f(str, "path");
        eb.f.a.b(this.a.Q4(), str, i2, i);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // ec.b
    public void b(String str, Object obj, String str2) {
        kotlin.jvm.internal.k.f(str, "event");
        kotlin.jvm.internal.k.f(obj, "data");
        kotlin.jvm.internal.k.f(str2, "app_ctx");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        switch (str.hashCode()) {
            case -1877933145:
                if (str.equals("play_file") && (obj instanceof PlayFile)) {
                    long duration = jElapsedRealtime - ((PlayFile) obj).getDuration();
                    long j = duration > 0 ? duration : jElapsedRealtime;
                    com.bigbee.bean.request.PlayFile playFile = (com.bigbee.bean.request.PlayFile) cc.c.a().fromJson(cc.c.a().toJson(obj), com.bigbee.bean.request.PlayFile.class);
                    z0.e eVar = z0.e.a;
                    kotlin.jvm.internal.k.e(playFile, "playFile");
                    eVar.c(playFile, j, jElapsedRealtime);
                }
                break;
            case -793629956:
                if (str.equals("app_api") && (obj instanceof AppApi)) {
                    AppApi appApi = (AppApi) v2.d.a().fromJson(v2.d.a().toJson(obj), AppApi.class);
                    z0.e eVar2 = z0.e.a;
                    kotlin.jvm.internal.k.e(appApi, "appApi");
                    eVar2.a(appApi, jElapsedRealtime, jElapsedRealtime);
                }
                break;
            case 1283382393:
                if (str.equals("play_program") && (obj instanceof PlayProgram)) {
                    long duration2 = jElapsedRealtime - ((PlayProgram) obj).getDuration();
                    long j2 = duration2 > 0 ? duration2 : jElapsedRealtime;
                    com.bigbee.bean.request.PlayProgram playProgram = (com.bigbee.bean.request.PlayProgram) cc.c.a().fromJson(cc.c.a().toJson(obj), com.bigbee.bean.request.PlayProgram.class);
                    z0.e eVar3 = z0.e.a;
                    kotlin.jvm.internal.k.e(playProgram, "playProgram");
                    eVar3.e(playProgram, j2, jElapsedRealtime);
                }
                break;
            case 1814306380:
                if (str.equals("switch_player") && (obj instanceof SwitchPlayer)) {
                    com.bigbee.bean.request.SwitchPlayer switchPlayer = (com.bigbee.bean.request.SwitchPlayer) cc.c.a().fromJson(cc.c.a().toJson(obj), com.bigbee.bean.request.SwitchPlayer.class);
                    z0.e eVar4 = z0.e.a;
                    kotlin.jvm.internal.k.e(switchPlayer, "switchPlayer");
                    eVar4.f(switchPlayer, jElapsedRealtime, jElapsedRealtime);
                }
                break;
            case 1912965437:
                if (str.equals("play_error") && (obj instanceof PlayError)) {
                    com.bigbee.bean.request.PlayError playError = (com.bigbee.bean.request.PlayError) cc.c.a().fromJson(cc.c.a().toJson(obj), com.bigbee.bean.request.PlayError.class);
                    z0.e eVar5 = z0.e.a;
                    kotlin.jvm.internal.k.e(playError, "playError");
                    eVar5.b(playError, jElapsedRealtime, jElapsedRealtime);
                }
                break;
            case 1919952665:
                if (str.equals("play_media") && (obj instanceof PlayMedia)) {
                    long duration3 = jElapsedRealtime - ((PlayMedia) obj).getDuration();
                    long j3 = duration3 > 0 ? duration3 : jElapsedRealtime;
                    com.bigbee.bean.request.PlayMedia playMedia = (com.bigbee.bean.request.PlayMedia) cc.c.a().fromJson(cc.c.a().toJson(obj), com.bigbee.bean.request.PlayMedia.class);
                    z0.e eVar6 = z0.e.a;
                    kotlin.jvm.internal.k.e(playMedia, "playMedia");
                    eVar6.d(playMedia, j3, jElapsedRealtime);
                }
                break;
        }
    }
}
