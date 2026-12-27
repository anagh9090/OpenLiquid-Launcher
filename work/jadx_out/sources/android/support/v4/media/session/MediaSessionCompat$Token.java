package android.support.v4.media.session;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class MediaSessionCompat$Token implements Parcelable {
    public static final Parcelable.Creator<MediaSessionCompat$Token> CREATOR = new h(1);

    /* renamed from: k, reason: collision with root package name */
    public final Parcelable f4739k;

    /* renamed from: l, reason: collision with root package name */
    public c f4740l;

    public MediaSessionCompat$Token(Parcelable parcelable, c cVar) {
        this.f4739k = parcelable;
        this.f4740l = cVar;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MediaSessionCompat$Token) {
                MediaSessionCompat$Token mediaSessionCompat$Token = (MediaSessionCompat$Token) obj;
                Parcelable parcelable = this.f4739k;
                if (parcelable == null) {
                    if (mediaSessionCompat$Token.f4739k == null) {
                        return true;
                    }
                    return false;
                }
                Parcelable parcelable2 = mediaSessionCompat$Token.f4739k;
                if (parcelable2 == null) {
                    return false;
                }
                return parcelable.equals(parcelable2);
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        Parcelable parcelable = this.f4739k;
        if (parcelable == null) {
            return 0;
        }
        return parcelable.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeParcelable(this.f4739k, i6);
    }
}
