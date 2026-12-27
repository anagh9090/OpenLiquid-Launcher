package android.support.v4.media.session;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new h(3);

    /* renamed from: k, reason: collision with root package name */
    public final int f4746k;

    /* renamed from: l, reason: collision with root package name */
    public final long f4747l;

    /* renamed from: m, reason: collision with root package name */
    public final long f4748m;

    /* renamed from: n, reason: collision with root package name */
    public final float f4749n;

    /* renamed from: o, reason: collision with root package name */
    public final long f4750o;

    /* renamed from: p, reason: collision with root package name */
    public final int f4751p;

    /* renamed from: q, reason: collision with root package name */
    public final CharSequence f4752q;

    /* renamed from: r, reason: collision with root package name */
    public final long f4753r;

    /* renamed from: s, reason: collision with root package name */
    public final ArrayList f4754s;

    /* renamed from: t, reason: collision with root package name */
    public final long f4755t;

    /* renamed from: u, reason: collision with root package name */
    public final Bundle f4756u;

    /* loaded from: classes.dex */
    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new Object();

        /* renamed from: k, reason: collision with root package name */
        public final String f4757k;

        /* renamed from: l, reason: collision with root package name */
        public final CharSequence f4758l;

        /* renamed from: m, reason: collision with root package name */
        public final int f4759m;

        /* renamed from: n, reason: collision with root package name */
        public final Bundle f4760n;

        public CustomAction(Parcel parcel) {
            this.f4757k = parcel.readString();
            this.f4758l = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f4759m = parcel.readInt();
            this.f4760n = parcel.readBundle(i.class.getClassLoader());
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final String toString() {
            return "Action:mName='" + ((Object) this.f4758l) + ", mIcon=" + this.f4759m + ", mExtras=" + this.f4760n;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i6) {
            parcel.writeString(this.f4757k);
            TextUtils.writeToParcel(this.f4758l, parcel, i6);
            parcel.writeInt(this.f4759m);
            parcel.writeBundle(this.f4760n);
        }
    }

    public PlaybackStateCompat(Parcel parcel) {
        this.f4746k = parcel.readInt();
        this.f4747l = parcel.readLong();
        this.f4749n = parcel.readFloat();
        this.f4753r = parcel.readLong();
        this.f4748m = parcel.readLong();
        this.f4750o = parcel.readLong();
        this.f4752q = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f4754s = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.f4755t = parcel.readLong();
        this.f4756u = parcel.readBundle(i.class.getClassLoader());
        this.f4751p = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "PlaybackState {state=" + this.f4746k + ", position=" + this.f4747l + ", buffered position=" + this.f4748m + ", speed=" + this.f4749n + ", updated=" + this.f4753r + ", actions=" + this.f4750o + ", error code=" + this.f4751p + ", error message=" + this.f4752q + ", custom actions=" + this.f4754s + ", active item id=" + this.f4755t + "}";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.f4746k);
        parcel.writeLong(this.f4747l);
        parcel.writeFloat(this.f4749n);
        parcel.writeLong(this.f4753r);
        parcel.writeLong(this.f4748m);
        parcel.writeLong(this.f4750o);
        TextUtils.writeToParcel(this.f4752q, parcel, i6);
        parcel.writeTypedList(this.f4754s);
        parcel.writeLong(this.f4755t);
        parcel.writeBundle(this.f4756u);
        parcel.writeInt(this.f4751p);
    }
}
