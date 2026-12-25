package android.support.v4.media.session;

import android.os.Bundle;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.support.v4.media.MediaMetadataCompat;
import android.util.Log;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class MediaControllerCompat$MediaControllerImplApi21 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<h> f284b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HashMap<h, a> f285c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final MediaSessionCompat.Token f286d;

    private static class ExtraBinderRequestResultReceiver extends ResultReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private WeakReference<MediaControllerCompat$MediaControllerImplApi21> f287a;

        @Override // android.os.ResultReceiver
        protected void onReceiveResult(int i, Bundle bundle) {
            MediaControllerCompat$MediaControllerImplApi21 mediaControllerCompat$MediaControllerImplApi21 = this.f287a.get();
            if (mediaControllerCompat$MediaControllerImplApi21 == null || bundle == null) {
                return;
            }
            synchronized (mediaControllerCompat$MediaControllerImplApi21.f283a) {
                mediaControllerCompat$MediaControllerImplApi21.f286d.b(b.a.b(androidx.core.app.i.a(bundle, "android.support.v4.media.session.EXTRA_BINDER")));
                mediaControllerCompat$MediaControllerImplApi21.f286d.c(l0.a.b(bundle, "android.support.v4.media.session.SESSION_TOKEN2"));
                mediaControllerCompat$MediaControllerImplApi21.a();
            }
        }
    }

    private static class a extends h.b {
        @Override // android.support.v4.media.session.h.b, android.support.v4.media.session.a
        public void B(List<MediaSessionCompat.QueueItem> list) {
            throw new AssertionError();
        }

        @Override // android.support.v4.media.session.h.b, android.support.v4.media.session.a
        public void M(CharSequence charSequence) {
            throw new AssertionError();
        }

        @Override // android.support.v4.media.session.h.b, android.support.v4.media.session.a
        public void P() {
            throw new AssertionError();
        }

        @Override // android.support.v4.media.session.h.b, android.support.v4.media.session.a
        public void R(MediaMetadataCompat mediaMetadataCompat) {
            throw new AssertionError();
        }

        @Override // android.support.v4.media.session.h.b, android.support.v4.media.session.a
        public void f0(ParcelableVolumeInfo parcelableVolumeInfo) {
            throw new AssertionError();
        }

        @Override // android.support.v4.media.session.h.b, android.support.v4.media.session.a
        public void x(Bundle bundle) {
            throw new AssertionError();
        }

        a(h hVar) {
            super(hVar);
        }
    }

    void a() {
        if (this.f286d.a() == null) {
            return;
        }
        for (h hVar : this.f284b) {
            a aVar = new a(hVar);
            this.f285c.put(hVar, aVar);
            hVar.f315b = aVar;
            try {
                this.f286d.a().k(aVar);
                hVar.i(13, null, null);
            } catch (RemoteException e) {
                Log.e("MediaControllerCompat", "Dead object in registerCallback.", e);
            }
        }
        this.f284b.clear();
    }
}
