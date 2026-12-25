package android.support.v4.media.session;

import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.support.v4.media.MediaMetadataCompat;
import androidx.media.AudioAttributesCompat;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class h implements IBinder.DeathRecipient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final MediaController.Callback f314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    android.support.v4.media.session.a f315b;

    private static class a extends MediaController.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<h> f316a;

        @Override // android.media.session.MediaController.Callback
        public void onAudioInfoChanged(MediaController.PlaybackInfo playbackInfo) {
            h hVar = this.f316a.get();
            if (hVar != null) {
                hVar.a(new i(playbackInfo.getPlaybackType(), AudioAttributesCompat.c(playbackInfo.getAudioAttributes()), playbackInfo.getVolumeControl(), playbackInfo.getMaxVolume(), playbackInfo.getCurrentVolume()));
            }
        }

        @Override // android.media.session.MediaController.Callback
        public void onMetadataChanged(MediaMetadata mediaMetadata) {
            h hVar = this.f316a.get();
            if (hVar != null) {
                hVar.c(MediaMetadataCompat.a(mediaMetadata));
            }
        }

        @Override // android.media.session.MediaController.Callback
        public void onPlaybackStateChanged(PlaybackState playbackState) {
            h hVar = this.f316a.get();
            if (hVar == null || hVar.f315b != null) {
                return;
            }
            hVar.d(PlaybackStateCompat.a(playbackState));
        }

        @Override // android.media.session.MediaController.Callback
        public void onQueueChanged(List<MediaSession.QueueItem> list) {
            h hVar = this.f316a.get();
            if (hVar != null) {
                hVar.e(MediaSessionCompat.QueueItem.b(list));
            }
        }

        @Override // android.media.session.MediaController.Callback
        public void onQueueTitleChanged(CharSequence charSequence) {
            h hVar = this.f316a.get();
            if (hVar != null) {
                hVar.f(charSequence);
            }
        }

        @Override // android.media.session.MediaController.Callback
        public void onSessionDestroyed() {
            h hVar = this.f316a.get();
            if (hVar != null) {
                hVar.g();
            }
        }

        a(h hVar) {
            this.f316a = new WeakReference<>(hVar);
        }

        @Override // android.media.session.MediaController.Callback
        public void onExtrasChanged(Bundle bundle) {
            MediaSessionCompat.a(bundle);
            h hVar = this.f316a.get();
            if (hVar != null) {
                hVar.b(bundle);
            }
        }

        @Override // android.media.session.MediaController.Callback
        public void onSessionEvent(String str, Bundle bundle) {
            MediaSessionCompat.a(bundle);
            h hVar = this.f316a.get();
            if (hVar != null) {
                if (hVar.f315b == null || Build.VERSION.SDK_INT >= 23) {
                    hVar.h(str, bundle);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class b extends android.support.v4.media.session.a.AbstractBinderC0004a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<h> f317a;

        @Override // android.support.v4.media.session.a
        public void L(boolean z2) {
        }

        public void B(List<MediaSessionCompat.QueueItem> list) {
            h hVar = this.f317a.get();
            if (hVar != null) {
                hVar.i(5, list, null);
            }
        }

        @Override // android.support.v4.media.session.a
        public void F(boolean z2) {
            h hVar = this.f317a.get();
            if (hVar != null) {
                hVar.i(11, Boolean.valueOf(z2), null);
            }
        }

        public void M(CharSequence charSequence) {
            h hVar = this.f317a.get();
            if (hVar != null) {
                hVar.i(6, charSequence, null);
            }
        }

        public void P() {
            h hVar = this.f317a.get();
            if (hVar != null) {
                hVar.i(8, null, null);
            }
        }

        public void R(MediaMetadataCompat mediaMetadataCompat) {
            h hVar = this.f317a.get();
            if (hVar != null) {
                hVar.i(3, mediaMetadataCompat, null);
            }
        }

        @Override // android.support.v4.media.session.a
        public void T(int i) {
            h hVar = this.f317a.get();
            if (hVar != null) {
                hVar.i(9, Integer.valueOf(i), null);
            }
        }

        @Override // android.support.v4.media.session.a
        public void W(int i) {
            h hVar = this.f317a.get();
            if (hVar != null) {
                hVar.i(12, Integer.valueOf(i), null);
            }
        }

        @Override // android.support.v4.media.session.a
        public void d0(PlaybackStateCompat playbackStateCompat) {
            h hVar = this.f317a.get();
            if (hVar != null) {
                hVar.i(2, playbackStateCompat, null);
            }
        }

        public void f0(ParcelableVolumeInfo parcelableVolumeInfo) {
            h hVar = this.f317a.get();
            if (hVar != null) {
                hVar.i(4, parcelableVolumeInfo != null ? new i(parcelableVolumeInfo.f296a, parcelableVolumeInfo.f297b, parcelableVolumeInfo.f298c, parcelableVolumeInfo.f299d, parcelableVolumeInfo.e) : null, null);
            }
        }

        @Override // android.support.v4.media.session.a
        public void h(String str, Bundle bundle) {
            h hVar = this.f317a.get();
            if (hVar != null) {
                hVar.i(1, str, bundle);
            }
        }

        @Override // android.support.v4.media.session.a
        public void w() {
            h hVar = this.f317a.get();
            if (hVar != null) {
                hVar.i(13, null, null);
            }
        }

        public void x(Bundle bundle) {
            h hVar = this.f317a.get();
            if (hVar != null) {
                hVar.i(7, bundle, null);
            }
        }

        b(h hVar) {
            this.f317a = new WeakReference<>(hVar);
        }
    }

    public void a(i iVar) {
    }

    public void b(Bundle bundle) {
    }

    public void c(MediaMetadataCompat mediaMetadataCompat) {
    }

    public void d(PlaybackStateCompat playbackStateCompat) {
    }

    public void e(List<MediaSessionCompat.QueueItem> list) {
    }

    public void f(CharSequence charSequence) {
    }

    public void g() {
    }

    public void h(String str, Bundle bundle) {
    }

    void i(int i, Object obj, Bundle bundle) {
    }

    @Override // android.os.IBinder.DeathRecipient
    public void binderDied() {
        i(8, null, null);
    }

    public h() {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f314a = new a(this);
        } else {
            this.f314a = null;
            this.f315b = new b(this);
        }
    }
}
