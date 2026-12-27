package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class C implements Parcelable {
    public static final Parcelable.Creator<C> CREATOR = new android.support.v4.media.session.h(8);

    /* renamed from: k, reason: collision with root package name */
    public ArrayList f6032k;

    /* renamed from: l, reason: collision with root package name */
    public ArrayList f6033l;

    /* renamed from: m, reason: collision with root package name */
    public C0185b[] f6034m;

    /* renamed from: n, reason: collision with root package name */
    public int f6035n;

    /* renamed from: o, reason: collision with root package name */
    public String f6036o;

    /* renamed from: p, reason: collision with root package name */
    public ArrayList f6037p;

    /* renamed from: q, reason: collision with root package name */
    public ArrayList f6038q;

    /* renamed from: r, reason: collision with root package name */
    public ArrayList f6039r;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeTypedList(this.f6032k);
        parcel.writeStringList(this.f6033l);
        parcel.writeTypedArray(this.f6034m, i6);
        parcel.writeInt(this.f6035n);
        parcel.writeString(this.f6036o);
        parcel.writeStringList(this.f6037p);
        parcel.writeTypedList(this.f6038q);
        parcel.writeTypedList(this.f6039r);
    }
}
