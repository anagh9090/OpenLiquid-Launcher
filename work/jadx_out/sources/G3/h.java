package G3;

import android.graphics.Rect;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class h implements Parcelable {
    public static final Parcelable.Creator<h> CREATOR = new A1.j(6);

    /* renamed from: k, reason: collision with root package name */
    public final Uri f1317k;

    /* renamed from: l, reason: collision with root package name */
    public final Uri f1318l;

    /* renamed from: m, reason: collision with root package name */
    public final Exception f1319m;

    /* renamed from: n, reason: collision with root package name */
    public final float[] f1320n;

    /* renamed from: o, reason: collision with root package name */
    public final Rect f1321o;

    /* renamed from: p, reason: collision with root package name */
    public final Rect f1322p;

    /* renamed from: q, reason: collision with root package name */
    public final int f1323q;

    /* renamed from: r, reason: collision with root package name */
    public final int f1324r;

    public h(Uri uri, Uri uri2, Exception exc, float[] fArr, Rect rect, Rect rect2, int i6, int i7) {
        this.f1317k = uri;
        this.f1318l = uri2;
        this.f1319m = exc;
        this.f1320n = fArr;
        this.f1321o = rect;
        this.f1322p = rect2;
        this.f1323q = i6;
        this.f1324r = i7;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeParcelable(this.f1317k, i6);
        parcel.writeParcelable(this.f1318l, i6);
        parcel.writeSerializable(this.f1319m);
        parcel.writeFloatArray(this.f1320n);
        parcel.writeParcelable(this.f1321o, i6);
        parcel.writeParcelable(this.f1322p, i6);
        parcel.writeInt(this.f1323q);
        parcel.writeInt(this.f1324r);
    }
}
