package android.support.v4.media;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.MediaSessionCompat;
import android.text.TextUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CharSequence f263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CharSequence f264c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CharSequence f265d;
    private final Bitmap e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Uri f266f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Bundle f267g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Uri f268h;
    private MediaDescription i;

    class a implements Parcelable.Creator<MediaDescriptionCompat> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public MediaDescriptionCompat createFromParcel(Parcel parcel) {
            return Build.VERSION.SDK_INT < 21 ? new MediaDescriptionCompat(parcel) : MediaDescriptionCompat.a(MediaDescription.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public MediaDescriptionCompat[] newArray(int i) {
            return new MediaDescriptionCompat[i];
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f269a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private CharSequence f270b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private CharSequence f271c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private CharSequence f272d;
        private Bitmap e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Uri f273f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Bundle f274g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Uri f275h;

        public MediaDescriptionCompat a() {
            return new MediaDescriptionCompat(this.f269a, this.f270b, this.f271c, this.f272d, this.e, this.f273f, this.f274g, this.f275h);
        }

        public b b(CharSequence charSequence) {
            this.f272d = charSequence;
            return this;
        }

        public b c(Bundle bundle) {
            this.f274g = bundle;
            return this;
        }

        public b d(Bitmap bitmap) {
            this.e = bitmap;
            return this;
        }

        public b e(Uri uri) {
            this.f273f = uri;
            return this;
        }

        public b f(String str) {
            this.f269a = str;
            return this;
        }

        public b g(Uri uri) {
            this.f275h = uri;
            return this;
        }

        public b h(CharSequence charSequence) {
            this.f271c = charSequence;
            return this;
        }

        public b i(CharSequence charSequence) {
            this.f270b = charSequence;
            return this;
        }
    }

    MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f262a = str;
        this.f263b = charSequence;
        this.f264c = charSequence2;
        this.f265d = charSequence3;
        this.e = bitmap;
        this.f266f = uri;
        this.f267g = bundle;
        this.f268h = uri2;
    }

    public static MediaDescriptionCompat a(Object obj) {
        int i;
        Bundle bundle = null;
        if (obj == null || (i = Build.VERSION.SDK_INT) < 21) {
            return null;
        }
        b bVar = new b();
        MediaDescription mediaDescriptionA = android.support.v4.media.a.a(obj);
        bVar.f(mediaDescriptionA.getMediaId());
        bVar.i(mediaDescriptionA.getTitle());
        bVar.h(mediaDescriptionA.getSubtitle());
        bVar.b(mediaDescriptionA.getDescription());
        bVar.d(mediaDescriptionA.getIconBitmap());
        bVar.e(mediaDescriptionA.getIconUri());
        Bundle extras = mediaDescriptionA.getExtras();
        if (extras != null) {
            extras = MediaSessionCompat.b(extras);
        }
        Uri uri = extras != null ? (Uri) extras.getParcelable("android.support.v4.media.description.MEDIA_URI") : null;
        if (uri == null) {
            bundle = extras;
        } else if (!extras.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") || extras.size() != 2) {
            extras.remove("android.support.v4.media.description.MEDIA_URI");
            extras.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
            bundle = extras;
        }
        bVar.c(bundle);
        if (uri != null) {
            bVar.g(uri);
        } else if (i >= 23) {
            bVar.g(mediaDescriptionA.getMediaUri());
        }
        MediaDescriptionCompat mediaDescriptionCompatA = bVar.a();
        mediaDescriptionCompatA.i = mediaDescriptionA;
        return mediaDescriptionCompatA;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Object b() {
        int i;
        MediaDescription mediaDescription = this.i;
        if (mediaDescription != null || (i = Build.VERSION.SDK_INT) < 21) {
            return mediaDescription;
        }
        MediaDescription.Builder builder = new MediaDescription.Builder();
        builder.setMediaId(this.f262a);
        builder.setTitle(this.f263b);
        builder.setSubtitle(this.f264c);
        builder.setDescription(this.f265d);
        builder.setIconBitmap(this.e);
        builder.setIconUri(this.f266f);
        Bundle bundle = this.f267g;
        if (i < 23 && this.f268h != null) {
            if (bundle == null) {
                bundle = new Bundle();
                bundle.putBoolean("android.support.v4.media.description.NULL_BUNDLE_FLAG", true);
            }
            bundle.putParcelable("android.support.v4.media.description.MEDIA_URI", this.f268h);
        }
        builder.setExtras(bundle);
        if (i >= 23) {
            builder.setMediaUri(this.f268h);
        }
        MediaDescription mediaDescriptionBuild = builder.build();
        this.i = mediaDescriptionBuild;
        return mediaDescriptionBuild;
    }

    public String toString() {
        return ((Object) this.f263b) + ", " + ((Object) this.f264c) + ", " + ((Object) this.f265d);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (Build.VERSION.SDK_INT >= 21) {
            android.support.v4.media.a.a(b()).writeToParcel(parcel, i);
            return;
        }
        parcel.writeString(this.f262a);
        TextUtils.writeToParcel(this.f263b, parcel, i);
        TextUtils.writeToParcel(this.f264c, parcel, i);
        TextUtils.writeToParcel(this.f265d, parcel, i);
        parcel.writeParcelable(this.e, i);
        parcel.writeParcelable(this.f266f, i);
        parcel.writeBundle(this.f267g);
        parcel.writeParcelable(this.f268h, i);
    }

    MediaDescriptionCompat(Parcel parcel) {
        this.f262a = parcel.readString();
        this.f263b = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f264c = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f265d = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        ClassLoader classLoader = MediaDescriptionCompat.class.getClassLoader();
        this.e = (Bitmap) parcel.readParcelable(classLoader);
        this.f266f = (Uri) parcel.readParcelable(classLoader);
        this.f267g = parcel.readBundle(classLoader);
        this.f268h = (Uri) parcel.readParcelable(classLoader);
    }
}
