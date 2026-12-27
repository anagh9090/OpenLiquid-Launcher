package android.support.v4.media;

import A1.j;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new j(26);

    /* renamed from: k, reason: collision with root package name */
    public final String f4712k;

    /* renamed from: l, reason: collision with root package name */
    public final CharSequence f4713l;

    /* renamed from: m, reason: collision with root package name */
    public final CharSequence f4714m;

    /* renamed from: n, reason: collision with root package name */
    public final CharSequence f4715n;

    /* renamed from: o, reason: collision with root package name */
    public final Bitmap f4716o;

    /* renamed from: p, reason: collision with root package name */
    public final Uri f4717p;

    /* renamed from: q, reason: collision with root package name */
    public final Bundle f4718q;

    /* renamed from: r, reason: collision with root package name */
    public final Uri f4719r;

    /* renamed from: s, reason: collision with root package name */
    public Object f4720s;

    public MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f4712k = str;
        this.f4713l = charSequence;
        this.f4714m = charSequence2;
        this.f4715n = charSequence3;
        this.f4716o = bitmap;
        this.f4717p = uri;
        this.f4718q = bundle;
        this.f4719r = uri2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return ((Object) this.f4713l) + ", " + ((Object) this.f4714m) + ", " + ((Object) this.f4715n);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int i7 = Build.VERSION.SDK_INT;
        Object obj = this.f4720s;
        if (obj == null) {
            MediaDescription.Builder builder = new MediaDescription.Builder();
            builder.setMediaId(this.f4712k);
            builder.setTitle(this.f4713l);
            builder.setSubtitle(this.f4714m);
            builder.setDescription(this.f4715n);
            builder.setIconBitmap(this.f4716o);
            builder.setIconUri(this.f4717p);
            Uri uri = this.f4719r;
            Bundle bundle = this.f4718q;
            if (i7 < 23 && uri != null) {
                if (bundle == null) {
                    bundle = new Bundle();
                    bundle.putBoolean("android.support.v4.media.description.NULL_BUNDLE_FLAG", true);
                }
                bundle.putParcelable("android.support.v4.media.description.MEDIA_URI", uri);
            }
            builder.setExtras(bundle);
            if (i7 >= 23) {
                builder.setMediaUri(uri);
            }
            obj = builder.build();
            this.f4720s = obj;
        }
        ((MediaDescription) obj).writeToParcel(parcel, i6);
    }
}
