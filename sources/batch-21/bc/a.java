package bc;

import android.text.TextUtils;
import tv.danmaku.ijk.media.player.IMediaPlayer;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class a {
    public static final a a = new a();

    private a() {
    }

    public final IMediaPlayer a(String str, boolean z, int i, boolean z2, String str2) {
        kotlin.jvm.internal.k.f(str, "defaultLanguage");
        IjkMediaPlayer ijkMediaPlayer = new IjkMediaPlayer();
        IjkMediaPlayer.native_setLogLevel(6);
        if (i == 1) {
            ijkMediaPlayer.setOption(4, "mediacodec", av.s.c());
            ijkMediaPlayer.setOption(4, "mediacodec-avc", av.s.a());
            ijkMediaPlayer.setOption(4, "mediacodec-hevc", av.s.b());
            ijkMediaPlayer.setOption(4, "mediacodec-handle-resolution-change", av.s.d());
        }
        ijkMediaPlayer.setOption(4, "overlay-format", "fcc-_es2");
        ijkMediaPlayer.setOption(4, "opensles", 0L);
        ijkMediaPlayer.setOption(1, "http-detect-range-support", 0L);
        ijkMediaPlayer.setOption(2, "skip_loop_filter", 48L);
        ijkMediaPlayer.setOption(4, "live-streaming", 1L);
        ijkMediaPlayer.setOption(4, "delay-optimization", 1L);
        ijkMediaPlayer.setOption(4, "start-on-prepared", 1L);
        ijkMediaPlayer.setOption(4, "timeout", 20000L);
        ijkMediaPlayer.setOption(4, "get-av-frame-timeout", 20000L);
        if (!TextUtils.isEmpty(str)) {
            ijkMediaPlayer.setOption(4, "audio_language", str);
        }
        ijkMediaPlayer.setOption(1, "flush_packets", 1L);
        ijkMediaPlayer.setOption(4, "framedrop", 1L);
        ijkMediaPlayer.setOption(4, "render-wait-start", 1L);
        ijkMediaPlayer.setOption(1, "reconnect", 1L);
        ijkMediaPlayer.setOption(1, "reconnect_delay_max", 5L);
        ijkMediaPlayer.setOption(1, "http_multiple", 0L);
        ijkMediaPlayer.setOption(4, "max-buffer-audio-tracks", 4L);
        if (z) {
            ijkMediaPlayer.setOption(4, "live_mode", 1L);
        }
        if (z2) {
            ijkMediaPlayer.setOption(4, "avio", 1L);
            ijkMediaPlayer.setOption(4, "min-frames", 30L);
        }
        if (cc.g.b(str2)) {
            ijkMediaPlayer.setOption(4, "iformat", str2);
        }
        return ijkMediaPlayer;
    }
}
