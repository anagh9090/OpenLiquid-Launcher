package android.support.v4.media.session;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.MediaDescriptionCompat;

/* loaded from: classes.dex */
public final class MediaSessionCompat$QueueItem implements Parcelable {
    public static final Parcelable.Creator<MediaSessionCompat$QueueItem> CREATOR = new A1.j(29);

    /* renamed from: k, reason: collision with root package name */
    public final MediaDescriptionCompat f4736k;

    /* renamed from: l, reason: collision with root package name */
    public final long f4737l;

    public MediaSessionCompat$QueueItem(Parcel parcel) {
        this.f4736k = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
        this.f4737l = parcel.readLong();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "MediaSession.QueueItem {Description=" + this.f4736k + ", Id=" + this.f4737l + " }";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        this.f4736k.writeToParcel(parcel, i6);
        parcel.writeLong(this.f4737l);
    }
}
