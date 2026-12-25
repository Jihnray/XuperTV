package android.support.v4.media.session;

import android.annotation.SuppressLint;
import android.media.session.PlaybackState;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f301b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long f302c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final float f303d;
    final long e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final int f304f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final CharSequence f305g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final long f306h;
    List<CustomAction> i;
    final long j;
    final Bundle k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private PlaybackState f307l;

    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f308a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final CharSequence f309b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f310c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Bundle f311d;
        private PlaybackState.CustomAction e;

        class a implements Parcelable.Creator<CustomAction> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
            public CustomAction createFromParcel(Parcel parcel) {
                return new CustomAction(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
            public CustomAction[] newArray(int i) {
                return new CustomAction[i];
            }
        }

        CustomAction(String str, CharSequence charSequence, int i, Bundle bundle) {
            this.f308a = str;
            this.f309b = charSequence;
            this.f310c = i;
            this.f311d = bundle;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public static CustomAction a(Object obj) {
            if (obj == null || Build.VERSION.SDK_INT < 21) {
                return null;
            }
            PlaybackState.CustomAction customActionA = x.a(obj);
            Bundle extras = customActionA.getExtras();
            MediaSessionCompat.a(extras);
            CustomAction customAction = new CustomAction(customActionA.getAction(), customActionA.getName(), customActionA.getIcon(), extras);
            customAction.e = customActionA;
            return customAction;
        }

        public String toString() {
            return "Action:mName='" + ((Object) this.f309b) + ", mIcon=" + this.f310c + ", mExtras=" + this.f311d;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.f308a);
            TextUtils.writeToParcel(this.f309b, parcel, i);
            parcel.writeInt(this.f310c);
            parcel.writeBundle(this.f311d);
        }

        CustomAction(Parcel parcel) {
            this.f308a = parcel.readString();
            this.f309b = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f310c = parcel.readInt();
            this.f311d = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        }
    }

    class a implements Parcelable.Creator<PlaybackStateCompat> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public PlaybackStateCompat createFromParcel(Parcel parcel) {
            return new PlaybackStateCompat(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public PlaybackStateCompat[] newArray(int i) {
            return new PlaybackStateCompat[i];
        }
    }

    PlaybackStateCompat(int i, long j, long j2, float f2, long j3, int i2, CharSequence charSequence, long j4, List<CustomAction> list, long j5, Bundle bundle) {
        this.f300a = i;
        this.f301b = j;
        this.f302c = j2;
        this.f303d = f2;
        this.e = j3;
        this.f304f = i2;
        this.f305g = charSequence;
        this.f306h = j4;
        this.i = new ArrayList(list);
        this.j = j5;
        this.k = bundle;
    }

    public static PlaybackStateCompat a(Object obj) {
        ArrayList arrayList;
        Bundle extras = null;
        if (obj == null || Build.VERSION.SDK_INT < 21) {
            return null;
        }
        PlaybackState playbackStateA = m.a(obj);
        List customActions = playbackStateA.getCustomActions();
        if (customActions != null) {
            ArrayList arrayList2 = new ArrayList(customActions.size());
            Iterator it = customActions.iterator();
            while (it.hasNext()) {
                arrayList2.add(CustomAction.a(it.next()));
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        if (Build.VERSION.SDK_INT >= 22) {
            extras = playbackStateA.getExtras();
            MediaSessionCompat.a(extras);
        }
        PlaybackStateCompat playbackStateCompat = new PlaybackStateCompat(playbackStateA.getState(), playbackStateA.getPosition(), playbackStateA.getBufferedPosition(), playbackStateA.getPlaybackSpeed(), playbackStateA.getActions(), 0, playbackStateA.getErrorMessage(), playbackStateA.getLastPositionUpdateTime(), arrayList, playbackStateA.getActiveQueueItemId(), extras);
        playbackStateCompat.f307l = playbackStateA;
        return playbackStateCompat;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "PlaybackState {state=" + this.f300a + ", position=" + this.f301b + ", buffered position=" + this.f302c + ", speed=" + this.f303d + ", updated=" + this.f306h + ", actions=" + this.e + ", error code=" + this.f304f + ", error message=" + this.f305g + ", custom actions=" + this.i + ", active item id=" + this.j + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f300a);
        parcel.writeLong(this.f301b);
        parcel.writeFloat(this.f303d);
        parcel.writeLong(this.f306h);
        parcel.writeLong(this.f302c);
        parcel.writeLong(this.e);
        TextUtils.writeToParcel(this.f305g, parcel, i);
        parcel.writeTypedList(this.i);
        parcel.writeLong(this.j);
        parcel.writeBundle(this.k);
        parcel.writeInt(this.f304f);
    }

    PlaybackStateCompat(Parcel parcel) {
        this.f300a = parcel.readInt();
        this.f301b = parcel.readLong();
        this.f303d = parcel.readFloat();
        this.f306h = parcel.readLong();
        this.f302c = parcel.readLong();
        this.e = parcel.readLong();
        this.f305g = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.i = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.j = parcel.readLong();
        this.k = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        this.f304f = parcel.readInt();
    }
}
